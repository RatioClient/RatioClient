# Session 50 — Phase 4 runtime comparison: the reconstructed client boots to the native boundary; callback-schema lane reconciled and the lane gate restored

Phase 4 (functional equivalence) executed for the Java client domain: the
reconstructed jar was launched on Linux over the faithful runtime classpath
and compared marker-for-marker against the recorded original run, producing
two real fixes and a precise statement of the platform boundary. The
additional scope: the long-pending `native-callbacks` callback-schema round
was reconciled into integration, and the lane ancestry gate — red for every
lane since the lane refs were orphaned — was restored.

## Phase 4 runtime comparison

Environment: Temurin 11.0.33 (the original client JDK was modular but
pre-JDK-12: the recorded run's module-open markers executed and the
static-final `modifiers` reflection worked — JDK 12+ filters that field, and
the prior Windows reconstruction run's `NoSuchFieldException: modifiers`
confirms the version boundary), Xvfb 1280x720x24 + Mesa software GL, LWJGL
2.9.4-nightly-20150209 and jinput 2.0.5 Linux natives from the Mojang
classifier jars, and the classpath assembled in the recorded
`classpath.txt` order (reconstructed jar, relocated MC jar, then the original
library order). Two environment notes: Mojang's
`lwjgl-platform-2.9.4-nightly-20150209.jar` now serves an empty file (sha1 of
the empty string — the original launcher's own download record carries the
same empty artifact), so the natives come from the `-natives-linux`
classifier jar; and the sandbox has no `xauth`, so Xvfb is started directly.

### Result

The startup marker sequence is **identical** to the recorded original run
from `Bypassing module restrictions` through the module opens (`Opens Added
sun.awt` / `Didnt find package` x2 / `java.awt` / `java.awt.event`, the three
`Exports - Added` lines), `OF LOADED: true`, the `STARTUP` timings, the
loading banner, the `WRAPPER_PRE_INIT` memory debug, `WRAPPER_INIT`,
`WRAPPER_SET_FIELDS`, `Badlion Client INIT`, and through `Loading BLC
START...............`. The client identifies as **`v4.5.12-PRODUCTION`** with
`MC Version: 1.8` and the passed geometry. At the native load the run stops
exactly where the original continues:
`System.loadLibrary("badlion_electron")` has no Linux build anywhere in the
recovered reference set (the original loads a 17.7 MB
`badlion_electron.dll` from the launcher installation). The catch path logs
`Catching` truth-faithfully, a secondary null-translations error follows, and
the JVM stays alive on non-daemon threads. The JNI surface the compatibility
native would have to implement is 149 methods (68 Wrapper, 79 FreeType, 3
Utils, 2 odinwrapper) — Wing-phase work, not reconstruction.

Full analysis, marker table, and the AGENTS.md section 12 status matrix:
`verification/COMPARISON.md`. Raw run log (2,317 lines):
`verification/runtime-launch-linux-jdk11.log`. Runner committed as
`test/runtime_launch_linux.sh`.

### Defects found by the run and fixed

1. **`Launch.main` reflective delegation unpacked its argument** — the
   decompiler wrote `var3.invoke(null, var0)`, which javac compiles to
   unpacking the `String[]` into `invoke`'s varargs; the original bytecode
   (`pcrun/dump/javap` dat truth, offsets 309-319) wraps it:
   `aconst_null; iconst_1; anewarray Object; dup; iconst_0; aload_0;
   aastore`. Restored as `var3.invoke(null, new Object[]{var0})`. Before the
   fix the delegation threw `IllegalArgumentException: wrong number of
   arguments` before any MC class initialized; after it the full wrapper init
   runs.

2. **The dat resource entries were still ciphertext** — the container's
   non-class entries are inner-AES-256-CBC encrypted (key/IV documented in
   INVENTORY.md section 6) and the original classloader decrypts resources on
   the fly; the analysis-era tooling had only decrypted the classes. The run
   surfaced it as `MalformedByteSequenceException` on the jar's
   `log4j2.xml`. All 42 dat resources are now inner-decrypted (PKCS#7 tail
   stripped) and restaged: 31 valid PNGs (including the 16 dot-form
   `assets.minencraft` bed textures the patched MC classes load), 10 JSON
   model overrides, 1 XML. The packager now ships the staged plaintext tree
   and verifies staged == inner-decrypted dat (42/42) plus dat ciphertext ==
   runtime jar (42/42). Fresh full build re-verified (6,381/6,381 clean,
   javac exit 0; snapshot `target-linux-v50/`); repackaged jar 21,420,428
   bytes.

### Faithful-behavior analyses (no defect)

- **102 caught `CloneNotSupportedException: net.badlion.a.Kp`** during
  settings construction: the 4.5.12 dat truth shows `Kj.KC()` calling
  `Object.clone()` with no `Cloneable` in the `Kj`/`Kp` hierarchy and the
  same `LOGGER.catching` floors; the recorded original log shows none because
  it captured the older v4.4.4 runtime (its `Kj` in `BLClient-merged.jar` is
  a different class with an `initialized`/`isInitialized` shape). The
  reconstruction reproduces the 4.5.12 bytecode exactly.
