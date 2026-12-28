# Java source reconstruction — session 38 report (2026-12-28)

## Headline

203 → **169 failing files** (−34), errors 271 → **~230**, clean 6,171 → **6,205** of 6,374.
Sandbox was recycled again between S37 and this session; full recovery (re-clone @ S37 head
`0cb9dfef6`, Temurin 21, 50 libs) — **baseline reproduced exactly (203/6,171/271)** before edits.
Note: sessions S35–S37 were run by other conversation instances (docs exist in repo); this
session is "S38".

## Fixes this session (all jar/bin-bytecode-verified)

1. **AioEnumNames dedup**: S34's restored ca/cf block duplicated cd/ce/cf that S35-37 had
   re-added — deleted the second (identical) block.
2. **cqAxisHelper (S37's broken fix redone)**: `mc.cq.a.X` qualified refs die inside
   `package mc` because the qualifier `mc` binds to class `mc.mc` (exists in relocated jar).
   Correct form = static imports (`import static mc.cq.a.a;` …) + simple names in bodies;
   return types use simple `cq.a` (type position, unambiguous). Compiles clean with caller
   bgo$1. This mirrors S34's cqPlaneHelper recipe — THE tool for nested-class-vs-constant
   collisions AND for the mc.mc shadow.
3. **GyNames/GzNames bad accessors** (`a.b.a()` on plain enums with no `int a()` — javap
   `mc.gy$a`/`mc.gz$a` have none, no callers): stripped int-accessors, kept ra/rb/rc.
4. **g$c (render g) hoisted accessors**: jar has `static String d(g$c)` = `return var0.name`
   (staged only had e) — restored d(); full jar static set is a/set-a,b/set-b,c,d,e,f.
5. **OdinNative stub extended** (jar-verified descriptors from azd bytecode):
   `UpdateProximityData(LongBuffer)→void`, `UpdatePosition(long,float,float,float)→boolean`.
6. **zs switch-map**: CFR emitted `net.badlion.clientcommon.mods.render.values()` (no such
   class) — real forms are `dq.values()` and `aY.values()` (jar only references dq/aY).
7. **bet (mc.bet, EntityPlayer-like) nameClear**: dat-bet lacks getNameClear but BIN-bet has
   the field + ctor logic: `nameClear=null → nameClear=profile.getName() → if non-empty
   nameClear=nx.a(...)` plus ctor calls CapeUtils.downloadCape(this) +
   PlayerConfigurations.getPlayerConfiguration(this). Restored per bin bytecode verbatim
   (staged `return this.getName();` was a decompiler artifact — mc.bet has no getName).
8. **jJ cosmetics slider**: `zN<zN<?>>` → `zN<aCU>` (T=aCU: lambda calls aCU.getName(),
   helper a(aCU,boolean), var2 from buK() stream).
9. **vP.a**: jar vP$a has 5 hoisted statics (a→file get, a(a,bool)→Nd set, a(a,Vg)→itemStack
   set, b→QE get, c→Nd get) — all restored; class made `static` (no this$0 in jar → static
   nested in origin).
10. **afT.bcD / bP.cIC**: extracted-ctor fields never declared (`byte[] bcD`, `Type[] cIC`)
    — declared per ctor param types.
11. **A.eR()** (biome colors): `static Logger eR() { return LOGGER; }` per jar.
12. **aQm/aQr**: qualified `mc.jy` refs (mc-class shadow) → `import mc.jy;` + simple names.
13. **Lp bridge ctor**: CFR mangled `net.badlion.a.Xv$a` → `Xv.a` (source-syntax nested
    classes use dots).
14. **aul.l()**: staged aul is the ANames-stringified variant (k:String); added
    `public a l() { return k==null ? ANames.vEnum() : ANames.chFromName(k); }` — jar truth
    is raw `mc.a k` field + `l(){return k;}`; kept names-wave shape for consistency with
    aQa/wn callers (lName()/b0()).
15. **cy.java**: `List<InputStreamReader> var3` → `List<java.io.Reader>` (list holds both
    StringReader and InputStreamReader — jar bytecode).
16. **aPb**: `Pair.<Xk, Integer>of(new aQt(...), ...)` witness (aQt implements Xk, invariance).
17. **aQG.ang()**: jar declares `List<UP> ang()` yet cXD is `Function<pk,UI>` and UI does NOT
    extend UP (checked bin + dat; method sets differ, return-type conflicts on a/b/f make
    `UI extends UP` uncompilable). Resolved with the raw-Function trick:
    `return (List<UP>)Lists.transform(this.fj.j, (Function<Object,Object>)cXD);`
    (jar bytecode pushes the field raw — matches unchecked source).
18. **abh**: 14 raw `Optional` → `Optional<abh.a>` (jar `fn(String)→Optional<abh$a>`); fixes
    `abh.a::aqu` method-ref (float aqu) + `orElseGet(this::aqu)`.
19. **nW**: `new EN()` → `new EN<>()` (raw ctor kills cx<String> inference for `this::aK`).
20. **nb**: `new EB(...)` → `new EB<>(...)` (same raw-ctor kill for `Yv::getName`).
21. **akw.G()** (mc.akw): `static Map G(){return g;}` restored (staged lacked it; note the
    OTHER akw = net.badlion.a.akw dragon class — different class, both exist).
22. **Sf.Uf()**: `static Integer[] Uf(){return Ud();}` per jar (hoisted accessor).
23. **hv ep-bridge removed**: jar's `public void a(ep)` is the compiler bridge
    (`checkcast fj → a(fj)`); deleted from staged so javac regenerates it (fixes name clash
    `a(fj) vs a(ep)` same-erasure).
24. **awv**: dropped redundant `import mc.a;` (collides with `import mc.auh.a;`).
25. **oZ/oU**: `new IH(...)` → `new IH<>(...)` (raw-ctor kill again — `f()` returns T).
26. **ll (mc.ll)**: hoisted `static List a(ll){return h;}` + `static MinecraftServer b(ll)
    {return f;}` restored.
27. **bdb (mc.bdb)**: hoisted `static Set a(bdb){return c;}`, `static Set b(bdb){return d;}`,
    `static ave c(bdb){return I;}` restored.

## Open items (S39 entry points)

- g.b.a(...) call in r.java/t.java (s05542/s05544): staged g$b lacks the static this the
  caller expects — jar g$b is an entry holder with fields key/pattern/useRegex/
  containsMatching/caseSensitive/action; inspect `static` members of jar g$b and the exact
  r.java bytecode (maybe `g.b` here is a FIELD of type g$b, not the class).
- bot$2 `bot.a(bot)` missing hoisted accessor (mc.bot); XM `XK.a(...)` arity; ff→gg ×2;
  Map<String,aqk> ×2; Object[]→a[] ×2; float deref ×2; unexpected type ×2; lambda-return ×2;
  non-static type var K ×1; plus ~56 cannot-find singles.
- The raw-ctor diamond trap is now PROVEN 3× (AZ/nW/nb/oZ/oU/IH/EB/EN) — sweep all remaining
  `new <Uppercase>(...)` on generic classes in failing files first.
- AioEnumNames/AufNames-style accessor audit: before restoring accessors, diff against the
  CURRENT file to avoid the S34/S38 duplicate-block repeat.

## Numbers

- Baseline (recovery, = S37 final): 203 failing / 271 errors.
- Build2 mid-session: 177 failing / 224 errors.
- Final: **169 failing / 6,205 clean** (−34 files this session). Cumulative S23→S38:
  1,408 → 169 (−88%).

## Playbook additions

1. **Static-import helper class** is the general cure for BOTH the `mc.mc` class shadow
   (qualified refs in package mc) and constant-vs-nested-class collisions.
2. **Raw-constructor diamond trap**: `new Generic(...)` without `<>` poisons inference for
   every argument (method refs, lambdas) — FIRST thing to check on invalid-method-ref errors.
3. **Bin zip = patched MC truth** (bet nameClear etc.); dat zip = unpatched default-pkg MC +
   badlion classes; relocated jar = mc.* relocated MC. Cross-check all three when a staged
   member is missing — the right variant is whichever archive contains the caller's pool refs.
4. **Hoisted static accessors** (`static T X(Y)`) are dropped by decompilers per-class; for
   every `cannot find symbol: method X(Y)` where X is single-lowercase and receiver is
   `this$0`/outer, javap the outer's INNER class in the jar and restore the accessor.
