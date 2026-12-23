#!/usr/bin/env python3
"""Extract the jar-update state -> i18n progress message table from module 65094.

Reads recovered/renderer/modules/65094-jar-update-controller.js, collects
every modal-path `case "<state>": return modalProgressListener(...)` entry
plus the `updateFound` block, and emits reconstructed/renderer/src/
jar-progress-messages.js. Placeholder tokens ({percent}, {name},
{bytesPerSecond}, {fileName}) stay verbatim; the reconstructed controller
substitutes them from the JSON event payload at runtime, the way the
original i18n provider does.

Run from the repository root:  python3 scripts/renderer_extract_messages.py
"""
from __future__ import annotations

import json
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SOURCE = ROOT / "recovered" / "renderer" / "modules" / "65094-jar-update-controller.js"
TARGET = ROOT / "reconstructed" / "renderer" / "src" / "jar-progress-messages.js"

# States the recovered 65094 handles although they are absent from the
# 34205 stateToPhase table ("updateFound" is a reset trigger rather than a
# phase state; the two receive-rate/hash states are guarded by the
# original's try/catch because the modal phase lookup would throw).
OUTSIDE_PHASE_TABLE = {"checkBLJarHashProgress", "unzipBadlionAssetsReceiveRate", "updateFound"}


def main() -> None:
    text = SOURCE.read_text(encoding="utf-8")
    phases_text = (ROOT / "reconstructed" / "renderer" / "src" / "jar-phases.js").read_text(encoding="utf-8")
    state_names = set(re.findall(r'^\s{6}(\w+):\s*"\w+"', phases_text, re.M))

    # Strip comment blocks so comment examples never enter the table.
    code = re.sub(r"/\*.*?\*/", "", text, flags=re.S)

    messages: dict[str, str] = {}

    def unquote(literal: str) -> str:
        """Strip the captured JS string quotes and unescape \\\" sequences."""
        return literal[1:-1].replace('\\"', '"').replace("\\\\", "\\")

    # Shape 1: case "s": ... return modalProgressListener(i18n.A.t("...")...
    shape1 = re.compile(
        r'((?:case\s+"(\w+)":\s*)+)return\s+(?:modalProgressListener|v)\(\s*i18n\.A\.t\(\s*("(?:[^"\\]|\\.)*")',
        re.M,
    )
    for group, _state, msg in shape1.findall(code):
        for state in re.findall(r'case\s+"(\w+)":', group):
            messages.setdefault(state, unquote(msg))

    # Shape 2: plain non-i18n literal ("Fetching Update Information...").
    shape2 = re.compile(
        r'((?:case\s+"(\w+)":\s*)+)return\s+(?:modalProgressListener|v)\(\s*("(?:[^"\\]|\\.)*")\s*,',
        re.M,
    )
    for group, _state, msg in shape2.findall(code):
        for state in re.findall(r'case\s+"(\w+)":', group):
            messages.setdefault(state, unquote(msg))

    # Shape 3: updateFound block emits the initial message at baseCheck.
    if "updateFound" not in messages:
        block = re.search(r'case\s+"updateFound":\s*\{(.*?)\n\s*\}', code, re.S)
        if block:
            hit = re.search(r'i18n\.A\.t\(\s*("(?:[^"\\]|\\.)*")', block.group(1))
            if hit:
                messages["updateFound"] = unquote(hit.group(1))

    unknown = sorted(set(messages) - state_names - OUTSIDE_PHASE_TABLE)
    if unknown:
        raise SystemExit("states outside the 34205 tables: " + repr(unknown))

    covered = sorted(messages)
    entries = ",\n    ".join('"' + k + '": ' + json.dumps(messages[k]) for k in covered)
    header = (
        "/**\n"
        " * Jar-update state -> modal progress message table, extracted from the\n"
        " * recovered module 65094 (modal-path data callback) by\n"
        " * scripts/renderer_extract_messages.py; do not edit by hand. String\n"
        " * literals (including the interpolation tokens) are verbatim from the\n"
        " * recovered module; the i18n wrapper and the name/percent/bytesPerSecond\n"
        " * interpolation providers are resolved at runtime from the JSON event\n"
        " * payload by jar-update-controller.js, matching the original jed-style\n"
        " * message arguments ({percent: () => event.percent, ...}).\n"
        " *\n"
        " * " + str(len(covered)) + " of 54 patcher states carry modal messages; the remaining\n"
        " * states either reuse another state's message or are\n"
        " * background-indicator-only (assetsUpdateFound dispatches only).\n"
        " */\n"
        "export const jarProgressMessages = {\n"
        "    " + entries + ",\n"
        "};\n"
    )
    TARGET.write_text(header, encoding="utf-8")
    print("wrote " + str(TARGET.relative_to(ROOT)) + " (" + str(len(covered)) + " states)")


if __name__ == "__main__":
    main()
