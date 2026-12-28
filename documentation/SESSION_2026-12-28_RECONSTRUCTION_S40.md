# Java source reconstruction — session 40 report (2026-12-28)

## Headline

152 → **130 failing files** (−22, zero regressions), clean 6,222 → **6,245** of 6,375.
Session theme: systematic sweep with a scripted accessor diff, plus two NEW root-cause
discoveries that unblocked a whole class of files.

## New tooling: accessor sweep (`scripts/s40_accessor_sweep.py`)

Parses the PC-dump javap ZIPs (dat + bin, `-p -c -v -l`) and diffs the static-method sets
of the jar truth against the staged sources for every currently-failing file. Output:
`scripts/s40_missing_accessors.json` — 60 missing statics across 15 files identified
mechanically (S39 fixed 7 such accessors by hand; this script finds the rest).

## ROOT CAUSE 1: the classpath jar colliders (fixed via pruned dat zip)

The full dat zip on the classpath carries `net/badlion/**` classfiles (6,625 entries) that
DUPLICATE every class we compile from source — and shadow them in two lethal ways:

1. **Qualified names from inside `net.badlion.a`**: `mc.jy` binds to `nba.mc` (the crash-report
   class in the jar) → `.jy` not found. The class only exists in the jar; removing it fixes
   all qualified references.
2. **Package-member simple names**: single-type imports (`import mc.jy;`) lose to JAR package
   members but WIN over source package members (Q3 probe). So the same source file compiled
   differently depending on which copy javac saw.

Fix: `analysis/work/mc-relocated-dat/BLClient-dat-pruned.zip` — the dat zip with `net/badlion/**`
stripped (default-pkg + resources only, 1.24 MB). `scripts/build_full.py` classpath updated.
All 6,625 nba classes compile from source; the jar copies were pure poison.

## ROOT CAUSE 2: inherited nested types shadow package members (aul/hr case)

`mc.aul extends mc.auq` — auq has nested `auq$a` (click-action enum). Inside aul, the simple
name `a` resolved to the INHERITED `auq$a` instead of package member `mc.a` (the scoreboard
visibility enum that `l()` must return). JLS: inherited member types shadow package members;
but a **single-type import shadows inherited types**. Fix: `import mc.a;` in aul. Then
`hr.java`'s `var1.l().b()` also healed (it needed `mc.a.b()`).

## Fixes this session (22 files, all verified by full build)

- **Raw-type receiver family** (Vineflower casts like `((EI)new EI(...))` erase generic
  members; drop cast + add diamond): oZ (`new EI<>(...)`), nW (2 sites), mn, ayI (`EI<?>`),
  ayJ (`new IB<>`), rM (`new EN<>()`), ys (wildard Class cast `(Class<yc>)(Class<?>)var2`).
- **auo/ANames channel**: inside package `mc`, `mc.X` binds to class `mc.mc` (S39 lesson
  generalized) — routed all enum uses through the `ANames` helper (aByInt/chFromName/bInt/
  chName), made ANames members `public` (aQa cross-package access).
- **Pm**: dat has BOTH `a(int,Float)` (real glUniform body) and `d(int,Object)` (synthetic
  bridge); staged had only `d`. Restored `a(int,Float)`.
- **Ni**: `new Ni.a(null)` was a Vineflower synthetic-outer artifact — truth ctor is no-arg.
- **cN**: single-type `import mc.ff;` (Hypixel packet interface `mc.ff<T extends ep>`, not
  nba.ff Event) per dat `cN$a extends SimpleChannelInboundHandler<ff<?>>`.
- **ad**: back to `import mc.jy;` + simple `jy` (works once jar colliders gone).
- **Raw collections typed**: amd (`List<amb>`), ayb (`HashMap<String,ayg>`, `List<ayf>`),
  aPa (`List<zx>`), mm (`ArrayList<zu>`), Launch (`ArrayList<String>`), Im (`List<String>`),
  anx (dropped bogus `(anA)` cast, typed `ArrayList<Point>`).
- **TC**: `var1 = (V)this.aKn;` (dat field is Object; bytecode checkcasts).
- **PlayerConfigurationReceiver stub** compiled into stub-classes (was missing since S37 —
  import fix alone was insufficient because the .class never existed).
- **CefAppBuilder stub**: `getCefSettings()` now returns `org.cef.CefSettings` (fields
  `windowless_rendering_enabled`/`cache_path` resolve; jcef-api.jar verified).
- **ayv**: `(Enum[])` cast → `(T[])` in `getEnumConstants` lambdas.

## Playbook additions

1. **Never keep source-duplicated classes on the classpath jar.** When a relocated/pruned
   split exists, strip everything the source tree provides. The jar copies shadow both
   qualified names and imports, in inconsistent directions.
2. **Shadow priority for simple type names** (empirically verified): single-type import >
   inherited nested type > same-package source member > jar package member > wildcard import.
   The two "package member wins" lessons from S33-S39 were actually JAR-member effects.
3. **`((X)new X<>()...)` raw casts from Vineflower are always suspect** — on raw receivers,
   generic fluent chains erase to the LEFT bound and later members vanish. Diamond fix.
4. **Vineflower artifacts to recognize on sight**: synthetic-null ctor args (`new A.a(null)`
   = outer-this), `(Enum[])` casts inside `Function<T,T[]>`, duplicated `d()`/`a()` when one
   is a javac bridge.
5. **Single-file probes with `-implicit:none` lie** whenever the file needs source siblings —
   they resolve the missing classes from the classpath jar (raw/collided). Only full builds
   judge multi-dependency files; probes are valid for 1-2-file islands.

## Not finished (S41 entry points)

- Cq:76 fluent chain (`Ce().P(true).a(Jm).aa(F).nx()`): all members exist in dat
  (gM.P/aa/a(Jm), gH.nx, hierarchy Ah→zu→gH→gM) but the staged chain fails to type — needs a
  full-build probe with the whole hierarchy (single-file probes impossible: AO pulls Ay, Jm...).
- ~54 cannot-find singles: Dw aH(int), ll a(Exception,String), bgv putAll, MP Iterator import,
  v a(d,String), aQG cy + Function<pk,UI> raw, PlayerConfigurations stub signatures (renderPlayerItems/
  getPlayerItemsUrl arg mismatch), aat/abs private-ctor artifacts, bho$1/2 a(bho) accessors...
- The 60-entry accessor JSON still has unfixed entries (Ni.Qj, aBr, anx, ayI/ayJ hoisted sets
  beyond what the raw-cast fixes cleared).
- S40 sweep family 'Object cannot be converted to X' ×9 (auQ, avl, aPH, adz, xa, lU, azo...) —
  mostly raw-return methods needing type checks against dat.

## Numbers

- Baseline (S39 final): 152 failing / 174 error lines.
- Final (this session): **130 failing / 6,245 clean** (169 error lines).
- Cumulative S23→S40: 1,408 → 130 (−90.8%).
