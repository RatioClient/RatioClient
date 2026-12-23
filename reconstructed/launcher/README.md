# Wing launcher (reconstruction skeleton)

Reconstruction of the Badlion Client 4.5.12 launcher main process. The original package was `@badlion/native-desktop` running on Electron 30.0.6 (Chrome 124.0.6367); this module pins the same runtime version.

## Status

This is a skeleton, not a completed reconstruction. What it has:

- Main process structure recovered from the original bundle: forked child process hosting the native core, boot (updater) window gate, electron-updater wiring with the verified behavior flags (`autoDownload = false`, `autoInstallOnAppQuit = false`, one startup check, download triggered explicitly when an update is available, queued updater events, non-fatal errors).
- Preload bridge with the recovered IPC channel whitelists (`src/ipc-channels.ts`) plus the recovered `streams.{request,send,listen,unlisten}` surface (`sendStreamsMessage` routes to the native core, still a stub there).
- The app window (`resources/app.html`) and chat window (`resources/chat.html`) run the reconstructed renderer bundles (`renderer-app.js` / `chat-app.js`, built from `reconstructed/renderer`) with the recovered window-role globals; the chat window is created hidden and shown by `show-chat-window` (hide/minimize/get-chat-window-open implemented).
- JSON settings storage (electron-store 8.0.1, same major as the original).
- Update feed pointed at an inert controlled endpoint (`src/updater-config.ts`); the original endpoint is documented and must not be used against a 4.5.12 baseline (see reconnaissance/NETWORK.md).
- Launch pipeline input surface (`src/version-manifest.ts`, `src/jvm-args.ts`, `src/launch-pipeline.ts`), reconstructed from the renderer bundles as pure, unit-tested modules:
  - Version list: `getAvailableVersions` result parsing, build-type visibility (PRODUCTION/PRODUCTION3/PRODUCTION4 public; TEST/TEST3 tester-gated; INSIDER/INSIDER3 insider-gated), the legacy-version list, the `1.8.9` default, the BLC version enum (BLC4 = 4) and the `recently_used_versions` cache (prune, 30-day window, `snapshots` grouping). The manifest request/cache below `getAvailableVersions` is native-only (versionservice gRPC); no JS bundle fetches it.
  - JVM inputs: the exact 12-argument `setAdditionalArgs` push (heap `-Xmx{memory}M`, resolution defaults 854x480, boolean defaults, `1024 * KB/s` download limit), memory bounds (min 1024, step 128, fallbacks 9999/1024) and the `setJavaDir` result codes. The JVM command line itself is assembled inside launcher.node (LaunchMinecraftWorker).
  - Launch wire shapes: `launchClient(version, optifine, betaJar, testJar, blcVersionNumber, progress, callback, quickLaunchServer)`, the module 51401 status-code table with the module 4236 decision mapping, `checkForJarUpdates` / `checkForBackgroundJarUpdates`, `hasOptifineInstalled` / `installOptifine`, `checkForJavaVersion` (0 = up to date, -1 = error, other = update needed), `closeClient`, `customJarVersion` and `launchBLCOnBoot` (start-on-system-boot / `--setlogin`, Windows string values only).
  - Recovered launch order: startup pushes `setAdditionalArgs` + `setMinecraftDir` + `setJavaDir` once (module 80434), the launch click re-pushes `setAdditionalArgs`, then `checkForJarUpdates` runs before `launchClient`; the flow is skipped while the renderer's `stopLaunch` flag is set.
- Wire-shape validation at the renderer→native boundary (`src/launch-marshalling.ts`, wired into the `launch-app-invoke-method` dispatch): every call is checked against the recovered argument shapes before it crosses the child RPC boundary — `launchClient` 8 args, `setAdditionalArgs` 12 args (including the raw resolution slots the first launch-time push forwards without fallbacks), `setJavaDir` (string + result callback) / `getJavaDir` (zero args), `setMinecraftDir` / `getMinecraftDir`, `checkForJavaVersion` (two callbacks), `closeClient` (one callback), the zero-argument getters and `getAvailableVersions`. Mismatches reject with an explicit error naming the argument and the bundle evidence; method names without a recovered shape keep the verbatim pass-through contract of the original Proxy surface. Result-code classifiers (`classifySetJavaDirResult`, `classifyCloseClientResult`) reuse the recovered code tables.

