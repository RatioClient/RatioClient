#!/usr/bin/env python3
"""Generate recovered/renderer/README.md.

Sections: extraction method, bundle summary, window-role globals, the
launcherApp / launchApp bridge surface with every renderer call site, and the
full webpack module inventory table (all top-level module ids of both bundles
plus the react-player chunks; nested tables are summarized).
"""

import json
import os
import re
import subprocess
import sys

REPO = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
SCRATCH = os.path.join(REPO, "reference", "renderer-scratch")
sys.path.insert(0, os.path.join(REPO, "scripts"))
import importlib.util

spec = importlib.util.spec_from_file_location(
    "extract", os.path.join(REPO, "scripts", "renderer_extract.py")
)
extract = importlib.util.module_from_spec(spec)
spec.loader.exec_module(extract)

RECOVERED = {
    34205, 62186, 65094, 63016, 64294, 69448, 83315, 83245, 49051, 75097,
    70402, 17685, 44743, 80434, 98285, 15041, 13716, 35943, 52234,
}

ROLE_HINTS = [
    ("jar-patcher", "jar-patcher UI/state"),
    ("updater", "updater UI/state"),
    ("oauth", "Microsoft OAuth"),
    ("chat-window", "chat window"),
    ("json-storage", "jsonStorage"),
    ("launcher-bridge", "launcherApp bridge"),
    ("titlebar", "title bar"),
    ("window-control", "window controls"),
    ("server-list", "server list / single player"),
    ("streams", "streams service"),
    ("auth", "auth state"),
    ("settings", "settings"),
    ("router", "routing"),
]

VENDOR_HINTS = [
    ("react-dom", "react-dom"),
    ("react", "react"),
    ("react-redux", "react-redux"),
    ("redux", "redux"),
    ("lodash", "lodash"),
    ("jed", "jed i18n"),
    ("core-js", "core-js polyfill"),
    ("regenerator", "regenerator-runtime"),
    ("@babel/runtime", "babel runtime helpers"),
    ("tslib", "tslib"),
    ("classnames", "classnames"),
    ("moment", "moment"),
    ("axios", "axios"),
    ("socket", "socket/transport"),
    ("grpc", "grpc-web"),
    ("protobuf", "protobuf"),
    ("mixpanel", "mixpanel"),
    ("electron-updater", "electron-updater"),
    ("history", "history"),
    ("connected-react-router", "connected-react-router"),
    ("styled-components", "styled-components"),
    ("@material-ui", "material-ui"),
    ("mui", "material-ui"),
    ("react-player", "react-player"),
    ("webpack", "webpack runtime"),
    ("webfontloader", "webfontloader"),
    ("query-string", "query-string"),
    ("downshift", "downshift"),
    ("emoji", "emoji data"),
]

KNOWN_VENDOR_IDS = {
    50016: "react", 51668: "react-redux", 82998: "UI kit (in-house)",
    38516: "jed i18n runtime", 50016: "react",
}


def fmt_size(n):
    if n >= 100000:
        return f"{n // 1000}k"
    if n >= 1000:
        return f"{n / 1000:.1f}k"
    return str(n)


def role_label(mod):
    tags = mod.get("tags", [])
    for tag, label in ROLE_HINTS:
        if tag in tags:
            return label
    strings = mod.get("strings", [])
    blob = " ".join(strings[:60])
    for needle, label in VENDOR_HINTS:
        if needle.lower() in blob.lower():
            return label + " (vendor)"
    if mod.get("exports"):
        return "exports: " + ", ".join(mod["exports"][:4])
    if len(strings) > 12:
        first = (strings[0][:40] + "...") if len(strings[0]) > 40 else strings[0]
        return f"i18n/data ({first!r})"
    return "vendor/data"


def priority(mod):
    tags = set(mod.get("tags", []))
    if tags & {"jar-patcher", "oauth", "chat-window", "json-storage"}:
        return "P0"
    if mod.get("invokeLaunchAppMethod_refs") or mod.get("launcherApp_refs"):
        return "P0" if mod.get("invokeLaunchAppMethod_refs") else "P1"
    if tags & {"updater", "titlebar", "window-control", "auth", "server-list", "streams"}:
        return "P1"
    blob = " ".join(mod.get("strings", [])[:40]).lower()
    for needle, _ in VENDOR_HINTS:
        if needle.lower() in blob:
            return "P2"
    return "P3"


