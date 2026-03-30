from __future__ import annotations

import argparse
import re
from dataclasses import dataclass
from pathlib import Path


KEYWORDS_RE = re.compile(
    r"\b(api|endpoint|endpoints|controller|dto|swagger|db|database|dbo\.|table|schema|migration|seed|insert script|sql|stored procedure|temporal|workflow id|lambda|cron|nightly|sync|synchroniz|integration|queue|audit log|daily briefing)\b",
    flags=re.IGNORECASE,
)


AC_STRONG_KEYWORDS_RE = re.compile(
    r"\b(api|endpoint|endpoints|controller|dto|swagger|db|database|dbo\.|table|schema|migration|seed|insert script|sql|stored procedure|temporal|workflow id|lambda|cron|nightly|sync|synchroniz|integration|queue|audit log)\b",
    flags=re.IGNORECASE,
)


def slugify(text: str) -> str:
    text = text.lower().strip()
    text = re.sub(r"[^a-z0-9]+", "-", text).strip("-")
    return text or "story"


def extract_section(md: str, heading: str) -> str | None:
    # Extract content under a `## {heading}` section until next `## `.
    pattern = re.compile(
        rf"^##\s+{re.escape(heading)}\s*$\n(?P<body>.*?)(?=^##\s+|\Z)",
        flags=re.MULTILINE | re.DOTALL,
    )
    m = pattern.search(md)
    return m.group("body").strip() if m else None


def extract_first_heading(md: str) -> str | None:
    m = re.search(r"^#\s+(.+?)\s*$", md, flags=re.MULTILINE)
    return m.group(1).strip() if m else None


def extract_fenced_text(md: str) -> str | None:
    m = re.search(r"```text\n(.*?)\n```", md, flags=re.DOTALL | re.IGNORECASE)
    return m.group(1).rstrip() if m else None


def extract_raw_section(raw: str, start_label: str, stop_labels: list[str]) -> str | None:
    start = re.search(rf"^\s*{re.escape(start_label)}\s*$", raw, flags=re.IGNORECASE | re.MULTILINE)
    if not start:
        return None

    tail = raw[start.end() :]
    stop_positions: list[int] = []
    for stop_label in stop_labels:
        stop = re.search(rf"^\s*{re.escape(stop_label)}\s*$", tail, flags=re.IGNORECASE | re.MULTILINE)
        if stop:
            stop_positions.append(stop.start())

    cut = min(stop_positions) if stop_positions else len(tail)
    return tail[:cut].strip() or None


def cleanup_lines(text: str) -> list[str]:
    lines = [ln.rstrip() for ln in text.splitlines()]
    out: list[str] = []
    for ln in lines:
        s = ln.strip()
        if not s:
            continue
        s = s.replace("•", "-")
        if s.startswith("-") and not s.startswith("- "):
            s = "- " + s[1:].lstrip()
        if s.strip() == "-":
            continue
        if re.fullmatch(r"\(\s*developer\s+notes\s*\)", s, flags=re.IGNORECASE):
            continue
        out.append(s)
    return out


def collapse_wrapped_text(lines: list[str]) -> list[str]:
    """Collapse hard-wrapped lines into more readable sentences.

    Preserves list items that start with '- '.
    """
    out: list[str] = []
    buf: list[str] = []

    def flush() -> None:
        nonlocal buf
        if not buf:
            return
        merged = " ".join(buf)
        merged = re.sub(r"\s+", " ", merged).strip()
        if merged:
            out.append(merged)
        buf = []

    for ln in lines:
        s = ln.strip()
        if not s:
            flush()
            continue

        if s.startswith("- "):
            flush()
            out.append(s)
            continue

        # If the previous chunk clearly ended, flush before starting a new one.
        if buf and re.search(r"[\.!?;:]$", buf[-1]):
            flush()

        buf.append(s)

    flush()
    return out


