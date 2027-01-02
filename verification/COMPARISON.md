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
faithful runtime classpath (the reconstructed jar, the relocated MC jar, the
vanilla 1.8.9 client jar, then the OptiFine jar and the original library
order from `classpath.txt`). Runner:
`reconstructed/java-client/test/runtime_launch_linux.sh`; full log:
`verification/runtime-launch-linux-jdk11.log` (2,317 lines). The S51 rerun
after the OptiFine boundary fix is recorded in
`verification/runtime-launch-linux-jdk11-ofix.log`; the S52 runs — the first
with the Linux compatibility natives on the loader path — are recorded in
`work/phase4/run6-natives.log` through `run11.log` (sandbox-side; the final
log is the committed `verification/runtime-launch-linux-jdk11-s52.log`).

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
| `OF VER` | `M5` | **`M5`** (S51; the run before the vanilla-classpath fix printed it empty) |
| `Width/Height/FullScreen` echo | yes | yes (1280x720 passed through) |
| `-- Start Memory Debug --WRAPPER_PRE_INIT` + Max/Total/Free | yes | yes |
| `STARTUP: blc-debug` | yes | yes |
| `PRE WRAPPER INIT` / `WRAPPER INIT` / `STARTUP: WRAPPER_SET_FIELDS` | yes | yes |
| `Badlion Client INIT` | yes | yes |
| `Badlion Client POST INIT` / `1` / `3` / `LogManager Set Level` / `Build type` | yes | yes |
| `[DEBUG] Loading Lib Start` / `Loading BLC START...............` | yes | yes |
| `Loading BLC END...............` | yes (native loaded) | **yes (S52)** — the compatibility native loads, the Linux branch calls `Init()`, the offline profile skips the unlock |
| `Setting up watch service for mod profiles` | yes | **yes (S52)** — the `./BLClient-Mod-Profiles` directory does not exist offline, so the registration logs its own caught `NoSuchFileException` (non-fatal) |
| `-- Start Memory Debug --WRAPPER_POST_INIT` | yes | **yes (S52)** |
| `Activating default profile` / `Loaded 0 profiles` | yes | **yes (S52)** — 0 profiles offline; the worker's settings-construction NPE (`aQc`/`aOl.getGameSettings`) is caught exactly as the truth structures it |
| `LWJGL Version: 2.9.4` | yes | **yes (S52)** — `Display.<clinit>`/`LinuxDisplay.init` succeed once the xrandr CLI is on `PATH` |
| OpenGL context + `GL Caps` | yes | **yes (S52)** — llvmpipe GL 4.5 Compatibility, multitexturing/FBO/shaders/VBOs all reported |
| `Reloading ResourceManager` / SoundSystem startup | yes | **yes (S52)** — `Default, Badlion SoundPack` reload + SoundSystem start (ALSA has no device in the sandbox; the warnings are non-fatal) |
| HUD font renderer init (`h.<init>`, font-data resources) | yes (resources provisioned by the launcher) | **blocked (S52)** — `blc/font/badlion-font-data-{0,1,2}.json` are launcher-provisioned assets absent from the installer and the recorded download inventory |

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
   reference set** (resolved, S52 — compatibility native). `Wrapper.load()`
   calls `System.loadLibrary("badlion_electron")` (Wrapper.java:392,
   truth-faithful). The original Windows runtime loads the 17.7 MB
   `badlion_electron.dll` from the launcher installation; the recovered set
   carries no Linux equivalent, but Badlion's own code has an `IS_OS_LINUX`
   branch that calls an additional `Init()` after the load. S52 implements
   the Linux compatibility surface (149 native methods across the
   reconstruction: 68 in `net.badlion.client.Wrapper`, 79 in
   `com.mlomb.freetypejni.FreeType`, 3 in `clientcommon.util` Utils, plus the
   odinwrapper pair) as newly implemented compatibility code (AGENTS.md
   section 6 category 3): behavior contract, default return values and log
   lines decoded from the recorded DLL decompilation
   (`native-linux/native_spec.json`, produced by `extract_native_spec.py`
   from the Ghidra export of `badlion_electron.dll`), the not-unlocked paths
   reproduced literally, the offline development profile
   (`-Dwing.offline=true`) bypassing the launcher unlock handshake. The run
   with the natives shows the bridge live: `Loading BLC END`, the
   `[badlion_electron] [Init] Called.` Linux branch, and the crash-report
   path serving `[crashData]` through the bridge.

2. **JDK version family** (Blocked, documented). The prior Windows run of the
   reconstruction (`client-run.err.log`) reached `ave.am` -> `cS.<init>` and
   failed on `NoSuchFieldException: modifiers` — the JDK 12+ reflection
   filter removes the static-final `modifiers` trick the Java 8/9/10/11-era
   bytecode relies on. The Linux run on Temurin 11 passes that region (it
   fails earlier, at the native load) and reproduces the module-open markers
   exactly. Faithful execution therefore requires a pre-JDK-12 runtime.

