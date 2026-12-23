# Decisions

## 2026-12-15 — Working branch: `main`

`main` and `develop` pointed at the same commit when work started; `main` is the default branch and all pushes so far target it. If the project later establishes `develop` as the working branch, this decision is revisited.

## 2026-12-15 — Original installer stays a Release asset

The 4.5.12 installer (155 MB) is not committed to the tree. The release asset is the canonical reference; its SHA-256 is recorded in README.md and reconnaissance/INVENTORY.md. Local analysis uses a separate untouched copy with hashes to detect accidental modification.

## 2026-12-15 — Analysis tooling: local static pipeline first, REA optional

REA (github.com/morluto/rea) was evaluated: it is an orchestration layer (MIT, npm `rea-agents`) connecting agents to providers like Ghidra, IDA, Hopper, Kuna, plus Frida-based runtime verification, targeting native binaries, Electron/JS, .NET, Android, websites, firmware.

Assessment for this project:

- Useful later for the native DLLs (`launcher.node`, `badlion_electron.dll`, `badlion_js.dll`) if/when a Windows-capable analysis environment exists — its value would be Ghidra/Frida orchestration, not source recovery by itself.
- Not needed for current phases: NSIS extraction (7-Zip), PE metadata (pefile), asar extraction (local script), and JS/string analysis are all handled by the local pipeline, which is committed to `scripts/` where reusable.
- REA's setup installs agent configs and pulls external tools; per the assignment guidance, Wing does not depend on it and it was not installed. Revisit when native reverse engineering starts in earnest.

## 2026-12-15 — Update endpoint: investigate, do not blind-replace

The live `client-updates.badlion.net/moonsworth/latest.yml` feed was fetched once for documentation and currently serves 4.5.13. Verified behavior: auto-download and auto-install-on-quit are disabled in the original launcher; updates are user-triggered through the updater UI. Strategy for the reconstruction baseline: use a controlled metadata endpoint (or disable the updater) so 4.5.12 stays reproducible; never point test installations at the live feed. Replacement of the URL without this understanding would have been unsafe.

## 2026-12-15 — No CI until something real builds

The repository had no buildable unit at first; a passing workflow created then would have been a fake check. The first workflow (`Verify`) lands together with the launcher skeleton and runs a real check: dependency install from the committed lockfile plus strict TypeScript type-checking, failing on any error.

## 2026-12-15 — Launcher runtime pinned to Electron 30.0.6

`Badlion Client.exe` reports `Electron/30.0.6` with `Chrome/124.0.6367`. The reconstructed launcher pins `electron@30.0.6` to keep behavior (preload sandboxing, updater internals, Chromium APIs) aligned with the reference build instead of chasing a newer runtime.

## 2026-12-15 — Skeleton rules: reject, never fake

The reconstructed launcher skeleton implements only behavior that was recovered from the original bundle. Every IPC channel that exists in the original whitelist but has no reconstructed implementation rejects with an explicit "channel not reconstructed yet" error rather than returning plausible-looking data. This follows the no-artificial-completion principle and keeps verification honest.

## 2026-12-15 — Update feed defaults to an inert endpoint

`reconstructed/launcher/src/updater-config.ts` points electron-updater at `https://example.com/` (the suggested replacement). The check fails into the recovered non-fatal error path, so a 4.5.12 baseline cannot drift. The original URL is kept as a documented constant and in reconnaissance/NETWORK.md. When a real controlled update endpoint is stood up, this constant changes once, deliberately.

## 2026-12-15 — package-lock.json is committed

The lockfile makes `npm ci` (and the CI workflow) reproducible from a clean checkout, which is a hard requirement for the build system.

## 2026-12-18 — Working branch: `integration`

`integration` is the integration branch for all reconstructed lanes and the branch pushed to `origin`; `main` remains the default branch. Continue work from `integration`.

## 2026-12-18 — Runtime Java client recovered and kept outside Git

The runtime-downloaded Java client was recovered from a Windows 4.5.12 installation (`BLClient.jar`, `BLClient.dat`, `BLClient.bin`, `BLClient.json`) and decrypted with the recovered AES-256-CBC keys. The decrypted archives, extraction scripts, and decompiler outputs stay outside the repository; the repository records the runtime paths, sizes, SHA-256 hashes, key/IV constants, and class inventories. The classes are classified as recovered original artifacts; the encrypted `.dat`/`.bin` archives are the authoritative runtime payload and `BLClient.jar` supplies loader/stub classes.

## 2026-12-18 — Native modules are not VMProtected

PE section inspection of `launcher.node`, `badlion_js.dll`, `badlion_electron.dll`, and `freetype-jni.dll` shows no `.vmp` section. The shipped `VMProtectSDK32.dll` is an SDK runtime library and is not evidence of protection. The earlier assumption of binary protection is retracted; static Ghidra analysis proceeds directly on the binaries.

## 2026-12-19 — Java decompilation: Vineflower primary, CFR fallback

Vineflower 1.11.1 is the primary decompiler for `.dat`, `.bin`, and jar classes because it gives the most complete control flow and folds most inner/anonymous classes into enclosing sources. Decompiled output and logs stay outside Git. Parse checking with the JDK parser is the acceptance gate: `.dat` output has 28 syntax-error files (keyword identifiers, enum-constant failures, one `<unknown>` type); `.bin` is clean; jar output is clean after replacing Vineflower's `☃` placeholder identifier with `snowman`. CFR 0.152 with `--renameillegalidents true` is the fallback for keyword-identifier and syntax-error classes; 26 of the 28 `.dat` error files become parse-clean, while `net/badlion/a/Yl` and `net/badlion/a/YC` still require repair or bytecode fallback. A full CFR run over the jar classes produced 17 syntax errors in 10 files, so CFR is a fallback rather than a replacement.

## 2026-12-19 — Preserve case-distinct class identity

Windows analysis paths are case-insensitive while the obfuscated client contains 1,659 case-colliding class-name groups (5,575 classes). Extraction uses a collision-safe escaped layout plus a manifest mapping escaped paths to real entry names. Any Java source tree or build layout must preserve exact class names — via case-sensitive paths or archive-based compilation — and must not commit flattened/renamed classes as if they were the original identities.

## 2026-12-19 — Java 8 build structure requirements

A reproducible Java 8 client build needs the union of the `.dat` and `.bin` class names (7,247 classes after the 148 `.dat`/`.bin` name collisions; `.dat` wins). The 6,630 `net/badlion/*` stub classes in `BLClient.jar` are not source; the real implementations are in `.dat`/`.bin`. The 2,507 non-stub `BLClient.jar` classes are byte-identical to vanilla Minecraft 1.8.9 and are used as the Minecraft dependency. Stage sources into collision-free directories (one source file per unique directory) because the obfuscated client has 1,659 case-colliding name groups. Classes named `if` or `do`, keyword method/field names, and the malformed `Yl`/`YC` classes require identifier renaming with bytecode remap or bytecode fallback. Dependency pins are the Minecraft 1.8.9 client jar, the OptiFine 1.8.9 HD U M5 jar, the `BLClient.json` libraries, and a JetBrains annotations stub. Backend/store/cosmetics gRPC surfaces and their Java DTOs are out of scope and stay stubbed/omitted.
