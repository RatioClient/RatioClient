# Original versus reconstructed runtime comparison (Phase 4)

Reference: the recorded original runs in `analysis/work/launch/` —
`client-run.log` (the original client runtime, v4.4.4-d239cc2-PRODUCTION4
capture, Windows, real display), `orig-success.log` (the original Electron
launcher, version 4.5.4, gRPC traffic), and `client-run.err.log` (the prior
Windows run of the reconstruction). This document compares the reconstructed
client jar (`reconstructed/java-client/target-linux/wing-client-java-4.5.12.jar`,
S49/S50) against them, per AGENTS.md section 12 statuses.

## Executed: Linux launch of the reconstructed jar (2027-01-02, S50)

Environment: Linux x64 sandbox, Temurin 11.0.33 JRE (the original client JDK
was modular but pre-JDK-12 — the recorded run's module-open markers executed
and the static-final `modifiers` reflection worked, which JDK 12+ filters),
Xvfb 1280x720x24 + Mesa software GL, LWJGL 2.9.4-nightly-20150209 Linux
natives + jinput 2.0.5 Linux natives extracted from the classifier jars, the
faithful runtime classpath (the reconstructed jar, the relocated MC jar, then
the original library order from `classpath.txt`). Runner:
`reconstructed/java-client/test/runtime_launch_linux.sh`; full log:
`verification/runtime-launch-linux-jdk11.log` (2,317 lines).

### Marker comparison against the original `client-run.log`

| Startup marker (original order) | Original | Reconstructed (Linux run) |
|---|---|---|
| `Bypassing module restrictions` | yes | yes (identical) |
| `Opens Added sun.awt` / `Opens Didnt find package with name sun.lwawt` / `sun.lwawt.macosx` / `Opens Added java.awt` / `java.awt.event` | yes | yes (identical sequence) |
| `Exports - Added sun.awt` / `sun.java2d` / `java.lang` | yes | yes (identical sequence) |
| `OF LOADED: true` | yes | yes |
| `STARTUP: start` / `pre-optifine` timings | yes | yes |
| `---------[ Badlion Client Loading Start ]---------` | yes | yes |
| `MC Version: 1.8` | yes | yes |
| `BLC Version` | `v4.4.4-d239cc2-PRODUCTION4` (older capture) | **`v4.5.12-PRODUCTION`** (the reconstruction target) |
| `Width/Height/FullScreen` echo | yes | yes (1280x720 passed through) |
| `-- Start Memory Debug --WRAPPER_PRE_INIT` + Max/Total/Free | yes | yes |
| `STARTUP: blc-debug` | yes | yes |
| `PRE WRAPPER INIT` / `WRAPPER INIT` / `STARTUP: WRAPPER_SET_FIELDS` | yes | yes |
| `Badlion Client INIT` | yes | yes |
| `Badlion Client POST INIT` / `1` / `3` / `LogManager Set Level` / `Build type` | yes | yes |
| `[DEBUG] Loading Lib Start` / `Loading BLC START...............` | yes | yes |
| `Loading BLC END...............` | yes (native loaded) | **no — blocked below** |
| `Setting up watch service for mod profiles` | yes | no (blocked below) |
| `-- Start Memory Debug --WRAPPER_POST_INIT` | yes | no (blocked below) |

The bootstrap and wrapper-initialization marker sequence is identical up to
the native-library load stage. The reconstructed client identifies itself as
the correct version (`v4.5.12-PRODUCTION`) with the correct MC version and
window dimensions pass-through.

### Defects found by the run and fixed

1. **`Launch.main` reflective delegation unpacked its argument** (fixed).
   `var3.invoke(null, var0)` compiled to unpacking the `String[]` into
   `invoke`'s own varargs, so `net.minecraft.client.main.Main.main` received
   each version string as a separate argument
   (`IllegalArgumentException: wrong number of arguments`). The javap truth
   (`net/badlion/clientcommon/main/Launch`) shows the original bytecode wraps
   the array: `aconst_null; iconst_1; anewarray Object; dup; iconst_0;
   aload_0; aastore` — restored as `var3.invoke(null, new Object[]{var0})`.
   With the fix the delegation reaches `Main.main` and the full wrapper init.

2. **The dat resource entries were still inner-AES-256-CBC ciphertext**
   (fixed). The original container decrypts resources on the fly through its
   custom classloader; the analysis-era decryption tooling had only decrypted
   the `.class` entries. The packaged jar therefore shipped a ciphertext
   `log4j2.xml` (`MalformedByteSequenceException` at log4j config parse) and
   ciphertext bed textures. All 42 dat resource entries are now
   inner-decrypted (AES-256-CBC with the documented inner key/IV, PKCS#7 tail
   stripped) and restaged; the packager verifies staged-plaintext ==
   decrypted-dat (42/42) and dat-ciphertext == runtime-jar (42/42, whose
   loader performs the same decryption at runtime). Decrypted contents: 31
   valid PNGs (15 `assets/minecraft` beds + the 16 dot-form
   `assets.minencraft` beds), 10 JSON model overrides, 1 XML.

### Boundaries reached by the run (environmental, not reconstruction defects)

