# Badlion Client 4.5.12 — Component Inventory

Status: verified by static analysis of the release asset plus inspection of an installed Windows 4.5.12 tree and the runtime-downloaded Java client (2026-12-18). The launcher and Minecraft launch flow have not been exercised end-to-end yet.

## 1. Reference artifact

| Property | Value |
| --- | --- |
| Release | `V4.5.12` ("Initial release") |
| Asset | `Badlion.Client.Setup.4.5.12.exe` (dot-separated filename variant of "Badlion Client Setup 4.5.12.exe") |
| Size | 155,026,640 bytes (matches release asset metadata exactly) |
| SHA-256 | `2ad2ab5c346b84bcb66ac319a2b40644c4288e528e89948079708239d65440ce` |
| Format | PE32 executable (GUI), i386, **NSIS v3.04** self-extracting installer |
| PE version info | `ProductName = Badlion Client`, `FileVersion = 4.5.12`, `ProductVersion = 4.5.12`, `CompanyName = Badlion`, `Copyright © 2026 Badlion` |
| Installer manifest | `requestedExecutionLevel level="asInvoker"`; supports Win7–Win11 |

The original installer is preserved unmodified at a local reference location and remains available as a GitHub Release asset. All analysis was done on working copies.

## 2. Installer internals (NSIS)

Extracted contents (11 files, ~149 MB compressed):

| Item | Purpose | Confidence |
| --- | --- | --- |
| `$PLUGINSDIR/app-64.7z` | Main application payload (electron-builder package), ~154 MB compressed | Verified |
| `$PLUGINSDIR/nsis7z.dll` | NSIS plugin used by electron-builder to unpack the payload | Verified |
| `$PLUGINSDIR/{UAC.dll, NSISdl.dll, WinShell.dll, nsDialogs.dll, nsExec.dll, StdUtils.dll, System.dll}` | Standard/electron-builder NSIS plugin set (UAC elevation helper, download, shell ops) | Verified |
| `$PLUGINSDIR/modern-wizard.bmp` | Installer wizard bitmap | Verified |
| `$R0/Uninstall Badlion Client.exe` | Generated uninstaller | Verified |

The payload decompresses to the installed application directory: 197 files, ~453 MB.

## 3. Installed application tree

| Path | Contents | Notes |
| --- | --- | --- |
| `Badlion Client.exe` | Electron main executable, 177 MB | Version info: 4.5.12, `SquirrelAwareVersion = 1` |
| `ffmpeg.exe`, `ffmpeg.dll` | Media helpers | Bundled by Electron/electron-builder |
| `resources/app.asar` | Launcher application archive, 72,524,774 bytes | See §4 |
| `resources/app-update.yml` | electron-updater configuration | See §7 — contains the update endpoint |
| `resources/elevate.exe` | electron-builder UAC helper | Verified |
| `resources/roots.pem` | CA bundle | Used for update/auth TLS validation |
| `resources/debug-log4j2.xml` | Log4j2 configuration, 832 bytes | Evidence of Java-side logging config shipped with launcher |
| `native-modules/` | `launcher.node` (10.6 MB), `badlion_electron.dll` (17.7 MB), `badlion_js.dll` (8.7 MB), `freetype-jni.dll` (0.76 MB) | See §5 |
| `libs/` | Bundled Java jars | See §6 |
| `licenses/` | 45 third-party license files | `licenses.dependencies.txt` (420 KB) enumerates the full dependency set |
| `cursors/` | 16 custom cursor images (.cur/.png) | Launcher UI cursors |
| `locales/` | Chromium .pak locale files | Electron runtime |
| VM runtime DLLs | `ucrtbase.dll`, api-ms-win-crt-*, `vulkan-1.dll`, `vk_swiftshader.dll`, `d3dcompiler_47.dll`, `libeay32.dll`, `psapi.dll`, `concrt140.dll` | Electron/Chromium runtime |
| `VMProtectSDK32.dll` | VMProtect SDK runtime DLL | Shipped runtime component; the four analyzed native modules contain no `.vmp` section (see §5) |

## 4. Launcher application (app.asar)

`package.json`: `@badlion/native-desktop` v4.5.12, entry `app/background.js`, `badlion://` protocol scheme, yarn 3.3.1.

