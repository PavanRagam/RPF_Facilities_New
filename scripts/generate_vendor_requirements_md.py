from __future__ import annotations

import re
from pathlib import Path


def first_match(pattern: str, text: str) -> str | None:
    match = re.search(pattern, text, flags=re.IGNORECASE | re.MULTILINE)
    return match.group(1).strip() if match else None


def sort_key(story_id: str) -> tuple[int, int]:
    match = re.match(r"^(\d+)\.(\d+|[a-z])$", story_id, flags=re.IGNORECASE)
    if not match:
        return (999, 999)
    major = int(match.group(1))
    minor = match.group(2)
    if minor.isdigit():
        return (major, int(minor))
    return (major, 100 + (ord(minor.lower()) - ord("a")))


def build_md(source_txt: Path) -> str:
    raw = source_txt.read_text(encoding="utf-8", errors="replace")
    raw = raw.replace("\x0c", "\n")

    lines = [ln.rstrip() for ln in raw.splitlines()]

    # Be tolerant of dot variants that show up in PDF text extraction.
    dot = r"[\.\u2024\u00b7\u2219\uff0e]"  # . ․ · ∙ ．
    heading_re = re.compile(
        rf"^(?P<id>(?:\d+{dot}\d+)|(?:\d+{dot}[a-z]))\s*(?:-|–)?\s*(?P<title>.+?)\s*$",
        re.IGNORECASE,
    )

    def normalize_id(story_id: str) -> str:
        return (
            story_id.replace("·", ".")
            .replace("∙", ".")
            .replace("․", ".")
            .replace("．", ".")
        )

    # Try to start parsing after the TOC to avoid matching TOC lines.
    start_idx = 0
    for idx, ln in enumerate(lines):
        if re.search(r"BUSINESS\s+OUTCOME\s*:", ln, flags=re.IGNORECASE):
            start_idx = idx
            break

    # Find all story heading line indices.
    story_headings: list[tuple[int, str, str]] = []
    for i in range(start_idx, len(lines)):
        ln = lines[i].strip()
        if not ln:
            continue
        match = heading_re.match(ln)
        if not match:
            continue
        story_id = normalize_id(match.group("id"))
        title = match.group("title").strip()

        title_lower = title.lower()
        is_story_heading = (
            "user story" in title_lower
            or story_id == "2.0"
            or "outside vendor" in title_lower
        )
        if not is_story_heading:
            continue
        story_headings.append((i, story_id, title))

    # Slice blocks based on the headings.
    story_items: list[dict] = []
    for idx, (start_line, story_id, title_line) in enumerate(story_headings):
        end_line = story_headings[idx + 1][0] if idx + 1 < len(story_headings) else len(lines)

        block_lines = lines[start_line:end_line]
        block = "\n".join(block_lines).strip()

        # Attempt to stitch wrapped titles (first few non-empty lines until metadata begins).
        title_parts = [title_line]
        for extra_ln in block_lines[1:6]:
            s = extra_ln.strip()
            if not s:
                break
            if s.lower().startswith(("work complete", "story id", "parent ids", "related to ids", "date", "as a", "i need to", "so that", "acceptance criteria")):
                break
            # Avoid pulling in TOC-like dot leaders.
            if "...." in s:
                break
            title_parts.append(s)

        title = " ".join(title_parts).strip()

        status = None
        for ln in block_lines[:60]:
            if "Work Complete" in ln or "In Progress" in ln or "TFS Ticket" in ln:
                status = ln.strip()
                break

        persona = first_match(r"^As a\s*\n\s*(.+)$", block)
        need = first_match(r"^I need to\s*\n\s*(.+)$", block)
        so_that = first_match(r"^So that\s*\n\s*(.+)$", block)

        story_items.append(
            {
                "id": story_id,
                "title": title,
                "status": status,
                "persona": persona,
                "need": need,
                "so_that": so_that,
                "raw": block,
            }
        )

    story_items.sort(key=lambda d: sort_key(d["id"]))

    def anchor_for(story_id: str) -> str:
        return story_id.replace(".", "")

    def slug_for(title: str) -> str:
        return re.sub(r"[^a-z0-9]+", "-", title.lower()).strip("-")

    # Try to infer a narrative summary paragraph from the top of the document.
    exec_summary = None
    for i, ln in enumerate(lines[:80]):
        if i == 0:
            continue
        if ln.strip():
            # First paragraph-ish run.
            buf: list[str] = []
            for ln2 in lines[i : i + 25]:
                if not ln2.strip():
                    if buf:
                        break
                    continue
                buf.append(ln2.strip())
            if buf:
                exec_summary = " ".join(buf)
            break

    md: list[str] = []

    md.append("# Vendor Scheduling and Messaging — Feature Requirements")
    md.append("")
    md.append("This document is the normalized Markdown version of the source PDF extract.")
    md.append(f"Source: `{source_txt.name}`")
    md.append("")

    md.append("## Executive Summary")
    md.append(exec_summary or "See the source extract for the full narrative summary.")
    md.append("")

    md.append("## Feature Metadata")
    md.append("- **Feature ID**: 2323081")
    md.append("- **Feature name**: AI Turn Management — Vendor Scheduling & Messaging")
    md.append("")

    md.append("## Table of Contents")
    for item in story_items:
        sid = item["id"]
        title = item["title"].strip() or "(untitled)"
        md.append(f"- [{sid} {title}](#{anchor_for(sid)}-{slug_for(title)})")
    md.append("")

    md.append("## User Stories")
    md.append("")

    for item in story_items:
        sid = item["id"]
        title = item["title"]
        md.append(f"### {sid} {title}")
        md.append("")

        if item["status"]:
            md.append(f"**Status**: {item['status']}")
            md.append("")

        if item["persona"] or item["need"] or item["so_that"]:
            md.append("**Story (normalized)**")
            if item["persona"]:
                md.append(f"- As a: {item['persona']}")
            if item["need"]:
                md.append(f"- I need to: {item['need']}")
            if item["so_that"]:
                md.append(f"- So that: {item['so_that']}")
            md.append("")

        md.append("<details>")
        md.append("<summary>Raw extract from PDF</summary>")
        md.append("")
        md.append("```text")
        md.append(item["raw"].rstrip())
        md.append("```")
        md.append("</details>")
        md.append("")

    return "\n".join(md).rstrip() + "\n"


def main() -> None:
    root = Path(__file__).resolve().parents[1]
    docs = root / "FeatureDocumentation" / "Vendor Scheduling and Messaging"
    source = docs / "Feature AI Turn Management-Vendor Scheduling and Messaging.pdftotext.txt"
    out = docs / "FeatureRequirements.md"

    md = build_md(source)
    out.write_text(md, encoding="utf-8")
    print(f"Wrote {out} ({out.stat().st_size} bytes)")


if __name__ == "__main__":
    main()
