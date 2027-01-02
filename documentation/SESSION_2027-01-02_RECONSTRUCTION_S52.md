# Session 52 — the compatibility-native milestone closed: the Linux client boots past the native boundary to a live GL context and the SoundSystem, and stops at launcher-provisioned font assets

The S51 report named the Linux `badlion_electron` surface (149 JNI methods)
as the single blocker between the native-load boundary and window creation.
This session implements it, plus the three world-pairing fixes the first
natives-complete run exposed, and moves the furthest-known runtime point
from `Loading BLC START` to `Wrapper.init` inside the HUD font renderer —
with a live OpenGL context (`llvmpipe GL 4.5 Compatibility`), the
ResourceManager reload and the SoundSystem startup behind it.

Environment note: another sandbox recycle preceded the session (the clone,
the compiled classes, the library dir, the vanilla/OptiFine copies and the
recorded dump were gone). `scripts/setup_env_s52.sh` restored the toolchain
from the surviving artifacts (Temurin 21 tarball, the repo clone, the
`BLClient.json` manifest as the library source of truth with the
S48 hash-divergence policy, the Mojang vanilla jar with a deterministic
META-INF strip, Temurin 11, the LWJGL/jinput natives). The compile census
was re-verified a fourth time on the restored environment: 6,381/6,381
clean, javac exit 0 (`target-linux-v52/`).

## Compatibility natives (AGENTS.md section 6, category 3)

`reconstructed/java-client/native-linux/`:

- `libbadlion_electron` — `net.badlion.client.Wrapper`, 68 natives. Generated
  by `gen_badlion_electron_compat.py` from `native_spec.json` (the behavior
  contract decoded from the Ghidra export of the recorded
  `badlion_electron.dll` by `extract_native_spec.py`; the export itself was
  lost with the recycle, the committed spec is authoritative). Every data
  method logs its original `[Name] Called.` line set and gates on the native
  unlocked flag; the not-unlocked defaults are the DLL's literal returns
  (`"Fail"`, `{"code": -100}`, `-1000`, ...). `Unlock` reproduces the
  original's failed-validation outcome; the offline development profile
  (`-Dwing.offline=true`) bypasses it by design.
- `libfreetype-jni` — `com.mlomb.freetypejni`, 81 natives, hand-written
  against the system FreeType (libfreetype6).
- `build_native_linux.sh` compiles both against the JDK JNI headers; reruns
  are byte-identical (68 + 81 = the 149-method figure the S51 report named).

The run shows the bridge live end to end: `Loading BLC END`, the
`[badlion_electron] [Init] Called.` Linux branch (`Wrapper.load` calls
`Init()` on `IS_OS_LINUX`), and the crash-report path serving `crashData`
through the bridge.

## World-pairing fixes found by the first natives-complete run

The natives opened the loading sequence past `Wrapper.load` for the first
time, and game init reached code that had never executed in any previous
run. Three fixes, each reproduced, root-caused and verified by rerun:

1. **OptiFine gui/config classes join the mc world**
   (`VerifyError: net/optifine/gui/GuiMessage not assignable to mc/axu` at
   `mc.avh$a.<clinit>` -> `mc.Config.showGuiMessage`). The compile world
   models the OptiFine gui classes as mc-world members (the javac-trial stub
   `GuiMessage` extends `mc.axu`), so the compiled `mc.Config` bakes an
   `invokespecial GuiMessage.<init>(mc/axu...)` — which the OptiFine jar's
   root `GuiMessage` (extends root `axu`) can never satisfy. Fix:
   `optifine-mc-relocated.jar` — the OptiFine jar's `net/optifine/**` tree
   with vanilla-name refs rewritten to mc.*, names kept. On the way: the
   committed `RelocateMcJar.class` predated the source's non-root-remap fix
   and emitted `net/optifine` entries verbatim (recompiled from the tracked
   source).
2. **The reflection probes resolve the dat-derived Config**
   (`NoClassDefFoundError: mc/Config (wrong name: Config)` from the naive
   alias; `OF VER:` empty from relocating the root world). Both recorded
   probes (`checkOptifineLoaded` / `recordOptifineVersion`) do
   `Class.forName("Config")` + `getField("OF_RELEASE")`. The relocated dat
   `mc/Config` copy under a root entry name is rejected by defineClass; the
   alias needs its internal name rewritten (`RenameClassRoot`, a one-class
   ASM rename). With the alias in `optifine-mc-relocated.jar`, the probes
   resolve the dat-derived M5 Config and verify it against the mc world —
   `OF VERSION: M5` / `OF VER: M5` restored.
