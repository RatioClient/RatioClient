# Java source reconstruction — session 8 report (2026-12-23)

## Headline: 15 → 12 failing, and the honest horizon moved — the "15" was itself partially masked

| State | Failing |
|---|---|
| Session-7 end (b437c613), re-verified twice incl. isolated worktree A/B | 15 |
| S8 final (this session) | **12** |

**12 of the original 15 are FIXED**: A (via new `mc.avrX` alias routing around the class-`mc`
obscuring trap), Dw, Eh, HD, ais, amd, aqU (staging bug: the file held a duplicate of the sba
`as` grid-game body; rebuilt `net.badlion.a.aqU` "Blessing Display" faithfully from 634 lines of
javap bytecode), awR/awS/awT (see fold-back), ayv, xe, c (Types fold), pz.

## The session's three big discoveries

### 1. The enum-extension quartet was fold-backable — "not source-fixable" was wrong
Bytecode truth: `awQ` is an enum whose `<clinit>` constructs ALL/SINGLE_LAYER/ALL_BELOW as
instances of subclasses awR/awS/awT (each just a per-constant body), and `MessageAttachment$Types`
does the same for `MOD_PROFILE → c`. Rewrote `awQ.java` and `Types` as true constant-bodied enums
(`ALL("All") { public boolean shouldUseLayer(...) { return true; } }, ...`), deleted awR/awS/awT/c
(verified zero external references to the subclass types). **This closes the category that S4-S7
documented as impossible.**

### 2. pk's crash blocks: root cause + why every edit "cascades"
- Root cause 1: pk declares `private static int b` / `private int c` (dead fields — zero uses in
  source and bytecode) that obscure same-package classes `mc.b`/`mc.c` in instance methods.
- Root cause 2: inside package mc, ANY `mc.X` qualified name is poisoned because a *type* named
  `mc` (net.badlion.a.mc, extends yM) captures the first segment (`variable b of type Gson` —
  the class-mc's inherited field!).
- Why fixing pk "cascaded" 184+ errors into avh/bjh/ave/...: **it was never a resolution ripple —
  it was lazy attribution unmasking.** javac attributes method bodies lazily; pk's 19 baseline
  errors made downstream signatures unavailable, so ~25 mc files were counted "clean" without
  their bodies being checked. Fixing pk (proven by 4 controlled worktree bisects: fields-deleted
  → 29 fails; plain-refs-only → 15; +avrX/ProfilerAlias → 15; pk-wired → 77) exposed their real
  latent errors (ave:123 `g.a()` obscured by ave's own `bfr g` field; bfn `bgr.b.c` obscured by
  bgr's `float b` field; etc).
- Proven fix pattern (compile-tested probe): **the single-type-import trick** —
  `import mc.cq.a;` makes the simple name resolve to the NESTED TYPE, bypassing field
  obscuring (`CqProbe` compiled clean; failed without the import). A helper class in package mc
  using this import unlocks every obscured nested access. Applied to bfn/bjh (`import mc.bgr.b`).
- Session decision: pk reverted to its baseline state so the masked set stays masked while the
  other fixes land; the honest full remaining worklist is pk + the ~10 now-exposed latent files.

### 3. New worklist (honest, in failing-files-s8.txt)
gH (tT.IR needs `throws CloneNotSupportedException` — fix drafted), adm (amm/amk/amj private
`a` access), ave (g-obscuring, needs helper+import trick), b, bda (mc.nb vs nb.a.nb), bde
(own field `a` obscures own nested enum `a` — needs helper file), bfn (2 of 3 fixed via import
trick; remainder = other obscuring), bfr, biu, bjh (2 fixed; 163 remain, mostly `a.a.a()`
private-access on classpath classes), bmj, pk. All are the same 3 families: obscuring (fix
pattern proven), private-access-on-classpath (needs stubs or visibility patches), and pk's
crash blocks (needs the helper+import approach at scale).

## Verified state

- Build: **6,267 clean / 12 failing** (full attribution)
- Suites: **463 pass / 0 fail / 20 skipped** — re-verified this session
- Working tree: awQ/awS/awT/Types fold-backs, aqU rebuild, avrX, 12-file fixes — ready to commit

## How to continue

The import-trick probe (/tmp/CqProbe pattern) + the bisect worktree method are the tools.
Next session: (1) commit current state; (2) apply helper+import-trick to ave/bde/pk crash
blocks; (3) the private-access family (adm/bjh) needs classpath stubs with public mirrors.