3. **OptiFine boundary under the relocation world** (resolved, S51; refined
   S52).
   `Launch.recordOptifineVersion` reflects
   `Class.forName("Config", false, cl).getField("OF_RELEASE")` (bytecode
   truth). In the original runtime the app classloader carries the vanilla
   1.8.9 client jar at root names (the recorded `BLClient.json`
   `downloads.client`, sha1 `3870888a6c3d349d3771a3e9d16c9bf5e076b908`), so
   the reflection walk over the OptiFine jar's root `Config` resolves its
   field descriptors (`avh`/`ave`/`bna`) and verifier constraints
   (`fa`-is-a-`eu`, reached through `checkGlError`) against the vanilla root
   world, and `OF_RELEASE` — a compile-time `ConstantValue` readable without
   `<clinit>` — returns `M5`. The S50 run omitted the vanilla classpath entry
   (the relocated jar replaced the vanilla jar for the client's `mc/*`
   compiled world), so `getDeclaredFields0` threw `NoClassDefFoundError: bnk`
   (caught, non-fatal) and the banner showed `OF VER:` empty. Fix: the runner
   inserts the vanilla client jar between the relocated jar and the OptiFine
   jar. The runtime copy carries no META-INF (pristine sha1 recorded above;
   stripped copy sha1 `1aa8ba435acdf3ca45b388077dc27a851d67b455`) to match the
   unsigned runtime-jar shape of the original (`BLClient-merged.jar` and the
   4.5.12 `client.jar` carry no MANIFEST) and to avoid the default-package
   signer conflict between the Mojang-signed vanilla jar and the unsigned
   OptiFine jar. The rerun (ofix log) reproduces every S50 marker identically
   plus `OF VERSION: M5` / `OF VER: M5`, with the `NoClassDefFoundError: bnk`
   stack gone; SmokeLoad re-verified 7,570/7,570 on the updated classpath.

   S52 refinement: once the natives opened the loading sequence past
   `Wrapper.load`, game init verified `mc/Config.showGuiMessage` — whose
   compiled bytecode bakes `net/optifine/gui/GuiMessage.<init>(mc/axu...)`
   (the compile world's stub models the OptiFine gui classes as mc-world
   members) — and the OptiFine jar's root `GuiMessage` (extends root `axu`)
   failed the assignability check (VerifyError). Fix chain: (a) the OptiFine
   `net/optifine/**` tree relocated into the mc namespace
   (`optifine-mc-relocated.jar`, `RelocateMcJar` recompiled from the tracked
   source — the committed class predated the non-root-remap fix); (b) the
   root-name `Config` alias (`RenameClassRoot` renames the relocated dat
   `mc/Config` to `this_class Config`; a plain copy under another entry name
   is rejected by defineClass `wrong name`) so the recorded reflection probes
   resolve the dat-derived M5 Config against the mc world instead of the
   OptiFine jar's — `OF VER: M5` restored; (c) the relocated jar rebuilt with
   the bin archive as the winning overlay and the packaged jar shipping the
   relocated bin-derived bytes for the 148 bin-overlap names — the dat
   archive alone carries mismatched pairs (integrated `bfe` calling
   `bfd.isMultiTexture`, vanilla `bfd` lacking it; the original resolved
   those classes from the patched merged jar), and the compiled dat-variant
   classes shadowed the patched variants (`NoSuchMethodError
   mc.bfd.isMultiTexture` at `WorldVertexBufferUploader`). SmokeLoad
   re-verified 7,570/7,570 exit 0 after the swap.

4. **`Kj.KC` clone path** (faithful to 4.5.12 truth, not a defect). The run
   logs 102 caught `CloneNotSupportedException: net.badlion.a.Kp` events
   during the settings-system construction. The 4.5.12 dat truth shows
   `Kj.KC()` calling `Object.clone()` with neither `Kj` nor `Kp` implementing
   `Cloneable`, and the same `LOGGER.catching` catch structure exists in the
   truth callers; the recorded original log shows none because it captures
   the older v4.4.4 runtime whose `Kj` was a different class
   (`BLClient-merged.jar` carries the 4.4.4-era lineage). The reconstruction
   reproduces the 4.5.12 bytecode behavior exactly.

5. **LWJGL display-mode resolution needs the xrandr CLI** (resolved, S52 —
   environmental). LWJGL 2's `org.lwjgl.opengl.XRandR` parses the `xrandr`
   binary's output; a missing xrandr yields an empty screen list and
   `ArrayIndexOutOfBoundsException` in
   `LinuxDisplay.getAvailableDisplayModes` — first reached from
   `mc.Config.getDisplayModes` in the `avh$a` clinit once the natives opened
   the loading sequence. Fix: the sandbox has no root, so
   `x11-xserver-utils` is extracted user-space and put on `PATH`; the runner
   also cleans the `/tmp/.X99-lock` + X99 socket a SIGKILLed Xvfb leaves
   behind (a later Xvfb then refuses to start and LWJGL again sees zero
   modes). With both, `Display.<clinit>`/`LinuxDisplay.init` succeed and the
   GL context comes up (llvmpipe GL 4.5 Compatibility).

