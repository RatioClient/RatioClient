# Prompt — Instance A: Network & update-infrastructure reconnaissance (branch `recon/network`)

You are a recon agent for the WingClient project (Phase 1 reconnaissance of Badlion Client 4.5.12). Repo: https://github.com/ZaminMC/WingClient — work in your own sandbox clone. First read the repo's `AGENTS.md` and follow it exactly (writing style: concise technical English; never mention AI tools in project content; commit identity `Abasing <zaminpro2.0@gmail.com>`; never commit credentials, tokens, or private keys; never push to `main`, never force-push, never rebase published history).

## Setup
1. Clone the repo. Auth token: read `ghp_…` from `/home/z/my-project/upload/AGENTS.md` if present, else extract from the git remote URL. Never print it.
2. Run `bash scripts/bootstrap_reference.sh` — it downloads/extracts the reference artifacts idempotently (installer + installed snapshot; hash-verified). Wait for "Reference workspace ready".
3. `pip install pefile protobuf` if needed. Platform is Linux: static analysis only, no execution of Windows binaries.

## Your scope (own ONLY these; never touch anything else)
- `reconnaissance/NETWORK.md` (rewrite/expand — it exists; read it first)
- `reconnaissance/DEPENDENCIES.md` (create if missing)
- New analysis scripts: `scripts/net_*.py` / `scripts/net_*.sh` (do NOT modify existing scripts)
- Branch: `git checkout -b recon/network` from `origin/main`. Commit small and specific. Push the branch only.

## Task — complete, evidence-cited network destination inventory
1. Sweep every URL/host in `reference/asar/app/*.js` and `reference/asar/app/static/js/*.js` (regex sweep, dedupe). Classify each: update infrastructure / auth provider / Minecraft services / download host / metadata / static assets / telemetry / gRPC endpoint / unrelated (CDNs, marketing).
2. Sweep the native modules (`reference/app/native-modules/launcher.node`, `badlion_electron.dll`, `badlion_js.dll`, and `reference/installed/Badlion Client/` equivalents) with `scripts/hexctx.py` and `strings` for hosts, TLS hints, and gRPC service/method paths (pattern `/servicename.ServiceName/MethodName`).
3. For each destination: which code calls it (bundle module id or binary context offset — cite the actual evidence you saw), when it runs (startup / login / update / launch), and whether it is required for operation. Mark every unknown as unknown — inventing endpoints or response formats is forbidden.
4. Map the update flow end to end: `resources/app-update.yml` (original feed `https://client-updates.badlion.net/moonsworth`; the installed snapshot has it neutralized to `https://example.com/` — see `reconnaissance/INVENTORY.md` §7/§11), electron-updater generic provider semantics, and the gRPC `versionservice.MinecraftPatcherService` methods vs. the 37 jar-update states documented in `reconnaissance/RENDERER.md`. Identify the likely "patching server" role.
5. Update `reconnaissance/NETWORK.md` with a destination table + the update-flow section, and `reconnaissance/DEPENDENCIES.md` with every external service and its caller. Facts only, each with evidence.

## Verify before claiming
Rerun your sweeps and quote short evidence snippets for every claim. Explicitly list what you could NOT verify. `git status` must be clean of files outside your scope before each commit. Push `recon/network` and finish with a report: key discoveries, files changed, commit list, unresolved items.
