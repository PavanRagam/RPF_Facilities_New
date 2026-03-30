from __future__ import annotations

import argparse
import re
from pathlib import Path


def slugify(text: str) -> str:
    text = text.lower().strip()
    text = re.sub(r"[^a-z0-9]+", "-", text).strip("-")
    return text or "story"


MONTHS_RE = r"(?:Jan(?:uary)?|Feb(?:ruary)?|Mar(?:ch)?|Apr(?:il)?|May|Jun(?:e)?|Jul(?:y)?|Aug(?:ust)?|Sep(?:t(?:ember)?)?|Oct(?:ober)?|Nov(?:ember)?|Dec(?:ember)?)"


def extract_first(pattern: str, text: str) -> str | None:
    match = re.search(pattern, text, flags=re.IGNORECASE | re.MULTILINE)
    return match.group(1).strip() if match else None


def extract_fenced_text(block: str) -> str | None:
    match = re.search(r"```text\n(.*?)\n```", block, flags=re.DOTALL | re.IGNORECASE)
    return match.group(1).rstrip() if match else None


def extract_section(raw: str, start_label: str, stop_labels: list[str]) -> str | None:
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


def to_markdown_bullets(text: str) -> str:
    lines = [ln.rstrip() for ln in text.splitlines()]
    out: list[str] = []
    for ln in lines:
        s = ln.strip()
        if not s:
            if out and out[-1] != "":
                out.append("")
            continue

        s = s.replace("•", "-")
        # Normalize common bullet patterns from PDF extracts.
        if s.startswith("-") and not s.startswith("- "):
            s = "- " + s[1:].lstrip()

        # Drop empty bullet placeholders that appear in some PDF extracts.
        if s.strip() in {"-", "- -", "- •"}:
            continue

        # Drop orphaned marker lines that frequently show up in the source.
        if re.fullmatch(r"\(\s*developer\s+notes\s*\)", s, flags=re.IGNORECASE):
            continue
        out.append(s)

    # Trim trailing blank lines.
    while out and out[-1] == "":
        out.pop()
    return "\n".join(out).strip()


def clean_field(value: str | None) -> str | None:
    if not value:
        return None
    v = re.sub(r"\s+", " ", value).strip()
    v = re.sub(r"[\s,;]+$", "", v).strip()
    return v or None


def map_ado_state(status: str | None) -> str | None:
    if not status:
        return None
    s = status.lower()
    if "work complete" in s or "ticket closed" in s or "closed" in s:
        return "Done"
    if "in progress" in s:
        return "Active"
    return None


def short_title_from_heading(title: str) -> str:
    # Common prefix patterns in the source.
    t = re.sub(r"^user\s+story\s*[\u2013\-:]\s*", "", title, flags=re.IGNORECASE).strip()
    return t or title


def render_ado_story_doc(
    *,
    requirements_name: str,
    story_id: str,
    title: str,
    status: str | None,
    persona: str | None,
    need: str | None,
    so_that: str | None,
    raw_extract: str | None,
) -> list[str]:
    ado_state = map_ado_state(status)
    story_date = extract_first(rf"\b({MONTHS_RE}\s+\d{{1,2}},\s+\d{{4}})\b", raw_extract or "")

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

    acceptance = None
    if raw_extract:
        acceptance = (
            extract_section(raw_extract, "Acceptance criteria", stop_labels)
            or extract_section(raw_extract, "Acceptance Criteria", stop_labels)
        )

    impl_notes_parts: list[str] = []
    if raw_extract:
        backend = extract_section(raw_extract, "Backend/Data considerations", stop_labels)
        if backend:
            impl_notes_parts.append("**Backend/Data considerations**")
            impl_notes_parts.append(to_markdown_bullets(backend))

        backend_dev = extract_section(raw_extract, "Backend/Data considerations (Developer notes)", stop_labels)
        if backend_dev:
            impl_notes_parts.append("**Backend/Data considerations (Developer notes)**")
            impl_notes_parts.append(to_markdown_bullets(backend_dev))

        arch = extract_section(raw_extract, "Architect Review Notes", stop_labels)
        if arch:
            impl_notes_parts.append("**Architect Review Notes**")
            impl_notes_parts.append(to_markdown_bullets(arch))

    md: list[str] = []
    md.append(f"<!-- Generated from {requirements_name}; edit source if you want consistent regeneration. -->")
    md.append(f"[Back to FeatureRequirements]({requirements_name})")
    md.append("")

    md.append(f"# {story_id} — {title}")
    md.append("")

    md.append("## Azure DevOps Fields")
    md.append("- **Work Item Type**: User Story")
    md.append(f"- **Title**: {title}")
    md.append(f"- **External ID**: {story_id}")
    if ado_state:
        md.append(f"- **State**: {ado_state}")
    if status:
        md.append(f"- **Original Status**: {status}")
    if story_date:
        md.append(f"- **Source Date**: {story_date}")
    md.append("")

    md.append("## Description")
    if persona or need or so_that:
        persona_text = clean_field(persona) or "<persona>"
        need_text = clean_field(need) or "<capability>"
        benefit_text = clean_field(so_that) or "<benefit>"
        md.append(f"As a {persona_text}, I want to {need_text}, so that {benefit_text}.")
    else:
        md.append("(See source extract)")
    md.append("")

    md.append("## Acceptance Criteria")
    if acceptance:
        md.append(to_markdown_bullets(acceptance))
    else:
        md.append("- (See source extract)")
    md.append("")

    md.append("## Implementation Notes")
    if impl_notes_parts:
        md.extend(impl_notes_parts)
    else:
        md.append("- (None captured; see source extract)")
    md.append("")

    md.append("## Source Extract")
    md.append("<details>")
    md.append("<summary>Raw extract from PDF</summary>")
    md.append("")
    md.append("```text")
    md.append((raw_extract or "(missing extract)").rstrip())
    md.append("```")
    md.append("</details>")
    md.append("")

    return md