Key dependencies (from `package.json` and license files): electron-updater 6.3.0, electron-store 8.0.1, electron-log 4.4.8, express 4.20.0, express-asset-file-cache-middleware 1.3.0, prismarine-nbt 2.5.0, rollbar 2.26.4 (error telemetry), fs-jetpack, plist, lodash, blueimp-md5.

| File | Role | Confidence |
| --- | --- | --- |
| `app/background.js` (104 KB, bundled/minified) | Electron main process: window management, updater wiring, local asset server, Microsoft OAuth handling | Verified by import/strings analysis |
| `app/static/js/main.a563641a.js` (8 MB) + `main.7efd2447.css` (632 KB) | React renderer build (launcher UI, Create React App-style hashed output, react-player chunks) | Verified |
| `app/static/js/main.ce9e20dd.js` (1.9 MB) | Chat renderer bundle (Owl messenger UI) | Verified |
| `app/{app.html, index.html, chat.html, updater.html}` | Renderer entry points | Verified |
| `app/preload.js`, `app/webview-preload.js` | Context-bridge preloads | Verified |
| `app/child-process.js`, `app/updater.js`, `app/chat.js` | Utility renderer/main helpers | Verified |
| `app/icon.ico`, `large/*`, `small/*` | App icons | Verified |
| `app/sitemap.xml`, `app/robots.txt`, `app/asset-manifest.json` | Static metadata | Verified |

Notable code references found in the main bundle: `http://local.badlion.net:3000` (local express asset server), `https://login.live.com/oauth20_authorize.srf` (Microsoft OAuth for Minecraft accounts), `owlmessenger.badlion.net` (chat service), `assets.badlion.net/client/launcher_cache/` (launcher asset downloads), and a dead source-link comment pointing to `github.com/BadlionClient/premium-client/blob/fa10b307.../native-desktop/src/preload.ts` (original source repository name: `premium-client`, TypeScript, `native-desktop` module).

## 5. Native modules (`native-modules/`)

The Badlion binaries are x86-64 PE DLLs built with CMake (`cmake-build-release` PDB paths survive in the binaries) and statically linked with gRPC + protobuf + Chilkat (fingerprint strings: `cknotes.com` release notes, ICP-Brasil certificate policy URLs, WS-Security namespaces).

Installed binary hashes (SHA-256):

| File | Size | SHA-256 |
| --- | --- | --- |
| `native-modules/launcher.node` | 10,646,128 B | `5114de238e3d310401f085d3025f9845e58c9d96bd1667ae7d22755b69ba67b1` |
| `native-modules/badlion_js.dll` | 8,776,304 B | `be8fed9e5e6e12ec8afff12b49915c0bf40b7cf10ea3e8b5050dc4fb0764af5e` |
| `native-modules/badlion_electron.dll` | 17,726,576 B | `c5a70f343b40c9b74859417788cdc643f2b8188eda38e8614c9810eb25cad72c` |
| `native-modules/freetype-jni.dll` | 760,944 B | `597816e83fed6a08c9aa27119a3a53348e8c9fbd27a3bb7d0c5a7d8e5a4fdcae` |

None of the four binaries contains a `.vmp` section (PE section scan: `.text`, `.rdata`, `.data`, `.pdata`, `_RDATA`, `.rsrc`, `.reloc` only). `VMProtectSDK32.dll` is an SDK runtime library shipped with the launcher; it is not evidence that the native modules are VMProtected. Static analysis and Ghidra decompilation proceed directly on the binaries.

### launcher.node — launcher core (Node native addon, N-API)

- Role (verified via worker/type names): **Minecraft launching, Java detection/management, version fetching** — `LaunchMinecraftWorker`, `CheckJavaWorker`, `CloseMinecraftWorker`, `SetJavaWorker`, `GetMinecraftClientVersionsRequest` (namespace `versionservice`), `MinecraftAuth` / `MinecraftPatcherService` gRPC stubs (namespace `mcauth`).
- Embedded protobuf service definitions: `versionservice.proto`, `mcauth.proto`, `auth.proto`, `servermapping.proto` (`GetServerInfoRequest`/`GetServerInfoResponse` with `server_icon_url`, `server_id`, `server_name`).
- No plain-text Badlion endpoints; endpoint strings are constructed at runtime (placeholders `http://BUCKET.`, `http://ENDPOINT/`).
- Contains the literal comment "so we must be using 1.13+ which means the sha1 are inside the .jar directly" (version-handling logic).

