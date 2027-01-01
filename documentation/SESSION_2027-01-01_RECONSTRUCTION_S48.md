# Session 48 — third verification of the zero-failing census; odinwrapper-0.1.2.jar returned to the library set

Recovery-and-forensics session after another sandbox recycle. The pushed zero-failing
census was reproduced from scratch a third time (6,381/6,381 clean, javac exit 0 —
every report field identical to the committed S46/S47 builds), and the one real
library artifact that the recycle had dropped from the flat compile classpath —
`odinwrapper-0.1.2.jar` — was identified by evidence and restored from the dump.

## Recovery (recipe v6 again)

The recycle took out the `work/jdk21/bin` symlink and the WingClient clone was
already current at `5a1fa35f` (progress-snapshot ledger head, two commits past the
S47 re-verification). Restore: symlink `jdk-21.0.13.1+2/bin` back into place
(`javac 21.0.13.1` confirmed), then `scripts/build_full.py`.

## Forensics: the 57 → 55 → 56 classpath delta, resolved

The committed pre-recycle census ran with 57 classpath entries; S47 re-verified
with 55 and proved the two dropped entries irrelevant to compilation, but could
not name them. This session pinned both down:

- **`odinwrapper-0.1.2.jar`** (8,475 B, `net.badlion.odin` — OdinEventCallback,
  OdinNative, settings classes). Present in the dump at
  `pcrun/dump/downloads/libraries/libs/net/badlion/odinwrapper/0.1.2/`, absent
  from the flat dir. Restored by copy; sha1 `30f11b83…` matches the dump's own
  `urls.tsv` record, which carries status `hash-mismatch` against the
  BLClient.json checksum (2e9ac341…, 7,909 B) — the dump preserves what the
  endpoint actually served, same policy as the rest of the reference set.
- The remaining delta against the S46-era 52-file dir is a name-canonicalization
  duplicate from the S41 recovery recipe ("copy libs + canonicalize jcef-api.jar
  name"), not a distinct artifact.

Authoritative cross-check: `pcrun/dump/downloads/urls.tsv` lists exactly 51 jar
downloads (55 rows minus header, two vanilla metadata JSONs and `client.jar`).
The flat dir now holds all 51 — the library artifact set is complete for the
first time since the recycle that preceded S47.

## Verification result

`scripts/build_full.py`: 5 fixed classpath entries (mc-relocated-dat jar,
decrypted dat/bin archives, stage3-extra-classes, stub-classes) + the 51-jar
flat dir = 56 entries, Temurin 21.0.13.1, `-source 8 -target 8`, argfile over
all staged sources.

| Field | Committed S46 (57 cp) | Committed S47 (55 cp) | S48 re-run (56 cp) |
|---|---|---|---|
| java_sources | 6,381 | 6,381 | 6,381 |
| source_files_with_errors | 0 | 0 | 0 |
| javac_exit | 0 | 0 | 0 |
| error_lines | 0 | 0 | 0 |

The census is stable across all three classpath states, so the compile set is
now verified both with and without the two recycle-dropped entries. No staged
source references `net.badlion.odin` at compile time (the wrapper is a runtime
classpath member via `analysis/work/launch/classpath.txt`), which is why the
S47/S48 builds could not detect the gap.

Evidence committed at `reconstructed/java-client/target-linux-v48/`
(build-report-v48.json, javac.log, sources.args; classes dropped per the
target-linux convention). `target-linux/` stays at its committed S46-era state.

## Files

- `reconstructed/java-client/target-linux-v48/` — verification snapshot (new).
- `documentation/SESSION_2027-01-01_RECONSTRUCTION_S48.md` — this report.
- `README.md` — status line notes the S48 verification.

## Mirror state

RatioClient/RatioClient `integration` to be synced to this session's head;
AGENTS.md stays excluded per the standing request.

## Next

Unchanged from S47: packaging (Phase 3) — assemble classes + resources into the
client jar shape and compare against the original archives; then runtime
comparison (Phase 4) with the update endpoint pinned; and the pending decision
on the `native-callbacks` callback-schema round.
