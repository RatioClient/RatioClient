#!/usr/bin/env python3
"""Enumerate webpack modules in the 4.5.12 renderer bundles.

Extraction engine: the acorn JavaScript parser (run through Node). The bundle
is parsed into a full AST; every object literal whose properties are all
numeric-keyed factory functions is a webpack module table. Top-level tables
are the bundle's module table(s); tables nested inside a module body (embedded
sub-bundles such as the polyfill payload of module 78174) are counted but not
enumerated as launcher modules.

Per-module metadata collected from the AST: factory params, require() deps,
declared export keys, string literals, and bridge flags (launcherApp /
invokeLaunchAppMethod / electronMode references). Role tags and recovery
priority are computed in this script.

Output: JSON inventory (scratch dir) + stdout summary.

Usage:
  python3 scripts/renderer_module_scan.py [--validate] [--out PATH] [files...]

Default files: app bundle, chat bundle, every static/js chunk.
Requirements: Node.js; `npm install acorn` is done automatically into the
scratch directory when missing (never committed).
"""

import json
import os
import re
import subprocess
import sys
import tempfile

REPO = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
BUNDLE_DIR = os.path.join(REPO, "reference", "asar", "app", "static", "js")
SCRATCH = os.path.join(REPO, "reference", "renderer-scratch")
DEFAULT_FILES = [
    os.path.join(BUNDLE_DIR, "main.a563641a.js"),
    os.path.join(BUNDLE_DIR, "main.ce9e20dd.js"),
] + sorted(
    os.path.join(BUNDLE_DIR, name)
    for name in os.listdir(BUNDLE_DIR)
    if name.startswith("reactPlayer") and name.endswith(".chunk.js")
)

# Channels exposed by the original preload.js (reference/asar/app/preload.js).
INVOKE_CHANNELS = [
    "open-main-window", "main-window-show", "main-window-hide",
    "titlebar-minimize", "titlebar-close", "titlebar-resize",
    "kill-application", "badlion-shutdown", "check-for-updates",
    "json-storage-get-database", "json-storage-set-value",
    "microsoft-oauth-flow-start", "microsoft-oauth-cancel",
    "microsoft-new-oauth-flow-start", "microsoft-new-oauth-flow-account-info",
    "start-on-system-boot", "echo", "get-server-list-file",
    "get-single-player-list-file", "get-single-player-worlds-json",
    "set-single-player-worlds-json", "updater-mounted", "send-streams-request",
    "show-chat-window", "hide-chat-window", "minimize-chat-window",
    "get-main-window-open", "get-main-window-focused", "get-chat-window-open",
    "get-chat-window-focused", "dispatch-auth-change-to-windows",
    "settings-update", "chat-settings-update", "router-navigate",
    "backend-auth-state-complete",
]
RECEIVE_CHANNELS = [
    "restart_machine", "window-focus", "json-storage-get-database",
    "json-storage-set-value", "minecraft_start", "minecraft_stop",
    "update-available", "download-progress", "update-downloaded",
    "update-not-available", "error", "sanity-error", "launcher-error",
    "check-auth", "microsoft-oauth-flow-end", "microsoft-new-oauth-flow-end",
    "microsoft-new-oauth-flow-end-with-info", "server-list-received",
    "server-list-error", "single-player-list-received",
    "single-player-list-error", "get-single-player-json-received",
    "set-single-player-json-received", "receive-streams-message",
    "main-window-ready", "receive-auth-change", "chat-window-set-view",
    "settings-update", "chat-settings-update", "router-navigate-received",
    "webview-mouseup-receive", "backend-auth-state-complete", "open-about-modal",
]
ALL_CHANNELS = set(INVOKE_CHANNELS) | set(RECEIVE_CHANNELS)