def pick_backend_lines(text: str | None) -> list[str]:
    if not text:
        return []
    lines = collapse_wrapped_text(cleanup_lines(text))
    return [ln for ln in lines if KEYWORDS_RE.search(ln)]


def pick_backend_lines_strong(text: str | None) -> list[str]:
    if not text:
        return []
    lines = collapse_wrapped_text(cleanup_lines(text))
    return [ln for ln in lines if AC_STRONG_KEYWORDS_RE.search(ln)]


@dataclass(frozen=True)
class BackendStory:
    source_id: str
    source_title: str
    tags: list[str]
    bullets: list[str]
    source_rel_path: str


def infer_tags(lines: list[str], title: str) -> list[str]:
    tags: set[str] = {"Backend"}
    blob = "\n".join(lines + [title]).lower()
    if any(k in blob for k in ["dbo.", "table", "schema", "database", "sql", "migration", "seed", "insert"]):
        tags.add("Database")
    if any(k in blob for k in ["api", "endpoint", "controller", "dto", "swagger"]):
        tags.add("API")
    if any(k in blob for k in ["lambda", "cron", "job", "nightly", "sync", "synchron"]):
        tags.add("Job")
    if any(k in blob for k in ["temporal", "workflow"]):
        tags.add("Workflow")
    if any(k in blob for k in ["event", "audit log"]):
        tags.add("Events")
    return sorted(tags)


def extract_backlog_backend_bullets(backlog_md: str, story_id: str) -> list[str]:
    # Parse sections like: "#### 1.f Email Job Request to Outside Vendor"
    # and pull relevant bullets/lines that indicate API/DB work.
    header_re = re.compile(r"^####\s+(?P<id>\d+\.(?:\d+|[a-z]))\s+.+$", flags=re.MULTILINE | re.IGNORECASE)

    matches = list(header_re.finditer(backlog_md))
    blocks: dict[str, str] = {}
    for idx, m in enumerate(matches):
        sid = m.group("id")
        start = m.end()
        end = matches[idx + 1].start() if idx + 1 < len(matches) else len(backlog_md)
        blocks[sid.lower()] = backlog_md[start:end].strip()

    block = blocks.get(story_id.lower())
    if not block:
        return []

    lines = collapse_wrapped_text([ln.rstrip() for ln in block.splitlines()])

    picked: list[str] = []
    for ln in lines:
        s = ln.strip()
        if not s:
            continue
        # Keep explicit API/DB/Snapshot DB mentions.
        if re.search(r"\b(API|Snapshot\s+DB|SQLite|schema|column|table|endpoint|DTO|controller)\b", s, flags=re.IGNORECASE):
            picked.append(s)
            continue

        # Also keep lines that declare state/storage needs.
        if re.search(r"\b(store|persist|state model|workflow id|timestamp|status)\b", s, flags=re.IGNORECASE):
            picked.append(s)

    # Normalize bullets.
    normalized: list[str] = []
    for s in picked:
        if s.startswith("-") and not s.startswith("- "):
            s = "- " + s[1:].lstrip()
        if not s.startswith("-"):
            s = "- " + s
        normalized.append(s)
    return normalized


def render_backend_story(bs: BackendStory) -> str:
    title = f"[Backend] {bs.source_id} — {bs.source_title}"
    tags_str = "; ".join(bs.tags)

    md: list[str] = []
    md.append("<!-- Generated; edit manually if needed. -->")
    md.append(f"[Back to source story]({bs.source_rel_path})")
    md.append("")
    md.append(f"# {title}")
    md.append("")
    md.append("## Azure DevOps Fields")
    md.append("- **Work Item Type**: User Story")
    md.append(f"- **Title**: {title}")
    md.append(f"- **Tags**: {tags_str}")
    md.append(f"- **Split From**: {bs.source_id}")
    md.append("")
    md.append("## Description")
    md.append(
        f"Backend-only split from {bs.source_id} ({bs.source_title}) to isolate API/database changes for backend assignment."
    )
    md.append("")
    md.append("## Acceptance Criteria")
    for ln in bs.bullets:
        if ln.startswith("-"):
            md.append(ln)
        else:
            md.append(f"- {ln}")
    md.append("")
    return "\n".join(md).rstrip() + "\n"


