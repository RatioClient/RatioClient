# Java source reconstruction — session 6 report (2026-12-23)

## Headline: honest baseline correction + 84 → 56 failing under the honest metric

## 1. Two persistence incidents survived this session

1. **Sandbox recycled again** (`/home/z/work` wiped). Clone from GitHub at `b25f84df` + Temurin JDK 21
   tarball + Abasing credentials from AGENT.md — fully operational again within minutes.
2. **The stub-classes persistence bug**: the repo's `.gitignore` has a blanket `*.class` rule, so the
   60+ compiled third-party stubs the build needs were never committed — session 5's "clean tree"
   hid that. A fresh clone built 6,166/116. FIXED both ways: gitignore exception + force-add of
   `analysis/work/javac-trial/stub-classes`, AND a self-heal block in `build_full.py` that
   recompiles stubs-src into stub-classes whenever stale (commit a38a0c7a).

## 2. CRITICAL metric correction: session 5's "6,277/5" was an early-stop artifact

javac STOPS attributing source files once errors appear. Every file it never reached was counted
"clean" by the per-file report. With identical sources/classpath:
- Session 5's build attributed only until ~5 failing files (30 error lines) then stopped.
- The honest full-attribution build (`-XDshouldStopPolicyIfError=NONE`) of the SAME tree shows
  **84 failing files / 256 errors**.

`build_full.py` now forces full attribution by default (commit 76786115). All session-6 numbers
below use the honest metric — they are NOT comparable to the session-3/4/5 numbers, which all
suffered the same artifact to varying degrees (every earlier "N clean" figure was inflated by
unattributed files).

## 3. Reconstruction progress this session (honest metric)

| Batch | Commit | Failing |
|---|---|---|
| Honest baseline (b25f84df + fixes) | — | 84 |
| Pass-8 batch 1: raw Entry/cast/List retypings from field + bytecode signatures (ais, ann, ans, akx, anW, aoA, arU, akQ, arg, ars, asj, dE, oE, xa, C, F, z, ad, t, aQU, amd, ami, arx) | b78169e6 | 72 |
| Pass-8 batch 2: A.java mc.avr relocation, synthetic fields (aoa/wB), amC/aFw/d Optionals+Sets, oE EnumMap corrected to `<aps,apu>` from bytecode, wx TreeMap, FairySoul map, switchmap allocations (c.bjA, bfd$2), arx generic path | 5188c535 | 61 |
| Pass-8 batch 3: ambiguity null-casts from bytecode call targets (Ei/sr `(Wr)`, OA `(aHT)` ×3), six nested delegating ctors from bytecode (aGb.a/aGc, aiH.b/aiI, aox.b/aoy, ag.b/ah, ayv.g/ayw, amy.b/amz), conditionals (aqU, W, as), arg merge typing | b7eeda93 | 1 transient → brace fix |
| ag.b brace-placement fix (my own insertion bug, caught by rebuild) | 46e577bb | **56 final** |

**Net: 84 → 56 failing under full attribution (6,226 clean).** Remaining 56 are the deeper
families: Db/Eh/HD/aQU follow-ons (Function/Dc conversions, more ambiguity casts), pk (26 errors,
the cascade trap documented in S5), awR/awS/awT/Types enum-extension (4, not source-fixable as
sources), Dw chain-cast, ajH, and the raw-generics long tail. The full list is in
`download/failing-files-s6.txt`.

## 4. Suites

All five suites green at session end: **463 pass / 0 fail / 20 skipped** (grpc 61, native-core 58,
launcher 195+8, renderer 136+12, e2e 13).

## 5. State

- HEAD **`46e577bb`** on `integration`, pushed to BOTH remotes (ZaminMC/WingClient,
  RatioClient/RatioClient), authored as **Abasing** (fixed author + working token this session).
- Working tree clean; all state on GitHub; fresh clone self-heals stubs.

## Key lessons recorded this session

1. **Verify the metric itself**: a "clean" count from an early-stopping compiler is not evidence.
   Any future build number must come from `build_full.py` (full attribution is now the default).
2. **Blanket `*.class` gitignore rules** silently un-track build-critical classpath artifacts.
   The self-heal in build_full.py makes the tree self-contained.
3. The fix families from sessions 3-5 (raw-generics retyping from bytecode Signature attributes,
   null-cast disambiguation from `invoke*` descriptors, synthetic-field restoration, delegating
   ctors for the obfuscator's trailing-null pattern, switchmap array allocation) apply to the
   newly-visible long tail too — the same fixer patterns (tools/fixers/fix_raw_generics8.py,
   now generalized) keep working.

## How to continue from a fresh sandbox

```
git clone -b integration https://github.com/ZaminMC/WingClient && cd WingClient
# JDK 21 via Temurin tarball to /home/z/work/jdk/jdk-21.0.13.1+2 (fixers hardcode this path)
# git credential helper: Abasing + token from upload/AGENT.md (or public clone + token push)
python3 tools/fixers/build_full.py     # honest metric: expect 6,226 clean / 56 failing
python3 tools/run_suites.py --out r.json  # expect 463/0/20
```

Next targets in order: (1) the 56-file list bottom-up — same families as this session's batches;
(2) pk needs the re-decompile/diff approach (cascade trap); (3) awR/awS/awT/Types need a
bytecode-fallback compile path to reach a true 100%.