# Strings that mark the jar-patcher state machine and UI (see
# reconnaissance/RENDERER.md, section "Jar-update state machine").
JAR_PATCHER_KEYWORDS = [
    "checkForJarUpdates", "checkForBackgroundJarUpdates", "prepareForUpdate",
    "completed jarUpdate call", "error-modal-handler-jar-update",
    "restart-machine-modal-update", "minecraft-update-available",
    "fetchingUpdateInformation", "client_hide_jar_patching",
    "updateFound", "jarHashProgress", "patchDataProgress", "verifyJar",
    "contactingPatchingServer", "scanningBadlionAssets", "updateDone",
    "hashMojangJarHashProgress", "checkTargetJarHashProgress",
    "cancellingBackgroundPatching", "dependencyDownloadPercentComplete",
    "patchDownloadDownloadPercentComplete", "writeJarPercentComplete",
]

# Keyword -> role tag table; all matching tags are kept per module.
TAG_KEYWORDS = [
    ("jar-patcher", JAR_PATCHER_KEYWORDS),
    ("updater", ["update-available", "update-not-available", "update-downloaded",
                 "checking-for-update", "download-progress", "check-for-updates",
                 "updater-mounted", "fetchingUpdateInformation", "open-main-window",
                 "main-window-show", "main-window-hide", "kill-application",
                 "badlion-shutdown", "start-on-system-boot", "appLoaded",
                 "updater-mounted"]),
    ("oauth", ["microsoft-oauth-flow", "microsoft-new-oauth-flow",
               "login.microsoftonline", "login.live.com", "xboxlive",
               "graph.microsoft.com", "device_code", "oauth"]),
    ("chat-window", ["show-chat-window", "hide-chat-window", "minimize-chat-window",
                     "get-chat-window-open", "get-chat-window-focused",
                     "chat-window-set-view", "chat-settings-update", "chatWindow"]),
    ("json-storage", ["json-storage-get-database", "json-storage-set-value",
                      "jsonStorage"]),
    ("streams", ["send-streams-request", "receive-streams-message"]),
    ("server-list", ["get-server-list-file", "server-list-received",
                     "server-list-error", "single-player-list",
                     "get-single-player-worlds-json", "set-single-player-worlds-json",
                     "servers.dat", "usercache"]),
    ("auth", ["setJWT", "backend-auth-state-complete",
              "dispatch-auth-change-to-windows", "receive-auth-change",
              "check-auth"]),
    ("settings", ["settings-update"]),
    ("router", ["router-navigate", "react-router", "createBrowserHistory"]),
    ("titlebar", ["titlebar-minimize", "titlebar-close", "titlebar-resize"]),
    ("window-control", ["window-focus", "webview-mouseup"]),
]

