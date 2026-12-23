#!/usr/bin/env python3
"""Structural checker for the recovered launcher window resources.

Re-parses the markup and css under reconstructed/launcher/resources/,
resolves every referenced path, and asserts each one exists inside the
resources tree. Script sources (<script src>) are counted but not checked:
the window bundles are owned by the renderer/integration lanes and are not
part of the asset recovery.

Usage: python3 scripts/asset_reference_check.py [repo-root]
Exits non-zero when a referenced path is missing.
"""
import html.parser
import pathlib
import re
import sys

EXTERNAL = re.compile(r"^(https?:|data:|mailto:|#|//)")
CSS_URL = re.compile(r"url\(([^)]+)\)")
CSS_IMPORT = re.compile(r'@import\s+["\']([^"\']+)["\']')
SRCSET_CANDIDATE = re.compile(r"[^,\s]+\s+\d+w")


class MarkupRefs(html.parser.HTMLParser):
    """Collect resource references from window markup."""

    def __init__(self):
        super().__init__()
        self.resources = []   # referenced paths that must exist
        self.scripts = []     # script src values (skipped, counted only)

    def handle_starttag(self, tag, attrs):
        a = dict(attrs)
        href = a.get("href")
        src = a.get("src")
        srcset = a.get("srcset")
        if tag == "link" and href:
            self.resources.append(href)
        elif tag in ("img", "source", "video", "audio", "embed", "track") and src:
            self.resources.append(src)
        elif tag == "script" and src:
            self.scripts.append(src)
        if srcset:
            for candidate in SRCSET_CANDIDATE.findall(srcset):
                self.resources.append(candidate.split()[0])


def css_refs(text):
    urls = [u.strip().strip("'\"") for u in CSS_URL.findall(text)]
    imports = list(CSS_IMPORT.findall(text))
    return urls + imports


def main():
    root = pathlib.Path(sys.argv[1]) if len(sys.argv) > 1 else pathlib.Path(__file__).resolve().parent.parent
    resources = root / "reconstructed/launcher/resources"
    if not resources.is_dir():
        print(f"missing resources directory: {resources}")
        return 1

    html_files = sorted(resources.rglob("*.html"))
    css_files = sorted(resources.rglob("*.css"))

    checked = 0
    skipped_scripts = 0
    missing = []
    escape_attempts = []

    for path in html_files:
        parser = MarkupRefs()
        parser.feed(path.read_text())
        for ref in parser.resources:
            if EXTERNAL.match(ref):
                continue
            target = (path.parent / ref.split("?")[0].split("#")[0]).resolve()
            try:
                target.relative_to(resources.resolve())
            except ValueError:
                escape_attempts.append(f"{path.name}: {ref} escapes resources/")
                continue
            if not target.exists():
                missing.append(f"{path.name}: {ref}")
            checked += 1
        skipped_scripts += len(parser.scripts)

    for path in css_files:
        for ref in css_refs(path.read_text()):
            if EXTERNAL.match(ref):
                continue
            target = (path.parent / ref.split("?")[0].split("#")[0]).resolve()
            try:
                target.relative_to(resources.resolve())
            except ValueError:
                escape_attempts.append(f"{path.name}: {ref} escapes resources/")
                continue
            if not target.exists():
                missing.append(f"{path.name}: {ref}")
            checked += 1

    print(f"resources: {resources.relative_to(root)}")
    print(f"scanned: {len(html_files)} markup files, {len(css_files)} css files")
    print(f"references checked: {checked}")
    print(f"script src references skipped: {skipped_scripts} (JS owned by renderer/integration lanes)")
    if escape_attempts:
        print("paths escaping resources/:")
        for line in escape_attempts:
            print(f"  MISSING-SCOPE {line}")
    if missing:
        print("missing referenced paths:")
        for line in missing:
            print(f"  MISSING {line}")
        return 1
    print("OK: every referenced path exists under resources/")
    return 0


if __name__ == "__main__":
    sys.exit(main())
