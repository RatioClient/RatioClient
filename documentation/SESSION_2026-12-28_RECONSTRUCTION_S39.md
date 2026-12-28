# Java source reconstruction — session 39 report (2026-12-28)

## Headline

169 → **152 failing files** (−17), clean 6,205 → **6,222** of 6,374. Session theme: the
Windows-PC dump (release `ghidra-dump`, 870 MB) was ingested and immediately started
paying for itself in ground-truth lookups.

## PC dump ingestion & verification (LIMITATIONS progress)

The Windows run-book executed by the separate PC-side agent produced
`WingClientPC-Dump-20261228-0617.zip` (869.8 MB, 466 files), attached to release
`ghidra-dump`. Verified in this session:

1. **dat/bin byte-identity**: the dump's `artifacts/decrypted/BLClient-1.8.9.decrypted.zip`
   is SHA-256-identical to our `analysis/out/client` copy (`184b4f53…`, 10,618,743 bytes).
   Windows-side decryption confirmed correct; no re-derivation needed.
2. **PRODUCTION4 jar anatomy** (`artifacts/client/PRODUCTION4/1.8.9/BLClient.jar`,
   9,198 class entries): **6,429 entries are hollow stubs** (10–48 bytes: CAFEBABE magic +
   garbage — the entire cause of the Windows run's 6,691 javap "failures"; not a JDK
   problem, not corruption). **2,769 classes have real bytecode**, of which **1,966 are
   not in dat** (default-pkg MC classes predominantly: `a`, `aa`, `aaa`, `aac`, `aad`…).
   Every dat class path exists in PRODUCTION4 but with different bytes — dat is the
   runtime-decrypted payload; PRODUCTION4 is the stripped distribution shell.
3. **PRODUCTION4 real classes extracted** to `/tmp/p4real` (1,966 .class) and used as a
   third javap ground truth this session (e.g. `bgr`, `bfn` bytecode).
4. **odinwrapper hash mismatch** (from run FAILURE-REPORT): `odinwrapper-0.1.2.jar` on
   assets.badlion.net is 8,475 bytes / SHA-1 `30f11b83…` while BLClient.json pins
   7,909 / SHA-1 `2e9ac341…` — server-side artifact changed post-release. Recorded;
   affects Odin native wrapper provenance only.
