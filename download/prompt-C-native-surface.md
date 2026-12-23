# Prompt — Instance C: launcher.node native-call surface (branch `recon/native`)

You are a recon agent for the WingClient project (Phase 1 reconnaissance of Badlion Client 4.5.12). Repo: https://github.com/ZaminMC/WingClient — work in your own sandbox clone. First read the repo's `AGENTS.md` and follow it exactly (writing style: concise technical English; never mention AI tools in project content; commit identity `Abasing <zaminpro2.0@gmail.com>`; never commit credentials, tokens, or private keys; never push to `main`, never force-push, never rebase published history).

## Setup
1. Clone the repo. Auth token: read `ghp_…` from `/home/z/my-project/upload/AGENTS.md` if present, else extract from the git remote URL. Never print it.
2. Run `bash scripts/bootstrap_reference.sh` — idempotent download/extraction of the reference artifacts (installer + installed snapshot; hash-verified). Wait for "Reference workspace ready".
3. `pip install pefile protobuf` if needed. Platform is Linux: static analysis only, no execution of binaries.

## Your scope (own ONLY these; never touch anything else)
- `reconnaissance/NATIVE.md` (new file — yours alone)
- New analysis scripts: `scripts/native_*.py` (do NOT modify existing scripts)
- Branch: `git checkout -b recon/native` from `origin/main`. Commit small and specific. Push the branch only.

Hard boundaries to keep the three recon lanes non-conflicting: **your binary is `launcher.node` only.** The DLLs (`badlion_electron.dll`, `badlion_js.dll`, `freetype-jni.dll`) belong to the `recon/proto` lane; host/URL strings belong to the `recon/network` lane; gRPC service/message names belong to the `recon/proto` lane. You may read everything, but only write into your scope. Never touch `reconstructed/**`, `documentation/**`, or other `reconnaissance/*` files.

## Task — the callable surface of the native core and its call protocol
1. **Export/registration surface**: run `scripts/pe_exports.py reference/app/native-modules/launcher.node`; extract Node-API registration strings (function name literals near `napi_define_properties` usage patterns; also scan with `scripts/hexctx.py` and `strings`).
2. **JS-side call sites**: enumerate every `launchApp.<name>(...)` / native method name invoked from `reference/asar/app/background.js` and the renderer bundle (`reference/asar/app/static/js/main.a563641a.js`). Cross-reference both sides: which JS-called names have matching strings in the binary, which binary names have no JS caller.
3. **Function inventory table** in `reconnaissance/NATIVE.md`: name → role (inferred from name + nearby string context + JS calling code) → argument shapes where recoverable (JSON field names in adjacent strings) → error/result semantics where known. Start from the fully mapped example: `checkForJarUpdates` (progress JSON `{type, extra_data}`, completion codes `-9/-13/-23/-25/-26/-27/-31`, documented in `reconnaissance/RENDERER.md`).
4. **Priority sub-task (directly unblocks the skeleton)**: recover the semantics of `checkForJarUpdates`' six value arguments (the call shape is `invokeLaunchAppMethod("checkForJarUpdates", e||"", t, n, r, o, m, onData, onDone)` — determine from `background.js` context what e/t/n/r/o/m are, e.g. uuid/lists/paths) and the exact meaning of each completion code. Report these explicitly in your final summary as "skeleton inputs".
5. **Call protocol**: verify and document the Electron↔native Proxy messaging (`{functionName, args, callbackId, functionsToSend}`, function args marshalled by index, callback replay) against the actual `background.js` code, plus child-process lifecycle (fork, load status event, exit handling). The skeleton's `src/native-client.ts` implements this shape — note any deviation you find between it and the original.

## Verify before claiming
Rerun your extractions and quote short evidence (offsets, strings, module ids) for every claim. Do not invent function signatures, argument meanings, or error-code texts — an unknown is written as unknown. `git status` must be clean of files outside your scope before each commit. Push `recon/native` and finish with a report: function inventory summary, the checkForJarUpdates argument/code findings, protocol verification result, files changed, commit list, unresolved items.
