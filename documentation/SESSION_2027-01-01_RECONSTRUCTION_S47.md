# Session 47 — S46 zero-failing census independently re-verified; progress-inventory coverage restored

Recovery-only session after another sandbox recycle. Two results: the pushed S46
zero-failing census was reproduced from scratch on a fresh toolchain (6,381/6,381
clean, javac exit 0 — matching the committed `build-report-linux.json` on every
field), and the Progress workflow's coverage failure — red since the S27
inventory creation because the entire Java-client domain was unclaimed — is
fixed with four new inventory components.

## Recovery (recipe v6): the sandbox restore lags

The first post-recycle inventory showed `work/jdk21`, `work/libs` and
`pcrun/dump/javap` as empty and the WingClient clone gone. Re-deriving anything
at that point would have been premature: the snapshot restore was still in
flight, and minutes later the previous session's artifacts appeared — the three
javap truth zips (dat 14.0 MB, bin 793 KB, PRODUCTION4 12.2 MB) and 14 real jar
files in `work/libs`. Only the clone, the JDK and the symlinked half of the flat
libs actually needed rebuilding:

- Repo re-clone from `integration` @ `60880727` (the pushed S46 session-report
  head — two commits past the `52d7fe83` batch-7 drain).
- Temurin 21.0.13.1 re-fetched from Adoptium (byte-equivalent toolchain to the
  S46 build; the system JRE carries no javac and there is no sudo).
- Flat libs reassembled as the **original 50-jar runtime classpath** from
  `pcrun/dump/classpath.txt`: the 14 snapshot-restored originals (jcef x7,
  lwjgl 2.9.2 + lwjgl_util 2.9.2 + lwjgl-platform + lwjgl-20230316, asm-all,
  netty-1.8.8, netty-all-4.0.23.Final) plus 36 links into
  `third-party/libs` (caffeine 921,827 B and joml-jdk8 727,228 B match the
  inventory). The S46 flat dir was this same 50 plus 2 extra symlinked jars —
  provably irrelevant, since the 50-jar build reproduces the committed census
  exactly. `netty-all-4.0.23.Final.jar` vs third-party's lowercase
  `-final.jar` are byte-identical (md5 `4725826c...`), as are the shared lwjgl
  pairs.

Lesson recorded: **wait for the restore to settle, then inventory before
re-deriving.** The S46 flat-libs composition was recoverable from evidence
alone (which files the snapshot kept as real files vs symlinks identifies the
set precisely).

## Verification result

`scripts/s47_verify_build.py` mirrors build_full.py: 5 fixed classpath entries
from the clone (mc-relocated-dat jar, decrypted dat/bin archives,
stage3-extra-classes, stub-classes) + the 50-jar flat dir = 55 entries,
Temurin 21.0.13.1, `-source 8 -target 8`, argfile over all staged sources.

| Field | Committed S46 | S47 re-run |
|---|---|---|
| java_sources | 6,381 | 6,381 |
| source_files_with_errors | 0 | 0 |
| javac_exit | 0 | 0 |
| error_lines | 0 | 0 |

Evidence committed at `reconstructed/java-client/target-linux-v47/`
(build-report-v47.json, javac.log, sources.args; classes dropped per the
target-linux convention).

## Mirror state

RatioClient/RatioClient `integration` @ `19926e9f` = WingClient `60880727`
plus the AGENTS.md-only delta (64,676 vs 64,677 tracked files, diff is exactly
`AGENTS.md | 123 deletions`). The mirror was already current; the `main`
branch keeps the user's initial commit untouched. The remaining `magenta.png`
/ `find_agents.py` grep hits are false positives ("magenta" contains "agent").

## CI state and the Progress workflow fix

- **Verify workflow**: all 7 suite jobs green on `60880727`. The lane ancestry
  gate is RED on every push since 2026-12-19: the `native-callbacks` lane's
  callback-schema round (`240469a0`, "reconcile both implementations, fix
  renderer callback indexes") was never merged into integration. That is
  launcher-domain work outside the Java reconstruction scope — documented
  here, merge decision left open.
- **Progress workflow**: "Generate progress data" has failed since the S27
  inventory creation — 60,629 tracked files from the Java-client domain were
  unclaimed by `tools/component_inventory.json`: analysis/work 37,410 +
  analysis/out 16,255 + analysis root files; the java-client tree 6,439
  (6,417 sources + 19 loader + 3 target); third-party/libs 51; and 336
  Windows-session scratch files (335 root-level probes/logs/argfiles plus
  `reconstruct/fix_test.py`). Fixed with four components:
  - `java-client-analysis` (reference, `analysis/**`)
  - `java-client-sources` (engineering, `reconstructed/java-client/**`,
    `reconstructed/java-client-loader/**`, `reconstructed/target/**`)
  - `client-era-libraries` (reference, `third-party/**`)
  - `windows-session-scratch` (process, root `*.py`/`*.java`/`*.txt`/`*.bat`/
    `*.ps1`/`*.args`/`*.json`/`*.log` + `core` + `10` + `PROJECT_STATUS.md` +
    `reconstruct/**`) — provenance-only, marked do-not-extend.
- Coverage now 64,677/64,677; the generator validates locally (6/8 engineering
  reconstructed+tested, 559 recorded test passes). `tools/test` 52/52;
  `scripts/test` 12/13 locally (the proto round-trip import needs
  `google.protobuf`, which this sandbox lacks — the CI tooling job installs it
  and is green).
- README top status line corrected: S46 had updated the trend row and the
  closing status but the header line still said "6,380 / 6,381, 1 left".

## Numbers

- Baseline after recovery: 6,381/6,381 clean, 0 error lines, javac exit 0 —
  census identical to the committed S46 report (no canary, no masked chain).
- Cumulative S23→S47: 1,408 → 0 failing sources, twice verified on
  independent toolchains.

## Next

1. **Packaging (Phase 3)**: assemble classes + resources into the client jar
   shape and compare against the original archives.
2. **Runtime comparison (Phase 4)**: startup/launcher flows against the
   original, update endpoint pinned per AGENTS.md section 8.
3. Decide whether to merge the `native-callbacks` callback-schema round
   (the only red item in the Verify workflow).
