# Badlion Client 4.5.12 — Architecture

Verified component relationships from static analysis and inspection of the installed Windows runtime. Items marked (inferred) are strong conclusions not yet confirmed by runtime observation.

## Process and component map

```
Badlion Client.exe  (Electron shell)
├── main process: app/background.js
│   ├── window management: app.html (main UI), updater.html (boot/updater gate), chat.html (Owl chat)
│   ├── preload.js  — IPC bridge, whitelisted channels, config { isDev, updaterEnabled, logLevel }
│   ├── electron-updater 6.3.0  ← resources/app-update.yml (generic provider)
│   ├── Microsoft OAuth flow (login.live.com) for Minecraft accounts
│   └── express asset server (local.badlion.net:3000) with file-cache middleware
└── forked child process: app/child-process.js
    └── native-modules/launcher.node  (C++ N-API core)
        ├── LaunchMinecraftWorker / CheckJavaWorker / SetJavaWorker / CloseMinecraftWorker
        └── gRPC stubs: versionservice, mcauth (MinecraftAuth), MinecraftPatcherService, servermapping

Minecraft JVM process (launched by launcher.node)
├── Java client  net.badlion.client.*  (downloaded at runtime; recovered from the 1.8.9 runtime installation — BLClient.dat/.bin, see INVENTORY §6)
├── badlion_electron.dll  (InjectionLib) — JNI bridge net.badlion.client.Wrapper (~50 exported methods)
├── freetype-jni.dll — FreeType text rendering for the Java client
└── badlion_js.dll  (JSec) — JVM TI agent (Agent_OnLoad/OnAttach, ClassFileLoadHook); decrypts BLClient.dat/.bin in memory and serves classes to the JVM
```

## Boot and shutdown flow (verified from bundles)

1. `updater.html` window mounts first (`updater.js`): asks the preload bridge for `appLoaded()`. The native module load result is reported to the main process (`node_child_process_load` messages from `child-process.js`).
2. On launch failure, `updater.js` invokes `open-main-window` so the UI can render the error; on success the main window (`app.html` + React bundle) takes over.
3. Shutdown goes through a confirmation flow (`app.js` beforeunload → `launcherApp.shutdown()`), the native `suicide()` path is used before updater installs (`quitAndInstall(true, true)`).

## IPC surface (verified, from preload.js whitelists)

Renderer → main (invoke): `check-for-updates`, `microsoft-oauth-flow-start`, `microsoft-oauth-cancel`, `microsoft-new-oauth-flow-*`, `json-storage-get-database`, `json-storage-set-value`, `kill-application`, `badlion-shutdown`, `open-main-window`, `titlebar-*`, `start-on-system-boot`, `get-server-list-file`, `get-single-player-list-file`, `get-single-player-worlds-json`, `set-single-player-worlds-json`, `updater-mounted`, `send-streams-request`, `show-chat-window`, `router-navigate`, `settings-update`, `dispatch-auth-change-to-windows`, `backend-auth-state-complete`.

Main → renderer (receive): `minecraft_start`, `minecraft_stop`, `update-available`, `download-progress`, `update-downloaded`, `update-not-available`, `check-auth`, `microsoft-oauth-flow-end`, `launcher-error`, `sanity-error`, `restart_machine`, `window-focus`.

The main process drives the native core over Node IPC: `{ functionName, args, callbackId, functionsToSend }` request/response messages against functions exported by `launcher.node` (verified in `child-process.js`).

## Update system

See reconnaissance/NETWORK.md for the endpoint, feed format, and verified behavior flags (auto-download off, install only via updater window, errors non-fatal).

## Native module notes

