# Java source reconstruction — session 5 report (2026-12-23)

## Result: 6,277 clean / 5 failing (from 6,242/40 at session start)

| Batch | Commit | Clean / Failing |
|---|---|---|
| Session start (verified baseline) | 4b1a9fc1 | 6,242 / 40 |
| zE shadowing solved + parent-interface bridges (XH.M, ahs.aBm, nw.b(nc), nw.compareTo) + vo$1 Guava apply + 10 retypes (gj/nc/zV/pk/Ze/aDm/afU/PX/FN/YO) | d171db7a | 6,248 / 34 |
| **Stub round 1**: 49 third-party API stubs (optifine/jcefmaven/odin/forge-pipeline) from call-site usage + mc.bhd bytecode | ae1a4926 | 6,261 / 21 |
| **Stub round 2**: 8 optifine-internal classes (ConnectedProperties, CustomItemProperties, RandomEntityProperties, PlayerConfiguration, VboRange, TooltipManager, HttpPipelineConnection, TooltipProviderOptions); OdinEventCallback as abstract class (bytecode-true); AudioDevice nested; pk NBT-array + shadow fixes | 047e9081 | 6,263 / 19 |
| **Stub round 3**: BlockDir (18 constants), RandomEntity, HttpRequest/Response, TooltipProviderOF; optifine LinkedList upgrade; stub package fixes (VboRange→render, Tooltip*→gui, PlayerConfiguration→player); IRandomEntity/RandomTileEntity + default-pkg od/os/m stubs | ac5bb4b9, 994a2f19 | **6,277 / 5** |
| pk crash-block attempt (reverted — see below) | 5f1f09c9 | 6,277 / 5 (final) |

**Net this session: +35 clean sources (6,242 → 6,277), failures 40 → 5.** All commits pushed to both
remotes (ZaminMC/WingClient, RatioClient/RatioClient, branch `integration`), HEAD `5f1f09c9`.

## Key findings this session

1. **zE mystery solved by bisection**: `zu` (zE's ancestor) has a `protected int Wf` field that
   shadows the `Wf` interface inside every `zu` subclass — `Wf.a.POSITION` parsed as `int.a`.
   Fixed by qualifying to `net.badlion.a.Wf.a`. Same pattern exists elsewhere in mc-package files.
2. **Parent-interface bridges**: session-4's bridge pass missed methods declared on *parent*
   interfaces (XH needed `M(int,int,int)` from `Xk`, not just Xx's own methods; nw needed `b(nc)`
   and `compareTo(nt)`; ahs needed `aBm()`). Rule: when an impl fails, check the FULL interface
   hierarchy, then read the bridge's delegation target from bytecode.
3. **The 27 "blocked" files were unblocked by stubs**: writing minimal same-package stubs for the
   unobtainable APIs (49 + 15 more classes across 3 rounds) fixed 17 files outright. Stub member
   signatures were derived from actual staged call sites (grep) plus javap of referencing classes
   (mc.bhd → IEntityRenderer shape). Stub packages must match the importer's package exactly
   (net.optifine.render/gui/player subpackages).
4. **pk crash-block trap (time-boxed, reverted)**: pk's crash-report blocks use classes `b`/`c`/`e`
   shadowed by pk's own `int b`, `int c` fields. ANY edit to those blocks — even pure
   qualification like `mc.b var71 = mc.b.a(...)` — cascades ~56 same-package resolution errors into
   bjh/avh/zw/wn (61-fail regression, reproduced twice, reverted twice). pk needs a fresh
   dedicated approach next session: likely re-decompile mc.pk with a different CFR config and
   diff, or move the crash blocks into helper methods in a separate file.

## The remaining 5, categorized

| File | Error | Status |
|---|---|---|
| s03509/awR, s03510/awS, s03511/awT | `cannot inherit from final awQ` | NOT source-fixable (obfuscator-generated enum-extension bytecode; documented since session 3) |
| s05560/c.java | `cannot inherit from final Types` | NOT source-fixable (same family) |
| s06228/pk.java | crash-block b/c/e shadowing (4 error sites) | Fixable, but needs the dedicated pk approach (see finding 4) — every quick edit regresses other files |

## Test suites

Re-run at session end: grpc 61, native-core 58, launcher 195 (+8 skipped), renderer 136 (+12
skipped), e2e 13 = **463 pass / 0 fail / 20 skipped** (test-suites-s5.json).

## How to continue from a fresh sandbox

```
git clone -b integration https://github.com/ZaminMC/WingClient && cd WingClient
# JDK 21 (Temurin tarball OK); fixer JAVAC/JAVAP paths may need repointing (see tools/fixers/)
python3 tools/fixers/build_full.py        # expected: 6,277 clean / 5 failing
python3 tools/run_suites.py --out results.json   # expected: 463/0/20
```

Next targets, in order: (1) pk crash blocks via re-decompile/diff or helper-file extraction —
verify no cascade by full rebuild; (2) awR/awS/awT/Types enum-extension: consider a bytecode-fallback
compilation path (compile the 4 classes from class files instead of sources) to reach 100%; the stub
generators in `tools/fixers/gen_thirdparty_stubs*.py` are idempotent and can be extended if new
optifine/odin members surface.
