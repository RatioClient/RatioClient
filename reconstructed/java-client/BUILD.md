# Reconstructed Java Client - Build Notes

Project: Wing Client - Badlion Client 4.5.12 Java client reconstruction.

## Source tree

`src/main/java/` contains the staged Java sources recovered from the encrypted
`BLClient.dat` / `BLClient.bin` runtime archives (decompiled with Vineflower
1.11.1, CFR 0.152 fallback). The sources are staged into one directory per file
(`s00001/`, `s00002/`, …) because the obfuscated client contains 1,659 case-colliding
class-name groups that cannot be represented as flat file names on Windows.

`src/main/resources/` contains the client assets extracted from the archives.

## Build toolchain

- JDK 8: `C:\Program Files\Java\jdk1.8.0_202\bin\javac.exe` (major version 52, matches
  all decrypted classes).
- Build runner: `build.py` (Python 3). Maven `pom.xml` is provided for IDE/tooling
  metadata only; the authoritative build is `build.py`.

## Build strategy

`build.py` performs three steps:

1. **Source recompilation (reporting).** Every staged `.java` source is recompiled with
   `javac -source 8 -target 8` against the decrypted archives on the classpath.
   Individual sources that compile cleanly demonstrate source-level reconstructability
   (verified: `net.badlion.a.Bitmap` compiles to `com/mlomb/freetypejni/Bitmap.class`).
   The compiler log is written to `target/javac.log`; `target/build-report.json`
   records how many sources compile cleanly vs. need bytecode fallback.

2. **Authoritative bytecode base.** All `.class` bytes from the decrypted
   `BLClient.dat` and `BLClient.bin` archives are packaged into the jar directly
   from the zip entries (`.dat` wins all name collisions, per the recovered loader
   precedence). The zip entry names are case-sensitive, so all 1,659 case-colliding
   class groups are preserved — they cannot survive extraction to a Windows
   directory tree.

3. **Bytecode fallback.** Classes whose sources fail on inherent decompilation
   artifacts (synthetic `this$N` fields, primitive dereferences, synthetic
   `SwitchMap` arrays, private-access / override-signature mismatches — including
   `net.badlion.a.Yl` and `net.badlion.a.YC`, which do not decompile to compilable
   Java 8) keep the original `.class` bytes from the archive.

The jar is complete and loadable regardless of per-source compile success. In the
current build: 6,281 sources staged, 3,267 compile cleanly, 3,014 fall back to the
original bytecode; the jar contains all 7,247 classes plus resources.

## Dependencies (system scope, local install)