- **`NoClassDefFoundError: bnk` in `recordOptifineVersion`** (caught, printed,
  non-fatal): in the original all-root world the `Config` reflection resolved
  to the archive's patched copy; in the relocated world the root name reaches
  the OptiFine jar's own `Config`, whose field types point at root-name
  OptiFine-patch classes served only under `mc/`. `OF VERSION` stays empty;
  everything else proceeds. Documented in COMPARISON.md as the OptiFine
  boundary follow-up.

## native-callbacks callback-schema round — reconciled and merged

The pending decision from S47–S49 is closed. The lane (tip `240469a0`,
"reconcile both implementations, fix renderer callback indexes, port -27 and
switch-only label findings") turned out to be an orphaned snapshot lineage
whose unique content is a set of typed protocol literals. Reconciliation:

- **Ported additively into `src/protocol.ts`**: the launchClient status-code
  enum (31 members, incl. the -27 `JAVA_NOT_VERIFIED` code), the exact
  progress-switch case labels (launchClient 17, installOptifine 10,
  checkForJavaVersion 5), the registerAccount 7-string error enum, the
  positional callback_args tuple names, three lane-unique payload surfaces
  (`OperatingSystemInfoPayload`, `PathSelectorPayload`,
  `DesktopDimensionsPayload`), and the consumed return-value shapes catalog
  (15 entries incl. the `launchClient` opaque rejection).
- **Kept on the lane**: the lane's alternative schema catalog model
  (`CallbackSchemaEntry`/`CALL_PAYLOAD_SCHEMAS`) — the integration catalog
  (`CALLBACK_PAYLOAD_SCHEMAS` + `REJECTED_CALLBACK_PAYLOADS`) is the later,
  canonical pinning surface; name-colliding payload interfaces keep the
  integration definitions.
- **Already superseded, no port**: the jar-update switch-only label findings
  (`unzipBadlionAssetsReceiveRate`, `fetchingUpdateInformation`) are present
  in the integration jar-update machinery with refined offsets.
- New `test/callback-schema-lane.test.ts` pins the ported literals; the
  native-core suite is green at **64/64** (was 47 recorded).

## Lane ancestry gate restored

The Verify workflow's only red job is the lane ancestry gate — and locally it
reports **all 18 lanes MISSING**, not just native-callbacks: the lane branch
refs lost their merge-base ancestry when the lane histories were re-rooted
during snapshot maintenance (every `origin/<lane>` is an orphan copy whose
commits duplicate integration content under different hashes). The recorded
merge history (PROGRESS.md, session reports) confirms every lane's content
was incorporated when accepted. Each lane tip is now recorded as an ancestor
via `--allow-unrelated-histories` merges with the tree resolved to the
integration state — history bookkeeping only, no content change, no
force-push. The native-callbacks merge carries the reconciliation; the other
17 carry the ancestry restoration with per-lane provenance notes.
`scripts/verify_integration.py --skip-tests` now reports all 18 lanes OK.

## Files

- `verification/COMPARISON.md` — the original-vs-reconstructed comparison
  with the status matrix (new; the AGENTS.md section 14 deliverable).
- `verification/runtime-launch-linux-jdk11.log` — the raw run log evidence.
- `reconstructed/java-client/test/runtime_launch_linux.sh` — the Phase 4
  runner (classpath order, Xvfb, argument shape).
- `reconstructed/java-client/src/main/java/s05120/Launch.java` — invoke-wrap
  fix per javap truth.
- `reconstructed/java-client/src/main/resources/**` — 42 inner-decrypted
  resources (26 replaced ciphertext + 16 newly staged incl. `log4j2.xml` and
  `assets.minencraft/**`).
- `reconstructed/java-client/package_linux.py`,
  `target-linux/build-report-package.json`,
  `target-linux/wing-client-java-4.5.12.jar`,
  `target-linux-v50/` — packager resource policy + refreshed evidence.
- `reconstructed/native-core/src/protocol.ts`,
  `test/callback-schema-lane.test.ts`, `package.json`, `dist/**` — the lane
  reconciliation + pinning tests.
- `documentation/SESSION_2027-01-02_RECONSTRUCTION_S50.md` — this report.
- `README.md`, `tools/component_inventory.json` — progress entries updated.
- Merge commits: `32ce05cd` (native-callbacks) + 17 lane-ancestry
  restorations.

## Mirror state

RatioClient/RatioClient `integration` to be synced to this session's head;
AGENTS.md stays excluded per the standing request.

## Next

The compatibility-native milestone (a Linux `badlion_electron` surface,
149 JNI methods) is the single blocker between the current boundary and
window creation; it is new-code Wing-phase work and needs an explicit scope
decision. The OptiFine boundary root-name bridge is a reconstruction-scoped
follow-up. Phase 4 launcher-domain runtime comparison (Electron side) and the
gRPC live-network validation remain blocked on external endpoints as before.
