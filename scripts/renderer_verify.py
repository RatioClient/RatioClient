#!/usr/bin/env python3
"""Verify recovered renderer modules against their original webpack entries.

Fidelity checks per recovered file (recovered/renderer/modules/<id>-*.js):
  1. The source module id is stated in the header and matches the wrapped key.
  2. The sequence of string/template literal values equals the original
     module's literal sequence (acorn-extracted from both sides). Renamed
     identifiers and formatting do not affect this.
  3. Every numeric literal of the original appears in the recovered file with
     the same multiset count (guards slice bounds, magic numbers, error codes).

Usage:
  python3 scripts/renderer_verify.py            # verify all recovered files
  python3 scripts/renderer_verify.py <file...>  # verify a subset
Exit code 0 = all verified.
"""

import glob
import json
import os
import re
import subprocess
import sys

REPO = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
SCRATCH = os.path.join(REPO, "reference", "renderer-scratch")
BUNDLE_DIR = os.path.join(REPO, "reference", "asar", "app", "static", "js")
BUNDLES = {
    "main.a563641a.js": os.path.join(BUNDLE_DIR, "main.a563641a.js"),
    "main.ce9e20dd.js": os.path.join(BUNDLE_DIR, "main.ce9e20dd.js"),
}

LITERAL_HELPER = r"""
"use strict";
/* Print JSON {strings:[...], numbers:[...]} for every string/template and
 * numeric literal in source order (requires acorn next to this file). */
const fs = require("fs");
let acorn;
try { acorn = require("acorn"); } catch (e) { console.error("NO_ACORN"); process.exit(2); }
const src = fs.readFileSync(process.argv[2], "utf8");
let ast;
try {
    ast = acorn.parse(src, { ecmaVersion: "latest", sourceType: "script" });
} catch (e) {
    console.error("PARSE_FAIL: " + e.message);
    process.exit(3);
}
const strings = [];
const numbers = [];
const protectedRanges = [];
(function walk(node) {
    if (!node || typeof node.type !== "string") return;
    if (node.type === "Literal") {
        if (typeof node.value === "string") {
            strings.push(node.value);
            protectedRanges.push([node.start + 1, node.end - 1]);
        } else if (typeof node.value === "number") numbers.push(node.value);
        return;
    }
    if (node.type === "TemplateLiteral") {
        for (const q of node.quasis) {
            strings.push(q.value.cooked != null ? q.value.cooked : q.value.raw);
            protectedRanges.push([q.start, q.end]);
        }
    }
    for (const key of Object.keys(node)) {
        if (key === "start" || key === "end" || key === "type") continue;
        const v = node[key];
        if (v && typeof v === "object") {
            if (Array.isArray(v)) { for (const c of v) walk(c); }
            else walk(v);
        }
    }
})(ast);
console.log(JSON.stringify({ strings, numbers, protectedRanges }));
"""


def literals(path):
    helper = os.path.join(SCRATCH, "acorn_literals.js")
    with open(helper, "w", encoding="utf8") as fh:
        fh.write(LITERAL_HELPER)
    proc = subprocess.run(["node", helper, path], capture_output=True, text=True)
    if proc.returncode != 0:
        raise RuntimeError(f"literal extraction failed for {path}: {proc.stderr.strip()[:200]}")
    return json.loads(proc.stdout)


def load_original_modules():
    """id -> literals per bundle, from the acorn enumerator output."""
    sys.path.insert(0, os.path.join(REPO, "scripts"))
    import importlib.util
    spec = importlib.util.spec_from_file_location(
        "scan", os.path.join(REPO, "scripts", "renderer_module_scan.py")
    )
    scan = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(scan)
    out = {}
    for label, bundle in BUNDLES.items():
        helper_path = os.path.join(SCRATCH, "acorn_module_enumerator.js")
        with open(helper_path, "w", encoding="utf8") as fh:
            fh.write(scan.NODE_HELPER)
        proc = subprocess.run(["node", helper_path, bundle], capture_output=True, text=True)
        if proc.returncode != 0:
            raise RuntimeError(f"enumerator failed for {bundle}")
        raw = json.loads(proc.stdout)
        for mod in raw["modules"]:
            if mod["nested"]:
                continue
            lit = literals_from_source(mod["entryText"])
            out.setdefault(label, {})[mod["id"]] = lit
    return out


def literals_from_source(text):
    tmp = os.path.join(SCRATCH, "literal_tmp.js")
    with open(tmp, "w", encoding="utf8") as fh:
        fh.write("var __wm={" + text + "};\n")
    return literals(tmp)


def verify(recovered_path, originals):
    header = open(recovered_path, encoding="utf8").read()[:4000]
    m = re.search(r"Recover(?:ed|y) of module (\d+)|module (\d+) —", header)
    id_match = re.search(r"module (\d+)", header)
    if not id_match:
        return ["no source module id stated in header"]
    mid = int(id_match.group(1))
    # which bundle? stated in the header
    bundle_label = None
    for label in BUNDLES:
        if label in header:
            bundle_label = label
            break
    if bundle_label is None:
        bundle_label = "main.a563641a.js"
    orig = originals.get(bundle_label, {}).get(mid)
    if orig is None:
        return [f"module {mid} not found in {bundle_label}"]
    # the wrapped key in the recovered file must match the header id
    key_match = re.search(r"^\s*(\d+):\s*(?:function\s*\(|\()", open(recovered_path, encoding="utf8").read(), re.M)
    if not key_match or int(key_match.group(1)) != mid:
        return ["wrapper key does not match the header module id"]
    rec = literals(recovered_path)
    problems = []
    if rec["strings"] != orig["strings"]:
        # locate the first divergence for a useful message
        os_ = orig["strings"]
        rs = rec["strings"]
        i = 0
        while i < min(len(os_), len(rs)) and os_[i] == rs[i]:
            i += 1
        problems.append(
            f"string sequence differs at index {i}: original={os_[i:i+2]!r} "
            f"recovered={rs[i:i+2]!r} (orig {len(os_)} literals, recovered {len(rs)})"
        )
    if sorted(map(repr, rec["numbers"])) != sorted(map(repr, orig["numbers"])):
        from collections import Counter
        oc = Counter(map(repr, orig["numbers"]))
        rc = Counter(map(repr, rec["numbers"]))
        missing = oc - rc
        extra = rc - oc
        problems.append(f"number literals differ: missing={dict(missing)} extra={dict(extra)}")
    return problems


def main():
    sys.path.insert(0, os.path.join(REPO, "scripts"))
    files = sys.argv[1:] or sorted(
        glob.glob(os.path.join(REPO, "recovered", "renderer", "modules", "*.js"))
    )
    print("loading original modules ...")
    originals = load_original_modules()
    failures = 0
    for path in files:
        problems = verify(path, originals)
        name = os.path.basename(path)
        if problems:
            failures += 1
            print(f"FAIL {name}")
            for problem in problems:
                print(f"     {problem}")
        else:
            print(f"OK   {name}")
    print(f"{len(files) - failures}/{len(files)} verified")
    sys.exit(1 if failures else 0)


if __name__ == "__main__":
    main()