NODE_HELPER = r"""
"use strict";
/* AST-based webpack module enumerator (bundled with renderer_module_scan.py).
 * Finds every object literal whose properties are all numeric-keyed factory
 * functions, reports its modules with per-module AST metadata. */
const fs = require("fs");
const path = require("path");
let acorn;
try { acorn = require("acorn"); } catch (e) { console.error("NO_ACORN"); process.exit(2); }

const file = process.argv[2];
const src = fs.readFileSync(file, "utf8");
let ast;
try {
    ast = acorn.parse(src, { ecmaVersion: "latest", sourceType: "script" });
} catch (e) {
    console.error("PARSE_FAIL: " + e.message);
    process.exit(3);
}

function isNumericKey(prop) {
    if (!prop || prop.type !== "Property" || prop.computed) return false;
    if (prop.key.type === "Literal" && typeof prop.key.value === "number") return true;
    return prop.key.type === "Identifier" && /^\d+$/.test(prop.key.name);
}
function isFactoryFn(node) {
    return node.type === "ArrowFunctionExpression" || node.type === "FunctionExpression";
}
function isModuleTable(obj) {
    if (!obj || obj.type !== "ObjectExpression" || obj.properties.length === 0) return false;
    let n = 0;
    for (const p of obj.properties) {
        if (!isNumericKey(p) || !isFactoryFn(p.value)) return false;
        n++;
    }
    return n > 0;
}
function paramNames(fn) {
    return fn.params.map(p => (p.type === "Identifier" ? p.name : null));
}

// Collect string literals and template quasis under a node.
function collectStrings(node, out) {
    if (!node || typeof node.type !== "string") return;
    if (node.type === "Literal" && typeof node.value === "string") {
        out.push(node.value);
        return; // literals have no relevant children
    }
    if (node.type === "TemplateLiteral") {
        for (const q of node.quasis) out.push(q.value.cooked != null ? q.value.cooked : q.value.raw);
    }
    for (const key of Object.keys(node)) {
        if (key === "start" || key === "end" || key === "type") continue;
        const v = node[key];
        if (v && typeof v === "object") {
            if (Array.isArray(v)) { for (const c of v) collectStrings(c, out); }
            else collectStrings(v, out);
        }
    }
}

// Per-module metadata extraction. reqVar/expVar naming follows webpack's
// (module, exports, __webpack_require__) convention.
function moduleMeta(keyNode, fnNode, src) {
    const params = paramNames(fnNode);
    const reqVar = params.length >= 3 ? params[2] : null;
    const expVar = params.length >= 2 ? params[1] : null;
    const strings = [];
    const deps = new Set();
    const exports = [];
    let launcherApp = 0, invokeLaunchApp = 0, electronMode = false, esModule = false;

    function walk(node) {
        if (!node || typeof node.type !== "string") return;
        switch (node.type) {
            case "CallExpression": {
                const c = node.callee;
                if (c.type === "Identifier" && c.name === reqVar && node.arguments.length &&
                    node.arguments[0].type === "Literal" && typeof node.arguments[0].value === "number") {
                    deps.add(node.arguments[0].value);
                    break;
                }
                if (c.type === "MemberExpression" && !c.computed &&
                    c.object.type === "Identifier" && c.object.name === reqVar &&
                    c.property.name === "n" && node.arguments.length &&
                    node.arguments[0].type === "Literal" && typeof node.arguments[0].value === "number") {
                    deps.add(node.arguments[0].value);
                    break;
                }
                if (c.type === "MemberExpression" && !c.computed &&
                    c.object.type === "Identifier" && c.object.name === reqVar &&
                    c.property.name === "d" && node.arguments.length >= 2 &&
                    node.arguments[0].type === "Identifier" && node.arguments[0].name === expVar &&
                    node.arguments[1].type === "ObjectExpression") {
                    for (const p of node.arguments[1].properties) {
                        if (p.type === "Property") {
                            const k = p.key.type === "Identifier" ? p.key.name
                                : (p.key.type === "Literal" ? String(p.key.value) : null);
                            if (k) exports.push(k);
                        }
                    }
                    break;
                }
                break;
            }
            case "AssignmentExpression": {
                const l = node.left;
                if (l.type === "MemberExpression" && !l.computed &&
                    l.object.type === "Identifier" && l.object.name === expVar &&
                    l.property.type === "Identifier") {
                    exports.push(l.property.name);
                }
                break;
            }
            case "Identifier": {
                if (node.name === "launcherApp") launcherApp++;
                else if (node.name === "invokeLaunchAppMethod") invokeLaunchApp++;
                else if (node.name === "electronMode") electronMode = true;
                break;
            }
            case "Literal": {
                if (typeof node.value === "string") strings.push(node.value);
                else if (node.value === "__esModule") esModule = true;
                return;
            }
            case "TemplateLiteral": {
                for (const q of node.quasis) strings.push(q.value.cooked != null ? q.value.cooked : q.value.raw);
                break;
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
    }
    try {
        walk(fnNode);
    } catch (e) {
        // stack depth on pathological nesting: fall back to source regexes
        const bodyText = src.slice(fnNode.start, fnNode.end);
        if (reqVar) {
            const re = new RegExp("(?<![.\\w$])" + reqVar + "(?:\\.n)?\\((\\d+)\\)", "g");
            let m; while ((m = re.exec(bodyText))) deps.add(parseInt(m[1], 10));
        }
    }
    return {
        id: keyNode.type === "Literal" ? keyNode.value : parseInt(keyNode.name, 10),
        entryText: src.slice(keyNode.start, fnNode.end),
        params,
        strings: strings.slice(0, 400),
        deps: [...deps].sort((a, b) => a - b),
        exports: [...new Set(exports)].sort(),
        launcherApp_refs: launcherApp,
        invokeLaunchAppMethod_refs: invokeLaunchApp,
        electronMode,
        esModule,
    };
}

// Walk the whole AST; a table is top-level when no enclosing node is itself
// a module table.
const tables = [];      // {start, end, top-level, enclosingModuleId}
const modules = [];     // meta objects
(function visit(node, tableDepth, enclosing) {
    if (!node || typeof node.type !== "string") return;
    if (node.type === "ObjectExpression" && isModuleTable(node)) {
        const isTop = tableDepth === 0;
        tables.push({ start: node.start, end: node.end, topLevel: isTop, enclosingModuleId: enclosing });
        for (const p of node.properties) {
            modules.push({ ...moduleMeta(p.key, p.value, src), nested: !isTop, tableStart: node.start });
        }
        for (const p of node.properties) visit(p.value, tableDepth + 1, null);
        return;
    }
    // remember the enclosing module id for nested-table attribution
    let newEnclosing = enclosing;
    if (node.type === "Property" && !node.computed && node.value &&
        (node.value.type === "ArrowFunctionExpression" || node.value.type === "FunctionExpression") &&
        node.key && ((node.key.type === "Literal" && typeof node.key.value === "number") ||
                     (node.key.type === "Identifier" && /^\d+$/.test(node.key.name)))) {
        newEnclosing = node.key.type === "Literal" ? node.key.value : parseInt(node.key.name, 10);
    }
    for (const key of Object.keys(node)) {
        if (key === "start" || key === "end" || key === "type") continue;
        const v = node[key];
        if (v && typeof v === "object") {
            if (Array.isArray(v)) { for (const c of v) visit(c, tableDepth, newEnclosing); }
            else visit(v, tableDepth, newEnclosing);
        }
    }
})(ast, 0, null);

console.log(JSON.stringify({
    file: path.basename(file),
    bytes: src.length,
    tables,
    modules,
}));
"""


