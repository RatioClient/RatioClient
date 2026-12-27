# Java source reconstruction — session 35 report (2026-12-27)

## Headline

259 → **229 failing files**, 393 → **328 errors** (−30 files, −65 errors). Fifth
sandbox recycle (README table now carries the S31–S34 rows that had gone
unrecorded while the sandbox churned). Recovery was zero-loss: fetch + reset to
S34's pushed `5cb42b79a`, JDK 21 re-download, symlink — baseline reproduced
exactly (259/393/6,106) before any edit.

## Families cleared this session

### 1. raw-Object lambda-deref family (×31 → 0, waves 1a+1b, −16 files)
Vineflower emitted raw collections/Optional/locals, so lambda params typed as
Object failed on member access. Every element type came from jar-verified
signatures (javap on the real getter):
- pJ `List<aBK>` (Wrapper.getBacServers), aeF `ArrayList<adW>`, MG
  `List<Runnable>` (mS field), OK `List<String>` (dE.hg Map value), c
  `ArrayList<aCU>`, Ml `List<Mq>` (a(Mj)), sA/uv `Vector3dc` locals (UP.bU
  returns Vector3dc; +joml Vector3dc imports), aiY
  `Optional<Pair<String,UUID>>` (bq.mz), aer `ArrayList<aeA>`/`ArrayList<adW>`,
  amd `List<amb>` (bwT field, both sites), atR `List<VH>` (VF.acT), mn
  `ArrayList<axS>` (feeds Dg<axS> inference), cy `List<InputStreamReader>`
  (+cast cleanup), adW `List<adZ>` (aeq.a), auq `JsonElement` (JsonObject.get),
  yE `ArrayList<azb>`, a `List<aCU>` (aCX.bsd), bs `List<Xy>`, bgv `bgy`
  (afh.stateMapper field type).

### 2. variable-family cannot-find (×38 → ~8, wave 2, −15 files)
- **cq.a collision (S27 rewrite was wrong twice)**: constant `a` (DOWN) shadows
  nested class `cq$a` (Axis), AND the real Axis constants are a/b/c (x/y/z),
  not A/B/C. New synthetic `cqAxisHelper` (s06055) using **static imports**
  (`import static mc.cq.a.values/a/b/c`) — type-context resolution is immune to
  both the constant shadow and the mc/mc.class package shadow (extends S34's
  cqPlaneHelper pattern). bgo$1 routed through it; cc.java got direct static
  imports (cross-package: static imports reach nested types where the
  package-private helper can't).
- **azo**: `import static mc.g.a` + bare `a()/a.d/a.c` — mc/mc.class shadows the
  `mc` prefix even inside package mc (S34 finding confirmed for source files).
- **S28 aVolume rename sync**: bfk `this.h.t.a` ×2 and aQc `this.cWq.a` getter/
  setter were missed when avh's field was renamed — synced to `aVolume`.
- **bfn**: `b.c` → `bgr.b.c` — field `b` (jy) shadowed the enum-constant ref;
  jar bytecode `bgr$b.c`.
- **Field-decl omissions restored from jar**: g.cBV (`final String[]`),
  bN.cdk (`MutableInt[]`)/cdl (`int[]`), bO.cdm (`bF[]`), FileFilter-a
  cCc/baP (`String[]` ×2).
- **bhnANames**: missing constant `d` added (jar bhn$a has a/b/c/d).
- **ANames extended** (+rEnum, +eEnum); ayr `a.k/a.m`, ayu `a.r/a.j/a.h`,
  azk `a.e` (TextFormatting constants) routed through ANames — azk's local
  Logger `a` shadowed mc.a (S33 family).
- **aPs**: `bdeANames.valueOf(...)` was a hallucinated generator form — jar
  bytecode invokes `VJ$b.valueOf`; fixed.
- Misc: yc lambda var `ye2` → `n2` (decompiler loop-var bug), c.java switchmap
  `b.b` → `b.bR`, bqs GL15 → GL31 (`GL_COPY_READ/WRITE_BUFFER` live in GL31,
  verified against the lwjgl 2.9.4 jar), aec `ArrayList<aed>`, aja
  `List<aRh.a>`, g.java bogus `e(c)` accessor removed (jar g$c has no action
  field; only g$b does).

### 3. bgm ctor-ambiguity (wave 3a)
bot.java `List<bgm>` (bnb.getAllBlockDefinitions) and aH.java
`ArrayList<bgm.d>` (jar invokes the `bgm(Collection)` overload; var2
accumulates bgm.d) — typed from jar signatures, resolving the
Collection-vs-List overload match.

## Playbook additions

1. **cqAxisHelper pattern (generalized cqPlaneHelper)**: for constant-vs-
   nested-class name collisions, a synthetic sibling using static imports
   resolves every reference through type context — immune to both shadow
   kinds. Cross-package callers use direct static imports instead.
2. **Rename-sync audit**: when renaming a field for shadow reasons (S28
   aVolume), grep ALL call sites in OTHER files for the old bare name —
   bfk/aQc were still emitting `t.a`/`cWq.a`.
3. **GL constant class map**: LWJGL 2.9.4 GL_COPY_* live in GL31, not GL15;
   decompiler guesses of the owning GL class are unreliable — verify against
   the jar before quoting.
4. **Raw-Object deref typing ladder**: prefer typing the upstream collection
   from the getter's jar signature; only cast inside the lambda when the
   collection isn't a local.

## Numbers

- Session: 259 → 229 failing (−30), 393 → 328 errors (−65). Clean: 6,137 (96.4%).
- Remaining census (approx): ~110 cannot-find (variable tail + method a() tails),
  ~73 incompatible-types, ~51 no-suitable-method, ~23 does-not-override, ~14
  cannot-be-applied, ~8 ctor-arity, small tails (name-clash hv/acZ, ambiguous
  bgm done, HttpPipeline net.optifine.http — that package is NOT in the dat zip
  and must come from the optifine sources or stubs, aKz `(Iterable<char>)`
  impossible cast, AE recursive ctor + K-in-static-context).
- Cumulative S23→S35: 1,408 → 229.

## Remaining work (S36)

- HttpPipeline family (s06278/79): net.optifine.http.HttpPipelineRequest /
  HttpResponse / HttpPipelineConnection are referenced but not staged and not
  in the dat zip — locate in the optifine reference sources or stage minimal
  stubs mirroring usage.
- does-not-override ×23 (f.a Iterator.next, aPT Ws.afZ, acZ acY.serialize(Date)
  + name clash, ...) — S26 bridge-name recipe applies.
- no-suitable ×51 + cannot-be-applied ×14 (Pq Pk<T>.b, Pw Pv.a, XM XK.a, bmf
  overloads, bmh a() pair).
- incompatible ×73 (zx Multimap<String,qd>, eu eu→JsonElement, aD cq→a, atg
  Comparable, nW AE ctor inference, ag/Qh/Qd/DE inference, y.java
  ImmutableList diamond).
- hv name-clash pair (a(ep) vs a(fj) same erasure vs ff), awv import-name
  clash (a), AioEnumNames dup cd/ce (S34 restore was over-eager), ambiguous bgm
  done; remaining "reference to bgm is ambiguous" none.
- Estimated ~5–8 sessions to clean.
