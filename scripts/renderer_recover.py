#!/usr/bin/env python3
"""Produce a recovered module file from a prettier-formatted entry.

Takes the formatted entry of one webpack module, applies an explicit list of
identifier renames (scope conflicts are handled by ordering: inner-scope
renames run first), wraps the result as ``var webpackModule<id> = { <id>:
factory }`` and writes it under recovered/renderer/modules/<id>-<name>.js.
String literals and control flow are never touched.

Renames are one of:
  - ["var", old, new]: replace identifier ``old`` everywhere (word-boundary).
  - ["text", old, new]: replace the exact substring ``old`` first (use it to
    disambiguate shadowed names before the var rename runs).

Usage:
  python3 scripts/renderer_recover.py <module-id> <name-slug> <renames.json>
"""

import json
import os
import re
import sys

REPO = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
SCRATCH = os.path.join(REPO, "reference", "renderer-scratch")
OUT_DIR = os.path.join(REPO, "recovered", "renderer", "modules")


def load_formatted(mid):
    path = os.path.join(SCRATCH, "extracted", f"{mid}.formatted.js")
    text = open(path, encoding="utf8").read()
    m = re.search(r"var __wm = \{\n(.*?),\n\};\n?$", text, re.S)
    if not m:
        raise RuntimeError(f"cannot unwrap formatted entry for {mid}")
    return m.group(1)


def load_protected(path):
    """Char ranges of string-literal contents and template quasis (never renamed)."""
    helper = os.path.join(SCRATCH, "acorn_literals.js")
    sys.path.insert(0, os.path.join(REPO, "scripts"))
    import importlib.util
    spec = importlib.util.spec_from_file_location(
        "verify", os.path.join(REPO, "scripts", "renderer_verify.py")
    )
    verify = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(verify)
    data = verify.literals(path)
    return data


def apply_renames(body, renames, protected_ranges=None):
    """Apply text renames, then identifier renames with every string/template
    literal region spliced out to markers (span-exact, from acorn), so renames
    can never leak into string text. Regions are restored verbatim."""
    applied = []
    for item in renames.get("text", []):
        old, new = item[0], item[1]
        count = body.count(old)
        if count == 0:
            raise RuntimeError(f"substring {old!r}: not found")
        body = body.replace(old, new)
        applied.append(("text", old, new, count))
    saved = []
    if protected_ranges:
        spans = sorted(protected_ranges)
        pieces = []
        cursor = 0
        for k, (s, e) in enumerate(spans):
            if s < cursor or e > len(body):
                continue  # overlapping/invalid; leave as-is
            pieces.append(body[cursor:s])
            saved.append(body[s:e])
            pieces.append(f"\x00K{k}\x00")
            cursor = e
        pieces.append(body[cursor:])
        body = "".join(pieces)
    for item in renames.get("var", []):
        old, new = item[0], item[1]
        pattern = re.compile(r"(?<![\w$.])" + re.escape(old) + r"(?![\w$])")
        found = len(pattern.findall(body))
        if found == 0:
            raise RuntimeError(f"identifier {old}: not found")
        body = pattern.sub(new, body)
        applied.append(("var", old, new, found))
    for k, value in enumerate(saved):
        body = body.replace(f"\x00K{k}\x00", value)
    return body, applied


def main():
    mid = sys.argv[1]
    slug = sys.argv[2]
    renames_path = sys.argv[3]
    renames = json.load(open(renames_path, encoding="utf8"))
    body = load_formatted(mid)
    # First apply text renames, then compute string/template ranges on the
    # renamed body (text replacements shift offsets), then apply identifier
    # renames outside those ranges.
    for item in renames.get("text", []):
        old, new = item[0], item[1]
        count = body.count(old)
        if count == 0:
            raise RuntimeError(f"substring {old!r}: not found")
        body = body.replace(old, new)
    tmp = os.path.join(SCRATCH, "formatted_current.js")
    prefix = "var __wm = {\n"
    open(tmp, "w", encoding="utf8").write(prefix + body + ",\n};\n")
    prefix = "var __wm = {\n"
    ranges = [
        (s - len(prefix), e - len(prefix))
        for s, e in load_protected(tmp)["protectedRanges"]
    ]
    body, var_applied = apply_renames(
        body, {"var": renames.get("var", [])}, ranges
    )
    applied = var_applied
    out_path = os.path.join(OUT_DIR, f"{mid}-{slug}.js")
    if os.path.exists(out_path):
        existing = open(out_path, encoding="utf8").read()
        marker = existing.find("var webpackModule")
        if marker > 0:
            open(out_path, "w", encoding="utf8").write(
                existing[:marker] + f"var webpackModule{mid} = {{\n  {body},\n}};\n"
            )
            print(f"body updated, header kept: {out_path}")
            for kind, old, new, count in applied:
                print(f"  {kind} {old} -> {new} ({count}x)")
            return
    open(out_path, "w", encoding="utf8").write(f"var webpackModule{mid} = {{\n  {body},\n}};\n")
    for kind, old, new, count in applied:
        print(f"  {kind} {old} -> {new} ({count}x)")
    print(f"written: {out_path}")


if __name__ == "__main__":
    main()