5. Ghidra exports for the four native modules (launcher.node 25,132 fns,
   badlion_electron 26,394, badlion_js 18,015, freetype-jni 1,430 — all 100% decompiled)
   + 6,571 endpoint rows + 54 pinned downloads are on disk under
   `/home/z/my-project/pcrun/dump/` (out of repo, per LIMITATIONS "artifacts stay out of
   the source tree").

## Fixes this session (all jar-verified; 17 files cleared)

1. **g$b (render g) setters**: dat javap showed `a(g$b,g$a)`, `a(g$b,String)`,
   `b(g$b,String)` hoisted statics missing; restored (fixes r.java/t.java `g.b.a(...)`).
2. **bot.a(bot)**: `static Map a(bot){return g;}` per dat bytecode (fixes bot$2).
3. **XK.a(XK,File)**: static bridge to private `m(File)` per dat (fixes XM).
4. **cN$a**: staged raw `SimpleChannelInboundHandler<ff>` → `<ff<?>>` per dat signature
   (`b(ctx, ff<?>)` + bridge channelRead0(ctx,Object)).
5. **aqu**: inner maps `Map<Object,aqk>` → `Map<String,aqk>` (field is
   `Map<String, Map<String,aqk>>`).
6. **aLB/ayi**: raw `ArrayList` → `ArrayList<aLB.a>` / `ArrayList<awd.a>` before
   `toArray(new X[0])`.
7. **bfn float-deref family** (`bgr.b.c` deref of static float field): root-caused as the
   **triple shadow** — (i) field `b` (jy texture) shadows enum simple name; (ii) in expr
   positions javac resolves `bgr.b` to the FIELD `b` (float) over the nested enum; (iii)
   `mc.`-qualified names bind to class `mc.mc`. Resolution: route through the
   **BgrNames helper** (`BgrNames.c()`). Also swapped the wrong `BgrNamesB.cc()` int call
   for the enum constant. `mc.bgr` itself was already on the relocated-jar classpath —
   an earlier staged copy was reverted (and the `bfr$1/bfr$2` files accidentally deleted
   in the process were restored from git — no loss).
8. **dt$b.g(b)**: `static dt.c g(b){return mB;}` per dat (fixes dv.java).
9. **aas$a accessors**: `static String a(a)` (get value) + `a(a,String)` (set) per dat.
10. **Ly$a accessors**: `static Callable a(a<?>)`, `a(a<?>,Object)→set`,
    `a(a<?>,Throwable)→setException` per dat (fixes LA.java).
11. **PlayerConfigurations**: added missing `net.optifine.player.PlayerConfigurationReceiver`
    import (stub exists since S37).
12. **ahA**: CFR-mangled bridge `net.badlion.a.ahA$a[]` → simple `ahA.a[]`.
13. **J.java**: `mc.cq` (shadow) → `import mc.cq;` + simple name.
14. **f.java (mousestrokes)**: bare `DotType` → `MouseStrokes.DotType`.
15. **ED.java**: switchmap size `Kd.values()` → `Kd.a.values()` (Kd is an interface;
    PRESS/RELEASE/DRAG live in nested enum Kd$a — confirmed via ED bytecode
    values() targets {EC$d, Kd$a, Xv$a, Ah$a}).
16. **zx.java**: missing `import java.util.Map` for the `((Map)var1)` cast.
17. **auo.java**: `a var2 = mc.a.b(var1)` failed because instance field `a` (Map)
    shadows the enum type name in a static method (reproduced in a minimal T.java:
    "non-static variable a cannot be referenced from a static context"). Fixed with
    `mc.a` qualified type + `mc.a.b(...)` call (field shadow applies to simple names only).

## Playbook additions (the shadow catalog, consolidated)

1. **Shadow catalog for obfuscated-name resolution** (this session completed the set):
   - `mc.mc` class shadows package `mc` in **qualified names** (both type & expr positions).
   - Instance/static **fields** shadow **simple type names** in *static methods*
     (non-static reference error), but **qualified** `mc.a` bypasses.
   - In **expression** positions, a **field** beats a nested class of the same name
     (`bgr.b` → float field, never the enum).
   - Single-type imports resolve against the real package (bypass lexical shadows) but
     lose to same-package members and field shadows in expr positions.
   - The universal escape hatches, in order: (1) helper class in another package doing
     the import (BgrNames pattern), (2) static imports of constants, (3) fully-qualified
     type positions, (4) javap the jar truth before guessing.
2. **PRODUCTION4 dump usage**: for any `cannot find symbol class X` where X is a
   default-pkg MC class, check `/tmp/p4real` first (1,966 real classes incl. bgr$*),
   then dat javap zips, then bin. Never stage a class that already exists on the
   relocated-jar classpath — check `javap -cp <relocated jar> mc.<X>` first.
3. **Switchmap size expression**: when a synthetic `$SwitchMap` uses `Interface.values()`,
    the real enum is almost always the nested `Interface$a` — verify against the class's
    own bytecode values() targets.
4. **Stale `target-linux/classes` poisons single-file probes** (returns old resolution
   decisions). `rm -rf classes` before trusting probe/verify mismatches; or always
   rebuild clean.

## Open items (S40 entry points)

- Remaining 152 failing files: ~56 cannot-find singles (PlayerConfigurationReceiver
  verified-fixed but re-verify), Object→X conversions ×9, `Object[] cannot be converted
  to a[]` ×3, `ff does not take parameters` ×2 (ff.java raw uses), unexpected-type ×2,
  lambda-return ×2, conditional-type ×2, `a(bho)` ×2, `Object cannot be converted to a`
  ×1 (aah:265), `Class<d> cannot be converted to Class<? extends b>` (a.java:60 —
  staged-generic signature mismatch), `non-static type variable K` (AE.java:12),
  `eu cannot be converted to JsonElement` (eu:150), `c cannot be converted to boq`
  (bgd:63), `incomparable types mc.auh.a and mc.wn.a` (aQ:137).
- The **1,966 PRODUCTION4-real classes** deserve a systematic pass: diff their member
  sets against the staged tree's default-pkg classes to find silently-missing classes
  (like bgr would have been) and hoisted-accessor gaps (this session's pattern: 7 of 17
  fixes were missing hoisted statics — a scripted sweep `javap -p` vs staged members
  would find the rest mechanically).
- Native endpoints/Ghidra data remain unexploited for Java-side reconstruction; only
  useful for native LIMITATIONS items later.

## Numbers

- Baseline (recovery, = S38 final): 169 failing / 207 error lines.
- Build2 (mid-session): 160 failing.
- Build3 (final, clean classes dir): **152 failing / 6,222 clean**.
- Cumulative S23→S39: 1,408 → 152 (−89.2%).