def main() -> None:
    parser = argparse.ArgumentParser(description="Generate backend-only split stories from the generated UserStories markdown.")
    parser.add_argument(
        "--stories-dir",
        type=Path,
        default=Path("FeatureDocumentation") / "Vendor Scheduling and Messaging" / "UserStories",
    )
    parser.add_argument(
        "--out-dir",
        type=Path,
        default=Path("FeatureDocumentation") / "Vendor Scheduling and Messaging" / "BackendStories",
    )
    parser.add_argument("--force", action="store_true")
    parser.add_argument(
        "--backlog",
        type=Path,
        default=Path("FeatureDocumentation") / "Vendor Scheduling and Messaging" / "ImplementationBacklog.md",
        help="Path to the ImplementationBacklog.md used to enrich backend touchpoints.",
    )
    args = parser.parse_args()

    stories_dir: Path = args.stories_dir
    out_dir: Path = args.out_dir
    out_dir.mkdir(parents=True, exist_ok=True)

    stop_labels = [
        "Visuals",
        "Backend/Data considerations",
        "Backend/Data considerations (Developer notes)",
        "Architect Review Notes",
        "Approved by",
        "Approved date",
        "Screen Approved by",
        "Screen Approved date",
        "Business Analyst",
        "BUSINESS OUTCOME:",
    ]

    # Stories that require backend work even when the source extract is light.
    always_backend_ids = {"1.h", "1.i", "1.n", "1.o", "1.p"}
    skip_ids = {"1.m"}

    backlog_md = ""
    if args.backlog.exists():
        backlog_md = args.backlog.read_text(encoding="utf-8", errors="replace")

    backend_stories: list[BackendStory] = []

    for path in sorted(stories_dir.glob("*.md")):
        if path.name == "README.md":
            continue

        md = path.read_text(encoding="utf-8", errors="replace")
        heading = extract_first_heading(md) or ""
        # Expect headings like: "1.a — Seed Work Groups".
        m = re.match(r"^(?P<id>\d+\.(?:\d+|[a-z]))\s+\u2014\s+(?P<title>.+)$", heading)
        if not m:
            # Handle cases like 2.0.
            m2 = re.match(r"^(?P<id>\d+\.\d+)\s+\u2014\s+(?P<title>.+)$", heading)
            if not m2:
                continue
            story_id = m2.group("id")
            story_title = m2.group("title").strip()
        else:
            story_id = m.group("id")
            story_title = m.group("title").strip()

        if story_id in skip_ids:
            continue

        acceptance = extract_section(md, "Acceptance Criteria")
        impl = extract_section(md, "Implementation Notes")

        raw = extract_fenced_text(md)
        raw_backend = extract_raw_section(raw, "Backend/Data considerations", stop_labels) if raw else None
        raw_arch = extract_raw_section(raw, "Architect Review Notes", stop_labels) if raw else None

        candidates: list[str] = []
        # Acceptance criteria is often UI-heavy; only pick if it explicitly references API/DB/workflows.
        candidates.extend(pick_backend_lines_strong(acceptance))
        candidates.extend(pick_backend_lines(impl))
        candidates.extend(pick_backend_lines(raw_backend))
        candidates.extend(pick_backend_lines(raw_arch))

        # Enrich from ImplementationBacklog when available.
        if backlog_md:
            candidates.extend(extract_backlog_backend_bullets(backlog_md, story_id))

        # Deduplicate while preserving order.
        seen: set[str] = set()
        bullets: list[str] = []
        for ln in candidates:
            if ln in seen:
                continue
            seen.add(ln)
            bullets.append(ln)

        # Avoid creating backend splits for stories explicitly marked as moved unless there's explicit backend work captured.
        if "moved" in story_title.lower() and not bullets:
            continue

        has_backend = bool(bullets) or (story_id in always_backend_ids) or bool(KEYWORDS_RE.search(story_title))
        if not has_backend:
            continue

        def has_explicit_backend_terms(items: list[str]) -> bool:
            blob = "\n".join(items).lower()
            return any(term in blob for term in ["api", "endpoint", "dto", "controller", "db", "database", "dbo.", "table", "schema", "temporal", "workflow", "lambda", "sync"])

        # For stories with missing/implicit backend detail, provide minimum explicit backend bullets.
        if (not bullets and story_id in always_backend_ids) or (story_id in {"1.n", "1.o", "1.p"} and not has_explicit_backend_terms(bullets)):
            if story_id == "1.h":
                bullets = [
                    "Define and implement Ops vendor sourcing/sync API endpoint(s) (contract, auth, filtering, paging).",
                    "Persist synced vendor records and source system mapping (Spend/Ops) as needed.",
                    "Add observability (logs/metrics) and failure handling for sync runs.",
                ]
            elif story_id == "1.i":
                bullets = [
                    "Implement scheduled job (Lambda) to invoke the Ops vendor sync endpoint nightly.",
                    "Record run results (success/failure counts) and alert/notify on failures.",
                    "Ensure idempotency (no duplicate vendor rows) and safe retries.",
                ]
            elif story_id == "1.n":
                bullets = [
                    "Expose the vendor email thread for an SR via API so the Communications tab can render the full conversation.",
                    "Persist inbound/outbound vendor emails and associate them to the SR (thread/message model).",
                    "Include ordering, timestamps, sender/recipient, and message body/attachments metadata as required for display.",
                ]
            elif story_id == "1.o":
                bullets = [
                    "Extend SR create/update API DTOs to support outside-vendor assignment fields (workgroup/vendor/technician).",
                    "Persist vendor assignment selection and override history/audit (if required).",
                    "Validate vendor eligibility (external contractor, seeded workgroup rules, permissions).",
                ]
            elif story_id == "1.p":
                bullets = [
                    "Persist vendor scheduling state on the SR/workorder (status, timestamps, workflow id as applicable).",
                    "Expose vendor scheduling status via API for both desktop and mobile UI.",
                    "Ensure status transitions are consistent with workflow events (queued/sent/awaiting response/confirmed/declined/cancelled).",
                ]

        tags = infer_tags(bullets, story_title)

        # Relative link from BackendStories/ to UserStories/
        source_rel = f"../UserStories/{path.name}"
        backend_stories.append(
            BackendStory(
                source_id=story_id,
                source_title=story_title,
                tags=tags,
                bullets=bullets,
                source_rel_path=source_rel,
            )
        )

    written: list[Path] = []
    for bs in backend_stories:
        filename = f"be-{bs.source_id.replace('.', '')}-{slugify(bs.source_title)}.md"
        out_path = out_dir / filename
        if out_path.exists() and not args.force:
            continue
        out_path.write_text(render_backend_story(bs), encoding="utf-8")
        written.append(out_path)

    readme_lines: list[str] = []
    readme_lines.append("# Vendor Scheduling & Messaging — Backend-only Stories")
    readme_lines.append("")
    readme_lines.append("These are backend-split Azure DevOps user stories extracted from the source UserStories.")
    readme_lines.append("")
    for p in sorted(out_dir.glob("be-*.md")):
        readme_lines.append(f"- [{p.stem}]({p.name})")
    readme_lines.append("")
    (out_dir / "README.md").write_text("\n".join(readme_lines), encoding="utf-8")

    print(f"Wrote {len(written)} backend story files to {out_dir}")


if __name__ == "__main__":
    main()
