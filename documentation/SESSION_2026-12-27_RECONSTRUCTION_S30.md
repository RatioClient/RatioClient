# Java source reconstruction — session 30 report (2026-12-27)

## Headline

380 → **375 failing files**, 612 → **600 errors** (−5 files, −12 errors), clean 5,989.
Workspace survived; baseline reproduced exactly before edits. All work pushed
(`0d0c35f07`).

## Root-cause fix of the session: relocated-jar hygiene (RelocateMcJar)

`RelocateMcJar` (analysis/scripts) only remapped **default-package** jar
entries; packaged entries (e.g. `net/minecraft/server/MinecraftServer.class`)
were copied verbatim, keeping **unmapped default-pkg descriptors** —
`MinecraftServer` had 3 bare `Lpk;` refs. javac, reading that binary, resolved
`pk` against the staged tree (binding it to net.badlion.a.pk) and produced the
"incompatible types: pk cannot be converted to ..." family.

Fix: the remapper now runs over **every** entry (`remapSafe`, verbatim fallback
for unparseable bytes), tool upgraded to ASM 8.0.1 (ClassRemapper is not in the
repo's asm 5.0.3), and the jar was rebuilt iteratively **from itself** (old jar
as base+overlay): 2,510 classes, `Lpk;` 3→0, 16 packaged entries still carry
bare refs (parked; they didn't affect the build). Build after rebuild:
**identical error totals** — the fix is load-bearing for correctness but did
not shift this session's numbers; expect downstream families to resolve in S31.

## Families cured

1. **mc.iu packet class missing** — ported from mc-src-sanitized (s06202,
   41 lines, jar-verified 40-char-truncating ctor, enum a–d). Cured 8 `a(iu)`
   errors across bcy/bcy$1..3.
2. **bcy accessor collapse** — Vineflower rewrote jar's `static ek a(bcy)` as
   the `ave` getter; restored → −4 files.
3. **MP.a(ML) whole-method drop** — atlas-rebuild method restored from jar
   bytecode (MR.b/b getSize/aqi/aql dance); 5 call sites in KN/Na/MU → −5 errors.
4. **aQM/aQK same-package shadow** — the simple names amv/ato/anm/nt/atp/aty/
   adn/and/dn in package net.badlion.a bind to same-package classes; added
   explicit mc.* imports (which shadow same-package members at use sites) →
   both files clear.
5. **Precise qualified-mc.X fixer** (scripts/s30_fix_qualified.py): 13 files /
   17 refs (`mc.atp` etc. → import + simple name), after **rolling back** an
   over-aggressive variant that damaged fHelper/eB comments (lesson: whitelist
   + inventory verification, never blanket rewrite).

## Parked for S31

- **aQb** (2 errors): same-package `pk` shadow; pkHelper bridge is public now
  but the wiring still misses — next step: make pkHelper expose
  `adm worldOf(bpo, UUID)` returning `Yc` directly, avoiding the `pk` type in
  aQb entirely.
- 16 packaged relocated-jar entries still have bare `Lxx;` refs (iterate the
  remap once more from the new jar).
- bgm/bG/PP/pJ/ahv/YD/aax top-error files (4 each).

## Numbers

S30: 380 → 375 failing, 612 → 600 errors. Cumulative S23→S30: 1,408 → 375.
