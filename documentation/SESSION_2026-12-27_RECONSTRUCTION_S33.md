# Java source reconstruction — session 33 report (2026-12-27)

## Headline

335 → **304 failing files** (−31), errors 548 → **470** (−78), clean 6,029 → **6,060** of 6,364.
Workspace was fully recycled again (`/home/z/work` wiped). Recovery per recipe: re-clone from
origin/integration (token), Temurin 21 tarball to `/home/z/work/jdk-debs/extracted` (build script
path updated), libs restored from `third-party/libs/` (50 jars). Baseline reproduced **exactly**
(335/6029) before any edit — recovery recipe is stable.

## Root causes found & fixed this session

1. **Bare type-variable classes (Vineflower genericity drop, continuation of S31 family)**:
   `class aGK extends TypeAdapter<T>` compiled "by accident" — made real generics:
   aGK/aGY/aHa `<T>` (cures aGJ/aGX/aGZ create()), Dh/DA `<T>` + IC `<V>` (Function impls,
   cures Dg/Dz/IB), SU/TF `<V>` (Ui impls, cures ST/Tr).
2. **Raw collections → Object[]**: Qw `ArrayList` → `ArrayList<Float>`; Uq `List` →
   `List<String>` (from `mc.UX.l`); ri `ImmutableMap.<String,gN>builder()`; Ly `Object var4`
   → `T var4` (imference V); FC field relaxed to `Pair<zt, Ab>` (jar field is erased Pair —
   staged `? extends Ab<?>` was Vineflower over-clever).
3. **THE mc-package shadow rule (session's big insight)**: `net.badlion.a.mc` is a real staged
   class. For files in `package net.badlion.a`, ANY qualified `mc.X` reference resolves to the
   **class** `net.badlion.a.mc` first ("cannot find symbol: class adm, location: class mc").
   In S32 I "fixed" the bR chain by qualifying `mc.adm` etc. — those sites never compiled;
   they were still in the 335 failing set. Real fix: **single-type imports**
   (`import mc.adm;` …) + simple names in code. Applied to 15 files (bA/bG/bH/bI/bJ/bL/bS/
   bT/bU/bV/ch/cv/aQq/aPj/aX). Verified by probe: standalone javac resolves mc.adm fine; only
   same-package-`mc`-class context breaks.
   - Same family inside `package mc`: axu's inherited `private static Logger a` shadows
     `mc.a` enum for inherited-scoped simple/qualified refs → **static import**
     `import static mc.a.o;` in axe/ayl (bytecode truth: `getstatic a.o`).
   - `azo`: field `g` (`List<azp>`) shadowed class `mc.g` (OS enum, `g.a() → g$a` with
     a/b/c/d) → qualified `mc.g.a()`/`mc.g.a.d`.
   - `cN`: same-package `net.badlion.a.gg` shadowed `mc.gg` (has a()/b()) → `import mc.gg;`.
4. **Names-generator bug**: the s999* case-collision helper files (`AmyNames`, `AuhNames`, …)
   contained generated `static int cX() { return a.X.a(); }` accessors calling `.a()` on enum
   constants that have no method → stripped the 8 bad accessors (no callers; `ra()/rb()/rc()`
   constant accessors kept — those are the used ones).
5. **this$0 in extracted anonymous classes**: `ayf$a$1`/`ayf$c$1` used `this.this$1.this$0`
   (synthetic outer-outer ref invisible across compilation units) → replaced with the
   captured `this.val$this$0` (semantically identical, 4 sites).
6. **Dropped-logic restores from jar bytecode**:
   - `adQ.d(Comparable)`: Vineflower collapsed a full dotted-version comparator to
     `return this.get();` — rebuilt the entire split/parseInt/max/loop body from bytecode.
   - `bgm$a.deserialize`: `new bgm(var5)` ambiguous between `(Collection<d>)` and
     `(List<bgm>)` overloads → cast to `(Collection<bgm.d>)` per jar `invokespecial
     bgm.<init>(Collection)`.
   - `CO/CR`: `Ah.e(co).a(Jm)` returns `gM`; bytecode `checkcast zu` → restored `(zu)` cast.
   - `CE.rH`: CA's inner accessors were hoisted to outer CA by staging (`CA.a(CA)`,
     `CA.b(CA)` statics) but CE called `CA.a.a(...)` → fixed to `CA.a(this.abm), CA.b(this.abm)`.
   - `K.b(bct)`: local slot typed `Class<bbi>` but `bbz` assigned; jar hierarchy is
     `bbi extends bbz` (not the reverse) → retyped `Class<bbz>` + swapped condition.
   - `lZ`: `zV.n` has BOTH `n(Collection)→zV` and `n(List)→void` overloads in the jar;
     `qW()` (List) bound to the void one → cast to `(Collection<zV.a>)` per jar bytecode.
7. **Missing imports**: `java.util.List` (asU/jd/yI/ahz), `java.util.LinkedList` (ava).

## Verification method

Per-site: extract class from dat zip (default-pkg vs net/badlion/a vs clientcommon — three
possible homes), `javap -p -c` for the exact method truth, patch staged, full rebuild via
`scripts/build_full.py` (javac 21, -source 8). Build numbers: 335 → 327 (generics) → 323 → 315
(mc-shadow imports) → 311 → 305 → final.

## Not finished (S34 entry points)

- ~305 files left; top remaining families: cannot-find-symbol long tail (~215: `variable a` ×6,
  `this$0` more, HttpPipelineRequest, PlayerConfigurationReceiver, render, jy ×2), bad-operand +
  (×8), for-each type (×7), invalid method reference (×6), Object[]→String[] (×6),
  String→int (×5), void→zV (×4: more zV.n List/Collection overload picks likely),
  bnp→GameProfile (×3), recursive ctor (×3), axS (×3), a(bfk) (×3), a(Object[]) (×3).
- bgm.java:149 "cannot access IModelState" — forge/model class missing from classpath; needs
  stub decision.
- aPT afV puzzle from S32 still unexplained (works staged; jar mechanism unclear).
- 16 relocated-jar entries with bare default-pkg refs (ASM verbatim fallback) unchanged.

## Cumulative

S23 → S33: 1,408 → 305 failing (−1,103), errors 2,564 → 471, clean 4,725 → 6,059 of 6,364.