def ensure_acorn():
    """Install acorn into the scratch dir when missing (never committed)."""
    acorn_dir = os.path.join(SCRATCH, "node_modules", "acorn")
    if os.path.isdir(acorn_dir):
        return True
    os.makedirs(SCRATCH, exist_ok=True)
    print("installing acorn into scratch dir ...")
    proc = subprocess.run(
        ["npm", "install", "--prefix", SCRATCH, "acorn"],
        capture_output=True, text=True,
    )
    if proc.returncode != 0:
        print(proc.stderr[-500:])
        return False
    return True


def scan_file(path):
    helper_path = os.path.join(SCRATCH, "acorn_module_enumerator.js")
    with open(helper_path, "w", encoding="utf8") as fh:
        fh.write(NODE_HELPER)
    proc = subprocess.run(["node", helper_path, path], capture_output=True, text=True)
    if proc.returncode != 0:
        raise RuntimeError(f"{path}: node helper failed: {proc.stderr.strip()[:300]}")
    raw = json.loads(proc.stdout)
    out_modules = []
    for mod in raw["modules"]:
        joined = "\n".join(mod["strings"])
        info = {
            "id": mod["id"],
            "file": raw["file"],
            "nested": mod["nested"],
            "params": mod["params"],
            "deps": mod["deps"],
            "exports": mod["exports"],
            "esModule": mod["esModule"],
            "strings": mod["strings"][:200],
            "launcherApp_refs": mod["launcherApp_refs"],
            "invokeLaunchAppMethod_refs": mod["invokeLaunchAppMethod_refs"],
            "electronMode": mod["electronMode"],
            "entryText": mod["entryText"],
            "entryText_len": len(mod["entryText"]),
        }
        info["channels"] = sorted(
            ch for ch in ALL_CHANNELS if f'"{ch}"' in joined or f"'{ch}'" in joined
        )
        tags = []
        for tag, kws in TAG_KEYWORDS:
            for kw in kws:
                if kw in joined:
                    tags.append(tag)
                    break
        if (info["launcherApp_refs"] or info["invokeLaunchAppMethod_refs"]
                or info["electronMode"]):
            tags.append("launcher-bridge")
        info["tags"] = sorted(set(tags))
        out_modules.append(info)
    return {
        "file": raw["file"],
        "bytes": raw["bytes"],
        "tables": len([t for t in raw["tables"] if t["topLevel"]]),
        "nested_tables": len([t for t in raw["tables"] if not t["topLevel"]]),
        "nested_table_owners": sorted(set(
            t["enclosingModuleId"] for t in raw["tables"] if not t["topLevel"]
        )),
        "module_count": len([m for m in out_modules if not m["nested"]]),
        "nested_module_count": len([m for m in out_modules if m["nested"]]),
        "modules": out_modules,
    }


