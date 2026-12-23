# Java source reconstruction progress — session 2 report (2026-12-23)

## Session summary

Continued source reconstruction from the corrected classpath established in session 1.
All work is bytecode-verified: every automated fixer reads the decrypted
BLClient-1.8.9 archives (javap) as ground truth before rewriting staged sources.

## Build numbers (javac -source 8, all 6,282 staged sources)

| Metric | Session 1 start | Session 1 end | Session 2 end |
|---|---|---|---|
| Clean sources | 3,267 | 6,059 | **6,135** |
| Failing sources | 3,014 | 223 | **147** |

Note: the intermediate "6,275 clean / 7 failing" figure reported mid-session was a
javac early-abort undercount (javac exited 4 and stopped reporting after the first
parse-error tier); once those were fixed the full remaining set surfaced. The 147
number is the complete, no-abort accounting (506 error lines).

## What was fixed this session (all committed on `integration`)

1. **Raw-generics family (109 files)** — passes 1-4 retyped raw List/Map/Set/ArrayList
   locals, params and declarations from for-each targets and method signatures:
   `List var4` -> `List<UI> var4`, `Map var16` -> `Map<Object, X>`, etc.
   Commits 556b2dd4, b3a5b9fd.
2. **Ambiguous-reference family (28 files)** — `this.a(null)` calls where obfuscated
   overload names collide: resolved by explicit cast from the bytecode call target
   (`a((Mx.b)null)`); lambda-ambiguity in ajZ.a builder chains resolved by casting to
   the functional interface named in the original invokedynamic site (accept:/apply:).
   Commit 21c3c1f3.
3. **Enum-switch synthetic classes** — CFR's `$VF: synthetic class` holders lost their
   `static final int[]` field declarations; restored from bytecode (ED, plus later 4 more).
   Commit 1ab68a51.
4. **Missing instance fields + Object-local retypes (21 files)** — CFR dropped fields
   like `final ZG aSG` and mistyped Map locals as Object; restored from bytecode.
   Commit fb0f5368.
5. **Synthetic accessors and raw-type bridges** — `ZG.a(ZG)`, `wQ.a/c`, `atn.a(atn)`
   accessors restored (bodies verified against bytecode); `Zd`/`auT`/`atp` implement
   raw `co`/`cx` with explicit `get()`/`update(Object)` bridges reproducing the
   original bridge bodies (checkcast + invokevirtual). Commit 68250c39.
6. **Delegating constructors (15 files)** — bytecode has package-private ctors with a
   trailing unused/null param (obfuscator artifact) that CFR dropped; restored as
   `e(int, ED) { this(v0); }` etc., matching the bytecode's delegation body exactly.
7. **Nested-type visibility (7 classes)** — EC.d, bh.a, bs.a, g.a, g.b, ai.a, x.b
   widened from private to package-private per bytecode access flags.
8. **String-operand retypes** — `WY.X + var` failures where CFR typed a String-returning
   local as Object (bytecode method signature proves String).

## Test suites (all green)

The zip extraction had stripped executable bits from node_modules/.bin shims and
native-core/launcher/e2e had no node_modules installed. After `chmod +x` + `npm install`:

| Suite | Pass | Fail | Skipped |
|---|---|---|---|
| reconstructed/grpc | 61 | 0 | 0 |
| reconstructed/native-core | 58 | 0 | 0 |
| reconstructed/launcher | 195 | 0 | 8 |
| reconstructed/renderer | 136 | 0 | 12 |
| reconstructed/e2e | 13 | 0 | 0 |
| **Total** | **463** | **0** | **20** |

Reproduced with: `python3 tools/run_suites.py --out <file.json>`
(suites_with_failures: none).

## Remaining 147 failing files (by first-error category)

- 32 raw-generics stragglers (fields/complex chains — need per-file work)
- 29 cannot-find-symbol (mixed CFR artifacts)
- 12 constructor-arity / ambiguity / operand leftovers
- 3+3+3+2+2+1: missing external packages — me.friwi.jcefmaven natives,
  net.badlion.odin (private odinwrapper-0.1.2, unpublished), net.optifine.{util,config,shaders}
  (OptiFine M5 jar is installer-only, not on Maven), net.minecraftforge pipeline
- 3 `cannot inherit from final awQ` (awR/awS/awT extend enum awQ — obfuscator-generated
  enum-with-subclasses bytecode that javac source cannot express; documented as
  bytecode-fallback candidates, NOT source-fixable)
- ~50 assorted single-file artifacts

Full per-file map: reconstructed/java-client/target-linux/build-report-linux.json
(failed_files) and javac.log.

## Fixer toolchain (reusable, in /home/z/my-project/scripts/)

- build_full.py — full 6,282-source javac build + report
- fix_raw_generics.py / 2 / 3 / 4 — raw-type retyping passes
- fix_ambiguous.py / fix_lambda_ambiguous.py — overload/lambda ambiguity
- fix_ctor_arity.py — bytecode-delegating ctor restore
- fix_switchmaps.py — enum-switch field restore
- fix_cannot_find.py — missing fields + Object-local retypes
- fix_operands.py — String operand retypes + final-inherit
- fix_visibility.py — nested-type visibility (bytecode access flags)

All fixers are idempotent and re-runnable: rebuild -> run fixers -> rebuild, repeat.

## How to continue

1. Workspace: /home/z/work/extract/WingClient (branch `integration`, all committed)
2. Rebuild: `python3 /home/z/my-project/scripts/build_full.py`
3. Iterate fixers on the fresh javac.log; the 32-file raw-generics stragglers are next.
4. For the 5 external-package files, the choices are: vendor the jcef natives jar,
   stub odinwrapper, or decompile OptiFine M5 from its installer once obtained.