What it does not have yet (every unimplemented IPC channel rejects with an explicit error instead of faking behavior):

- The Microsoft OAuth token exchange and native account-link completion below the OAuth windows (native-core boundary), native launch paths.
- The native launcher core (`launcher.node` equivalent: Java management, gRPC clients, the launch execution behind LaunchMinecraftWorker/CheckJavaWorker/SetJavaWorker/CloseMinecraftWorker) — the child process reports a load error and the boot flow mirrors the original failure path. Pipeline inputs still requiring Windows runtime observation: the manifest fetch/cache and JVM command-line assembly inside launcher.node, the meaning of the `checkForBackgroundJarUpdates` third argument (literal 4), the `setJavaDir` -4 result code, and the actual `LaunchMinecraftWorker`/`CheckJavaWorker` parameter handling. Argument-level shapes at the renderer→native boundary are now validated (`src/launch-marshalling.ts`); what still needs observation below that boundary is how launcher.node consumes them (per-argument validation inside the native core, callback payload schemas beyond the recovered `type`/`percent`/`bytesPerSec` fields).
- Installer behavior (packaging): the produced artifact layout, protocol registration through the NSIS config, oneClick/per-machine selection, the uninstall registry key derived from the appId, and code-signing (the recovered publisherName list is the original signature allow-list; the reconstruction does not sign) — all need a Windows installer run against the reference installation.
- The remaining renderer backend flows (router navigation, settings/backend auth channels) until their main-process or native counterparts are reconstructed.

Implemented since the pipeline round (`src/window-surface.ts`): the window-surface channels — `get-main-window-open`, `get-main-window-focused`, `get-chat-window-focused`, `main-window-show`, `main-window-hide`, and `dispatch-auth-change-to-windows`. Note: the bundle delivers `receive-auth-change` to the CHAT WINDOW only (background.js:1397-1402) despite the channel name; the wiring follows that, and the generic fan-out helper stays in `window-surface.ts` with its module 64294 evidence.

## OAuth window lifecycle and broker events

The launcher main-process surfaces the merged renderer-flows lanes left to main (`reconstructed/renderer/src/login-screen.js`, `src/auth-status.js`), plus the main-direction broker consumers. All evidence is `reference/asar/app/background.js` unless noted.

