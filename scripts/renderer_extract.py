#!/usr/bin/env python3
"""Extract raw webpack module entries out of a renderer bundle.

Dumps the exact source text of one or more module entries (``id:factory``
including the factory body) to the scratch directory so recovered files can be
produced from byte-exact evidence.

Usage:
  python3 scripts/renderer_extract.py <bundle.js> <id> [id ...]
  python3 scripts/renderer_extract.py main <id> [id ...]     # app bundle
  python3 scripts/renderer_extract.py chat <id> [id ...]     # chat bundle

Output: reference/renderer-scratch/extracted/<id>.js (entry text verbatim) and
a one-line digest per module on stdout.
"""

import json
import os
import subprocess
import sys

REPO = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
SCRATCH = os.path.join(REPO, "reference", "renderer-scratch")
BUNDLE_DIR = os.path.join(REPO, "reference", "asar", "app", "static", "js")
BUNDLE_ALIASES = {
    "main": os.path.join(BUNDLE_DIR, "main.a563641a.js"),
    "chat": os.path.join(BUNDLE_DIR, "main.ce9e20dd.js"),
}

# Reuse the enumerator from renderer_module_scan.py.
SCAN_SCRIPT = os.path.join(REPO, "scripts", "renderer_module_scan.py")


def enumerate_modules(bundle):
    """Run the acorn enumerator and return {id: entryText} for one bundle."""
    sys.path.insert(0, os.path.dirname(SCAN_SCRIPT))
    import importlib.util
    spec = importlib.util.spec_from_file_location("scan", SCAN_SCRIPT)
    scan = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(scan)
    helper_path = os.path.join(SCRATCH, "acorn_module_enumerator.js")
    os.makedirs(SCRATCH, exist_ok=True)
    with open(helper_path, "w", encoding="utf8") as fh:
        fh.write(scan.NODE_HELPER)
    proc = subprocess.run(["node", helper_path, bundle], capture_output=True, text=True)
    if proc.returncode != 0:
        raise RuntimeError(f"enumerator failed: {proc.stderr.strip()[:300]}")
    raw = json.loads(proc.stdout)
    return {m["id"]: m for m in raw["modules"]}, raw["file"]


def main():
    if len(sys.argv) < 3:
        print(__doc__)
        sys.exit(1)
    first = sys.argv[1]
    bundle = BUNDLE_ALIASES.get(first, first)
    ids = [int(x) for x in sys.argv[2:]]
    modules, _fname = enumerate_modules(bundle)
    out_dir = os.path.join(SCRATCH, "extracted")
    os.makedirs(out_dir, exist_ok=True)
    for mid in ids:
        if mid not in modules:
            print(f"module {mid}: NOT FOUND in {bundle}")
            continue
        meta = modules[mid]
        entry = meta["entryText"]
        with open(os.path.join(out_dir, f"{mid}.js"), "w", encoding="utf8") as fh:
            fh.write(entry)
        print(f"module {mid}: {len(entry)} chars, params={meta['params']}, "
              f"deps={meta['deps'][:12]}, exports={meta['exports'][:12]}, "
              f"nested={meta['nested']} -> extracted/{mid}.js")


if __name__ == "__main__":
    main()