6. **Launcher-provisioned Badlion assets** (Blocked — external dependency).
   The furthest S52 point is the HUD font renderer init
   (`net.badlion.clientcommon.util.h.<init>`, reached through
   `Wrapper.init`), which reads `blc/font/badlion-font-data-{0,1,2}.json`
   through the resource manager. These resources are not in the installer,
   the dat/bin archives, or the recorded download inventory — the launcher
   provisions them into the client's asset set at install/update time. The
   recorded original log corroborates the shape: it logs
   `Failed to find stream for font` for TTF streams (non-fatal) but never
   for the font-data JSONs, i.e. its resource set carried them. Resolving
   this needs the launcher-domain asset provisioning (the Electron side,
   outside the java-client scope).

### Status summary (AGENTS.md section 12)

| Check | Status |
|---|---|
| Compile census (6,381/6,381, javac exit 0) | Passed (S46–S50; re-verified S52 on the restored environment) |
| Packaging census (7,247/7,247) + link audit (0 unresolved) | Passed (S49/S50; re-verified S52 with the bin-variant swap) |
| Whole-jar JVM load on the runtime classpath | Passed (7,570/7,570 with the Java 8-era sun.awt access; S49, re-verified S52) |
| Startup bootstrap marker sequence (module opens, OF load, Main delegation) | Passed (identical to the recorded original) |
| Client identity banner (version/MC version/geometry) | Passed (`v4.5.12-PRODUCTION`, 1.8, 1280x720) |
| Wrapper init sequence through `Loading BLC START` | Passed (identical markers) |
| Native bridge load (`badlion_electron` + `freetype-jni`) | **Passed (S52)** — compatibility natives implemented (149 JNI methods), load + Init + crashData through the bridge observed |
| `Loading BLC END` / watch service / `WRAPPER_POST_INIT` | **Passed (S52)** — watch-service dir absent offline, registration failure caught non-fatally |
| LWJGL Display init + GL context | **Passed (S52)** — llvmpipe GL 4.5 Compatibility; GL Caps enumerated |
| ResourceManager reload + SoundSystem startup | **Passed (S52)** — ALSA device absence is non-fatal (warnings only) |
| HUD font renderer init / window into the client UI | **Blocked** — launcher-provisioned `blc/font/badlion-font-data-{0,1,2}.json` absent from every recovered artifact set |
| Launcher (Electron) flows | **Not run** — launcher-domain, outside this session (see PROGRESS.md) |
| Update endpoint (AGENTS.md section 8) | **Not run** — the Java client has no updater; the launcher updater endpoint is documented and pinned in `reconnaissance/NETWORK.md`; the offline development profile (`-Dwing.offline=true`) skips the launcher unlock handshake, so the reference installation cannot be replaced during testing |

### Reproduction

`test/runtime_launch_linux.sh <seconds> [logfile]` assembles the classpath
from `analysis/work/launch/classpath.txt` order plus the vanilla client jar
(the original launcher's own `downloads.client` artifact) and the
OptiFine-mc-relocated tree between the relocated jar and the OptiFine jar,
builds the Linux compatibility natives (`native-linux/build_native_linux.sh`,
outputs into `NATIVES_DIR`), starts Xvfb (cleaning stale lock files from the
SIGKILL shutdown first), puts the user-space xrandr extraction on `PATH`, and
launches `net.badlion.clientcommon.main.Launch` with the recorded argument
shape. The launch defines `-DlogLocation=$GAME/logs` (the packaged log4j2.xml
appenders write under it) and puts `NATIVES_DIR` on `LD_LIBRARY_PATH`
(`libawt_xawt.so` resolves its `libXtst.so.6` dependency through the system
loader, not `-Djava.library.path`). Prerequisites outside the repo: a
pre-JDK-12 JRE (Temurin 11 used), the LWJGL/jinput Linux natives (classifier
jars from the Mojang CDN) and libXtst (debian `libxtst6` or the
`NATIVES_DIR` copy) on the loader path, and the xrandr CLI (user-space
extraction works; LWJGL 2 parses its output for display modes).

### The vanilla client jar runtime copy

`work/libs/minecraft-client-1.8.9.jar` (outside the repo, like the rest of
the library set): downloaded from the recorded `BLClient.json` URL
(`https://launcher.mojang.com/v1/objects/3870888a6c3d349d3771a3e9d16c9bf5e076b908/client.jar`,
sha1 `3870888a6c3d349d3771a3e9d16c9bf5e076b908`, 8,461,484 bytes) and
re-packaged without META-INF (signature + manifest stripped, 5,594 entries,
sha1 `1aa8ba435acdf3ca45b388077dc27a851d67b455`). The pristine jar is the
reference artifact; the stripped copy matches the runtime-jar shape the
original used (no MANIFEST, unsigned) and avoids the default-package signer
conflict with the unsigned OptiFine jar.