### badlion_electron.dll — "InjectionLib"

- PDB path: `D:\Badlion\badlionclient\cmake-build-release\badlionclient\InjectionLib\InjectionLib\Release\badlion_electron.pdb`.
- Exports ~50 `Java_net_badlion_client_Wrapper_*` JNI functions: cosmetics (enable/disable/play/bulk), mod profiles (create/save/delete/track), Hypixel data (`getHypixelData`, `getLevelHeadBulk`), skins, store, streams, resource packs and datapacks, Mumble voice (`initMumble`, `updateMumblePosition`), Microsoft profile login inside the game process, analytics, crash data, `submitHash`, file selectors, cursor control.
- Embedded protobuf schemas: `auth.pb`, `cosmetics.pb`, `crashreporter.pb`, `datapackservice.pb`, `hypixel.pb`, `menuservice.pb`, `modprofiles.pb`, `playertracker.pb`, `clientcommunicatorstream.pb`.
- Interpretation: this DLL is loaded inside the Minecraft JVM process by the Java client class `net.badlion.client.Wrapper` and bridges in-game functionality to the launcher/backend (gRPC). **Strong hypothesis** (JNI exports verified; injection into the game process inferred from the JNI naming + InjectionLib name + libs/ licenses).

### badlion_js.dll — "JSec"

