# Java source reconstruction — session 28 report (2026-12-27)

## Headline

438 → **403 failing files**, 734 → **671 errors** (−35 files, −63 errors). Fourth
sandbox recycle (recovery via the S24 runbook, zero data loss: public clone +
Adoptium JDK 21 → baseline reproduced 438/734/5,922 clean before any edit).

## The session's discovery: the `mc/mc.class` name hijack

The deepest root cause found so far: the Badlion-patched dat jar contains a
**top-level class `mc/mc.class`** — a class literally named `mc` *inside* package
`mc`. JLS qualified-name resolution binds `mc.f` / `mc.b` / `mc.cq` to members of
that class **before** considering the package. This is why "FQN" fixes that worked
elsewhere (S26–S27) failed here, and why probes inside package `mc` itself still
mis-resolved.

Cures layered by context:

| Context | Cure |
|---|---|
| No same-named local member | `import static mc.f.a;` + simple name (probe-verified) |
| Class declares its own `a` methods (shadows static import) | **bridge helper class** (`fHelper`/`bHelper` in s06290) that import-statics internally and exports differently-named statics (`fa`, `ba`) |
| Same-package file needing the nested type | simple name (`cq.c` → `cq`) |

## Field/member-shadow families cleared (the session's bulk)

All are descendants of the same JLS shadow rules; each cured with the matching recipe:

- **avh.a** (GameSettings.Options): upgraded staged enum to the bin-jar version —
  118 constants including all OptiFine names (LAGOMETER..SMART_ANIMATIONS); the
  s99995 `avhANames` stub deleted (Vineflower had invented the name; jar bin's
  `GuiOtherSettingsOF` references the named constants, dat's does not).
  Also renamed avh's `public float a` field → `aVolume` (shadowed the nested enum
  in every external reference; 171 cascade errors).
- **bgr.b** (11 files), **auh.a** (7 files), **ant.a** (axd): nested-enum-vs-field
  shadows → nested-type single import + simple-name refs; axd routed a static
  parse call through `new ant.a().a(var1)` instance access (jar: invokestatic).
- **access$NNN with `this` instead of the parameter** (afR/aCd/aak): decompiler
  bug in synthetic accessors; `this` → `var0`.
- **gz**: Vineflower-invented `constA()`/`constB()` statics removed (jar dispatches
  `getstatic gz$a.a` directly); call site in aO rewired with nested-type import.
- **auo.i()**: bare `a.b(var1)` was `invokestatic mc/a.b(String)` hijacked by the
  class's own Map field `a` → FQN `mc.a.b(...)` (here FQN works: `mc.a` has no
  field-shaped clash on the left segment).
- **avw/aze/axe** (`mc.f` statics + `mc.a.o`): static-import / helper-bridge /
  FQN respectively.
- **bhc**: crash-report `mc.b.a(Throwable,String)` → `bHelper.ba` bridge +
  recursive generic `a()` superclass cast.
- **kj**: 4 package-private synthetic accessors restored from jar bodies
  (`a(kj,int)→al`, `a(kj,String)→aF`, `b(kj)→Cy`, `a(kj)→BX`); raw-list lambda
  got an explicit `aCU` cast (jar: `aCU.bru()`).
- **ctor null-tail family (22 sites, 19 files)**: Vineflower emitted the javac
  synthetic outer-ref as a trailing `null` in inner-class allocations
  (`new Gc.a(null)`, `new aat.a(s1, s2, null)`) — dropped via
  `tools/fixers/s28_fix_nulltail.py`. Plus: nx/nv 1-arg ctors restored
  (`this(var1, true)` / `this(var1, false)`), render-u capture ctor restored.
- **avhANames → avh.a**: global rename (74 refs, 11 files) — the class never
  existed in any jar; it was the decompiler's name for nested enum `avh$a`.
- **dead synthetic `cq$1.java` removed**: zero external references (javac
  regenerates switch tables); its `cq.c.PA/PB` refs were Vineflower inventions
  (jar: `cq$c.a/b`; `PA`/`PB` appear nowhere in any decompile).

## Numbers

- Session: 438 → 403 failing (−35), 734 → 671 errors (−63). Clean: ~5,960 (93.6%).
- Cumulative S23→S28: 1,408 → 403.
- Remaining census: 273 cannot-find-symbol, 156 incompatible-types, then small
  families (override 10, `+` operands 8, for-each 8, `a(iu)` 8, `a(ML)` 5).

## Playbook additions

1. **`mc/mc.class` hijack**: qualified names starting `mc.` bind to the patched
   top-level class first. Recipe order: (a) static import of the member,
   (b) bridge helper class if the caller's own members shadow the import,
   (c) simple names in-package.
2. **enum-constant vs nested-type shadow** (`cq.c`): when an outer enum constant
   has the same name as a nested enum, source-level reference to the nested type
   is impossible in qualified form; check whether the referencing synthetic class
   is dead (switchmap with no users) and delete it rather than fight the resolver.
3. **`avhANames`-style invented classes**: cross-check any `*Names` class against
   both jars (`unzip -l`); the s99995 family is a compatibility-stub graveyard —
   entries become deletable once the real nested type is restored.

## Remaining work (S29)

- bI/aQM/bgm/bln/biu/jn/aqw/PP/pJ top-error files (4–5 errors each, mixed
  incompatible/cannot-find shapes; several look like more override-return and
  namesake-binding families).
- 156 incompatible-types tail; 273 cannot-find tail.
- Estimated ~6–9 more sessions at the current pace.