1. **`badlion_electron` native library has no Linux build in the recovered
   reference set** (Blocked). `Wrapper.load()` calls
   `System.loadLibrary("badlion_electron")` (Wrapper.java:392, truth-faithful)
   and the catch path logs `Catching` then a secondary null-translations
   error. The original Windows runtime loads the 17.7 MB
   `badlion_electron.dll` from the launcher installation
   (`analysis/work/launch/native-patch/`); the recovered artifact set carries
   no Linux equivalent (Badlion's own code has a `IS_OS_LINUX` branch that
   calls an additional `Init()` after the load, so a Linux native was part of
   their internal tree at most). The JNI surface the native must provide is
   149 native methods across the reconstruction: 68 in
   `net.badlion.client.Wrapper`, 79 in `com.mlomb.freetypejni.FreeType` (the
   separate freetype-jni native), 3 in `clientcommon.util` Utils, plus the
   odinwrapper pair. Implementing a compatibility native is Wing-phase work
   (new code), not reconstruction.

2. **JDK version family** (Blocked, documented). The prior Windows run of the
   reconstruction (`client-run.err.log`) reached `ave.am` -> `cS.<init>` and
   failed on `NoSuchFieldException: modifiers` — the JDK 12+ reflection
   filter removes the static-final `modifiers` trick the Java 8/9/10/11-era
   bytecode relies on. The Linux run on Temurin 11 passes that region (it
   fails earlier, at the native load) and reproduces the module-open markers
   exactly. Faithful execution therefore requires a pre-JDK-12 runtime.

3. **OptiFine boundary under the relocation world** (Known limitation, caught
   and non-fatal). `Launch.recordOptifineVersion` reflects
   `Class.forName("Config").getField("OF_RELEASE")` (bytecode truth). In the
   original all-root world that resolved to the archive's patched Config; in
   the relocated reconstruction world the root name resolves to the OptiFine
   jar's own Config, whose field types point at root-name OptiFine-patch
   classes (`bnk` family) that the reconstruction provides only under `mc/`.
   The reflection throws `NoClassDefFoundError: bnk`, which the truth-faithful
   catch prints; `OPTIFINE_VERSION` stays empty (the run continues; the banner
   shows `OF VER:` empty where the original shows `M5`). Resolving this
   properly means extending the root-name bridge layer (the relocated jar's
   33 root-name launch-infrastructure classes) with the OptiFine interface
   family, or mirroring the original shadowing arrangement — tracked as a
   follow-up, out of this session's scope.

4. **`Kj.KC` clone path** (faithful to 4.5.12 truth, not a defect). The run
   logs 102 caught `CloneNotSupportedException: net.badlion.a.Kp` events
   during the settings-system construction. The 4.5.12 dat truth shows
   `Kj.KC()` calling `Object.clone()` with neither `Kj` nor `Kp` implementing
   `Cloneable`, and the same `LOGGER.catching` catch structure exists in the
   truth callers; the recorded original log shows none because it captures
   the older v4.4.4 runtime whose `Kj` was a different class
   (`BLClient-merged.jar` carries the 4.4.4-era lineage). The reconstruction
   reproduces the 4.5.12 bytecode behavior exactly.

### Status summary (AGENTS.md section 12)

| Check | Status |
|---|---|
| Compile census (6,381/6,381, javac exit 0) | Passed (S46–S50, re-verified this session) |
| Packaging census (7,247/7,247) + link audit (0 unresolved) | Passed (S49/S50) |
| Whole-jar JVM load on the runtime classpath | Passed (7,570/7,570 with the Java 8-era sun.awt access; S49) |
| Startup bootstrap marker sequence (module opens, OF load, Main delegation) | Passed (identical to the recorded original) |
| Client identity banner (version/MC version/geometry) | Passed (`v4.5.12-PRODUCTION`, 1.8, 1280x720) |
| Wrapper init sequence through `Loading BLC START` | Passed (identical markers) |
| Native bridge load (`badlion_electron`) | **Blocked** — no Linux build exists in the reference set |
| Profile watch service / `WRAPPER_POST_INIT` and beyond | **Not run** — blocked by the native |
| Graphical window creation and in-game rendering | **Not run** — blocked by the native (Xvfb+Mesa was ready) |
| Launcher (Electron) flows | **Not run** — launcher-domain, outside this session (see PROGRESS.md) |
| Update endpoint (AGENTS.md section 8) | **Not run** — the Java client has no updater; the launcher updater endpoint is documented and pinned in `reconnaissance/NETWORK.md`; the offline development profile (`-Dwing.offline=true`) skips the launcher unlock handshake, so the reference installation cannot be replaced during testing |

### Reproduction

`test/runtime_launch_linux.sh <seconds> [logfile]` assembles the classpath
from `analysis/work/launch/classpath.txt` order, starts Xvfb, and launches
`net.badlion.clientcommon.main.Launch` with the recorded argument shape.
Prerequisites outside the repo: a pre-JDK-12 JRE (Temurin 11 used), the
LWJGL/jinput Linux natives (classifier jars from the Mojang CDN) and libXtst
(debian `libxtst6`) on `java.library.path` / `LD_LIBRARY_PATH`.
