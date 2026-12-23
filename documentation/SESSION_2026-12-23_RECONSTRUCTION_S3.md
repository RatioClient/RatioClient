# Java source reconstruction progress — session 3 report (2026-12-23)

## Session summary

Two goals this session: (1) make GitHub the persistence environment — every piece of
work that lived only in the sandbox is now committed and pushed to both remotes;
(2) continue the bytecode-verified source fixes with new fixer passes 5-7.

## 1. Persistence (the "environment resets" fix)

Everything below is now ON GitHub (both `ZaminMC/WingClient` and
`RatioClient/RatioClient`, branch `integration`), verified by branch-API HEAD checks:

- **Working tree normalization** — 6,700+ files of CRLF churn and npm-refresh noise
  committed so `git status` is empty and tree == remote (`139fd0c1`).
- **Real content changes** — re-decompiled CFR fallbacks (Ny, Yl, Yn, aK, aPR, dE,
  dl, dn, hX, yc, aq, dm, bln), grpc `wing-native-core` file: dependency,
  freetypejni stage3 blank-line fixes (`21eece4a`).
- **Reconstruction toolchain** — all 17 fixer/build scripts under `tools/fixers/`,
  including this session's new passes 5-7 (`1c3553fa`, later commits).
- **50 external library jars** (25 MB) — the exact versions from the original
  `BLClient.json` manifest, under `third-party/libs/` with a README documenting
  classpath use and the known-unobtainable dependencies (`1c3553fa`, `f52ad98d`).
- **dat-relocated Minecraft jar** — `analysis/work/mc-relocated-dat/`.
- **All previously-untracked analysis artifacts** — launch-runtime assets,
  javac-proto5/6 trees, merged jar, decrypted zip backup, stage_manifest.json,
  javap dumps (swept in `139fd0c1`).

A fresh sandbox can now clone either repo and rebuild with no lost state.
Workspace mirror stays at `/home/z/work/extract/WingClient`.

## 2. Build progress (all 6,282 sources, javac -source 8)

| Metric | Session 2 end | Session 3 end |
|---|---|---|
| Clean | 6,135 | **6,169** |
| Failing | 147 | **113** |

Commits this session (all pushed): 21eece4a, 139fd0c1, 1c3553fa, f52ad98d,
d5c37d3d (pass-5), eafe0491 (pass-6), ced49838 (12 ambiguity sites from bytecode
invoke targets), 880e4348 (14 Object->String retypes + negation + Entry typing),
ace94dbd (imports, type params, Optional/Entry/Map retypes), e9c5be5c (restored
dropped nested enums dm.a, aq.a, aq.b), 4ca20383 (pass-7), a4e78380 (reports).

## 3. New fixer passes (bytecode-driven, idempotent, in tools/fixers/)

- **pass-5** (`fix_raw_generics5.py`): types raw collections from the *bytecode
  method signature* (`javap -v` Signature attribute) of the initializer call,
  plus empty-constructor shapes and nested-receiver resolution (aHr.b case).
- **pass-6** (`fix_raw_generics6.py`): nested raw map iterations typed from the
  field's full generic declaration in the same file (balanced-angle scanner),
  e.g. `for (Map var3 : bpu.values())` -> `Map<Integer, Set<String>>`.
- **pass-7** (`fix_raw_generics7.py`): whole-file declaration search (no window),
  map-values/keySet/entrySet 2-arg typing, stream/computeIfAbsent decl shapes.
- Manual verifications this session: 12 ambiguous null/lambda call sites resolved
  by reading the exact `invoke*` descriptor from bytecode (`a((ME.a)null)`,
  `a("auction", (Integer)null)`, BiConsumer casts from invokedynamic sites);
  `az.java` `!x == null` precedence bug; `ne$1<S>` type-parameter restoration
  (anonymous-class-in-generic-method that CFR flattened into a named class);
  restored three nested enums CFR dropped entirely (dm$a, aq$a, aq$b with their
  displayName fields and LC.translate toString bodies, verified by javap).

## 4. Remaining 113 failing files (categorized)

| Category | Count | Fixable? |
|---|---|---|
| raw-generics stragglers (streams, ternary chains, cross-file locals) | ~22 | yes, needs pass-8 with inter-file type resolution |
| cannot-find-symbol leftovers (aFw.contains, amC.bya, aro.cZh, arx.getX, ajH/amC Optional locals) | ~12 | yes, mostly more raw/Optional retyping |
| ctor-arity + dup-ctor + wrong-type-args | ~9 | yes, case-by-case against bytecode |
| invalid method references (amd, arg, B) + Vector3dc + conditional | ~8 | yes |
| me.friwi.jcefmaven natives | 3 | BLOCKED (unpublished natives jar) |
| net.badlion.odin / odinwrapper-0.1.2 | 4 | BLOCKED (private artifact) |
| net.optifine.* (Config, ConnectedTextures, CustomItems, RandomEntities, GuiOtherSettingsOF, HttpPipeline*, PlayerConfigurations, VboRegion, aRw, aRz, bms, bgg) | ~14 | BLOCKED (OptiFine M5 installer-only) |
| enum-extension bytecode artifacts (awR/awS/awT extend enum awQ; Types) | 4 | NOT source-fixable (obfuscator-generated; bytecode fallback) |
| IEntityRenderer access, asZ private, misc | ~7 | mostly yes |

Full per-file map: `reconstructed/java-client/target-linux/build-report-linux.json`.

## 5. Test suites

All five suites green (unchanged from session 2's fix of exec bits + installs):
grpc 61, native-core 58, launcher 195 (+8 skipped), renderer 136 (+12 skipped),
e2e 13 = **463 pass / 0 fail / 20 skipped**. Latest run: /tmp/suite-out/results-s3.json
(copied to download/ as test-suites-s3.json).

## 6. How to continue from a fresh sandbox

```
git clone https://github.com/ZaminMC/WingClient && cd WingClient && git checkout integration
# build:   python3 tools/fixers/build_full.py
# iterate: run tools/fixers/fix_*.py against reconstructed/java-client/target-linux/javac.log, rebuild, repeat
# next targets: pass-8 for the 22 stream/ternary raw-generics; the 12 cannot-find Optional retypes
```

Decrypted reference archives live in `analysis/out/client/` (committed).
Known-unobtainable external deps are listed in `third-party/libs/README.md`.