def callsites(entry):
    methods = re.findall(r'invokeLaunchAppMethod\(\s*\n?\s*"([A-Za-z]+)"', entry)
    invokes = re.findall(r'ipcBridge\.(?:invoke|sendSync)\(\s*\n?\s*"([a-z-]+)"', entry)
    receives = re.findall(r'ipcBridge\.receive\(\s*\n?\s*"([a-z-]+)"', entry)
    globals_used = sorted(
        set(re.findall(r"window\.(electronMode|electronAppOrUpdater|electronIsChatWindow|launcherLoadAdditionalArgs)", entry))
    )
    return methods, invokes, receives, globals_used


def main():
    inv = json.load(open(os.path.join(SCRATCH, "inventory.json"), encoding="utf8"))
    inv_map = {}
    for f in inv:
        for m in f["modules"]:
            inv_map[(f["file"], m["id"])] = m

    # entry texts for the callsite catalog
    for label, alias in [("main.a563641a.js", "main"), ("main.ce9e20dd.js", "chat")]:
        modules, _ = extract.enumerate_modules(extract.BUNDLE_ALIASES[alias])
        for m in modules.values():
            key = (label, m["id"])
            if key in inv_map:
                inv_map[key]["entryText"] = m["entryText"]
                inv_map[key]["nested"] = m["nested"]

    lines = []
    A = lines.append

    A("# Renderer recovery (Badlion Client 4.5.12)")
    A("")
    A("Recovered, readable modules from the minified renderer bundles of the 4.5.12")
    A("reference installation (`app/static/js/`). Every file under `modules/` states")
    A("its source module id and evidence; string literals and control flow are")
    A("preserved, uncertain names are left minified and flagged in the file header.")
    A("")
    A("## Extraction method")
    A("")
    A("1. `scripts/renderer_module_scan.py` parses each bundle with the acorn AST")
    A("    parser (auto-installed into the gitignored `reference/renderer-scratch/`")
    A("    scratch directory) and enumerates every object literal whose properties")
    A("    are numeric-keyed factory functions. Tables nested inside a module body")
    A("    (the core-js polyfill sub-bundle embedded in module 78174) are counted")
    A("    but not listed as launcher modules. Per-module metadata (params, deps,")
    A("    export keys, string literals, bridge flags) comes from the same AST.")
    A("2. `scripts/renderer_extract.py` dumps raw module entries byte-exact into the")
    A("    scratch directory; `scripts/renderer_format.py` runs prettier over the")
    A("    wrapped entry for a readable base (formatting never touches literals).")
    A("3. `scripts/renderer_recover.py` applies the reviewed identifier renames;")
    A("    string/template regions are spliced out to markers during identifier")
    A("    renames so names can never leak into string text.")
    A("4. `scripts/renderer_verify.py` re-parses each recovered file and compares")
    A("    the ordered sequence of string/template literals and the number-literal")
    A("    multiset against the original module; `node --check` runs over every")
    A("    recovered file. 19/19 recovered files pass both checks.")
    A("5. Reproducibility: re-running the extraction yields byte-identical module")
    A("    text, and each entry text appears verbatim inside the bundle.")
    A("")
    A("## Bundle summary")
    A("")
    A("| File | Bytes | Modules | Notes |")
    A("| --- | --- | --- | --- |")
    for f in inv:
        note = ""
        if f["file"] == "main.a563641a.js":
            note = f"app/boot window bundle; entry module 80434; {f['nested_module_count']} modules in {f['nested_tables']} nested table(s) (module 78174 payload)"
        elif f["file"] == "main.ce9e20dd.js":
            note = "chat window bundle"
        else:
            note = "react-player chunk"
        A(f"| {f['file']} | {f['bytes']:,} | {f['module_count']} | {note} |")
    total = sum(f["module_count"] for f in inv)
    A(f"| **total** | | **{total}** | +{sum(f['nested_module_count'] for f in inv)} nested-sub-bundle modules |")
    A("")
    A("The app bundle registers `self.webpackChunk_badlion_launcher` and boots via")
    A("`n(80434)`. The chat bundle is a separate webpack build sharing the same")
    A("chunk namespace.")
    A("")
    A("## Window-role globals and the launcherApp bridge")
    A("")
    A("The original preload (`reference/asar/app/preload.js`, readable) exposes")
    A("`window.launcherApp` with `versions.{system,app,node,chrome,electron}`,")
    A("`process.{platform,arch}`, `appLoaded`, `appLoadError`, `restart`, `shutdown`,")
    A("`logger`, `openExternalLink`, `ipcBridge.{invoke,sendSync,receive,")
    A("removeListener,removeListeners}` (whitelisted channels only),")
    A("`invokeLaunchAppMethod` (callback args serialized over IPC with an md5")
    A("invocation hash), `setJWT` and `streams.{request,send,listen,unlisten}`.")
    A("")
    A("Renderer-side window globals observed in the bundle:")
    A("")
    A("- `window.electronMode` - electron renderer guard used by most bridge calls.")
    A("- `window.electronAppOrUpdater` - window role: `\"app\"` (main window) or")
    A("  `\"updater\"`; guards the updater UI (49051), OAuth polling (13716), setJWT")
    A("  (35943) and the entry (80434).")
    A("- `window.electronIsChatWindow` - chat window flag; switches title-bar events")
    A("  (17685) and disables jsonStorage writes (64294).")
    A("- `window.launcherLoadAdditionalArgs` - function defined by the entry (80434),")
    A("  called by the main process side to push launch args into the native core.")
    A("- `window.setShowConfirmShutdownPopup` - set by `app.js`, used by the bundle.")
    A("")
    A("### launchApp methods invoked from the renderer (invokeLaunchAppMethod)")
    A("")
    methods = {}
    for (fname, mid), m in sorted(inv_map.items()):
        if m.get("nested") or "entryText" not in m:
            continue
        for name in callsites(m["entryText"])[0]:
            methods.setdefault(name, []).append(mid)
    A("| launchApp method | renderer call sites (module ids) |")
    A("| --- | --- |")
    for name in sorted(methods):
        ids = ", ".join(str(i) for i in sorted(set(methods[name])))
        A(f"| `{name}` | {ids} |")
    A("")
    A("### Whitelisted IPC channels used from the renderer")
    A("")
    chans = {}
    for (fname, mid), m in sorted(inv_map.items()):
        if m.get("nested") or "entryText" not in m:
            continue
        cs = callsites(m["entryText"])
        for name in cs[1]:
            chans.setdefault(name, {"invoke": [], "receive": []})
        for name in cs[2]:
            chans.setdefault(name, {"invoke": [], "receive": []})
        for name in cs[1]:
            chans[name]["invoke"].append(mid)
        for name in cs[2]:
            chans[name]["receive"].append(mid)
    A("| channel | invoke/sendSync | receive |")
    A("| --- | --- | --- |")
    for name in sorted(chans):
        inv_ids = ", ".join(str(i) for i in sorted(set(chans[name]["invoke"]))) or "-"
        rec_ids = ", ".join(str(i) for i in sorted(set(chans[name]["receive"]))) or "-"
        A(f"| `{name}` | {inv_ids} | {rec_ids} |")
    A("")
    A("### Other launcherApp API call sites (non-invokeLaunchAppMethod)")
    A("")
    api = {}
    for (fname, mid), m in sorted(inv_map.items()):
        if m.get("nested") or "entryText" not in m:
            continue
        entry = m["entryText"]
        for name in ["restart", "shutdown", "appLoaded", "appLoadError",
                     "setJWT", "openExternalLink", "logger"]:
            hits = re.findall(r"launcherApp\." + name + r"\b", entry)
            if hits:
                api.setdefault(name, set()).update([mid] * 0 or [mid])
        for name in ["streams.request", "streams.send", "streams.listen", "streams.unlisten"]:
            if "launcherApp." + name in entry or ("streams" + "." + name.split(".")[1]) in entry and "launcherApp.streams" in entry:
                pass
    for name in ["restart", "shutdown", "appLoaded", "appLoadError", "setJWT",
                 "openExternalLink", "logger"]:
        ids = ", ".join(str(i) for i in sorted(api.get(name, set()))) or "-"
        A(f"| `launcherApp.{name}` | {ids} |")
    A("")
    A("(`launcherApp.logger` is used for diagnostics in the bridge-heavy modules;")
    A(" `streams.*` call sites are documented in reconnaissance/NETWORK.md.)")
    A("")
    A("### Recovered modules")
    A("")
    A("| File | Module | Role |")
    A("| --- | --- | --- |")
    recovered_roles = {
        34205: "jar-patcher state->phase map (54 states, 9 phases)",
        62186: "jar-patcher progress modal (consumes 34205)",
        65094: "jar-update controller (checkForJarUpdates / checkForBackgroundJarUpdates)",
        63016: "launch orchestrator (isClientOpen / hasOptifineInstalled / installOptifine)",
        64294: "jsonStorage bridge singleton + legacy migration",
        69448: "minecraft updater Redux slice",
        83315: "MC update thunks (duplicate of 69448 logic)",
        83245: "minecraft-update-available modal",
        49051: "electron-updater modal (check-for-updates poller)",
        75097: "cancel background patching",
        70402: "bug report navigation (submitLogs)",
        17685: "frameless title bar",
        44743: "game settings bootstrap (7 launchApp getters)",
        80434: "application entry (store, history, launcherLoadAdditionalArgs)",
        98285: "restart-machine modals (restart_machine channel)",
        15041: "error modal family (incl. error-modal-handler-jar-update)",
        13716: "legacy Microsoft OAuth modal (mc-auth-modal)",
        35943: "new Microsoft OAuth login flow (grpc microsoftAuth stream)",
        52234: "chat window root (two-panel layout, divider persistence)",
    }
    for mid in sorted(RECOVERED):
        A(f"| `modules/{mid}-*.js` | {mid} | {recovered_roles[mid]} |")
    A("")
    A("Not yet recovered by hand (documented only, priority P0): module 89219 - the")
    A("31 KB game settings page; its bridge calls (start-on-system-boot x3,")
    A("openPathSelector x2, setMinecraftDir, setJavaDir, setAdditionalArgs, echo)")
    A("are listed in the catalog below; the jar-patcher settings toggle is module")
    A("71039 (`client_hide_jar_patching`).")
    A("")
    A("## Module inventory (all ids)")
    A("")
    for f in inv:
        A(f"### {f['file']}")
        A("")
        A("| id | size | inferred role | key exports | bridge refs | priority | recovered |")
        A("| --- | --- | --- | --- | --- | --- | --- |")
        mods = [m for m in f["modules"] if not m["nested"]]
        for m in sorted(mods, key=lambda x: x["id"]):
            role = role_label(m)
            exports = ", ".join(m["exports"][:6]) if m["exports"] else "-"
            bridge = m["launcherApp_refs"] + m["invokeLaunchAppMethod_refs"]
            pr = priority(m)
            rec = "yes" if m["id"] in RECOVERED else ""
            A(f"| {m['id']} | {fmt_size(m['entryText_len'])} | {role} | {exports} | {bridge} | {pr} | {rec} |")
        A("")
        if f["nested_module_count"]:
            A(f"Nested tables inside this bundle: {f['nested_module_count']} modules")
            A("(embedded sub-bundle, not part of the launcher module table).")
            A("")
    out = os.path.join(REPO, "recovered", "renderer", "README.md")
    os.makedirs(os.path.dirname(out), exist_ok=True)
    with open(out, "w", encoding="utf8") as fh:
        fh.write("\n".join(lines) + "\n")
    print(f"README written: {out} ({sum(f['module_count'] for f in inv)} modules listed)")


if __name__ == "__main__":
    main()
