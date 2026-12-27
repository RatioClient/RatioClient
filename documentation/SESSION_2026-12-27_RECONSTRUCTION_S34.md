# Java source reconstruction — session 34 report (2026-12-27)

## Headline

304 → **259 failing files** (−45), errors 470 → **~390**, clean 6,060 → **6,106** of 6,364.
Workspace survived between turns this time (no recycle recovery needed).

## Root causes found & fixed this session

1. **Extracted-anonymous-class missing captured fields** (the val$ family): lt$2
   (GameProfile[] val$agameprofile), bfd$1 (float[] val$afloat), bmi$1 (int[][] val$aint),
   ek$4 (GenericFutureListener[] val$futureListeners) — extraction dropped the private-final
   field declarations while keeping the ctor assignments; re-added with types from ctor params.
2. **My S33 Names-generator purge was 2/8 wrong**: agf/agf$a and aio/aio$a wrapped enums DO have
   `public int a()` (jar-verified) — restored ca/cb/cc(/cd/ce/cf) accessors from S32 git
   (callers: bjh). The other 6 (amy/auh/…) wrapped enums have no a() — stayed deleted; the one
   live caller ave.java:1933 needs `AuhNames.cb()` = constant `a.b` (auh$a = EnumArt-like enum;
   `.equals()` comparison) — added `static a cb() { return a.b; }`.
3. **Missing hoisted accessors** (jar has, staged lost): `ayf.b(ayf)→nb` (field s getter;
   cures ayf$a$1/ayf$c$1 via this.val$this$0), `bfk.a(bfk)→ave` (field h getter; cures bfk$4),
   `bnp.a(bnp)→MinecraftSessionService` (field d getter; cures bnp$3 GameProfile family),
   `auG.e(auG)→LinkedList` retyped `LinkedList<auV>` (cures auU for-each).
4. **Raw constructor kill-switch (NEW insight)**: `new IB(a, b, c)` WITHOUT `<>` on a generic
   class disables ALL type inference — parameters go raw (`Object`), method refs die. The AZ
   color-picker `new IB(this.color.bqX(), aCN.c.values(), this.color::a)` failed ONLY for the
   missing diamond: `new IB<>(...)` fixed it. Watch for this pattern elsewhere.
5. **The cq.c constant-vs-nested-class collision (deepest find)**: obfuscated `mc.cq`
   (EnumFacing) has constant `c` (SOUTH) AND nested class `cq$c` (Plane). Source refs to
   `cq.c.a` (Plane.HORIZONTAL) can't bind: (a) qualified `cq.c` in expression → constant wins;
   (b) `cq$c` is classfile syntax, not source; (c) inside package mc the qualifier `mc` binds
   to class `mc.mc` (!!) which exists IN the relocated jar (root cause of S33's "location:
   class mc" errors in mc-package files); (d) single-type `import mc.cq.c;` LOSES to inherited
   fields in expression scope (JLS 6.5.2 — inheritance before imports for expressions).
   SOLUTION that compiles: a synthetic helper class in the same package using a
   **static import** (`import static mc.cq.c.a;` — static-import resolves the qualifier as a
   TYPE (JLS 7.5.4), immune to both shadows) exposing `a()`/`b()`. Created `s05844/cqPlaneHelper.java`;
   ahv's 4 plane loops route through it. This static-import trick is THE tool for the 1,212
   same-name collisions (below) whenever a constant/field shadows a needed MC type.
6. **Same-name class shadows between net.badlion.a and mc (the 1,212 list)**: the obfuscator
   produced 1,212 names existing in BOTH packages. Inside `package net.badlion.a` files,
   same-package classes beat `import mc.*` (wildcard) — so MC types used via wildcard silently
   bind to the wrong class. Fixes this session: bR interface (b(adm,bfr,cj,int) — its missing
   mc.adm/mc.bfr/mc.cj imports broke ALL bR implementors: bG/bH/bJ…), bM (mc.adf), aRx (mc.jy).
   RULE: for any file with an `mc.X cannot be converted to net.badlion.a.X` (or reverse) error,
   add the single-type import on the file whose declaration must bind to MC — single-type
   imports DO beat same-package types (unlike wildcards).
   Related cleanup: bI's S33 imports `mc.XH/awE/awP` were wrong (those are net.badlion.a
   same-package classes) — removed.
7. **K.java Class<bbz> re-fix**: S33's `Class<bbz> var1` was still type-unsafe (`bbi.class` is
   `Class<bbi>`; `Class<bbz>` can't hold it regardless of hierarchy). Correct form per usage
   (Mx.a/b take `Class<?>`): `Class<? extends bbz>`.
8. **Typing batch (Vineflower raw-declaration drops)**: awv `List<String>` (from Vq.dT),
   dI/ed `ArrayList<gn>`, aza `ArrayList<ayY>` ×2, afo `HashSet<String>`, et/aMY/Launch/aaR/asD
   `ArrayList<String>`/`HashSet<String>` (6× Object[]→String[]), axY/ayk/ayl
   `HashMap<String,axS>` (3× computeIfAbsent lambda Object), Gh String var3/var1 (acv.BOLD +
   var — bytecode: StringBuilder.append(String)), awz `String var7`, D `String var3`,
   avv `String var14`, alc `String var23/24/25` (var21 stays WY: bytecode append(Object)),
   aah `List var15` + `List<VD> var4`, Im `List var6`, atg `Entry<Integer, atg.c>`,
   ys `Class<?>` (bytecode: ldc yf/yc into r(Class) then checkcast yc — wildcard, not Class<yf>),
   Az ctor delegation `this(var1, var2, (String[])null)` per jar (3-arg tail was dropped).
9. **Stub additions (odin)**: AudioDevice.getDeviceName() + isDefaultDevice() (both jar-verified
   via aza/ayY REF_invokeVirtual); net.minecraftforge.client.model.IModelState/ITransformation
   (empty interfaces — only needed so javac can load mc.bor's hierarchy for bgm; Badlion 1.8.9
   never actually runs Forge).
10. **zV.n overload trap (3rd wave)**: wD/nr `.n(this.c(this.Rk))` + lX `.n(this.qW())` — cast
    to `(java.util.Collection<zV.a>)` per jar (n(Collection)→zV vs n(List)→void).

## Not finished (S35 entry points)

- ~259 files left. Top remaining: cannot-find tail (~178: variable a ×6/g ×4, this$0 ×4,
  method d(c) ×3, c(Vector3dc) ×3, getName ×3, HttpPipelineRequest/PlayerConfigurationReceiver/
  render class refs), method-ref ×5 (ayY isDefaultDevice stub was compiled AFTER build1 —
  recheck), ImmutableMap ×3 (y.java builder needs `<String,b>`/`<String,int[]>` diamonds),
  override-family ×3, bgm ambiguous ×2 (IModelState stub landed after build1 — recheck),
  Ay→IH ×2, a(ll) ×2, a(YC) ×2, b(ll) ×2, lambda-return ×2, unexpected-type ×2, a(bfk) may be
  stale (bfk accessor added). bI/bJ/bL/bM/bR fixes landed after build1 — need verification.
- The 1,212 same-name shadow list is saved in this doc — the "single-type import on the
  misbinding side" recipe applies to any remaining `mc.X ↔ net.badlion.a.X` mismatch.
- cqPlaneHelper static-import trick generalizes to any constant-vs-nested-class collision.

## Cumulative

S23 → S34: 1,408 → 259 failing (−1,149), clean 4,725 → 6,106 of 6,364.
