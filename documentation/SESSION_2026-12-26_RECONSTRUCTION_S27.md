# Java source reconstruction — session 27 report (2026-12-26)

## Headline

573 → **438 failing files**, 954 → **734 errors** (−135 files, −220 errors). Fourth
sandbox recycle; recovery was zero-loss again (runbook from S24 worked verbatim:
public clone + Adoptium JDK 21 + symlink to the hardcoded build path; baseline
573/954/5,747 reproduced exactly before any edits).

## Recovery (4th recycle, ~5 min)

1. `git clone` (full), checkout `integration`, git identity Abasing.
2. Adoptium JDK 21 → `/home/z/work/jdk/jdk-21.0.13.1+2` (hardcoded in build_full.py).
3. `ln -s <clone> /home/z/work/extract/WingClient` — the script's ROOT is hardcoded.
4. Baseline build: 573 / 954 / 5,747 clean — byte-exact match with S26's push.

## Families cleared this session

### 1. private-access ×121 → 0 (wave 1, −62 files)
- `publicize_hosts.py` over the fresh log: 68 host classes. Root shape: decompiler
  emitted package-private members but ALSO emitted same-named **duplicated** member
  decls (Vineflower double-emit), or the site referenced them from a helper class
  decompiled as a separate compilation unit.
- `abP.b`: `private class b` → package-private (jar `abP$b` is package-private).
- **bU field-shadow**: jar `mc.bhs` declares `private int d` which shadows the
  inherited `protected mc.adm d` from `mc.bht`; original bytecode reads `getfield d:Ladm`.
  Staged source must cast: `(ce)((bht)this).d`.
- **adm namesake (recurred in wave 3)**: `net.badlion.a.adm` (mod class) shadows
  `mc.adm` (World) for every net.badlion.a file — pinned with explicit `import mc.adm`.

### 2. already-defined ×21 → 0 (wave 2, −19 files)
- **Glued-dup disease**: Vineflower glued the interface-method body onto the class
  declaration line (`class X implements F<T> {   public String apply(T v) {...}`)
  and emitted the real method again with FQN params → javac "already defined".
  Removed the glued copy (18 files: aaD/aaE/abH/abI/abK/avc/pu/pv/th/uJ/vi/wq/cA/cc/cd/cf/ch/s).
- KI: dup `c(Supplier)` + `var0` param bug + missing `bq(float)` restored per jar body.
- axO: dup `final int cng` field removed (jar: one non-final int, init −1).
- _if: decompiled synthetic `Object get()` bridge removed (javac regenerates it).

### 3. cannot-find-symbol 320 → 272 (wave 3, −53 files)
- **values() family ×14**: Vineflower dropped the inner-enum qualifier
  (`Xv.values()` vs jar `Xv$a.values`); restored per jar bytecode of the call site.
- **access$NNN ×18**: the jar's synthetic accessors are REAL methods Vineflower
  couldn't re-emit. Added faithful accessors to 6 hosts: `Qm/Rq/QX` enums (→
  `optionName`), `an/cC/importer.b` (→ LOGGER), mining.a (→ LOGGER + bzQ via aPc).
- **raw-cx getters ×11**: `static cx name(Host)` accessors retyped
  `cx<T>` per their field declarations (Ck/DF/xw/xB/atn/aaz/Ik/AE/Gs/YS.aoz/YY.aoz).
- **cqNames decompiler rename**: `bgo$1`/`cq$1`/`cc` switch-maps restored to
  `cq.a`/`cq.c` per jar (`mc/cq$a.values`, `mc/cq$c.values`).
- **mc-prefix hijack**: `net.badlion.a.mc` namesake class intercepts the `mc.`
  prefix inside net.badlion.a files; explicit single imports fix it.
- OdinCaptureType stub extended with PUSH_TO_TALK/ALWAYS_ON/VOICE_ACTIVATION
  (cfr decompile of the dat jar confirms the constants).

## Playbook additions

1. **Glued-dup removal**: if javac says "already defined" and the first decl sits on
   the class-decl line, delete the glued block — the FQN-param twin is the real one.
2. **access$NNN restoration**: when call sites reference `X.access$NNN`, javap the
   jar X — the accessor is a real synthetic method; re-add it with its exact body.
3. **namesake-package hijack**: a same-package class named `mc` (or `f`, etc.)
   captures qualified prefixes; explicit single-type imports win over same-package
   names in javac resolution — use them as pins.
4. **Inherited-field shadowing by jar parent**: when a jar superclass's own field
   shadows the grandparent's, cast `((Grandparent)this).field` (fields are not
   virtual; matches the jar's `getfield` target).

## Numbers

- Session: 573 → 438 failing (−135), 954 → 734 errors (−220). Clean: 5,922 (93.0%).
- Remaining error census (approx): 272 cannot-find-symbol, 169 incompatible-types,
  80 no-suitable-method, 58 does-not-override, 38 ctor-arity, 24 deref, rest long tail.
- Cumulative S23→S27: 1,408 → 438.

## Remaining work (S28)

- cannot-find-symbol ×272: variable-family (aHP/aHH/aHX/aGF/baP — likely more
  synthetic-accessor and glued-decl cases), `method a()` ×15, List/LinkedList
  import-locals ×7, this$0 ×4, getName ×4.
- does-not-override ×58 (S26 bridge-name recipe ready), no-suitable ×80,
  incompatible ×169, ctor ×47, deref ×24.
- Estimated ~6–9 sessions to a clean full recompile.
- All commits pushed through wave-3-finale on `integration`.