- All three Badlion DLLs are CMake-built x64 binaries statically linked with gRPC, protobuf, and Chilkat (fingerprint strings), with `GString@badlionclient` as their internal string type. None contains a `.vmp` section (see INVENTORY §5).
- `launcher.node`: no PE exports (N-API registration via `node_api_module_get_api_version_v1`-style registration), hosts the Minecraft launch pipeline and backend gRPC clients. The launch surface sets environment variables for the JVM (`DOT_MINECRAFT`, `BLC_JAR_PATH`, `BLC_PORT`, `BLC_3_JAR`, `BLC_4_JAR_MULTICORE`, `OPTIFINE_JAR_PATH`, `BLC_USE_INTERNAL_DEV_PROXY`, plus roots_pem_file, Java path and Badlion JWT values; exact env names for the last three are not yet resolved) and builds the JVM argv (`-cp`, `-ea`, `-da`, `-javaagent`, `-agentpath`, `-agentlib`, `-client`, `-XX:HeapDumpPath`, Minecraft `--username`, `--version`, `--gameDir`, `--assetsDir`, `--assetIndex`, `--uuid`, `--accessToken`, `--userProperties`, `--userType`, `--nativeLauncherVersion`, and `-Xmx` limits).
- `badlion_electron.dll` (InjectionLib): loaded inside the Minecraft JVM; the Java client calls it through `net.badlion.client.Wrapper` JNI methods covering cosmetics, mod profiles, Hypixel integration, skins, store, streams, resource/datapacks, Mumble voice, Microsoft profile login, analytics, and crash reporting (inferred from export names).
- `badlion_js.dll` (JSec): JVM TI agent (`ClassFileLoadHook` at `0x5340`). Reads `BLC_JAR_PATH\BLClient.dat` and `BLClient.bin` (outer AES-256-CBC archives), loads the OptiFine jar from `OPTIFINE_JAR_PATH`, decrypts class entries (inner AES-256-CBC), strips the `.class` suffix (6 chars) and `notch/` prefix, stores classes in an in-memory map, and injects them via `net/badlion/clientcommon/hooks/EncryptionHooks.hookDecryptedLoadClass(String, ByteBuffer)[B`. Multicore mode is toggled by `BLC_4_JAR_MULTICORE`; prefixes `sun/`, `com/sun/`, `java/`, `javax/`, `jdk/` are exempt and `EncryptionHooks`/`GLTweaker` are skipped. The agent also connects to the launcher's gRPC `CommunicatorService` on `127.0.0.1:<BLC_PORT>` (`Communicate`/`SingleCall`, protobuf `bytes command = 1`; JSON fields `sender`, `command`, `blc_version`; stream handshake `zing`/`zong`; AES-256-ECB/PKCS#7/Base64 payload encryption with separate outbound/inbound keys, see NETWORK.md).

## Runtime Java client loading (verified)