- PDB path: `D:\Badlion\badlionclient\cmake-build-release\badlionclient\JSec\JSec\Release\badlion_js.pdb`.
- Exports `Agent_OnLoad`, `Agent_OnAttach`, `Agent_OnUnload`, `Callback_VMInit`, `Callback_ClassFileLoadHook` — the JVM Tool Interface agent entry points (`-javaagent`/`-agentpath`).
- Verified behavior (Ghidra 12.2.1):
  - Init flow (`0x3cd0`): environment/log init, gRPC client setup, `BLC_3_JAR` flag at `obj+0x180`, reads `BLC_JAR_PATH\BLClient.dat` and `BLClient.bin` (via `0xda8a0`), loads the OptiFine jar from `OPTIFINE_JAR_PATH` (`0x5be0` into `obj+0xb0`), opens the encrypted dat archive (`0x4cf0` into `obj+0xa0`) and the bin archive when the OptiFine path is non-empty, logs `[BadlionJVMTI] Done loading files into memory`; `BLC_4_JAR_MULTICORE` sets flag `obj+0x181`.
  - `ClassFileLoadHook` (`0x5340`): multicore path enabled by `obj+0x181`; exempt prefixes `sun/`, `com/sun/`, `java/`, `javax/`, `jdk/`; skips class names `EncryptionHooks` and `GLTweaker`; caches a global ref and the static method `hookDecryptedLoadClass(Ljava/lang/String;Ljava/nio/ByteBuffer;)[B` from `net/badlion/clientcommon/hooks/EncryptionHooks`; post-hook filtering uses `0x6b80` and an `optifine/` check. Log strings use `": "` and `" -> "`.
  - Archive entry processing (`0x4cf0`): skips empty names, checks the seen-name map at `obj+0x170`, tests the `.class` suffix, removes the trailing 6 characters (`0xdbf20(name, 6)`; the helper's cache trim loop at `0xe85f0` removes `param_2` characters one by one), tests the `notch/` prefix and replaces it with the empty string (`0xdbe00`), reads entry data (`0xdb4e0`) and inserts the stripped class name as a `std::string` into the map at `obj+0xa0`. Helper semantics verified: `0xdbc50` empty check, `0xdba50` suffix test, `0xdbf20` remove-last-n-characters, `0xdb980` prefix test (BOM-aware), `0xdbe00` replace, `0x11e60` GString to `std::string`.
  - Archive crypto configuration: `aes`, `cbc`, `base64`, `hex`; outer archive AES-256-CBC key `68A78439A7407AFE4B0EDE8DFC91E44DC56AE6DC9896B03AD1E32E91D6DAB855` / IV `C11DDF4FC4235BF2F8DDB8599F65B12A`; inner class AES-256-CBC key `6266A675CAFEC5ED35759D5930DAF6A827F25B8822E7599A0598CD707DCA4AEE` / IV `9A5342C07B2BF0D190CD6FACB137E065`.
  - `JVMScanner` searches for `EncryptionHooks`, `GLTweaker`, `net/badlion/client/Wrapper` and `getVersion ()Ljava/lang/String;`.
  - Local gRPC JVMTI client: connects to `127.0.0.1:<BLC_PORT>` (`[GRPCWrapper] Connecting locally to: `); `CommunicatorService` (`Communicate`, `SingleCall`), protobuf `bytes command = 1`.
  - gRPC payload crypto (`CkCrypt2`): AES-256-ECB, PKCS#7 padding (`PaddingScheme=0`), Base64 (`EncodingMode=base64`), key/IV configured via `SetEncodedKey`/`SetEncodedIV` with `"hex"` strings; IVs are configured but unused in ECB. Outbound `SingleCall` (client-to-server) key hex `537B6D343E473B2B5F534B3D774A7E342156536A5C223332382766347B325172` / IV hex `63752A5868224E404D455C732C5F3366`; inbound responses and stream payloads (server-to-client) key hex `332B3547565A3F6E404870404879394C6D23665A404A413F53565A3F6E405F2B` / IV hex `4848776A50233938723266214D6D3565`.
  - gRPC messages: `CkJsonObject` JSON fields `sender` (int; client sends 1), `command` (int), `blc_version` (string). `ReportViolationsToServer` (`0x316f0`) sends `command=17` (`0x11`) plus `blc_version` via `SingleCall`; `GetBLCSettings` (`0x32ec0`) sends `command=18` (`0x12`) via `SingleCall`, decrypts the response JSON and reads `blc_log_retention_time`. `ProcessCommunication` (`0x31c80`) opens `Communicate`, sends plaintext `command="zing"`, treats plaintext `"zong"` as the handshake marker, decrypts other `command` payloads as JSON, requires a non-empty object with integer nonzero `sender` and integer `command`, and treats `command=4` as `kys` shutdown.

### freetype-jni.dll

- FreeType font rendering JNI bridge (license present: `freetype-jni.license.txt`). Used by the Java client for HUD text rendering. Confidence: high (license + name).

## 6. Bundled Java components (`libs/`)

| Jar | Size | Purpose | Confidence |
| --- | --- | --- | --- |
| `optifineinstallwrapper.jar` | 3.4 KB | `net.badlion.optifineinstallwrapper.InstallWrapper`, built with JDK 1.8.0_241 (Maven, 2022); wraps OptiFine installation | Verified (jar inspection) |
| `caffeine-2.8.8.jar` | 922 KB | Third-party caching library | Verified |
| `disruptor-3.4.2.jar` | 83 KB | LMAX Disruptor (event processing) | Verified |
| `joml-jdk8-1.9.25.jar` | 727 KB | Java OpenGL math library (JDK8 build) | Verified |

These are runtime dependencies for the Java side (client or installer-time utilities).

### Runtime Java client (recovered from a Windows 4.5.12 installation)

The main Java client is not bundled in the installer — it is downloaded at runtime. It was recovered from `%APPDATA%\.minecraft\versions\BLClient\PRODUCTION4\1.8.9\` (a `1.21.8` directory with jar/dat/json and no bin also exists):

| Artifact | Size | SHA-256 | Contents |
| --- | --- | --- | --- |
| `BLClient.jar` | 9,022,700 B | `b050134e963b31b14598f4ffba42d68328d04d0b4019a1fb1b04b974d6b4b777` | 12,326 entries: 9,198 classes (major 50/52), 1,075 PNG, 1,997 JSON, 1 XML |
| `BLClient.dat` | 21,024,288 B | `e99a72023d1785fa7f01d718f21914d8b7e6e66c8a4135f75f06725d21f181df` | outer AES-256-CBC archive; 7,269 entries (7,227 `.class`, 31 PNG, 10 JSON, 1 XML) |
| `BLClient.bin` | 934,048 B | `1d4f77b0e23fa6eb1b851452036bf79279a4ed122726dbbf6d3da44f9cac543e` | outer AES-256-CBC archive; 168 classes |
| `BLClient.json` | 27,114 B | `61400ef495952643b681ac69e020f68e282e30bf17c10e2282f90e4e9cf14bc6` | version descriptor |

Decryption (verified end-to-end; reproduced by scripts kept outside Git with the analysis workspace):

- Outer archive: AES-256-CBC, no padding; key `68A78439A7407AFE4B0EDE8DFC91E44DC56AE6DC9896B03AD1E32E91D6DAB855`, IV `C11DDF4FC4235BF2F8DDB8599F65B12A`. Decrypted outer archives: `BLClient.dat.zip` (SHA-256 `a5fe76faa5d398839de7a2571a6b7033a6dc73bef9e327698875c6df1cf752e1`) and `BLClient.bin.zip` (`14be78f58e894c95b6729453ae3e52c95dbf679aa8ea068d02f5041e0046aed2`).
- Inner class payload: AES-256-CBC, no padding; key `6266A675CAFEC5ED35759D5930DAF6A827F25B8822E7599A0598CD707DCA4AEE`, IV `9A5342C07B2BF0D190CD6FACB137E065`. Decrypted class archives: `BLClient-1.8.9.decrypted.zip` (SHA-256 `184b4f536661055b297f002a5e7496ddb18e8fbfa5d85a770f002282a555060c`, 7,269 entries, 7,227 classes, all major version 52) and `BLClient-1.8.9-bin.decrypted.zip` (SHA-256 `a6e02d88a8ae45fa2671e37a12db792f83f1bc9ce46c6f668761daa5ba4b6d04`, 168 classes, all major version 52). No bad class magic; all zip CRCs valid.

Class distribution after decryption:

- `BLClient.dat`: 7,227 classes — 5,672 under `net/badlion/a/`, 953 elsewhere under `net/badlion/`, 540 default-package, 37 `net/hypixel/`, 19 `com/mlomb/freetypejni/`, 4 `net/minecraft/`, 2 `org/cef/`.
- `BLClient.bin`: 168 classes — 150 default-package, 12 `net/optifine/`, 6 `net/badlion/`; 148 class names also occur in the dat archive (OptiFine/secondary overlay role).
- `BLClient.jar`: 9,198 classes — 6,630 `net/badlion/` (including 5,677 under `net/badlion/a/`), 2,476 default-package, 37 `net/hypixel/`, 34 `net/minecraft/`, 19 `com/mlomb/freetypejni/`, 2 `org/cef/`. All 7,227 dat class names are present in the jar; the jar adds 1,971 classes (mostly default-package and Minecraft classes), consistent with a loader/stub jar where the encrypted dat/bin archives supply the real class bytes.
- Provenance: recovered original runtime artifacts. They live outside the repository; do not commit the decrypted archives.

### Decompilation and classification (2026-12-19)

Decompilation output, extraction scripts, and parser logs stay outside the repository. Vineflower 1.11.1 was run on all three class sources; CFR 0.152 was used as the fallback.

| Source | Classes | Decompiled `.java` files | Coverage | Parse check (JDK parser) |
| --- | ---: | ---: | --- | --- |
| `BLClient.dat` | 7,227 | 6,265 (+42 resources) | all 6,079 non-inner classes and 186 `$` classes emitted; 962 inner/anonymous classes folded into enclosing sources | 28 files / 176 syntax errors |
| `BLClient.bin` | 168 | 138 | all 79 non-inner classes and 59 `$` classes emitted; 30 inner/anonymous classes folded | clean |
| `BLClient.jar` real classes (`mc-real.jar`) | 2,507 | 1,612 | all 1,612 non-inner classes emitted; 895 inner/anonymous classes folded | clean after `☃` normalization |

- Vineflower `.dat` output has 28 syntax-error files: keyword class/member names emitted verbatim (`if`, `do`, etc.), enum constant reconstruction failures (`awR`, `awS`, `awT`, `clientcommon/type/chat/message/attachments/c`), one `<unknown>` local type (`bgu`), and cascade errors. `.bin` output is clean. Vineflower logs 133 enum-switch messages and 6 `processed twice` messages for `net/badlion/a/azi`; 87 `.dat` source files contain `// $VF: Unable to simplify switch on enum`.
- Vineflower `BLClient.jar` output uses the invalid placeholder identifier `☃` in 1,473 of 1,612 files (124,163 occurrences). Replacing `☃` with `snowman` produces a parse-clean tree; this is a required normalization, not a source-level fix. A full CFR run over the same 2,507 jar classes left 17 syntax errors in 10 files (`aia`, `aip`, `aju`, `aqq`, `bht`, `bpz`, `eu`, `lt`, `um`, `zn`), mostly undecompiled `void var...;` declarations and loose `catch` blocks.
- CFR 0.152 with `--renameillegalidents true` was run on the 28 `.dat` syntax-error classes: 26 parse clean; 2 remain malformed (`net/badlion/a/Yl` has an undecompiled `void var4_8;` at line 720; `net/badlion/a/YC` has two loose `catch` blocks at lines 518 and 597). Those two classes still require repair or bytecode fallback.
- A direct JDK 8 `javac` trial over the raw decompiled `.dat`/`.bin` sources reports syntax errors only in the 28 known files (keyword identifiers, enum reconstruction, cascades); no symbol-resolution errors were reached because `javac` aborts on those files. CFR substitution for the 26 recoverable files has not been applied by the current merge harness, so type/symbol checking remains open.
- Classification of the 6,265 `.dat` source files (first declaration per file): 5,732 classes, 270 interfaces, 249 enums, 14 unparsed due to syntax errors. Package/role distribution: `net.badlion.a` 5,013 sources (5,672 classes, the obfuscated core), default package 441 sources (540 classes), render mods 285 classes (`clientcommon.mods.render*`, including named `BedwarsTweaks`, crosshair, keystrokes, mousestrokes), SkyBlock Addons 249 classes, utilities 228, CEF integration 31, emotes 39, cosmetics DTOs 30 (load/request/response), class-loading hooks 18, ASM transformers 11, GL redirect 7, GL buffer manager 12, chat attachments 6, mod importer 7, survey/tutorial 7, Hypixel mod API/data 37, FreeType JNI 19, Minecraft 4 (`net.minecraft.client.main` 3 + `net.minecraft.client.model` 1), CEF browser 2 (`org.cef.browser`), client wrapper 4, tweaker 2, bootstrap 1 (`Launch`), replay effects 3, and client mod packages 11 (`client/mods/misc` 6 + `client/mods/render` 5). `BLClient.bin` is 150 default-package classes, 6 `net.badlion.a` classes, and 12 `net/optifine` classes; 148 names overlap `.dat`.
- Key decompiled entry points: `net.badlion.clientcommon.main.Launch` parses `--badlionToken`, `--badlionuuid`, `--badlionusername`, `--badlionPath`, `--badlionPort` and quick-launch arguments, handles `--generate-profile`, and reflectively invokes `net.minecraft.client.main.Main`; `net.badlion.client.tweaker.BadlionTweaker` implements LaunchWrapper `ITweaker`; `net.badlion.client.Wrapper` is the JNI facade; `net.badlion.clientcommon.hooks.EncryptionHooks.hookDecryptedLoadClass` delegates to `GLTweaker.hookClass` except for `net/badlion/client/redirect/RenderThread`; `net.badlion.a.db` is the central singleton/state class (`getInstance()`); `net.badlion.a.aBP` is a runtime-retention marker annotation; `net.badlion.clientcommon.event.Event` and enum `a` define the event model. Base classes `yM`, `aiP`, `Ys`, and `zu` dominate the obfuscated core inheritance graph.

### Java 8 build structure requirements (2026-12-19)

- Reconstructed source set: union of the `BLClient.dat` and `BLClient.bin` class names (7,247 classes after the 148 `.dat`/`.bin` name collisions; `.dat` wins). The 6,630 `net/badlion/*` stub classes in `BLClient.jar` are not source; the real implementations are in `.dat`/`.bin`. The 2,507 non-stub `BLClient.jar` classes are byte-identical to the vanilla Minecraft 1.8.9 client jar (sha1 `3870888a6c3d349d3771a3e9d16c9bf5e076b908`) and serve as the Minecraft dependency, not as reconstructed source.
- Case-collision policy: 1,659 case-colliding name groups (1,421 under `net/badlion/a`) mean a normal case-preserving source tree cannot be checked out on Windows. Analysis uses escaped file names (`^I.java`) plus a manifest; any build must stage sources into collision-free directories (one source file per unique directory) or use archive-based javac input.
- Illegal identifier handling: three classes are named `if` or `do` (`net.badlion.a.if`, `net.badlion.a.do`, `net.badlion.clientcommon.mods.render.do`); other keyword method/field names (for example `.do(`, `.if(`, and CFR renames `_do`, `_if`, `cfr_renamed_0`) cannot be written as Java source. These require identifier renaming in source plus bytecode name remap, or keeping the original classes as bytecode.
- Malformed sources: `net.badlion.a.Yl` and `net.badlion.a.YC` do not decompile; keep the original `.class` bytes as compile/runtime input.
- Dependency pins: Minecraft 1.8.9 client jar (sha1 `3870888a...`), OptiFine 1.8.9 HD U M5 jar (loaded from `OPTIFINE_JAR_PATH`), and the 50 `BLClient.json` libraries (gson 2.2.4, guava 17.0, log4j-api/core 2.17.1, lwjgl 2.9.4-nightly-20230316, joml-jdk8 1.9.25, asm-all 5.0.3, launchwrapper 1.7, authlib 1.5.25, realms 1.7.59, httpclient/httpcore 4.3.x, commons-lang3 3.3.2, commons-io 2.4, commons-codec 1.9, netty 4.0.23, icu4j-core-mojang 51.2, oshi-core 1.1, jna 3.4.0, jinput 2.0.5, jopts-simple 4.6, caffeine 2.8.8, lz4-java 1.7.1, twitch 6.5, odinwrapper 0.1.2, jcef api; JetBrains annotations stub for `org.jetbrains.annotations`).
- Out of scope (stubbed/omitted): backend/store/cosmetics gRPC surfaces and their Java DTOs.

## 7. Update infrastructure (verified)

`resources/app-update.yml` (electron-updater 6.3.0):

```yaml
provider: generic
url: https://client-updates.badlion.net/moonsworth
channel: latest
useMultipleRangeRequest: false
updaterCacheDirName: '@badlionnative-desktop-updater'
publisherName:
  - ESL Gaming Online, Inc.
  - ESL Gaming GmbH
  - Moonsworth, LLC
```

- The **launcher self-update** uses electron-updater's generic provider pointed at `https://client-updates.badlion.net/moonsworth`, channel `latest` (feeds `<url>/<channel>.yml`, typically `latest.yml`), with standard electron-updater signature verification and the publisher-name allow-list above (ESL Gaming / Moonsworth — the current Badlion owners).
- No occurrence of `client-updates.badlion.net` or `moonsworth` was found in `app.asar` JavaScript or in the native modules: the launcher self-update endpoint lives only in this config file.
- The **Minecraft client version / Java client update path** is separate: `launcher.node` requests versions via gRPC (`versionservice`, `mcauth`, `servermapping`), and renderer/main code references `assets.badlion.net/client/launcher_cache/` for asset downloads. Exact external gRPC channel hosts are still constructed at runtime and unresolved; the JVM agent's local gRPC endpoint is `127.0.0.1:<BLC_PORT>` (see §5).
- Detailed protocol analysis continues in `reconnaissance/NETWORK.md`.

## 8. Technology assessment

The application is a **hybrid Electron + C++ + Java system**:

1. **Electron launcher** (JS/TS): UI, updater, local asset server, OAuth flow.
2. **C++ native core** (`launcher.node`, gRPC/protobuf/Chilkat): version fetching, Java management, Minecraft process launching, backend communication.
3. **Java in-game client** (`net.badlion.client.*`, downloaded at runtime): mods/HUD/cosmetics, using JNI bridges (`badlion_electron.dll`, `freetype-jni.dll`) and a JVM agent (`badlion_js.dll`).

Original launcher source repository (referenced in a leftover comment): `BadlionClient/premium-client`, TypeScript under `native-desktop/`.

## 9. Reconstruction difficulties (initial assessment)

1. Native core (`launcher.node`, `badlion_electron.dll`, `badlion_js.dll`) is compiled C++ with static gRPC/protobuf/Chilkat. No `.vmp` section exists in any of the four native modules; static analysis and Ghidra decompilation are viable, though `launcher.node` and `badlion_electron.dll` remain largely undecompiled.
2. The Java client (`net.badlion.client.*`) is not in the installer but was recovered from the runtime installation as encrypted `BLClient.dat`/`BLClient.bin` (see §6) and decrypted; the 5,672 obfuscated `net/badlion/a/` classes still need decompilation and mapping.
3. The gRPC protocol schemas are embedded in the binaries; message fields must be recovered from `.pb.cc` string tables.
4. Renderer bundles are minified (8 MB main bundle) but unobfuscated and source-map-less; deobfuscation is mechanical but voluminous.
5. Functional verification runs on Windows. The installed 4.5.12 tree and runtime Java client artifacts were observed; the launcher and Minecraft launch flow have not been executed end-to-end yet.

## 10. Recommended reconstruction order

1. Launcher shell (Electron main + renderer) — most recoverable, defines the UX surface.
2. Update system — replace/configure electron-updater for a controlled 4.5.12 baseline.
3. `launcher.node` reimplementation — Minecraft version/launch pipeline behind the same interface.
4. Java-side bridges — `freetype-jni` and the `Wrapper` JNI surface, then the client itself.
5. gRPC protocol reconstruction from embedded `.pb` descriptors.

## 11. Release artifact: installed application snapshot

The repository carries a second reference artifact published by the team as release **"Installed files."** (tag `installed`):

| Property | Value |
| --- | --- |
| Asset | `Badlion.Client.zip` |
| Size | 202,327,977 bytes (matches release metadata exactly) |
| SHA-256 | `81b73f51837eb97f5a52b0a9f9016f2a469b0a98eb97bd2f8f6f85ddd749597d` |
| Content | Single top-level directory `Badlion Client/` (432 MB extracted) — a post-installation application directory snapshot |

Findings from comparing the snapshot against the installer payload (`reference/app/`):

1. **`resources/app.asar` is byte-identical** (`f1ce3f539aec576c0642e6eeae273b22861dfd06f07d466187ceca269c0d602f` in both) — the installed application runs exactly the code shipped in the installer.
2. **`native-modules/` is byte-identical** (`launcher.node`, `badlion_electron.dll`, `badlion_js.dll`, `freetype-jni.dll`) — no post-install native patching.
3. **The only file difference is `resources/app-update.yml`**: its feed URL was replaced with `https://example.com/` on the installed machine (original endpoint `https://client-updates.badlion.net/moonsworth` ships inside the installer payload). This confirms the endpoint-neutralization approach works at the electron-updater config level, and that the snapshot was taken from an installation where the launcher self-update feed was already neutralized. All other yml fields (provider, channel, `useMultipleRangeRequest: false`, `updaterCacheDirName`, publisher names) are unchanged.
4. **Runtime-only additions** visible in the snapshot that the installer payload view emphasizes: `Uninstall Badlion Client.exe`, `VMProtectSDK32/64.dll` loaded at runtime, `discord-rpc.dll`, `ffmpeg.exe`, `libeay32.dll`/`ssleay32.dll` (OpenSSL 1.0.x), `cursors/`, `license/`, and `libs/` (caffeine-2.8.8, disruptor-3.4.2, joml-jdk8-1.9.25, `optifineinstallwrapper.jar`) — the `libs/` jars are copied next to the executable for the Java side, consistent with §6.

Conclusion: the installer payload is the complete authoritative source for the application files; the installed snapshot adds only runtime-environment context and validates the update-feed neutralization. The snapshot is kept unmodified at `reference/installed/` (workspace-only, not committed).

## Provenance and tools note

All findings above come from static analysis of the installer payload (7-Zip 25.01 extraction, pefile, asar extraction script, strings), inspection of the installed Windows 4.5.12 runtime tree, and decompilation of the runtime Java client archives (Vineflower/CFR) and `badlion_js.dll` (Ghidra 12.2.1). Reference artifacts and analysis outputs stay outside the repository. The REA toolkit (github.com/morluto/rea) was evaluated as optional orchestration tooling; it is not required for these steps and the project does not depend on it (see documentation/DECISIONS.md).