The following jars come from the local Badlion 4.5.12 installation under
`%APPDATA%\.minecraft\libraries` and `versions\BLClient\PRODUCTION4\1.8.9\`;
they are **outside Git** and must be present on the build machine:

- Minecraft 1.8.9 relocated (`analysis/work/mc-relocated/mc-1.8.9-relocated.jar`)
- OptiFine 1.8.9 HD U M5
- gson 2.2.4, guava 17.0, log4j-api/core 2.17.1, netty-all 4.0.23.Final,
  lwjgl 2.9.4-nightly-20150209, joml-jdk8 1.9.25, caffeine 2.8.8, asm-all 5.0.3,
  launchwrapper 1.7, odinwrapper 0.1.2

Stub annotation classes (`javax.annotation.Nullable`, `org.jetbrains.annotations.*`)
are provided under `analysis/work/javac-trial/stub-classes/`.

## Output

`target/wing-client-java-4.5.12.jar` contains the compiled/bytecode classes plus
`src/main/resources/` assets.

## Linux toolchain (current)

The reconstruction is now compiled and packaged on Linux with Temurin 21
(`javac 21.0.13.1`, `-source 8 -target 8`); the Windows JDK 8 path above is kept
as the historical Phase 2.5 baseline. The Linux path is the authoritative build
since S46:

1. **Compile** — `scripts/build_full.py` (harness, outside the repo) recompiles
   all 6,381 staged sources against the relocated MC jar, the decrypted dat/bin
   archives, the stub dirs and the 51-jar runtime library set. Census since S46:
   6,381/6,381 clean, 0 error lines, javac exit 0 (re-verified in S47 and S48).
   Per-run evidence is snapshotted under `target-linux-vNN/`
   (`build-report-vNN.json`, `javac.log`, `sources.args`).

2. **Package** — `package_linux.py` assembles
   `target-linux/wing-client-java-4.5.12.jar`:

   - body = the 7,550 compiled classes (case-preserving zip entries, so all
     case-colliding groups survive at zip level);
   - 20 non-root originals missing from compilation (keyword-named `do`/`if`,
     double-nested `$a$a` members, small helpers) ship as archive bytecode,
     dat precedence;
   - root-package originals are provided by the relocated MC jar (`mc/<Name>`)
     at runtime — 2 staged at root (`le`, `lx`), 535 staged under `mc/`, 6
     covered by the relocated jar only;
   - 42 dat resources ship verbatim;
   - no MANIFEST (the original archives carry none; custom classloader).

   Output is deterministic (fixed entry timestamps, sorted entries): repeated
   runs produce a byte-identical jar. `target-linux/build-report-package.json`
   records the census (7,247/7,247 original classes covered), the link audit
   (all constant-pool references resolve against the runtime providers; 0
   unresolved) and the resource byte-equality checks.

### PKCS#7 container padding

Every class entry of the decrypted `BLClient.dat`/`.bin` archives carries a
1..16-byte PKCS#7 block-padding tail from the encrypted container format
(7,227/7,227 dat and 168/168 bin entries; tail bytes = pad length repeated).
A standard JVM `defineClass` rejects the padded form
(`ClassFormatError: extra bytes at the end of class file`). The runtime form is
the trimmed prefix — verified byte-for-byte against every shared entry of the
runtime `analysis/work/launch/BLClient-merged.jar` (7,227/7,227 trim-equal).
`package_linux.py` trims archive class bytes at the logical class-file end and
validates each trimmed entry against the runtime jar. dat resources carry no
padding and are byte-equal to the runtime jar (42/42).

### JVM load verification

`test/SmokeLoad.java` loads every class of the packaged jar (initialization
skipped) over the runtime classpath — relocated MC jar + vanilla client jar
+ the runtime libraries, no decrypted archives, no compile-time stubs:

    java test/SmokeLoad.java target-linux/wing-client-java-4.5.12.jar \
        analysis/work/mc-relocated-dat/mc-1.8.9-dat-relocated.jar \
        <libs dir>/minecraft-client-1.8.9.jar \
        <libs dir>/*.jar

Result (JDK 21, S49): 7,569/7,570 load. The single failure,
`net.badlion.clientcommon.cef.e`, is JDK 9+ module encapsulation of
`sun.awt.FwDispatcher` — the Java 8 target runtime allows the access; with
`--add-exports java.desktop/sun.awt=ALL-UNNAMED` all 7,570 load (exit 0).
Re-verified 7,570/7,570 (exit 0) in S51 with the vanilla client jar inserted
into the classpath — no client class resolves differently with the vanilla
root world present (the packaged jar and the relocated jar precede it).

### Runtime classpath (Phase 4 launch)

The Phase 4 launcher assembles the original launch order
(`analysis/work/launch/classpath.txt`, plus the launcher's own
`downloads.client` artifact from the recorded `BLClient.json`):

1. `wing-client-java-4.5.12.jar` — the reconstructed client;
2. `mc-1.8.9-dat-relocated.jar` — the relocated MC world the client classes
   compile against (mc/* namespace, plus the 33 net/minecraft
   launch-infrastructure classes kept at original names). Since S52 the
   relocated jar carries the bin archive as the winning overlay
   (vanilla base -> dat -> bin): the 150 bin root classes land as the mc
   world's OptiFine-integrated variants (avh of*-fields, bfd.isMultiTexture,
   ...). The dat archive alone carries mismatched pairs (integrated bfe
   calling bfd.isMultiTexture, vanilla bfd lacking it) — the original runtime
   resolved those classes from the patched merged jar;
3. `optifine-mc-relocated.jar` — the OptiFine jar's net/optifine/** tree with
   vanilla-name refs rewritten to mc.* (names kept), produced by
   `RelocateMcJar` from the OptiFine jar; also carries the root-name `Config`
   alias (the relocated dat mc/Config renamed to this_class Config via
   `RenameClassRoot`) so `Launch.checkOptifineLoaded` /
   `recordOptifineVersion` resolve the dat-derived M5 Config and verify it
   against the mc world (`OF RELEASE` read: `M5`);
4. `minecraft-client-1.8.9.jar` — the vanilla 1.8.9 client jar, restoring the
   root-name world the original launcher places on the classpath. Provenance:
   downloaded from the recorded `BLClient.json` URL (sha1
   `3870888a6c3d349d3771a3e9d16c9bf5e076b908`, 8,461,484 bytes — the same
   sha1 `reconnaissance/INVENTORY.md` records as byte-identical to the 2,507
   non-stub `BLClient.jar` classes); the runtime copy is re-packaged without
   META-INF to match the unsigned runtime-jar shape of the original and to
   avoid the default-package signer conflict with the unsigned OptiFine jar;
5. `OptiFine-1.8.9_HD_U_M5.jar` — root `Config` + `net/optifine/**` (behind
   the relocated tree; serves the patch/*.xdelta provenance and any root-name
   fallback);
6. the library jars in the recorded order.

The reconstructed jar and the relocated jar precede the vanilla jar, so their
launch-infrastructure entries (`net.minecraft.client.main.Main` et al.) keep
precedence exactly as in the original order.

### Linux compatibility natives

The runtime loads two JNI libraries the recovered set only ships as Windows
DLLs: `badlion_electron` (`Wrapper.load:392`, 68 natives) and `freetype-jni`
(`FreeType.java:171`, 81 natives). `native-linux/` holds the compatibility
implementations (AGENTS.md section 6 category 3): the behavior contract,
default return values and log lines decoded from the recorded DLL
decompilation (`native_spec.json`), the not-unlocked paths reproduced
literally, the offline development profile (`-Dwing.offline=true`) bypassing
the launcher unlock handshake. `native-linux/build_native_linux.sh` compiles
both against the JDK JNI headers (gcc, byte-identical reruns verified) into
the runtime `NATIVES_DIR` next to the extracted LWJGL/jinput natives.

### Environment prerequisites beyond the repo

- a pre-JDK-12 JRE (Temurin 11 used) — the Java 8/9/10/11-era bytecode
  relies on the static-final `modifiers` reflection trick;
- the user-space `xrandr` binary on `PATH` (LWJGL 2's
  `org.lwjgl.opengl.XRandR` parses the CLI output; a missing xrandr yields an
  empty screen list and `ArrayIndexOutOfBoundsException` in
  `LinuxDisplay.getAvailableDisplayModes`);
- Xvfb lock hygiene: the runner's SIGKILL shutdown leaves `/tmp/.X99-lock`
  and the X99 socket behind; a later Xvfb refuses to start and LWJGL sees
  zero modes (the runner cleans them when no Xvfb runs on the display);
- the launcher-provisioned Badlion assets are still missing (see
  `verification/COMPARISON.md`): the font renderer init reads
  `blc/font/badlion-font-data-{0,1,2}.json` through the resource manager;
  these came from the launcher's asset provisioning on the recorded machine
  and are not part of the installer or the recorded download inventory.

## Relationship to reconstruction

This is the Phase 4 functional-equivalence step: a reproducible Java 8 build tree
for the reconstructed runtime client. It is **not** yet the Wing-specific
transformation (Phase 5); no Wing branding or functional changes are introduced
here.