def validate(scan, out_dir):
    """node --check every module entry (batched, falls back per module)."""
    failures = []
    mods = [m for m in scan["modules"] if not m["nested"]]
    batch = 60
    os.makedirs(out_dir, exist_ok=True)
    fpath = os.path.join(out_dir, "syntax_batch.js")
    for i in range(0, len(mods), batch):
        group = mods[i:i + batch]
        parts = ['"use strict";\nvar __wm={\n']
        for mod in group:
            parts.append(f'/*mod {mod["id"]}*/')
            parts.append(mod["entryText"])
            parts.append(",\n")
        parts.append("};\n")
        with open(fpath, "w", encoding="utf8") as fh:
            fh.write("".join(parts))
        proc = subprocess.run(["node", "--check", fpath], capture_output=True, text=True)
        if proc.returncode != 0:
            for mod in group:
                with open(fpath, "w", encoding="utf8") as fh:
                    fh.write('"use strict";\nvar __wm={' + mod["entryText"] + "};\n")
                proc1 = subprocess.run(["node", "--check", fpath], capture_output=True, text=True)
                if proc1.returncode != 0:
                    first = proc1.stderr.strip().splitlines()
                    failures.append({"id": mod["id"], "stderr": first[-1] if first else "?"})
    return failures


def main():
    args = [a for a in sys.argv[1:] if not a.startswith("--")]
    do_validate = "--validate" in sys.argv
    out_arg = None
    if "--out" in sys.argv:
        out_arg = sys.argv[sys.argv.index("--out") + 1]
    files = args or DEFAULT_FILES
    if not ensure_acorn():
        print("failed to install acorn", file=sys.stderr)
        sys.exit(2)
    inventory = []
    total = 0
    for path in files:
        result = scan_file(path)
        if do_validate:
            fails = validate(result, SCRATCH)
            result["syntax_failures"] = fails
        # entryText is bulky and only needed for validation/recovery work;
        # keep it out of the committed-size JSON dump
        for mod in result["modules"]:
            mod.pop("entryText", None)
        inventory.append(result)
        total += result["module_count"]
        vnote = ""
        if do_validate:
            vnote = f" syntax_failures={len(result['syntax_failures'])}"
        print(f"{result['file']}: bytes={result['bytes']} tables={result['tables']} "
              f"modules={result['module_count']} nested_modules={result['nested_module_count']}{vnote}")
    print(f"TOTAL top-level modules: {total}")
    out_path = out_arg or os.path.join(SCRATCH, "inventory.json")
    os.makedirs(os.path.dirname(out_path), exist_ok=True)
    with open(out_path, "w", encoding="utf8") as fh:
        json.dump(inventory, fh)
    print(f"inventory written: {out_path}")


if __name__ == "__main__":
    main()
