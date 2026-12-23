#!/usr/bin/env python3
"""Format a webpack module entry with prettier for hand-recovery.

Wraps the module entry in an object literal, runs prettier (printWidth 100,
no semicolon changes), and writes the formatted body next to the raw extract
as reference/renderer-scratch/extracted/<id>.formatted.js.

Usage:
  python3 scripts/renderer_format.py main <id> [id ...]
  python3 scripts/renderer_format.py chat <id> [id ...]
  python3 scripts/renderer_format.py <bundle-path> <id> [id ...]
"""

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


def main():
    if len(sys.argv) < 3:
        print(__doc__)
        sys.exit(1)
    bundle = BUNDLE_ALIASES.get(sys.argv[1], sys.argv[1])
    ids = [int(x) for x in sys.argv[2:]]
    sys.path.insert(0, os.path.join(REPO, "scripts"))
    import importlib.util
    spec = importlib.util.spec_from_file_location(
        "extract", os.path.join(REPO, "scripts", "renderer_extract.py")
    )
    extract = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(extract)
    modules, _ = extract.enumerate_modules(bundle)
    if not os.path.exists(os.path.join(SCRATCH, "node_modules", "prettier")):
        print("prettier missing; run: npm install --prefix", SCRATCH, "prettier")
        sys.exit(2)
    format_helper = os.path.join(SCRATCH, "prettier_format_file.js")
    with open(format_helper, "w", encoding="utf8") as fh:
        fh.write(
            '"use strict";\n'
            'const fs = require("fs");\n'
            'const prettier = require("prettier");\n'
            'const [inPath, outPath] = process.argv.slice(2);\n'
            'const code = fs.readFileSync(inPath, "utf8");\n'
            'prettier.format(code, { parser: "babel", printWidth: 100 }).then((out) => {\n'
            '    fs.writeFileSync(outPath, out);\n'
            '    console.log("OK " + out.length);\n'
            '}, (err) => { console.error("FORMAT_FAIL: " + err.message); process.exit(3); });\n'
        )
    for mid in ids:
        entry = modules[mid]["entryText"]
        wrapped = "var __wm={" + entry + "};\n"
        in_path = os.path.join(SCRATCH, "extracted", f"{mid}.wrapped.js")
        out_path = os.path.join(SCRATCH, "extracted", f"{mid}.formatted.js")
        with open(in_path, "w", encoding="utf8") as fh:
            fh.write(wrapped)
        proc = subprocess.run(
            ["node", format_helper, in_path, out_path],
            capture_output=True, text=True, cwd=SCRATCH,
        )
        if proc.returncode != 0 or not proc.stdout.startswith("OK"):
            print(f"module {mid}: prettier failed: {proc.stderr.strip()[:300]}")
            continue
        print(f"module {mid}: {len(entry)} -> {proc.stdout.strip()[3:]} chars -> extracted/{mid}.formatted.js")


if __name__ == "__main__":
    main()
