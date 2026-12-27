# Java source reconstruction — session 32 report (2026-12-27)

## Headline

361 → **335 failing files**, 565 → **548 errors** (−26 files, −17 errors), clean 6,003 → **6,029**.
Token received mid-session; S31 commit pushed (`16d5b24d2..3feadf33f`). All S32 work pushed at
session close. Method of the session: **javap-the-jar truth for every override/conversion site**
(`scripts/s32_override_diff.py` pattern: jar methods vs staged, then reconcile).

## Root causes found

1. **Vineflower bridge-method collapse (largest family, ~35 files)**: the obfuscator kept BOTH
   the renamed interface impl (`ajH`, `eU`, `jv`, `bFJ`, `d`, `e`, `h`, `c/d`, `a(Integer,Object)`,
   `ab(Quaternionf)`) AND its compiler bridge (`next()`, `computeNext()`, `get(int)`, `get()`,
   `deserialize()`, `serialize()`, `b(Object,Object)`, `E()`, `setTarget()`). Vineflower emitted
   only the renamed one → "does not override abstract method X". Fixes: restore the bridge
   (delegating to the renamed body), or rename back when the interface kept the English name.
   Cases: Xr.next, cY.computeNext, aOH$a.get(int), aLE/aLH.get, acZ.d+serialize, adc.serialize(acf),
   bgm$c$a.deserialize, agE.a/b/c→b(Integer,Object), ahO.a/b→E(cv), aM channelRead0, cN.a
   channelRead0, ek$1-3/ll$1-3 b() bridges, ne.rK() (delegates rN), aQu.ajt() (delegates bJH),
   Z.a/bW/bX o()/n() Xg impls, acJ/akN/amj/c FileVisitor pre/postVisitDirectory bridges,
   aJO.getResult retyped aJO.a, Ms/NC/ND from S31 follow-through.
2. **Same-package shadowing on default-pkg MC types (dual-package family, ~15 files)**: staged
   `net.badlion.a` files reference `adm/bfr/cj/alz/jy/dn/bfd/pq/wn` which bind to same-package
   Badlion classes, but the supertype chain (bR→mc.bhu, mc.amy, mc.bnp$a, mc.akw, mc.bff,
   mc.bho, mc.beb, mc.bni) declares them as **mc.*** (relocated). Fixes: qualify `mc.` in the
   override/ctor signature: bH/bG/bA/bI/bJ/bT/bU/bV/bS/bL/bda/ch/cv/aX/aQq/aPj/aQu/aNC/aLE.
3. **OdinEventCallback stub was too strict**: real odin library's callback has a concrete
   `onEvent(Object)`; our stub declared it abstract, breaking azj (and every subclass) though the
   jar's azj overrides nothing. Fixed the stub (concrete empty onEvent) + recompiled stub-classes.
4. **Wrong-class staging**: s05465/cY.java holds `clientcommon.mods.render.cY` (Function impl)
   while the failing net.badlion.a.cY is the AbstractIterator at s03781 — same name, different
   classes, both legitimately staged (the sNNNNN staging keeps both; errors were on the right
   file, just confirmed identity before editing).
5. **cl.newObject**: Netty Recycler's abstract is `newObject(Handle)`; staged had renamed `a(Handle)`.

## Not finished (S33 entry points)

- aPT: added `afV(){m();}` — jar aPT has NO afV yet satisfies jar Wr (which declares abstract
  afV). Something in the jar's aPQ/axu chain supplies it that our staged chain doesn't; the
  staged fix is self-consistent but the jar mechanism is unexplained — worth one look.
- Remaining families (~335 files): cannot-find-symbol long tail (~200: `method a()` ×15,
  `variable a/o` ×10, `class List/LinkedList` ×7, JOML `c(Vector3dc)` ×3, `getDeviceName` ×3),
  generic-inference cluster (Dg/Dz/IB Function<T,String>, ST/Tr Ui<V>, Qw Float[], Uq String[],
  FC Pair capture, K Class<bbz>), TypeAdapter factories (aGJ/aGX/aGZ/aHa chain), CE CA.a→int,
  CO/CR gM→zu, Ly inference V.
- Relocated jar: 16 packaged entries still carry bare default-pkg refs (ASM verbatim fallback).

## Cumulative

S23 → S32: 1,408 → 335 failing (−1,073), errors 2,564 → 548, clean 4,725 → 6,029 of 6,364.
