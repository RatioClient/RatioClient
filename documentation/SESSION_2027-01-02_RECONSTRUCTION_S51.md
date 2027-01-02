# Session 51 — OptiFine reflection boundary closed: the vanilla client jar returns to the runtime classpath and the banner reads OF VER: M5

The one reconstruction-scoped follow-up left by S50 is resolved. The S50 run
stopped matching the recorded original at one banner field — the original
prints `OF VER: M5`, the reconstruction printed it empty behind a caught
`NoClassDefFoundError: bnk` in `Launch.recordOptifineVersion`. Root cause and
fix below; the rerun reproduces the entire S50 marker profile plus the
missing field, and the committed Phase 4 runner gained three reproducibility
fixes discovered on the way (REPO resolution, logLocation, LD_LIBRARY_PATH).

## Root cause

`Launch.recordOptifineVersion` (dat truth, `Launch.java:242`) runs
`Class.forName("Config", false, cl).getField("OF_RELEASE")` and reads the
static `String`. `OF_RELEASE` is a compile-time `ConstantValue`, so the read
works without initializing `Config` — but `getField` calls
`getDeclaredFields0`, which resolves every declared field's type eagerly, and
verification of `Config` resolves its constraint set (empirically:
`checkGlError` requires `fa` assignable to `eu`). The OptiFine jar's root
`Config` therefore needs the vanilla 1.8.9 root-name world: field types
`avh`/`ave`/`bna`, method-signature types `bnk`/`eu`/`fa`/`axu`.

The original runtime provides that world: the recorded `BLClient.json`
downloads the vanilla client (`downloads.client`, sha1
`3870888a6c3d349d3771a3e9d16c9bf5e076b908`, 8,461,484 bytes — the same sha1
INVENTORY.md records as byte-identical to the 2,507 non-stub `BLClient.jar`
classes) and places it on the launch classpath ahead of the OptiFine jar.
The S50 run omitted that entry: the relocated jar replaced the vanilla jar
for the client's `mc/*` compiled world, nothing carried the root names, and
the walk died on the first unresolvable name (`bnk`), caught and printed by
the truth-faithful catch, leaving `OPTIFINE_VERSION` empty.

Diagnosis path (probe tooling in the session notes): a minimal probe
reproduced the exact `NoClassDefFoundError: bnk` stack in the S50 classpath;
iterating empty root-name stubs (`bnk` → `eu` → `fa` → `axu`) exposed the
walk order and then a `VerifyError` (empty stubs cannot satisfy the
`fa`-is-a-`eu` verifier constraint), which ruled out a synthetic bridge and
pointed at real bytecode; `BLClient.json` then supplied the provenance for
the authentic artifact.

## Fix

1. **The vanilla client jar rejoins the runtime classpath**
   (`test/runtime_launch_linux.sh`): inserted between the relocated jar and
   the OptiFine jar. The runtime copy (`work/libs/minecraft-client-1.8.9.jar`)
   is the pristine Mojang artifact re-packaged without META-INF
   (signature + manifest stripped, 5,594 entries, sha1
   `1aa8ba435acdf3ca45b388077dc27a851d67b455`): the original runtime-jar
   shape is unsigned with no MANIFEST (`BLClient-merged.jar` and the 4.5.12
   `client.jar` both carry none), and the signed vanilla jar would trip the
   default-package signer check against the unsigned OptiFine jar's
   `Config` (`SecurityException: class "bnk"'s signer information does not
   match` — reproduced before the strip). The reconstructed jar and the
   relocated jar precede the vanilla jar, so their launch-infrastructure
   entries (`net.minecraft.client.main.Main` et al.) keep precedence exactly
   as in the original order.

2. **Runner reproducibility fixes** (three gaps between the S50 executed
   command and the committed script):
   - `REPO` resolved one level short (`test/` → repo root needs three ups);
     as committed, the runner could not find the packaged jar at all.
   - `-DlogLocation=$GAME/logs` added: the packaged `log4j2.xml` appenders
     write under `${sys:logLocation}`; without the property the S50-era
     ad-hoc command's definition was missing and the launch hung in
     `Launch.<clinit>` behind log4j appender errors.
   - `NATIVES_DIR` exported on `LD_LIBRARY_PATH`: `libawt_xawt.so` resolves
     its `libXtst.so.6` dependency through the system loader, not
     `-Djava.library.path`.

## Verification

- Full launch on Temurin 11.0.33 + Xvfb + Mesa with the fixed runner
  (`verification/runtime-launch-linux-jdk11-ofix.log`, 2,300 lines): every
  S50 marker count identical (`OF LOADED`, module opens, banner
  `v4.5.12-PRODUCTION` / MC 1.8 / 1280x720, WRAPPER_PRE_INIT ×2, WRAPPER
  INIT ×2, `Badlion Client INIT`, `Loading BLC START`), plus the new
  `OF VERSION: M5` line and `OF VER: M5` in the banner. Normalized diff
  against the S50 log: only the removed `NoClassDefFoundError: bnk` block,
  the randomized offline username (`Player289` → `Player586`) and heap-debug
  values. The `badlion_electron` native boundary is unchanged
  (`Loading BLC END` / watch service / `WRAPPER_POST_INIT` still beyond it,
  103 `Catching` events identical).
- `SmokeLoad` re-run on the updated classpath (packaged jar first, relocated
  jar, vanilla jar, all libraries): **7,570/7,570, exit 0** — no client class
  resolves differently with the vanilla root world present.
- No source or packaging changes: the compile census (6,381/6,381) and the
  packaged jar (21,420,428 bytes, S50) stand.

## Files

- `reconstructed/java-client/test/runtime_launch_linux.sh` — vanilla jar
  entry + provenance comment, REPO fix, `-DlogLocation`, `LD_LIBRARY_PATH`.
- `verification/COMPARISON.md` — OptiFine item moved to resolved (S51) with
  the mechanism; marker table gains the `OF VER` row; reproduction section
  documents the vanilla copy, logLocation and LD_LIBRARY_PATH.
- `verification/runtime-launch-linux-jdk11-ofix.log` — the rerun evidence.
- `reconstructed/java-client/BUILD.md` — runtime classpath section (five
  entries in order, vanilla jar provenance sha1s) + SmokeLoad re-verification.
- `README.md` — status line updated.

## Next

Unchanged from S50: the compatibility-native milestone (a Linux
`badlion_electron` surface, 149 JNI methods) is the single blocker between
the current boundary and window creation — Wing-phase new code needing an
explicit scope decision. Phase 4 launcher-domain runtime comparison (Electron
side) and gRPC live-network validation remain blocked on external endpoints.
