# Java source reconstruction — session 29 report (2026-12-27)

## Headline

403 → **380 failing files**, 671 → **612 errors** (−23 files, −59 errors). Workspace
survived the recycle (S28 tree `ed618d4b8` intact, JDK in place) — no recovery
needed; baseline reproduced exactly (403/671/5,957 clean) before edits.

## Families cured this session

### 1. `mc.adm` qualified-use hijack (48 files, 60 refs) — extends the S28 `mc/mc.class` finding
Files importing `mc.*` get the patched top-level class `mc` in scope, whose name
shadows the **package** `mc`. Their existing `import mc.adm;` line resolves fine
(it goes through the package), but any **code-level** `mc.adm` binds to
"member adm of class mc" → cannot find symbol. Probe-verified cure: use the
simple name `adm` (the import already provides it). Script:
`scripts/s29_fix_adm.py`.

### 2. Missing-field-declaration family (13 classes)
Vineflower dropped the last `private final String[] aXX;` declaration in 13
small formatter/animator classes (QA/QB/PV/QN/Qq/Qx/RB/QJ/QR/QT/aeY…) while
keeping ctor assignments and uses. All 13 field types **jar-verified via javap**
(12 × String[], 1 × Object[]), then restored (`scripts/s29_fix_fields.py`).
Two siblings (PZ/Ur) inherited theirs from abstract `Up`, which had lost both
`final String[] aLc/aHe` — restored non-final because jar subclasses `putfield`
them in their own ctors (bytecode-legal, javac-illegal on final super fields;
provenance comment in Up).

### 3. javac-21 erasure-overload family (the session's main discovery)
The jar was compiled with **javac 8**, which accepts generic overload pairs that
differ only by the type-parameter bound's erasure:

| class | member | descriptor |
|---|---|---|
| biv<T extends pk> | `boolean b(T)` | `b(Lpk;)Z` |
| bjl<T extends pr> | `float b(T)` | `b(Lpr;)F` |
| biv | `abstract jy a(T)` | `a(Lpk;)Ljy;` |
| bjl | `boolean a(T)` | `a(Lpr;)Z` |

Different erased descriptors → coexist in bytecode. **javac 21 resolves the
override by generic signature instead and rejects them** ("return type float is
not compatible with boolean"), so the decompiled hierarchy cannot compile as
written. Cure, per subclass (bjl, bln, big, bjg):
- switch the `extends` to the **raw** supertype (provenance comment carries the
  jar Signature attribute, e.g. `Lbjl<Lbet;>;`);
- raw loses abstract implementation, so add the **jar-verified bridge**: bln,
  big, bjg each gained `protected jy a(pk v) { return this.a((X)v); }` — the
  jar contains exactly these bridge pairs (javac-8 emitted them for the same
  reason).
- bjl: Vineflower's invented name `aV(T)` restored to jar `a(T)`.
- bln `canRenderName` tail: `return super.a(bet2);` was a Vineflower
  hallucination — jar bytecode returns `iconst_1` (plain `return true;`).

### 4. `bgr.b` expression-context shadow round 2 (bjf/bjg/bkc + eB holder)
`bgr.b.f` / `b.f` sites in renderers fail three ways at once: qualified `bgr.b`
binds to bgr's own `public static float b`; simple `b` binds the inherited
`biv.b` (the `biu` field); simple `f` binds inherited `public float f`. A
static import also loses (shadowed by inherited fields). Cure: **`eB` holder
class** (s06291) that imports the nested type and re-exports constants
`eB.f`/`eB.g`; callers rewired. (eB itself must use the single-type import —
its own qualified `bgr.b.f` gets hijacked too.)

### 5. biu / aqw / jn singles
- biu: recursive renderer-lookup `this.a(var1.getSuperclass())` needed a
  `(Class<? extends pk>)` cast (jar dispatches the erased `a(Class)`); crash-report
  `c.a(DDD)` was shadowed by biu's **local variable** `c var15` → `cHelper`
  bridge class (s06291, same import-static recipe as fHelper/bHelper).
- aqw: `end()`/`jp()` locals declared `Map<Object,…>` against the
  jar-verified field `Map<String, Map<String, aqx>> bOA`; retyped and dropped
  the now-obsolete `(Iterable<String>)` casts.
- jn: raw `List`/`Object` locals typed to `List<aCU>` per the jar generic
  signature, fixing lambda `removeIf` inference and a for-each.

## Numbers

- Session: 403 → 380 failing (−23), 671 → 612 errors (−59). Clean ≈ 5,981.
- Cumulative S23→S29: 1,408 → 380.
- Remaining census: 223 cannot-find-symbol, 152 incompatible-types, 11 override,
  8 `+`-operand, 8 for-each, 8 `a(iu)`, 5 `a(ML)`.

## Playbook additions

1. **javac-8 erasure-overload pairs**: when a subclass member differs from an
   inherited one only by type-parameter-bound erasure (`(Lpr;)F` vs `(Lpk;)Z`),
   javac 21 will reject the decompiled source. Recipe: raw `extends` + add the
   bridge methods the jar actually contains (`jy a(pk) { return this.a((X)v); }`).
2. **Qualified-name vs import-name asymmetry**: an `import mc.X;` line still
   resolves through the package even when the code-level `mc.X` is hijacked by
   the patched top-level class `mc` — always prefer the simple name in files
   that already carry the single-type import.
3. **Shadow triple-play** (qualified field, inherited field, inherited simple
   name all block one enum reference): holder class re-exporting the constants
   is the terminal recipe (eB).

## Remaining work (S30)

- aQM/bG/bgm/PP/pJ/ahv/YD/aax top-error files (4 each, mixed
  override/cannot-find shapes — likely more erasure-overload and shadow
  variants).
- 152 incompatible-types tail; 223 cannot-find tail; `a(iu)` ×8, `a(ML)` ×5.
- Estimated ~5–8 more sessions to zero.
