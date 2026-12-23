# Java source reconstruction — session 7 report (2026-12-23)

## Headline: 56 → 15 failing under the honest full-attribution metric (+41 files this session, the biggest single-session gain so far)

| Batch | Commit | Failing |
|---|---|---|
| Session-6 end (baseline) | 176a4e90 | 56 |
| Mega-batch A — Map narrowing from bytecode signatures (akQ/ajH/K/el/a-05173/c-05175/z/e-05285/anN/arV/ajI/x), Vector3dc chains (amT/ay — CFR had mislabeled Vector3dc as List), nested cascades (amy full InnerClasses-true static structure + 4 delegating ctors, aox, aro, ag.a, aiH.a, arG.a, C.c/C:341), typed collections (uT via Vy.acC/acE→List<WK>, wx CompletableFuture<Boolean>, aQU, ami — CFR mis-nested List<List<aMc>> corrected to bytecode-true Map<String,List<amb>>, asj) | a43e2116 | 35 |
| Mega-batch B — interface bridges (Eh/HD/xe/ss/apm/nt compareTo/update/get/apply from bytecode bridge methods), Dc/Dx/DE raw-helper casts (Db/Dw), q(zu<?>) null-casts, Collection<amR> conditional (W — aFU returns Collection not List), var retypings (ana/anQ/ann/arN/ajH/B/K/a-05265/p/wz/as), bfd$2 switchmap alloc via imported enum, aqU staging fix (wrong package+class name: staged as sba.mods/as, bytecode+manifest say net.badlion.a/aqU) | bc3930ba | 20 |
| Batch C — pk shadow-blocks qualified properly this time (locals renamed varb/varb2/varb3 + mc.c/mc.e qualification at 624/690/1184 — NO cascade this time), xe enum-true field type (xa.a not xa), ajI Set retry, C Entry[] cast, c-05164 ArrayList<Integer>, as/aqU Entry+Map imports, ami var1 typed, pz mc.b | 010ce5c9 | **15** |

## The pk "cascade trap" is BROKEN

Sessions 4-6 documented that ANY edit to pk cascaded ~56 errors into bjh/avh/zw/wn. This session's
approach — rename the shadowing LOCALS (b → varb, keep types mc.b) instead of renaming/re-qualifying
the shadowed FIELDS — compiled cleanly with no cascade. pk's remaining errors are ordinary
follow-ons, not resolution traps.

## Remaining 15 (honest list in failing-files-s7.txt)

- awR/awS/awT/s05560-c: 4 enum-extension files (extend final enums — not source-fixable; bytecode-fallback path is the documented option)
- pk: residual follow-on errors after the shadow fixes (ordinary fixables now)
- ais/Dw/amd/aqU/A/Eh/HD/C: 1-2 follow-on errors each from this session's edits (mostly raw-generics stragglers)
- A.java: mc.avr relocation needs its @Override methods checked against mc.avr's exact signatures

## Verified state

- Build: **6,267 clean / 15 failing** (full attribution)
- Suites: **463 pass / 0 fail / 20 skipped** — re-verified after every batch
- Both remotes at **`010ce5c9`**, tree clean, authored as Abasing

## How to continue

Clone at 010ce5c9, JDK 21 Temurin to /home/z/work/jdk/jdk-21.0.13.1+2, `python3 tools/fixers/build_full.py`
(self-heals stubs). Next: (1) the 11 fixable follow-ons in the 15-list; (2) bytecode-fallback infra
in build_full.py for the 4 enum-extension files to reach 100%.
