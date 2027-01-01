# Session 49 — Phase 3 packaging: the reconstructed client jar, assembled and JVM-verified

Packaging session executing the step planned since S47. The compiled
reconstruction is assembled into the client jar shape, compared against the
original archives, and load-verified class by class on a real JVM. One
container-format discovery was made and closed along the way: the decrypted
archives carry PKCS#7 block padding on every class entry.

## Starting state

The session opened with S48's head (`fb74a9ff`) clean and synced, plus an
interrupted prior session's untracked packaging work (`package_linux.py`, a
first jar, a first report) that had not been committed. That work was adopted
as the baseline and re-verified from scratch rather than trusted: fresh full
build, fresh packaging run, byte-comparison of both outputs.

## Reproducibility

- Fresh `scripts/build_full.py` run: 6,381/6,381 clean, 0 error lines, javac
  exit 0, 57 classpath entries (the complete library dir including the S41
  jcef-api name-canonicalization duplicate). Every census field identical to
  the committed S46/S47/S48 builds. Evidence snapshotted at
  `reconstructed/java-client/target-linux-v49/`; `target-linux/` stays at its
  committed state.
- Fresh `package_linux.py` run reproduced the prior session's jar
  byte-for-byte (fixed entry timestamps, sorted entries). The report was made
  fully deterministic (tie-break on bucket name), then verified byte-identical
  across repeated runs.

## Packaging result

`reconstructed/java-client/target-linux/wing-client-java-4.5.12.jar` —
7,612 entries, 7,570 classes, 42 resources, 21,420,809 bytes, no MANIFEST
(the original archives carry none).

| Check | Result |
|---|---|
| Original census (dat+bin classes covered) | 7,247 / 7,247 |
| compiled same-name | 6,684 |
| root staged at root (`le`, `lx`) | 2 |
| root staged under `mc/` | 535 |
| root via relocated jar | 6 |
| bytecode fallback (non-root) | 20 |
| Link audit (constant-pool refs vs runtime providers) | 7,570 audited, 0 unresolved, 0 parse failures |
| Resources staged byte-equal to dat | 26 / 26, 0 differing |
| Resources byte-equal to runtime jar | 42 / 42 |
| Originals missing after all providers | 0 |

## Discovery: PKCS#7 container padding

A whole-jar JVM smoke load (the audit the zip/link checks cannot replace)
rejected exactly the 20 bytecode-fallback classes with
`ClassFormatError: extra bytes at the end of class file`. Forensics:

- **All 7,227 dat and all 168 bin class entries** carry a 1..16-byte tail
  whose byte value equals the tail length — PKCS#7 padding from the encrypted
  container's 16-byte block cipher. Every entry is a multiple of 16.
- The runtime form is the trimmed prefix: for **every one of the 7,227 shared
  class names**, `analysis/work/launch/BLClient-merged.jar` holds exactly the
  dat bytes truncated at the logical class-file end (7,227/7,227 trim-equal,
  0 differ). `defineClass` accepts only that form, so the original loader
  must trim — and the runtime jar proves it did.
- dat resources carry no padding: all 42 are byte-equal to the runtime jar,
  including the 16 dot-form `assets.minencraft/...` bed textures.

`package_linux.py` now trims archive class bytes at the logical class-file
end, asserts the PKCS#7 tail pattern, and validates every trimmed entry
byte-for-byte against the runtime jar (20/20 for the fallback set). javac and
javap tolerate the padded form, which is why the full compile and the javap
truth pipeline never surfaced this.

## JVM load verification

`test/SmokeLoad.java` (new) loads every class of the packaged jar,
initialization skipped, over the runtime classpath only — relocated MC jar +
51 runtime libraries; no decrypted archives, no compile-time stubs. This is
the first verification against the Phase 4 runtime shape rather than the
compile-time world:

| Configuration | Result |
|---|---|
| JDK 21, runtime classpath | 7,569 / 7,570 load |
| JDK 21 + `--add-exports java.desktop/sun.awt=ALL-UNNAMED` | 7,570 / 7,570, exit 0 |

The single remaining failure is `net.badlion.clientcommon.cef.e`
(`IllegalAccessError: sun.awt.FwDispatcher`): JDK 9+ module encapsulation of
an internal AWT type the Java 8 target runtime allowed. It is an
environmental difference of the verification JDK, not a defect of the jar —
the `--add-exports` run demonstrates the class bytes themselves load and
verify.

## Files

- `reconstructed/java-client/package_linux.py` — Phase 3 packager (trim +
  runtime-jar validation + deterministic report).
- `reconstructed/java-client/target-linux/wing-client-java-4.5.12.jar` — the
  packaged client jar (committed as the primary Phase 3 artifact).
- `reconstructed/java-client/target-linux/build-report-package.json` —
  packaging evidence.
- `reconstructed/java-client/target-linux-v49/` — build snapshot for this
  session's compile run.
- `reconstructed/java-client/test/SmokeLoad.java` — whole-jar JVM load
  verification tool.
- `reconstructed/java-client/BUILD.md` — Linux toolchain + packaging +
  padding sections.
- `tools/component_inventory.json`, `README.md` — java-client progress
  entries updated for S49.
- `documentation/SESSION_2027-01-02_RECONSTRUCTION_S49.md` — this report.

## Mirror state

RatioClient/RatioClient `integration` to be synced to this session's head;
AGENTS.md stays excluded per the standing request.

## Next

Phase 4 runtime comparison with the update endpoint pinned per AGENTS.md
section 8: launch the reconstructed jar against the runtime classpath and
compare startup behavior with the original client's recorded runs
(`analysis/work/launch/client-run.log`). The pending decision on the
`native-callbacks` callback-schema round remains.