3. **The patched world wins for the vanilla classes**
   (`NoSuchMethodError: mc.bfd.isMultiTexture` at `WorldVertexBufferUploader`).
   The dat archive carries mismatched pairs — integrated `bfe` calling the
   OptiFine-added `isMultiTexture`, vanilla `bfd` lacking it; the original
   runtime resolved those classes from the patched merged jar. Fix:
   `mc-1.8.9-dat-relocated.jar` rebuilt with the bin archive as the winning
   overlay (vanilla base -> dat -> bin; 150 bin root classes land as the mc
   world's OptiFine-integrated variants), and `package_linux.py` ships the
   relocated bin-derived bytes for the 148 bin-overlap names instead of the
   compiled dat-variant classes that shadowed them. Packaging census
   7,247/7,247, link audit 0 unresolved, SmokeLoad 7,570/7,570 exit 0 after
   the swap; the packaged jar is now 21,588,880 bytes.

Two environmental prerequisites surfaced on the same path and are fixed in
the runner: LWJGL 2 parses the `xrandr` CLI's output for display modes (a
user-space `x11-xserver-utils` extraction goes on `PATH`; without it
`LinuxDisplay.getAvailableDisplayModes` AIOOBEs at the first
`Display.<clinit>`), and the runner's SIGKILL shutdown leaves
`/tmp/.X99-lock` + the X99 socket behind, after which Xvfb refuses to start
and LWJGL again sees zero modes (the runner cleans them when no Xvfb runs on
the display).

## Verification

- Final run (`verification/runtime-launch-linux-jdk11-s52.log`, 2,534 lines):
  every S50/S51 marker identical, plus `Loading BLC END`, the watch-service
  registration (its `./BLClient-Mod-Profiles` failure caught non-fatally —
  the directory does not exist offline), `WRAPPER_POST_INIT`, profile
  activation (`Loaded 0 profiles`, the worker's settings-construction NPE
  caught exactly as the truth structures it), `start-game`, the vanilla
  configuration load, `LWJGL Version: 2.9.4`, a live GL context with full
  `GL Caps` (multitexturing/FBO/shaders/VBOs), the `Default, Badlion
  SoundPack` ResourceManager reload and the SoundSystem startup (ALSA device
  absence is warnings-only in the sandbox), stopping inside the HUD font
  renderer init.
- SmokeLoad re-verified 7,570/7,570 exit 0 on the swapped jar.
- Compile census re-verified 6,381/6,381 clean, javac exit 0
  (`target-linux-v52/`).

## Files

- `reconstructed/java-client/native-linux/` — compatibility native sources,
  spec and build script (new).
- `analysis/work/mc-relocated-dat/mc-1.8.9-dat-relocated.jar` — rebuilt with
  the bin overlay; `optifine-mc-relocated.jar` (new); `analysis/scripts/`
  `RenameClassRoot.java` (new); `RelocateMcJar` recompiled.
- `reconstructed/java-client/package_linux.py` — bin-variant swap.
- `reconstructed/java-client/test/runtime_launch_linux.sh` — OptiFine-mc
  jar entry, natives loader path, Xvfb lock hygiene, xrandr PATH.
- `reconstructed/java-client/target-linux/` + `target-linux-v52/` — the
  re-verified census and packaging evidence; the repackaged jar.
- `verification/COMPARISON.md` — boundary 1 moved to resolved, boundary 3
  refined, new boundaries 5 (xrandr) and 6 (launcher-provisioned assets);
  marker table extended; reproduction updated.
- `reconstructed/java-client/BUILD.md` — runtime classpath gains the
  OptiFine-mc-relocated entry and the bin-overlay provenance; new natives
  and environment-prerequisites sections.
- `verification/runtime-launch-linux-jdk11-s52.log` — the rerun evidence.

## Next

The runtime boundary is now the launcher-provisioned Badlion asset set
(`blc/font/badlion-font-data-{0,1,2}.json` — the launcher provisions them
into the client's assets at install/update time; they are in neither the
installer nor the recorded download inventory). Resolving it is
launcher-domain work (Electron side). The gRPC live-network validation and
the launcher-domain runtime comparison remain blocked on external endpoints,
as before.
