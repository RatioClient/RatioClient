# Wing Client

Wing reconstructs **Badlion Client 4.5.12** into a maintainable, independently buildable source project. The original application is the reference; Wing-specific development starts only after the reconstruction milestone. [![Verify](https://github.com/ZaminMC/WingClient/actions/workflows/verify.yml/badge.svg?branch=integration)](https://github.com/ZaminMC/WingClient/actions/workflows/verify.yml?query=branch%3Aintegration)

## Progress

Java client recompile — current state: **6,381 / 6,381 staged sources compile clean (100%)**, 0 failing — independently re-verified in S47, S48 and S52 (S52 on the fully restored environment). Phase 3 packaging complete (S49) and Phase 4 runtime comparison executed (S50–S52): `wing-client-java-4.5.12.jar` — 7,247/7,247 original classes covered, 0 unresolved references, PKCS#7 container padding stripped, resources inner-decrypted (42/42), 7,570/7,570 classes JVM-load on the runtime classpath. Since S52 the Linux compatibility natives (`badlion_electron` + `freetype-jni`, 149 JNI methods — category-3 compatibility code against the recorded DLL behavior) load and serve, and the runtime reaches `Loading BLC END`, the profile watch service, `WRAPPER_POST_INIT`, a live GL context (llvmpipe GL 4.5), the ResourceManager reload and the SoundSystem startup; the furthest boundary is the launcher-provisioned Badlion font-data assets (`blc/font/badlion-font-data-{0,1,2}.json`), which are in neither the installer nor the recorded download inventory — see `verification/COMPARISON.md`.

| Session | Failing sources | Compiler errors |
|---|---|---|
| S17 | 1,503 | 2,739 |
| S18 | 1,496 | 2,549 |
| S19 | 1,468 | 2,362 |
| S20 | 1,451 | 2,274 |
| S21 | 1,426 | 2,160 |
| S22 | 1,408 | 2,091 |
| S23 | 676 | 1,144 |
| S24 | 665 | 1,096 |
| S25 | 613 | 1,017 |
| S26 | 573 | 954 |
| S27 | 438 | 734 |
| S28 | 403 | 671 |
| S29 | 380 | 612 |
| S30 | 375 | 600 |
| S31 | ~350 | ~575 |
| S32 | 335 | 548 |
| S33 | 304 | 470 |
| S34 | 259 | 393 |
| S35 | 229 | 328 |
| S36 | 214 → 209* | 303 → 405* |
| S37 | 206 (YC/Yl/auX gate classes compile; long-tail cleared x9 files) | ~390 |
| S38–S41 | masked-flow/throws restoration lineage (per-commit messages; 206 → 105) | — |
| S42 | 105 → 52 (recovery recipe v4; obfuscator stripped ALL throws; masked chains 7-deep ×2) | — |
| S43 | 52 → 26 (auh mis-stage rewrite; XR/CE/CA/bnh/bno/dn/adm throws restorations) | — |
| S44 | 26 → 10 (ahw/ahu helpers, cr/aLP/aPY/m/as/aln/bdg/bjx/bms, PlayerItemsLayer blb<pr> + bjl.a(U) public) | — |
| S45 | 10 → 1 (adV/aes/aeb/adZ throws chain; aQD namesake-import cluster; raw-generics rh; phantom bma ctor removed; ff contracts gz/fn/fp/pz; resource contracts bni/bnk/bnh/bnb/bnn/bot/blr; CapeImageBuffer stub implements bfm; xe bytecode-truth restore) | 2 (cm try-with-resources; resource-family chain = S46 entry) |
| S46 | 1 → **0** (batches 1–5: cm→aLB→R→aPx→Launch canary walk, ~170 files — NBT/pack/waypoint/shader/expression/replay/gson contract families; batches 6–7: bnb→…→bO, 34 files — OptiFine Config+x+HTTP pipeline, dx/VM NBT chain, Launch.main, azk$1 decompiler call-chain restore, bC PNG reader, resource-contract widening to IOException with dual a(jy)/readImageData clauses proven by bpz/bme truth ETs, el.a(fg,int) Exceptions attribute survives, bO (T) cast) | **0 — 6,381/6,381 clean, javac exit 0** |

- Rate: ~30–100 sources per session while error families dominate (S23 −732; S27 −135; S34 −45 incl. the 1,212-namesake-import rules; S35 −30 incl. raw-Object lambda typing and the cq.a constant-vs-nested-class collision).
- S45 lineage note: a stale S37-era sandbox lineage ran in parallel and produced a redundant throws-sweep commit; it is preserved under tag `s45-local-backup` and superseded — the authoritative line is the remote S38–S44 chain this session rebased onto. The census suppresses checked-exception diagnostics after an early never-thrown-catch error, so the remaining throws gaps surface one layer at a time (canary drain loop).
- Remaining estimate: **~5–8 sessions** to a clean full recompile of the Java client.
- After that: packaging the jar, then runtime/behavior verification against the original, then the Wing transformation phase.

Already done: launcher shell, renderer app, gRPC protocol layer, native-core bridge and cross-package contract suite are reconstructed and tested; CI gates every push. The full Java client source tree now compiles clean (6,381/6,381, javac 21, 0 failing) — remaining work is packaging the jar and runtime/behavior verification against the original — see [LIMITATIONS.md](documentation/LIMITATIONS.md).

Per-session details: [documentation/PROGRESS.md](documentation/PROGRESS.md), session reports in [documentation/](documentation/).

## Objectives

1. Reconstruct Badlion Client 4.5.12 from the published installer.
2. Understand its architecture, dependencies, and update infrastructure.
3. Produce a source project that builds independently and reproduces the original behavior.
4. Only then: implement Wing-specific changes.

## Reference artifact

Not stored in the tree; preserved as a release asset: [V4.5.12](https://github.com/ZaminMC/WingClient/releases/tag/V4.5.12) — `Badlion.Client.Setup.4.5.12.exe` (155,026,640 bytes, SHA-256 `2ad2ab5c…440ce`).

## Repository layout

```
reconnaissance/   Installer, architecture, network findings
recovered/        Recovered source and resources (provenance documented)
reconstructed/    Buildable source: grpc, launcher, native-core, renderer, e2e, java-client
scripts/          Extraction and analysis tooling
tools/            Fixers and build tooling
documentation/    Progress, limitations, decisions, session reports
```

## Development

Reconstructed packages: `reconstructed/grpc`, `reconstructed/launcher`, `reconstructed/native-core`, `reconstructed/renderer`, `reconstructed/e2e` — each a standalone Node.js/TypeScript project (`npm ci && npm test`); CI runs all five plus the Java-client recompile gate (`python3 tools/fixers/build_full.py`). Development branches merge into `integration`.

## Issues

The issue tracker is the project's task list: [Issues](https://github.com/ZaminMC/WingClient/issues).

## Acknowledgements

Badlion Client 4.5.12 is the reference implementation. Wing is an independent personal project, not affiliated with or endorsed by the Badlion Client developers. No license has been published yet.