def main() -> None:
    parser = argparse.ArgumentParser(
        description="Split FeatureRequirements.md into one markdown file per story heading."
    )
    parser.add_argument(
        "--requirements",
        type=Path,
        default=Path("FeatureDocumentation")
        / "Vendor Scheduling and Messaging"
        / "FeatureRequirements.md",
        help="Path to FeatureRequirements.md",
    )
    parser.add_argument(
        "--out-dir",
        type=Path,
        default=Path("FeatureDocumentation")
        / "Vendor Scheduling and Messaging"
        / "UserStories",
        help="Output directory for story markdown files",
    )
    parser.add_argument(
        "--force",
        action="store_true",
        help="Overwrite existing story files",
    )
    args = parser.parse_args()

    requirements_path: Path = args.requirements
    out_dir: Path = args.out_dir
    out_dir.mkdir(parents=True, exist_ok=True)

    md = requirements_path.read_text(encoding="utf-8", errors="replace")
    lines = md.splitlines()

    # Find all story headings: lines starting with '### '.
    heading_idx: list[tuple[int, str]] = []
    for i, line in enumerate(lines):
        if line.startswith("### "):
            heading_idx.append((i, line[4:].strip()))

    if not heading_idx:
        raise SystemExit("No story headings found (expected lines starting with '### ').")

    written: list[tuple[str, Path]] = []

    for idx, (start, heading_text) in enumerate(heading_idx):
        end = heading_idx[idx + 1][0] if idx + 1 < len(heading_idx) else len(lines)
        block_lines = lines[start:end]

        block = "\n".join(block_lines).strip()

        # Extract fields from the story block produced by generate_vendor_requirements_md.py.
        status = extract_first(r"^\*\*Status\*\*:\s*(.+)$", block)
        persona = extract_first(r"^-\s*As a:\s*(.+)$", block)
        need = extract_first(r"^-\s*I need to:\s*(.+)$", block)
        so_that = extract_first(r"^-\s*So that:\s*(.+)$", block)
        raw_extract = extract_fenced_text(block)

        # Parse story id if present at beginning (e.g., '1.a ...', '2.0 ...').
        m = re.match(r"^(?P<id>\d+\.(?:\d+|[a-z]))\s+(?P<title>.+)$", heading_text, re.IGNORECASE)
        if m:
            story_id = m.group("id")
            title_for_filename = m.group("title").strip()
            title = short_title_from_heading(title_for_filename)
        else:
            story_id = slugify(heading_text)
            title_for_filename = heading_text
            title = short_title_from_heading(heading_text)

        # Keep the historical filenames stable so existing links keep working.
        filename = f"{story_id.replace('.', '')}-{slugify(title_for_filename)}.md"
        out_path = out_dir / filename

        if out_path.exists() and not args.force:
            print(f"SKIP (exists): {out_path}")
            continue

        doc = render_ado_story_doc(
            requirements_name=requirements_path.name,
            story_id=story_id,
            title=title,
            status=status,
            persona=persona,
            need=need,
            so_that=so_that,
            raw_extract=raw_extract,
        )

        out_path.write_text("\n".join(doc).rstrip() + "\n", encoding="utf-8")
        written.append((heading_text, out_path))

    # Write an index README for convenience.
    index_path = out_dir / "README.md"
    if args.force or not index_path.exists():
        index: list[str] = []
        index.append("# Vendor Scheduling & Messaging — Story Files")
        index.append("")
        index.append(f"Source: `{requirements_path.name}`")
        index.append("")
        for heading_text, out_path in written:
            index.append(f"- [{heading_text}]({out_path.name})")
        index.append("")
        index_path.write_text("\n".join(index).rstrip() + "\n", encoding="utf-8")

    print(f"Wrote {len(written)} story files to {out_dir}")


if __name__ == "__main__":
    main()
