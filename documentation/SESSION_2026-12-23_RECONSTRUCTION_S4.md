# Java source reconstruction — session 4 report (2026-12-23)

## Environment recycle recovery (the persistence plan's first real test)

The sandbox recycled between sessions and `/home/z/work` was wiped. Recovery from GitHub alone:

1. `git clone -b integration` → HEAD `3fcdab06` (exactly where session 3 ended), tree clean.
2. JDK: fresh sandbox had only the JRE → downloaded Temurin 21.0.13.1 tarball to
   `/home/z/work/jdk/jdk-21.0.13.1+2`, pointed all fixers at it (made paths portable, `a902caf2`).
3. `build_full.py` now uses `third-party/libs` from the repo (portable classpath).
4. Both remotes re-added; everything below pushed to **ZaminMC/WingClient** and
   **RatioClient/RatioClient** `integration`, ending at `7a1bef41`.

**Important correction:** session 3's "6,169 clean / 113 failing" was a STALE log — the final
fixer edits were never rebuilt. The fresh-clone rebuild of the same sources gave the honest
**6,197 / 85**. All subsequent numbers are from full rebuilds.

## Build progress this session

| Batch | Commit | Clean / Failing |
|---|---|---|
| Fresh baseline (honest) | 8935cd0d | 6,197 / 85 |
| javax.annotation stubs (Nonnull/Nullable) + 7 dropped synthetic fields (this$0, outer refs, switch-map VS/VR) | 9980a78c | 6,207 / 75 |
| Pass-7 whole-file retyping sweep | ec6148ed | 6,209 / 73 |
| Delegating ctors from bytecode (j.b/aB.a/yO.a/Qa.a/aMb.a), amy.b dup-ctor, widen asZ.a/CA.a, drop bogus type args (dd/ff/YO/zV), Up/mR toArray | cbab2d16 | 6,222 / 60 |
| Obfuscator-renamed interface impls restored as explicit bridges (12 classes: compareTo/apply/test/accept/getType/ab/aBl/dQ/N/setTarget/get/getTarget) | e4507624 | 6,228 / 54 |
| Corrected bridge return types from bytecode signatures | 238ed63c | 6,231 / 51 |
| Ambiguity trio casts (aga k(Wr), ahV a(ahU)×2, afR a(ahX)) + PX Class.cast + FN diamond Ah + YO Entry sort + Mw/n c/zV/aKa/yM/zu/bF retypes | 7a1bef41 | **6,242 / 40** |

Net this session: **+45 clean sources (6,197 → 6,242), failures 85 → 40.** All fixes bytecode-verified
via `javap` disassembly of the decrypted archives before editing.

## The remaining 40, categorized

| Category | Count | Status |
|---|---|---|
| jcefmaven natives (me.friwi.jcefmaven) | 3 | BLOCKED — unpublished natives jar |
| net.badlion.odin / odinwrapper-0.1.2 (+settings.AudioDeviceList) | 5 | BLOCKED — private artifact |
| OptiFine M5 refs (config/util/reflect/shaders + Config, ConnectedTextures, CustomItems, RandomEntities, GuiOtherSettingsOF, HttpPipeline×2, PlayerConfigurations, VboRegion, aRw, aRz, bms, bgg) | ~14 | BLOCKED — installer-only distribution |
| net.minecraftforge pipeline (bgg shares) | 1 | BLOCKED |
| Enum-extension bytecode (awR/awS/awT extend enum awQ; Types) | 4 | NOT source-fixable (obfuscator artifact; documented bytecode-fallback) |
| IEntityRenderer access | 1 | likely fixable (visibility) |
| zE `db.ja.a` int-dereference (resolution puzzle: minimal repro against archive compiles fine; staged-source interaction unresolved) | 1 | needs deeper javac-resolution trace |
| gj for-each over enum-typed local; aDm stream collect; Ze ctor; pk rewriteCache generics; remaining cannot-finds | ~11 | fixable with more passes |

## Test suites

First re-run on the fresh clone showed 4/5 suites failing with exit 127 — the re-clone lost
exec bits on `node_modules/.bin` shims (renderer survived). After restoring bits:
grpc 61, native-core 58, launcher 195 (+8 skipped), renderer 136 (+12 skipped), e2e 13 =
**463 pass / 0 fail / 20 skipped**. `tools/run_suites.py` now self-heals the exec bits at
start, so fresh clones cannot regress this way (commit `2e01b472`).

## How to continue from a fresh sandbox

```
git clone -b integration https://github.com/ZaminMC/WingClient && cd WingClient
# JDK 21 needed (Temurin tarball fine); point tools/fixers/*.py JAVAC/JAVAP at it if not system-installed
python3 tools/fixers/build_full.py        # baseline: 6,242 clean / 40 failing
# iterate: fix against reconstructed/java-client/target-linux/javac.log, rebuild, commit, push both remotes
# next targets: the ~11 fixable stragglers above; zE resolution trace; IEntityRenderer visibility
```

Fixers are idempotent and in `tools/fixers/` (passes 1-7 + ctor/ambiguity/switchmap/visibility/cannot_find/operands).
Decrypted reference archives: `analysis/out/client/`. Known-unobtainable deps: `third-party/libs/README.md`.
