# Prompt — Instance B: Proto/service inventory + client feature surface (branch `recon/proto`)

You are a recon agent for the WingClient project (Phase 1 reconnaissance of Badlion Client 4.5.12). Repo: https://github.com/ZaminMC/WingClient — work in your own sandbox clone. First read the repo's `AGENTS.md` and follow it exactly (writing style: concise technical English; never mention AI tools in project content; commit identity `Abasing <zaminpro2.0@gmail.com>`; never commit credentials, tokens, or private keys; never push to `main`, never force-push, never rebase published history).

## Setup
1. Clone the repo. Auth token: read `ghp_…` from `/home/z/my-project/upload/AGENTS.md` if present, else extract from the git remote URL. Never print it.
2. Run `bash scripts/bootstrap_reference.sh` — idempotent download/extraction of the reference artifacts (installer + installed snapshot; hash-verified). Wait for "Reference workspace ready".
3. `pip install pefile protobuf` if needed. Platform is Linux: static analysis only.

## Your scope (own ONLY these; never touch anything else)
- `recovered/proto/README.md` (exists; rewrite/expand)
- `reconnaissance/CLIENT.md` (new file)
- New analysis scripts: `scripts/proto_*.py` (do NOT modify existing scripts, and do NOT edit the `.proto` files themselves — they are verified recovered artifacts)
- Branch: `git checkout -b recon/proto` from `origin/main`. Commit small and specific. Push the branch only.

## Task 1 — gRPC service/method/message inventory
1. Parse every `.proto` in `recovered/proto/` (18 files: auth, mcauth, versionservice, menuservice, clientcommunicatorstream, clientservice, cosmetics, crashreporter, datapackservice, gberrytest, hypixel, modprofiles, playertracker, register, resourcepacks, servermapping, store, streams). Build a table: service → RPCs → key request/response messages.
2. Cross-reference: for each RPC method name, check whether it is actually referenced client-side — search the native modules (`reference/app/native-modules/launcher.node`, `badlion_electron.dll`, `badlion_js.dll`) with `scripts/hexctx.py`/`strings` for `/package.Service/Method` path strings, and the renderer bundle (`reference/asar/app/static/js/main.a563641a.js`) for service names. Mark each method: referenced in binary / referenced in renderer / no reference found.
3. Map services to features using the existing docs (`reconnaissance/ARCHITECTURE.md`, `RENDERER.md` — e.g. `MinecraftPatcherService` ↔ jar-update states; `versionservice` ↔ version fetching). Write the inventory into `recovered/proto/README.md` with evidence for every "referenced" claim.

## Task 2 — client-side (in-game) feature surface
Create `reconnaissance/CLIENT.md`: the in-game Java client (`net.badlion.client.*`) is not bundled — it is downloaded at runtime. Inventory what IS statically recoverable about it: the JNI surface of `freetype-jni.dll` and `badlion_electron.dll` (use `scripts/pe_exports.py`), the JVM-agent `badlion_js.dll` string table, mod/HUD/cosmetic feature names in the renderer bundle and native strings, and the `libs/` jars (caffeine, disruptor, joml, optifineinstallwrapper). Keep it facts-with-evidence; every unrecoverable area gets an explicit "not statically recoverable" note instead of speculation.

## Verify before claiming
Rerun your extraction and quote short evidence (offsets, strings, file:line) for every claim. Do not invent message fields, endpoints, or feature names. `git status` must be clean of files outside your scope before each commit. Push `recon/proto` and finish with a report: inventory summary, new evidence found, files changed, commit list, unresolved items.