- Broker registration (`src/broker-consumer.ts`): `launchApp.messageBroker` is called with the recovered two-callback shape (145-168 — data callback plus the no-op end callback; the end callback's trigger semantics are not statically recoverable). The data callback JSON.parses each message; an `event` field forwards THE WHOLE STRING verbatim to the main window (`webContents.send(obj.event, data)`, 153-156) and fans out to `nativeEventHandler` (157-158); unparseable data and missing `event` are logged and dropped; handler exceptions are caught and never propagate (164-166). The bundle passes `mainWindow` as the forward window (916, 927); the skeleton resolves the window lazily with the same `if (window)` guard.
- Main-direction consumers: the bundle registers exactly three `nativeEventHandler.on` handlers, and the skeleton attaches exactly that set (snapshot-tested against the bundle when `reference/` is bootstrapped): `copy-image` (1884-1908 — missing path logs `received bad image data` and returns before any ack; non-empty image copies to the clipboard, then `sendScreenshot(true, cb)` whose callback logs `successfully copied image`; empty image logs `Received invalid image`, then `sendScreenshot(false, cb)` whose callback does nothing), `open-microsoft-prompt` (1910-1913) and `close-microsoft-prompt` (1914-1921) into the window controller. Renderer-direction catalog events (`check-auth`, `sanity-error`, `launcher-error`, `minecraft_start`, `minecraft_stop`, `restart_machine`) have no main-process handler — the forward is their only delivery path, and their consumers stay renderer-side.
- OAuth window lifecycle (`src/oauth-window.ts`): window settings 623-651; `createMicrosoftWindow` 2017-2113 / `createNewMicrosoftWindow` 2115-2257 (single-window guard with focus re-entry, no-main-window guard, center-over-main-window math, `removeMenu`, optional parent, `reloadIgnoringCache` load); `will-redirect` interception 2064-2095 (oauth20_desktop.srf prefix + code/error gate, the parameter-less early return for `response_type%3Dcode`-style URLs, `preventDefault`, `destroy`); closed-cancel path 2104-2113 / 2209-2218 (`cancelMicrosoftOAuth` with a do-nothing callback plus flow-end error 1, suppressed when the redirect completed the flow); cookie cleanup 1930-1951 (live.com domains only, removed on every window close); completion senders `microsoft-oauth-flow-end` (1969, verbatim native payload), `microsoft-new-oauth-flow-end` (1988, raw code), `microsoft-new-oauth-flow-end-with-info` (1998, verbatim native payload); main-side error mapping access_denied -> 1, server_error / temporarily_unavailable -> -22, other -> -23 (1952-1963, 1975-1983; senders 2003-2021) which never reaches the native core. The two authorize URLs are pinned verbatim (2116-2119, 2226-2229). The flow-end sends target the main window only — the bundle does not fan these channels out to every window.
- IPC and echo: `microsoft-oauth-flow-start` / `microsoft-oauth-cancel` / `microsoft-new-oauth-flow-start` / `microsoft-new-oauth-flow-account-info` are wired per 2259-2274. `microsoft-new-oauth-cancel` has a background.js handler (2276-2281) but no preload whitelist entry (`reference/asar/app/preload.js`), so no renderer can invoke it and the skeleton keeps it unwired. The echo handler now relays `(channel, args)` to the main window per 1384-1389 (the bundle's only echo self-invocation targets `check-auth`).

NOT-RECONSTRUCTED, deliberately: the token exchange and the native account-link completion below the windows. The controller routes `microsoftOAuth` / `newMicrosoftOAuth` / `cancelMicrosoftOAuth` / `sendScreenshot` through the child RPC (`src/native-client.ts`) into the native-core driver (`reconstructed/native-core/src/oauth.ts`), which documents that boundary — no token endpoint exists anywhere in the shipped bundle. Without a reconstructed native core these calls surface the stub errors; the window lifecycle, interception and forwarding around them is complete.

## Main-direction completeness sweep (round 2)

A static inventory of every main-direction surface in `background.js`, diffed against the wiring. All evidence is `reference/asar/app/background.js` unless noted; `preload.js` line numbers refer to `reference/asar/app/preload.js`. The full order is pinned by `test/boot-order.test.js` (step recorder), the lifecycle hooks by `test/lifecycle-hooks.test.js`, the ipc surface by `test/main-surface.test.js` (with bundle-extracted catalog snapshots), and the streams transport by `test/streams-request.test.js`.

### Boot order (src/main-wiring.ts)

Recovered sequence, mirrored in `wireLauncherMain` and asserted as an exact step list:

1. Module scope: fork the native host (2364-2366) and wait for its load report; `asyncMain` runs on the load message with the load error when the child failed (2369-2379, 2377). The child exiting terminates the app with its code (2404-2415, skeleton: the native client reports the load error; `main.ts` wires once on the first load event).
2. asyncMain body phase (synchronous): GPU switches (`disable_electron_gpu` store flag + `disable-gpu-sandbox`, `autoplay-policy`, `disable-http-cache`, 735-743), application menu with the macOS About → `open-about-modal` item (757-836), single-instance lock + `second-instance` handler (849-861), json-storage listeners (529-547, registered at module scope in the bundle), every ipc handler (1273-2323), the three `nativeEventHandler.on` consumers (1884-1921) and the OAuth controller.
3. whenReady phase (1690-1882): `setAppUserModelId('net.badlion.client')` 1691, `--setlogin` argv handling (quit deferred into the `launchBLCOnBoot` callback, 1699-1704), the lock guard (`!acquiredLock` → quit before anything else, 1707-1711), badlion:// protocol claim + `registerFileProtocol` (1714-1722, the `substring(7)` quirk preserved verbatim), `--login` → `opensMinimized` (1724-1729), screen shrink below 1400x800 to the 1260x725 minimum (1755-1761), updater window + dom-ready/ready-to-show → auto-updater init + the single startup check (1763-1797, 1243-1256), updater closed before the main prompt → `suicide()` → shutdown (1798-1810), hidden main window via `initMainWindow` (884-931/1813), boot-time Microsoft cookie cleanup (1815), `before-quit` (1817-1824), `will-finish-launching`→`open-url` preventDefault (1825-1830), `will-quit` force-exit while `!mainWindowPrompted` (1831-1842), `window-all-closed` → quit (1843-1846), `web-contents-created` webview security hooks (1853-1871), chat window (1873), streams broker registration with `setStreamsCallback` (1875-1881).
4. `launchApp.messageBroker` registers on the main window's dom-ready OR ready-to-show, once (911-929) — i.e. after window creation, never at boot; pinned by test.
5. `open-main-window` (1297-1300) runs the recovered `showMainWindow` (932-1076): bounds clamp to the minimum, focus/blur handlers sending `window-focus` `lost-focus`/`gain-focus` (948-963), `closed` closing the OAuth + chat windows (965-982), updater-window teardown (984-990), the `opensMinimized` gate with the `show_chat_window` restore (991-1002), `main-window-ready` (1062) and the 1s visibility analytics interval via `sendAnalyticStats` (1063-1075).

### Streams transport (src/streams.ts)

`registerStreamsMessageBroker` (192-219) registers `send-streams-request` per 196 and pushes one `setStreamsCallback` to the native core; every incoming message is emitted main-side and forwarded verbatim to the main and chat windows as `receive-streams-message` (203-208). `streamsRequest` (223-290): the `{service, streamsMessageId, data}` envelope, response matching by id on the main-process emitter, the 30s timeout (190), fire-and-forget sends resolving `{success, messageId}` (274-277) and the `SEND_MESSAGE_ERROR_CODES` mapping (180-187). `callbackHandlerRegistered` gates requests (227-229). The preload exposes the bundle's `streams.{request,send,listen,unlisten}` surface (preload.js:265-290) with the renderer's `(service, method, payload)` convention mapped onto the `(service, data)` wire.

### Renderer→native transport

Aligned to the shipped preload: `invokeLaunchAppMethod` replaces trailing function arguments with the `__invokeLaunchAppMethod__callback__` sentinel (preload.js:183), invokes `launch-app-invoke-method` DIRECTLY (preload.js:197 — not a whitelist member), and delivers callbacks through `launch-app-invoke-callback-response` as `(invocationHash, {index, callbackArgs})` (preload.js:172-177). The main handler (1273-1293) guards the load error, rehydrates the callbacks onto `event.sender`, and returns the invocation result; the skeleton keeps its wire-shape validation ahead of the RPC boundary. The shipped hash is md5-based; this skeleton derives an equally unique token without the md5 dependency — the matching contract is unchanged and documented in `src/preload.ts`.

### Handler surface

Every remaining whitelist member is implemented with its recovered body: `get-app-loaded` / `get-app-load-error` / `get-app-version` (1294-1296), `restart-application` (1306-1322), `main-window-show` with the minimized→maximize + focus body (1331-1340), `titlebar-resize` as a maximize/unmaximize TOGGLE with no size arguments (1350-1359), `titlebar-close`/`titlebar-minimize` targeting the main window only (1342-1365), `start-on-system-boot` (1367-1382: Windows string → `launchBLCOnBoot`, macOS boolean → `setLoginItemSettings`), `echo` (1384-1389), `router-navigate` → `router-navigate-received` (1403-1407), `backend-auth-state-complete` relay (2253-2258), `settings-update` / `chat-settings-update` cross-window relays keyed on `event.sender.id` (2312-2323), `get-single-player-worlds-json` / `set-single-player-worlds-json` (1623-1689, in `src/single-player.ts`), `badlion-shutdown` → `handleShutdown` (2282-2284, 1077-1105), and the chat-window handlers (2285-2342). `json-storage-set-value` deletes on `undefined` (537-546); `json-storage-get-database` answers `event.returnValue` (530-536) plus an invoke handler the reconstructed renderer uses.

### OAuth/prompt window edge semantics (P3, verified)

- `did-fail-load` (2112-2114 / 2221-2223) is log-only: `logger.error` with the full event args, no preventDefault, no retry, no teardown. `will-navigate`/`will-redirect`/`did-fail-load` attach to webContents (2057/2064/2112, 2173/2184/2221); `closed` stays window-level (2097/2206).
- No `ready-to-show` handler on the Microsoft windows — the recovered settings carry `show: true` (630/645). No focus/blur handlers — only direct `.focus()` calls (2133/2137/2246/2250).
- Taskbar/parenting: `setParentWindow(mainWindow)` only when `setParentAsMainWindow` (2050-2052/2169-2171); otherwise `setAlwaysOnTop(true, 'pop-up-menu')` (2130-2132/2243-2245); no `skipTaskbar` in the recovered settings.

### Rejected surfaces (with reasons)

| Surface | Evidence | Reason |
| --- | --- | --- |
| `webview-mouseup` handler | 1847-1851 | Registered in the bundle but absent from the invoke whitelist (preload.js:45-81) — unreachable from the renderer; same treatment as `microsoft-new-oauth-cancel` (2275-2281) |
| `echo` self-invocations other than `check-auth` | — | None exist in the bundle (verified by the native-core catalog sweep) |

Deliberate stubs kept from earlier rounds: the OAuth token exchange and native account-link completion (native-core boundary), `sendStreamsMessage` application-layer payload handling (native-core streams bridge), and the updater download/install flow behind `electron-updater` (documented in `src/updater.ts`).

## Packaging

The electron-builder configuration (package.json `build` section) reproduces the recovered installer facts:

| Setting | Value | Evidence |
| --- | --- | --- |
| Target | NSIS | Original installer is an NSIS v3.04 self-extracting package (reconnaissance/INVENTORY.md §1–§2) |
| appId | `@badlion/native-desktop` | `reference/asar/package.json` name; corroborated by `updaterCacheDirName: '@badlionnative-desktop-updater'` in the shipped `app-update.yml` (sanitized appId + `-updater`) |
| productName | `Wing` | Reconstruction product identity (the original PE `ProductName` was "Badlion Client", INVENTORY §1) |
| asar | `true` | Original ships `resources/app.asar` (72,524,774 bytes, 4,108 files, INVENTORY §3–§4) |
| Protocol | `badlion://` | `reference/asar/package.json` `protocols` |
| publisherName | ESL Gaming Online, Inc. / ESL Gaming GmbH / Moonsworth, LLC | Shipped `reference/app/resources/app-update.yml`, verbatim |
| Runtime | Electron 30.0.6 | `devDependencies` pin; original runtime (documentation/PROGRESS.md) |

Not specified in the config because the values were not recovered: `oneClick`/`perMachine`, the artifact/uninstaller name overrides and any registry-layout customization. electron-builder's defaults apply; the original installer used the default electron-builder NSIS layout (`$PLUGINSDIR/app-64.7z` payload, `nsis7z.dll`/UAC plugins, `$R0/Uninstall <name>.exe`), which suggests defaults, but installer behavior needs runtime observation on Windows.

Toolchain limitation: the NSIS target cannot be built in this sandbox (no Wine/NSIS); `npm run dist` / `npm run pack` are declared but unexecuted, and electron-builder itself is intentionally not pinned in `devDependencies` because the original builder version is not recovered. Verify `test/packaging.test.js` for the config assertions; producing an installer and comparing it against the original layout is pending a Windows build environment.

## Updater subsystem (round 3)

`src/updater.ts` was re-derived line-by-line against the 4.5.12 bundle and now pins the recovered semantics that the earlier paraphrase diverged from. Evidence offsets are background.js line numbers in the bootstrapped reference workspace:

- Configuration (1158-1163, 1242): `autoInstallOnAppQuit = false`, `autoDownload = false` — the reconstructed controller had imported `AUTO_DOWNLOAD` but never applied it.
- Queue (1121-1154, timers map 683-690): per-message-type 500 ms `setInterval` retry while the updater component is unmounted; a new event of the same type replaces the pending timer, so events coalesce per type with the latest args winning. `updater-mounted` (1393-1396) only flips the flag; pending timers pick it up on their next tick — there is no explicit flush.
- Payload fidelity (1182-1207): only `download-progress` carries data; `checking-for-update`, `update-available`, `update-not-available`, `update-downloaded` and `error` are forwarded without arguments (the paraphrase forwarded the update info with three of them).
- Install path (1182-1208): when `getActiveWindow() === updaterWindow` (842-848; the paraphrase tested a `webContents` URL substring plus focus instead), `ensureSafeQuitAndInstall` (1108-1120) removes the app `window-all-closed` listener and every window's close/closed listeners, then macOS uses `setImmediate -> quitAndInstall(true, true)` and Windows uses `setTimeout 1000ms -> native suicide() -> quitAndInstall(true, true) -> handleShutdown() -> app.exit()`. The recovered chain is the "processes do not terminate otherwise" sequence; the paraphrase had no native step at all.
- Network classification (1215-1221): exact message equality against six Chromium codes — `ERR_CONNECTION_CLOSE`, `ERR_NAME_NOT_RESOLVED` and `ERR_CONNECTION_TIMED_OUT` were missing from the paraphrase, which also used substring matching.
- Check paths: the startup check (1245-1262) downloads when the result carries a cancellation token and classifies its own failures (verbatim wording, including the bundle's "Network Error when checking downloading update" quirk at 1230-1236); the `check-for-updates` IPC handler (1390-1392) is a bare, not-awaited `autoUpdater.checkForUpdates()` with no download trigger and no catch — the paraphrase routed it through the downloading startup path.

`test/updater.test.js` (14 tests) pins all of the above with fake timers and structural fakes.

## Server-list and single-player discovery (round 4)

The two channels that were previously rejected on the `nbt` dependency are implemented (`src/server-list.ts`), with a self-contained NBT reader (`src/nbt.ts`) standing in for the bundle's prismarine-nbt 2.5.0 (background.js:15, reference package.json "prismarine-nbt": "2.5.0") so no new npm dependency enters the reconstruction. All evidence is `reference/asar/app/background.js` unless noted.

- Reader semantics are derived from the shipped copy (the library ships in `reference/asar/node_modules/prismarine-nbt`): async callback contract that never throws for malformed data, gzip magic detection (0x1f 0x8b) with zlib inflate, the Bedrock 8-byte header skip, format deduction big -> little -> littleVarint with the trailing-bytes EOF check (trailing data fails unless the next byte is 0x0A), and the captured output shapes — root `{type, name, value}`, compound children `{type, value}` keyed by name, list values `{type: elemType, value: [...]}` with bare compound/scalar items and tagged nested-list items, longs as `[hi, lo]` signed pairs (the shipped protodef's SignedBigInt64 JSON form).
- `get-server-list-file` (1409-1457): every recovered branch with its verbatim string — missing path (1456), missing `servers.dat` (1452), read failure `'Error parsing servers.dat' + err` (1420), empty file (1424), non-compound/missing-`servers` tree (1431), sync-parse throw (1443-1451) — and the whole parsed tree sent as `server-list-received` (1439); the renderer consumes `value.servers.value.value[i].{ip,name}.value` (reconstructed/renderer/src/server-list.js:404-416, bundle main.a563641a.js byte 1964092).
- `readPngFile` (1466-1480): icon bytes as a base64 data URL, no PNG validation (bundle behavior).
- `readLevelFile` (1483-1516): resolves `SKIP_FOLDER` on ENOENT (1488-1489), rejects with the recovered wording otherwise; the bundle's missing `return` after the error branch is preserved — the corrupt-payload log still fires after the promise settles — and the falsy-NBT path sends `single-player-list-error` WITHOUT settling the promise, the recovered hang quirk, pinned by test.
- `processFoldersInDirectory` (1518-1589) + `get-single-player-list-file` (1591-1621): `readdir {withFileTypes: true}`, dotted-folder and file skips, one `{levelInfo, image, index, folderName}` per world as `single-player-list-received` (icon 1564-1574, no-icon 1575-1584), the `'{[]}'` quick-launch clear for empty/missing saves (1529-1540, 1610-1621) and the recovered per-folder/readdir error strings (1585-1589).

`test/server-list.test.js` (12 tests) pins the reader against synthetic wire fixtures and — when the reference workspace is bootstrapped — differential-tests the reader's output deep-equal against the SHIPPED prismarine-nbt parser; the handler tests run against real temp directories. `test/main-surface.test.js` exercises the wired channels.

## Tray surface (round 5)

The tray block rejected in the round-2 sweep is implemented in `showMainWindow` (background.js 1003-1056), verbatim:

- Context menu via `Menu.buildFromTemplate` with the three recovered items — `Show Badlion Client` -> `mainWindow.show()`, `Minimize to Tray` -> `mainWindow.hide()`, a separator, `Quit` -> `mainWindow.close()` — each guarded with the bundle's `mainWindow && !isDestroyed() && webContents` check (1006-1034), including the bundle's own comments.
- Icon path per platform (1036-1042): Windows `icon.ico`, otherwise `small/small.png`, resolved against the app dir (`__dirname` in the bundle; the reconstruction's `resources/` directory, which electron-builder already packages). `logger.info('path to icon', iconpath)` preserved.
- `new Tray(nativeImage.createFromPath(iconpath))` (1048), `setToolTip('Badlion Client')` (1049), `setContextMenu` (1050) and the `double-click` -> `mainWindow.show()` handler (1052-1055).
- Teardown at all three recovered sites: `handleShutdown` (1079-1082), `before-quit` (1819-1822) and `will-quit` (1833-1835). The bundle rebuilds the menu and creates a fresh Tray on every `showMainWindow` call (the recovered behavior — the old instance is only replaced); mirrored.
- The tray icons are recovered assets copied from the 4.5.12 app bundle into `resources/` (`icon.ico` sha256 3d20dbc4…, `small/small.png` sha256 871736ee…, plus the shipped `small/small@1.25x.png`).

`test/main-surface.test.js` pins the menu template, item behaviors, the per-platform icon paths and the three destroy sites with a recording Tray fake.

## Window-state persistence (round 6)

The last rejected surface from the round-2 sweep is implemented: the module-scope `createWindow` factory (background.js 44-134) lives in `src/window-state.ts`, replacing fs-jetpack (background.js:11, "fs-jetpack") with the equivalent fs contract (JSON read or undefined on missing/corrupt; atomic write via temp file + rename). Both call sites are wired: `createWindow('main', windowSettings)` (888) through `initMainWindow` and `createWindow('chat', chatWindowSettings)` (2346) through `createChatWindow`.

- Restore (51-78): `window-state-<name>.json` from the Electron userData directory; restored width/height clamped to the recovered minWidth/minHeight; the disabled non-resizable block preserved as a comment.
- Bounds check (87-98): the truthy x/y/width/height requirement is preserved — a window resting at x=0 or y=0 resets to the centered defaults on the next launch (recovered quirk, pinned by test).
- Reset (100-121): out-of-display states center on the primary display. The main window settings carry no width/height (585-602), so its `resetToDefaults` returns {} and Electron's default placement applies; the chat window (1000x720) is centered (460/180 on a 1920x1080 display).
- Save (123-131): on every 'close', skipped position update while minimized/maximized (the file still writes), atomic replace, `failed to save state` log on write failure.
- deps additions: `userDataPath` (app.getPath('userData')) and `screen.getAllDisplays`.

`test/window-state.test.js` (7 tests) pins restore, clamping, the truthy-bounds quirk, the corrupt-file fallback, atomic save, the minimized/maximized skip and the write-failure log.

## Asset cache webserver (round 7)

The last rejected surface from the round-2 sweep that was statically recoverable is implemented: the asset cache webserver (background.js 1731-1754) lives in `src/asset-cache.ts`. It uses the exact dependency versions shipped in the 4.5.12 asar (`node_modules/express/package.json` -> 4.20.0, `node_modules/express-asset-file-cache-middleware/package.json` -> 1.3.0, resolving node-fetch 2.7.0 / get-folder-size 2.0.1 like the shipped tree).

- One express route, verbatim chain (1732-1741): `GET /assets/:asset_id` sets `res.locals.fetchUrl = https://assets.badlion.net/client/launcher_cache/<asset_id>`, then the shipped `fileCacheMiddleware({ cacheDir: path.join(appDataPath, '/Badlion Client/tmp'), maxSize: 128 * 1024 * 1024 })`, then the final handler answering `res.locals.buffer` with the middleware-derived `Content-Type`/`Content-Length`.
- The server listens on `PORT + 1` = **6466** (`const PORT = 6465` at 840, `app.listen(PORT + 1)` at 1747). The windows never load from it — app.html/updater.html/chat.html all use `loadFile` (897/1769/2349).
- Boot position preserved: between the `--login opensMinimized` check (1724-1729) and the puny-monitor shrink (1755-1761), recorded by `test/boot-order.test.js`; the starter is injected through `WiringDeps.startAssetCacheServer` so tests never bind the port, and production passes the real implementation from `src/main.ts` (`app.getPath('appData')`, 1712).
- Error handling mirrors the bundle: the whole setup sits in a try/catch and a listen failure logs `local express server failed to startup` (1750-1752); the success log `local express server setup` fires right after `listen()` is initiated (1749).
- Shipped quirks pinned by `test/asset-cache.test.js` (9 tests), all recovered behavior, not fixed: the middleware's non-recursive `mkdirSync` makes a fresh `<appData>` root (no `Badlion Client` parent — the bundle creates it nowhere; background.js references it only at 1738) answer 500 with ENOENT; the cache layout is `tmp/<bucket1>/<bucket2>/<sha256>/<base64("contentType:contentLength")>`; warm hits touch the file (utimesSync) and never fetch; LRU eviction removes entries in atime order via unlink+rmdir and logs an error on the emptied tree (`unlinkSync('')`); the middleware catch answers `res.status(500).send(e.message)`. Tests run fully offline by redirecting the middleware's internal `require('node-fetch')` to a local fixture server through the require cache.

## Verify

```sh
npm install        # ELECTRON_SKIP_BINARY_DOWNLOAD=1 to skip the runtime binary
npm run typecheck
npm test           # builds dist/ then runs node --test over the explicit file list in package.json
```

Catalog snapshot tests extract the whitelists and channel literals from `reference/asar/app/background.js` + `preload.js` (bootstrapped by `scripts/bootstrap_reference.sh`, gitignored) and skip gracefully when the corpus is absent.

## Run

Requires the Electron runtime (`npm run build && npm start`). Without a reconstructed native core the launcher boots into the error path — this matches the original behavior when its native module fails to load.

## Layout

```
src/main.ts            Electron entry: fork the native host at module scope, wire on the load report
src/main-wiring.ts     recovered boot sequence, ipc handler surface, app hooks (P1/P2)
src/preload.ts         contextBridge (launcherApp API, bundle-shape launchApp transport)
src/ipc-channels.ts    recovered IPC whitelists + launchApp transport constants
src/streams.ts         streams transport (send-streams-request, setStreamsCallback fan-out)
src/single-player.ts   quick-launch worlds-json handlers (fs only)
src/native-client.ts   RPC client for the forked native host child
src/child-process.ts   child entry hosting the native core
src/updater.ts         electron-updater controller (recovered flow)
src/updater-config.ts  controlled update feed configuration
src/version-manifest.ts  available-versions parsing/selection + recently-used cache
src/jvm-args.ts        setAdditionalArgs 12-arg push, memory bounds, launcher dirs
src/launch-pipeline.ts launch/jar-update/java-check wire shapes + status tables
src/launch-marshalling.ts  launch-app-invoke-method wire-shape validation + result classifiers
src/broker-consumer.ts    messageBroker registration, parse/forward pipeline, main-direction consumers
src/oauth-window.ts       Microsoft OAuth window lifecycle + completion senders
src/window-surface.ts     window-state helpers + auth fan-out primitive
src/nbt.ts                self-contained NBT reader (prismarine-nbt 2.5.0 parse semantics)
src/server-list.ts        get-server-list-file + single-player discovery handlers
src/window-state.ts       createWindow factory: per-window bounds persistence (jetpack fs equivalent)
test/                  node --test suites over the compiled dist/ modules (explicit file list in package.json)
resources/             window shells (index.html boot window, app.html, chat.html), boot/updater renderer slice (renderer.js, own code), renderer.css, the recovered tray icons (icon.ico, small/), and the built renderer bundles (renderer-app.js / chat-app.js from reconstructed/renderer)
```