- Runtime artifacts under `%APPDATA%\.minecraft\versions\BLClient\PRODUCTION4\1.8.9\`: `BLClient.jar` (9,198 classes: loader/stub jar), `BLClient.dat` (7,269 entries: 7,227 encrypted classes, 31 PNG, 10 JSON, 1 XML), `BLClient.bin` (168 encrypted classes, OptiFine/secondary overlay) and `BLClient.json` (version descriptor). See INVENTORY §6 for sizes, hashes and class distribution.
- Decryption: outer archives AES-256-CBC, no padding, key `68A78439A7407AFE4B0EDE8DFC91E44DC56AE6DC9896B03AD1E32E91D6DAB855`, IV `C11DDF4FC4235BF2F8DDB8599F65B12A`; inner class payload AES-256-CBC, no padding, key `6266A675CAFEC5ED35759D5930DAF6A827F25B8822E7599A0598CD707DCA4AEE`, IV `9A5342C07B2BF0D190CD6FACB137E065`. All decrypted classes are Java 8 (major version 52).
- `badlion_js.dll` init (`0x3cd0`) reads `BLC_JAR_PATH\BLClient.dat` and `BLClient.bin`, loads the OptiFine jar from `OPTIFINE_JAR_PATH` (`obj+0xb0`), and logs `[BadlionJVMTI] Done loading files into memory`. Entry processing (`0x4cf0`) skips empty names, removes the trailing `.class` (6 chars, `0xdbf20`) and the `notch/` prefix (`0xdbe00`), and keys the class map at `obj+0xa0` by the stripped `std::string`. Map insertion is insert-if-absent: `.dat` is loaded first and wins all 148 name collisions with `.bin`.
- `ClassFileLoadHook` (`0x5340`) checks the `.dat`/`.bin` map at `obj+0xa0` first and runs transform `0x38d0` on a hit; otherwise it uses raw OptiFine class bytes from `obj+0xb0`. Decrypted classes are injected through `net/badlion/clientcommon/hooks/EncryptionHooks.hookDecryptedLoadClass(String, ByteBuffer)[B`; `BLC_4_JAR_MULTICORE` enables the multicore path (`obj+0x181`).
- The JVMTI agent runs a gRPC client against `127.0.0.1:<BLC_PORT>` using `clientcommunicatorstream.CommunicatorService` (`Communicate`, `SingleCall`; protobuf field `bytes command = 1`). JSON envelopes use `sender`/`command`/`blc_version` and are carried as Base64(AES-256-ECB-PKCS7(json)) with separate outbound and inbound keys/IVs (constants and command numbers in NETWORK.md); the `Communicate` stream starts with plaintext `"zing"`, expects plaintext `"zong"`, then decrypts server JSON commands (`command=4` is `kys`).

## Runtime Java client structure (decompiled)

- Bootstrap entry: `net.badlion.clientcommon.main.Launch.main` parses the Badlion launch arguments (`--badlionToken`, `--badlionuuid`, `--badlionusername`, `--badlionPath`, `--badlionPort`) and quick-launch/world arguments, handles `--generate-profile`, and reflectively invokes `net.minecraft.client.main.Main`.
- LaunchWrapper bridge: `net.badlion.client.tweaker.BadlionTweaker` implements `ITweaker`; `BadlionTransformer` extends `AbstractBadlionTransformer` and implements `IClassTransformer`; the `clientcommon.type.transformer` package contains the remaining ASM transformers. `clientcommon.hooks.EncryptionHooks.hookDecryptedLoadClass` passes decrypted class bytes through `clientcommon.redirect.GLTweaker.hookClass` except for `net/badlion/client/redirect/RenderThread`, which is returned unchanged.
- Core structure: `net.badlion.a.db` is the central singleton and state holder (`getInstance()`) referenced across the 5,672-class `net.badlion.a` core; `net.badlion.client.Wrapper` is the JNI facade; `net.badlion.clientcommon.event.Event` plus enum `a` define the event model. Named packages hold render mods (285 classes), SkyBlock Addons (249), utilities (228), CEF integration (31), emotes (39), cosmetics DTOs (30), hooks/transformers/redirect (18/11/7), and Hypixel mod API/data (37). Full decompilation and parse-check results are in INVENTORY §6.

## Renderer surface (initial findings)

- UI stack: React with hashed production bundles — `main.a563641a.js` (8 MB, app UI) and `main.ce9e20dd.js` (chat), plus react-player chunks for embedded media.
- Recovered jar-update flow strings in the app bundle: `checkForJarUpdates`, `checkForBackgroundJarUpdates`, `prepareForUpdate`, `completed jarUpdate call`, `error-modal-handler-jar-update`, `restart-machine-modal-update`, `minecraft-update-available`, and user-facing text stating a new Minecraft or OptiFine update is available.
- Interpretation: the renderer drives the Java client (jar/bundle) update UX; these hooks map onto `versionservice.MinecraftPatcherService` methods (`CheckForJarAssetsUpdate`, `CheckForBundleUpdateV4`, `CheckForBulkBundleUpdateV4`) reached through the native `messageBroker` RPC. Strong hypothesis, not yet runtime-verified.
- `/login` is a primary renderer route (22 occurrences of the route string).

## Reconstruction mapping (planned module layout)

| Original component | Reconstruction module |
| --- | --- |
| app.asar launcher (main + renderers) | `reconstructed/launcher` (Electron, TypeScript) |
| launcher.node core | `reconstructed/launcher-core` (C++/N-API or JS-first reimplementation, interface-compatible) |
| Java client + JNI bridges | `recovered/java` → `reconstructed/client` |
| Update system | `reconstructed/compatibility` (controlled metadata endpoint) |

Provenance categories (recovered / reconstructed / compatibility / Wing-specific) will be tracked per file as recovery progresses.
