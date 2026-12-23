# Wing native-core (reconstruction skeleton)

Reconstruction of the Badlion Client 4.5.12 native launcher core host: the child process behind `app/child-process.js` that loaded `native-modules/launcher.node` and answered RPC from the launcher main process. The original core is a native module (embedded type names: `LaunchMinecraftWorker`, `CheckJavaWorker`, `SetJavaWorker`, `CloseMinecraftWorker`, `versionservice`/`MinecraftPatcherService` gRPC stubs); this package provides the JS host, the function registry, the statically recovered jar-update state machine, the streams service bridge (`sendStreamsMessage` over `streams.StreamService/ClientStream`), and the Microsoft OAuth flow driver.

## Wire protocol

Request (main -> child), identical to the original `app/background.js` `callNativeFunction`:

```
{ functionName, args, callbackId, functionsToSend }
```

`functionsToSend` lists argument indexes the main process replaced with `null` placeholders (JSON IPC cannot carry functions); the child rebuilds a callback shim at every listed index and forwards later invocations as callback replies.

Replies (child -> main) follow the skeleton (`reconstructed/launcher/src/native-client.ts`), which is the transport this package is message-for-message compatible with. Field-name deviations from the original `app/child-process.js` (same shape, different spelling):

| Skeleton (this host) | Original 4.5.12 |
| --- | --- |
| `{ type: 'node_child_process_load', status, error? }` | identical |
| `{ type: 'native_result', callbackId, result }` | `{ type: 'node_child_process_return_value', callback_id, value }` |
| `{ type: 'native_error', callbackId, error }` | `{ type: 'node_child_process_error', callback_id, error }` |
| `{ type: 'native_callback', callbackId, index, args }` | `{ type: 'node_child_process_callback', callback_id, callback_index, callback_args }` |

The original main-process handler rejects with the literal string `'native function not found'` and ignores the error payload; the skeleton rejects with `new Error(String(msg.error))` and forwards the payload. This host targets the skeleton behavior. The payloads carried by `node_child_process_callback` are catalogued per method in "Round 3 — callback payload schemas" below.

## Registered functions

The complete statically recovered launchApp surface: **46 names** = 10 from `reference/asar/app/background.js` direct `launchApp.<name>` call sites + 34 renderer `invokeLaunchAppMethod("<name>")` literals in `static/js/main.a563641a.js` / `static/js/main.ce9e20dd.js` (reached through preload's `launch-app-invoke-method` IPC and dispatched by `background.js` line 1273 onto the same Proxy-backed launchApp object, i.e. the same child RPC wire) + the preload-only `setJWT` (round 4; preload.js:316-321 calls `invokeLaunchAppMethod('setJWT', ...)` directly, so no renderer-bundle literal exists) + the reconstructed `checkForJarUpdates`. The call-site walk originally counted 9 background names: `setStreamsCallback` was missed because its call site spans a newline (`launchApp` + `.setStreamsCallback`, background.js:198-199). **13 names are reconstructed** — 6 background (`sendStreamsMessage`, `setStreamsCallback`, `messageBroker`, `microsoftOAuth`, `newMicrosoftOAuth`, `cancelMicrosoftOAuth`), 2 renderer jar-update (`checkForJarUpdates`, `checkForBackgroundJarUpdates`), and the 5 round-4 js-determined commands (`setAdditionalArgs`, `setMinecraftDir`, `setJavaDir`, `logout`, `cancelBackgroundPatching`); the remaining 33 are guarded stubs (see "Round 4 — launchApp surface sweep").

- background.js direct calls, reconstructed: `sendStreamsMessage`, `setStreamsCallback`, `messageBroker`, `microsoftOAuth`, `newMicrosoftOAuth` (1 call site each), `cancelMicrosoftOAuth` (2 call sites)
- background.js direct calls, guarded stubs (wire shape validated, behavior native): `suicide`, `sendScreenshot`, `launchBLCOnBoot` (2 call sites each), `sendAnalyticStats` (1)
- renderer only, reconstructed: `checkForJarUpdates`, `checkForBackgroundJarUpdates`; round-4 commands: `setAdditionalArgs`, `setMinecraftDir`, `setJavaDir`, `logout`, `cancelBackgroundPatching`
- renderer only, guarded stubs (occurrence counts): `getMinecraftDir` (5), `isClientOpen` (5), `setAdditionalArgs` → implemented (4), `getAlts`, `getOperatingSystemInfo`, `openPathSelector`, `removeAlt`, `saveActiveAlt`, `setJavaDir` → implemented, `setMinecraftDir` → implemented (2 each), `cancelBackgroundPatching` → implemented, `checkForJavaVersion`, `closeClient`, `customJarVersion`, `getAvailableVersions`, `getDefaultJavaDir`, `getDefaultMemory`, `getDefaultMinecraftDir`, `getDesktopDimensions`, `getJavaDir`, `getMaxMemory`, `hasOptifineInstalled`, `installOptifine`, `isAnticheatInstalled`, `isBLCLaunchedOnBoot`, `isClientOpen`, `launchClient`, `logout` → implemented, `registerAccount`, `restartMachine`, `submitLogs`, `uninstallAnticheat` (1 each)
- preload only, guarded stub: `setJWT(jwt, success)` — preload.js:316-321 forwards the callback value verbatim to `backend-auth-state-complete`

Each guarded stub validates the recovered argument wire shape first (wrong-arity/wrong-type calls reject with the shape wording; correct-shaped calls fail with `not reconstructed: <name>`); names missing from the registry fail with `native function not available: <name>`. Per-name verdicts, decision tables and evidence live in "Round 4 — launchApp surface sweep" below.

## Jar-update machines

Both variants share the recovered 54-state machine (`src/jar-update.ts`, module 34205 key order, phases baseCheck -> checkingVersion -> prepareForUpdate -> badlionAssets -> downloadMcDependencies -> downloadGameAssets -> downloadPatch -> patchFiles -> completed). Every event is a JSON string; progress fields sit at the TOP LEVEL of the parsed payload and `extra_data` carries only `fileName` (the renderer falls back to its own `BLClient.jar` constant when absent). Field placement was catalogued from the renderer data-callback switches: `{percent:()=>t.percent}`, `{bytesPerSecond:()=>t.bytesPerSec}`, `{name:()=>t.name}`, `{fileName:()=>extra_data.fileName}`. The renderer switch also handles `assetsUpdateFound` and `checkBLJarHashProgress` (a UI alias grouped with the hash states, not a 34205 machine key); neither is emitted.

`checkForJarUpdates(uuid, v1..v5, onData, onDone)`: `updateFound` event, then the 54 states, then integer completion code 0 on the done callback. The six value-argument semantics are not recovered — validated defensively (uuid string, no functions, both callbacks present). Completion-code documentation for nonzero codes (-9/-13/-23/-25/-26/-27/-29/-31/-32/-33/-34/-36) lives in `src/jar-update.ts`.

`checkForBackgroundJarUpdates(uuid, versions, 4, onData, onDone)` (`src/jar-update-background.ts`): `versions` is an array of `{mcVersion, insiderBuild, testBuild, optifine}` built by the renderer from jsonStorage `recently_used_versions` (launched within 30 days, plus lettered/snapshot versions); the literal `4` sentinel is passed through (semantics not recoverable). Every event carries a top-level `mcVersion`; the done callback receives an OBJECT keyed by mcVersion with per-version completion codes (renderer switch: 0 = done updating, -36 = silent skip, default = error). This reconstruction walks the machine per version sequentially and always reports 0 per version.

Placeholder values (monotonic percent, empty names, 0 bytesPerSec, `BLClient.jar` fileName) stand in for native patcher output. Patch-server contact, file layout, and hash logic are deliberately absent.

## Streams bridge

`sendStreamsMessage`, `setStreamsCallback`, and `messageBroker` are reconstructed from `background.js:177-290` and `:148`. The wire contract: `sendStreamsMessage` receives ONE JSON-string argument `{service, streamsMessageId, data}` and RESOLVES with an integer code — `0` (SUCCESS_CODE) or one of `SEND_MESSAGE_ERROR_CODES` (`-1` INVALID_ARGUMENTS, `-2` NOT_LOGGED_IN, `-3` RATE_LIMITED, `-4` INVALID_REQUEST_JSON, `-5` PROTECTED_FIELDS_USED, `-6` INTERNAL_ERROR); it never rejects for expected failure modes (background.js:264-289 switches on the resolved code). Responses do not travel on the send promise: the native core invokes the callback registered through `setStreamsCallback` with every incoming message (a JSON string carrying the same `streamsMessageId`), and the main process routes by id (background.js:236-253) or forwards to both windows as `receive-streams-message` (background.js:203-208). The callback setter resolves `0` ("registered") — any other value blocks requests main-side (background.js:227-229). `messageBroker` registers the native->main event broker with TWO callbacks (`onData`, `onEnd` per background.js:148-167 — the bundle passes `(data) => {...}, () => {}`; the end callback's trigger semantics are not statically recoverable and this host never invokes it). Its event catalog and emission surface live in `src/broker.ts` — see "Broker event surface" below.

Routing is real end to end: the payload is wrapped into the recovered `streams.StreamsByteMessage` (`bytes message = 1`), sent through the typed `streams.StreamService/ClientStream` client (`reconstructed/grpc`, `wing-grpc` dependency) over the injected `Channel`, and the response frame is decoded and delivered to the registered callback. Transport failures resolve `-6` (INTERNAL_ERROR); a missing `Channel` rejects with an explicit configuration error (a config state the original never had). NOT-RECONSTRUCTED, deliberately: the application-layer encryption of the ByteMessage payload (frames carry the raw payload bytes; tests echo them over the real codecs), the login-state gate behind `-2`, rate limiting behind `-3`, protected-field rules behind `-5`, and the native trigger conditions that would emit broker events (see "Broker event surface").

## Broker event surface

Registration contract (background.js:145-168): the main process JSON.parses each broker message; an `event` field makes it forward THE WHOLE STRING verbatim to the renderer (`webContents.send(obj.event, data)`, background.js:155) and to its own fan-out (`nativeEventHandler.emit(obj.event, data)`); unparseable messages and missing `event` are logged and dropped, and handler exceptions are caught (background.js:150-166). The recovered catalog (`BROKER_EVENT_CATALOG` in `src/broker.ts`) — nine events, each with consumer behavior and provenance:

| Event | Direction | Payload | Evidence |
| --- | --- | --- | --- |
| `copy-image` | main | `{path: string}` | background.js:1884-1908 (`nativeEventHandler.on`) |
| `open-microsoft-prompt` | main | none consumed | background.js:1910-1913 |
| `close-microsoft-prompt` | main | none consumed | background.js:1914-1921 |
| `check-auth` | renderer | none consumed (handler re-polls `getAuthStatus`) | main.a563641a.js (recovered module 13716) + preload.js:96 whitelist; no background.js send site; dual-path — the bundle's only echo self-invocation targets it (relay at background.js:1384-1389) |
| `sanity-error` | renderer | `{err: number, server?: string}` (err -4 reads `server`) | main.a563641a.js `receive("sanity-error")` + preload.js:94 whitelist; no background.js send site |
| `launcher-error` | renderer | `{err: number}` (nonzero opens launch-error-modal) | main.a563641a.js `receive("launcher-error")` + preload.js:95 whitelist; no background.js send site |
| `minecraft_start` | renderer | none consumed (handler takes no payload) | main.a563641a.js `receive("minecraft_start")` + preload.js:87 whitelist; no send site in background.js or child-process.js |
| `minecraft_stop` | renderer | none consumed (handler takes no payload) | main.a563641a.js `receive("minecraft_stop")` + preload.js:88 whitelist; no send site in background.js or child-process.js |
| `restart_machine` | renderer | none consumed (handler takes no payload) | main.a563641a.js `receive("restart_machine")` + preload.js:83 whitelist; no send site in background.js or child-process.js |

Classification comes from a full sweep of the app bundle: every one of the 33 `API_BRIDGE_RECEIVE_WHITELIST_CHANNELS` entries is accounted for against every send site in `background.js` and `child-process.js` plus the renderer bundles' `echo` self-invocations (exactly one exists). Renderer-direction events with no sender anywhere — `sanity-error`, `launcher-error`, `minecraft_start`, `minecraft_stop`, `restart_machine` — are broker-only: the forward (background.js:155) is the only path that can deliver their channels to the renderer. `check-auth` is dual-path: it also has no background.js send site, but the bundle's only echo self-invocation targets it (`invoke("echo","check-auth")` through the generic relay at background.js:1384-1389), so a renderer-internal trigger is statically possible alongside the native broker path; the consumer behavior is identical on both. Checked and NOT broker events, deliberately not emitted: jar-update/patcher progress (travels through the `invokeLaunchAppMethod` callbacks — no jar channel exists in the preload receive whitelist), `update-available`/`-not-available`/`-downloaded`/`download-progress`/`error` (electron-updater via `queueUpdaterMessage`, background.js:1166-1212), `settings-update`/`chat-settings-update`/`chat-window-set-view` (renderer->main->renderer echoes, background.js:2288-2321), `microsoft-oauth-flow-end`/`-new-oauth-flow-end`/`-new-oauth-flow-end-with-info` (sent directly by the main process, background.js:1969/1988/1998), `json-storage-get-database`/`-set-value` (renderer->main request paths answered by `event.returnValue`/handle resolution, background.js:530-546), and `set-single-player-json-received` (whitelisted at preload.js:105 but statically unused — no sender and no consumer anywhere in the bundle).

This host wires NO automatic emission sites: the trigger conditions for all nine events live inside the native dll (screenshot copy flow, native OAuth window prompts, auth-state changes, launch sanity checks, game-process start/stop, machine restart) and are not statically recoverable, so flows stay silent. `emitBrokerEvent(event, payload)` implements the recovered serialization contract (`{event, ...payload}`) with catalog-name enforcement, for tests and any future runtime-verified flow. Pre-registration policy: events emitted before `messageBroker` registration are buffered and flushed in emission order at registration — a labeled RECONSTRUCTION DECISION, not recovered behavior (the bundle registers the broker at startup and shows no pre-registration emission pattern).

## Microsoft OAuth driver

The main process owns the browser flow: it loads the recovered authorize URL (background.js:2116-2119 — `login.live.com/oauth20_authorize.srf`, `client_id=00000000402b5328`, `response_type=code`, Xboxlive scope, `oauth20_desktop.srf` redirect; pinned verbatim by a test, and documented in reconnaissance/NETWORK.md line 56), intercepts the redirect (background.js:2064-2095), and handles OAuth error values MAIN-side (`access_denied` -> 1, `server_error`/`temporarily_unavailable` -> -22, other -> -23; never reaching the native core). The native core is called ONLY with a captured code: `microsoftOAuth(code, onData)` then performs the login.live.com code exchange (documentation/PROGRESS.md: "code exchange via native core") and later invokes `onData`, whose payload the main process forwards verbatim to the renderer as `microsoft-oauth-flow-end` (background.js:1966-1972).

NOT-RECONSTRUCTED, deliberately: the token exchange itself — no token endpoint exists anywhere in the shipped bundle (0 hits for `oauth20_token` in `reference/asar/app`). The exchange is injected (`microsoftTokenExchanger`); without one the driver rejects with the documented not-reconstructed error. Same for `newMicrosoftOAuth(accountInfo, onData)` (the native account-link completion; `newMicrosoftAccountCompleter`) — its payload is forwarded as `microsoft-new-oauth-flow-end-with-info` (background.js:1994-2000). `cancelMicrosoftOAuth(onData)` (background.js:2105, 2214) marks an in-flight exchange cancelled (a late exchanger result is swallowed, matching the destroyed-window flow) and resolves without invoking its callback (the main process ignores it).

## Round 3 — callback payload schemas

Every `node_child_process_callback` dispatch and every `callback_args` consumer is catalogued in `src/protocol.ts` (`CALLBACK_PAYLOAD_SCHEMAS`, `REJECTED_CALLBACK_PAYLOADS`) as an additive typed extension: the wire messages themselves are untouched (the launcher skeleton and the e2e suite pin them).

Transport, re-verified against the extracted bundle in this workspace: the child replaces every `functionsToSend` argument with a shim that sends `{ type: 'node_child_process_callback', callback_id, callback_index, callback_args }` (child-process.js:34-42, field at :36); the main handler rehydrates the dispatch positionally — `callbacks.get(msg.callback_id).functions.get(msg.callback_index)(...msg.callback_args)`, with the map built by `callNativeFunction` (background.js:2395-2401 and :704-722); the renderer relay forwards the same array as `event.sender.send('launch-app-invoke-callback-response', invocationHash, { index, callbackArgs })` (background.js:1273-1293).

Recovered schemas — 21 entries over 16 methods; each pinned by a test asserting exact field names plus a decoded example, with the evidence offsets quoted in the assertion message:

| Method | Callback index | callback_args | Evidence |
| --- | --- | --- | --- |
| `messageBroker` | 0 | JSON string; `event` consumed main-side, rest forwarded verbatim | background.js:148-167 |
| `setStreamsCallback` | 0 | JSON string; `streamsMessageId` consumed, rest opaque | background.js:198-209, 236-253 |
| `launchClient` | 5 | progress JSON `{type, percent?, name?, bytesPerSec?}` | main.a563641a.js:1649893, :1644672 |
| `launchClient` | 6 | integer status code (module 51401 XU enum) | main.a563641a.js:1639953, :1643860 |
| `installOptifine` | 4 | progress JSON `{type, percent?, bytesPerSec?}` | main.a563641a.js:1652732, :1652822/1653411/1654000 |
| `installOptifine` | 5 | integer done code (only 0 consumed) | main.a563641a.js:1654461 |
| `hasOptifineInstalled` | 4 | integer (0 = installed) | main.a563641a.js:1652230 |
| `checkForJarUpdates` | 6 | progress JSON `{type, extra_data?, percent?, bytesPerSec?, name?}` | main.a563641a.js:21097, :1933080 |
| `checkForJarUpdates` | 7 | integer completion code | main.a563641a.js:27095-27930 |
| `checkForBackgroundJarUpdates` | 3 | same fields + top-level `mcVersion` | main.a563641a.js:14151, :14059 |
| `checkForBackgroundJarUpdates` | 4 | object keyed by mcVersion -> completion code | main.a563641a.js:20225 |
| `checkForJavaVersion` | 0 | progress JSON `{type, percent?, extra_data?: {java?}}` | main.ce9e20dd.js:1958632, :1947225 |
| `checkForJavaVersion` | 1 | integer (0 -> resolve(false), -1 -> reject, other -> resolve(true)) | main.ce9e20dd.js:1947225-1947382 |
| `closeClient` | 0 | integer (0/-1/-2 quiet, -3 force-quit failure) | main.a563641a.js:11161 |
| `customJarVersion` | 1 | JSON `{err}` | main.a563641a.js:1824492 |
| `getAvailableVersions` | 0 | JSON `{versions: [{version, buildType, latest?, displayName?}]}` | main.a563641a.js:1994595, :1995741 |
| `getAuthStatus` | 0 | integer (0/-11 handled) | main.a563641a.js:1945607 |
| `validateSession` | 1 | integer | main.a563641a.js:2095062 |
| `registerAccount` | 2 | `(code: number, err?: string)` — err enum INVALID_DATA / INVALID_EMAIL / BLOCKED_EMAIL / EMAIL_ALREADY_IN_USE / ALREADY_ACTIVATED / EMAIL_SENDING_FAILED / ALREADY_REGISTERED | main.a563641a.js:2095187 |
| `submitLogs` | 0 | `(code: number, link: string)` — 0 navigates to `/bug-report?link=<link>` | main.a563641a.js:1655683 |
| `setJavaDir` | 1 | integer (0/-1/-2/-3/-4) | main.a563641a.js:1691802, :7060 |

Explicit rejections (genuinely opaque, recorded in `REJECTED_CALLBACK_PAYLOADS`): `sendAnalyticStats`[1], `suicide`[0], `sendScreenshot`[1], and `cancelMicrosoftOAuth`[0] consume nothing (no-consumption); `launchBLCOnBoot`[1] is logging-only; `microsoftOAuth`[1] and `newMicrosoftOAuth`[1] are forwarded verbatim with no decode anywhere in the bundle (forwarded-verbatim); `messageBroker` onEnd[1] is a positional noop; `setMinecraftDir` passes no callback at any recovered call site (no-recovered-call-site, main.a563641a.js:7060 + :1691487).

Jar-update machine corrections (P2; done switch at main.a563641a.js offsets 27095-27930, string table module 50188 at 27932): `-27` dispatches the Minecraft-update countdown starter (module 69448 Qg, offset 2161955) — not an assets error; `-33` is the unsupported-Windows (10/11 required) modal — the already-open text belongs to the `isClientOpen` pre-launch guard (offset 1652067); `-34` is the too-old-for-Minecraft-1.17+ modal. Switch-only case labels are now documented in `STATE_PAYLOAD_SHAPES`: `unzipBadlionAssetsReceiveRate` (offsets 22891 primary / 15898 background, percent group) and `fetchingUpdateInformation` (offset 20003, background switch only, no fields); the background switch additionally lacks `cancellingBackgroundPatching` (primary-only, offset 26996). Lettered versions are only pushed when a `snapshots` key exists in `recently_used_versions`, and the `patchFiles` phase carries `repeated:3` in module 34205. The recovered `checkForBackgroundJarUpdates` call site (5 arguments, done callback receiving the per-version codes object) is confirmed against the reconstruction — no code change needed.

`setup:grpc --declaration` (P3): the declaration output IS consumed. `wing-grpc`'s package.json exposes `"types": "dist/src/index.d.ts"`, and native-core resolves it (`src/streams-bridge.ts:43`, `test/streams-auth.test.ts:13` import from `wing-grpc`); the CLI flag also mirrors the sibling tsconfig's own `"declaration": true`. Kept and documented rather than dropped.

Launcher-side divergence notes for the coordinator (launcher-owned, untouched here): `planInstallOptifineCall` (reconstructed/launcher/src/launch-pipeline.ts:159-165) models 5 arguments with one callback, while the bundle passes 6 (progress at 4, done at 5; main.a563641a.js:1652732/:1654461); `planCheckForJarUpdatesCall` (launch-pipeline.ts:112-125) models the wrapper-level 7-argument call with its 7th argument labeled "progress", while the native wire call issued by module 65094 P is 8 arguments (progress 6, done 7) — native-core keeps the wire truth and validates 8.

## Round 4 — launchApp surface sweep

Every launchApp name now carries a recovered per-name wire contract: exact argument list (count, order, types), callback positions, and the consumer switch the renderer or background.js runs on. The contracts live in `src/launchapp-surface.ts` (`LAUNCHAPP_CALL_SHAPES`) and drive (1) the guard every native-boundary stub runs before its honest rejection — wrong-arity/wrong-type calls reject with the shape wording, correct-shaped calls keep `not reconstructed: <name>` — and (2) the five js-determined command implementations. Renderer evidence is quoted at byte offsets of `invokeLaunchAppMethod("<name>"` in `main.a563641a.js` (A) / `main.ce9e20dd.js` (B); callbacks are the `__invokeLaunchAppMethod__callback__` placeholders (preload.js:183, rebuilt at background.js:1283-1285).

Verdicts over the former 37 stubs: **5 js-determined (implemented), 32 native-boundary (guarded), 0 no-evidence** — every name had at least call-site evidence, so no pattern-search rejections were needed. One NEW name was discovered: `setJWT`, reachable only through preload's own relay users (preload.js:316-321; also `suicide` at preload.js:228), which the renderer-bundle literal scan could never see. The surface grows 45 -> 46.

### Implemented commands (js-determined)

| Name | Recovered call shape | Decision table / behavior | Evidence |
| --- | --- | --- | --- |
| `setAdditionalArgs` | 12 value args, no callbacks (fire-and-forget) | every argument is a renderer-persisted jsonStorage value transmitted as a bundle: `-Xmx${memory}M` or "", resolution width/height (fallback {854,480}, module 44743 `J`), show_servers, debug_mode, offline_mode, blc/mc log retention ("forever" fallbacks), backup_java, show_blc_in_discord, enable_garbage_collector, `1024*(background_download_speed??100)`; resolved value ignored at all 4 sites | A:6100 (module 80434 startup), A:1692680 (module 89219 debounced re-send), A:1936818 (module 55928 play panel), A:1972714 (module 40703 quick launch) |
| `setMinecraftDir` | `(path: string)` ("" allowed), no callbacks | the renderer persists `client_mc_path` via jsonStorage BEFORE the call, then pokes `check-auth` over the echo relay; resolved value ignored — the reconstructable behavior is shape validation + ack | A:7072 (module 80434 echo of the stored value), A:1691300 (module 89219 persists-then-transmits) |
| `setJavaDir` | `(path: string, cb[1] code)` | recovered codes from the renderer's error strings: 0 ok (renderer then persists `client_java_path`), -1 "No path specified", -2 "Path does not exist", -3 "Not a valid Java version. Must be at least Java 8 and point to the bin directory containing java executable", -4 a native condition the renderer deliberately does NOT surface (never emitted by this host). The -3 probe is a labeled decision: java executable checked at `<path>/java(.exe)` and `<path>/bin/java(.exe)`, the >= Java 8 rule enforced when a standard `release` file (dir or parent) states JAVA_VERSION; no java process is executed | A:7165 (module 80434), A:1691802 (module 89219 code table) |
| `logout` | `()`, no callbacks | fire-and-forget after the grpc `BL.auth.logout()`; the renderer routes to /login through its own logoutCallback; native-side token clearing not observable | A:4672315 (module 71455 core-auth actions) |
| `cancelBackgroundPatching` | `()`, no callbacks | the renderer awaits it and then dispatches the patcher UI reset itself (module 75097); this host stops an in-flight `checkForBackgroundJarUpdates` walk BETWEEN versions through the shared controller. NOT recovered: whether the native core reports the cancellation on a progress channel (`cancellingBackgroundPatching` is a 34205 machine key handled only by the primary switch) and whether the interrupted walk's done callback still fires — this host stops silently and never calls the cancelled walk's done callback | A:11741 (module 75097) |

### Native-boundary guards (wire contract recovered, value computed in launcher.node)

| Name | Recovered call shape | Consumer switch (what the renderer/main does with the result) | Evidence |
| --- | --- | --- | --- |
| `getMinecraftDir` | `()` awaited string | OS .minecraft path; native value consulted FIRST at 4/5 sites with the jsonStorage `client_mc_path` fallback (reverse at the server-list site) | A:1964005 (53813), A:1978841 + A:1981092 (40703), A:1989207 (94523), A:2058239 (44743) |
| `getJavaDir` | `()` awaited string | settings initialValues `javaDir`, `client_java_path` fallback | A:2058347 (44743) |
| `getDefaultJavaDir` / `getDefaultMinecraftDir` | `()` awaited string | settings initialValues defaults; NO jsonStorage fallback at all (`|| ""`) | A:2058549 / A:2058464 (44743) |
| `getMaxMemory` / `getDefaultMemory` | `()` awaited number | memory input validator (integer within [min,max]) + the `-Xmx` construction; fallbacks 9999/1024; no renderer RAM detection exists | A:2058084 / A:2058160 (44743), validator A:1692600 (89219) |
| `getDesktopDimensions` | `()` awaited `{width,height}` | resolution clamp `maxDimensions` (fallback {1200,1000}); `minDimensions` is a renderer CONSTANT {854,480} (44743 `J`) — only the max side is native | A:2058628 (44743) |
| `getOperatingSystemInfo` | `()` awaited `{operating_system, "64bit"}` | chat settings + app-root init (retried on a 5s interval until success); selectors test `operating_system.indexOf("Windows")`/Mac/Linux; the deprecated-OS modal reads `"64bit"`; the web fallback (`getOS()`) proves the renderer needs the native value in electron mode | A:1657720 (52234), A:1669751 (41362), shape via module 80344 (A:2166040), fallback A:1674262 |
| `isClientOpen` | `()` awaited boolean | pre-launch guard ("Client is already open." refusal), shutdown-confirm modal (unless `always_shutdown_when_mc_is_running`), chat-notification suppression, updater restart countdown (first `.then(!t)` or a 10s poll) | A:1652043 (63016), A:1736605 (29179), A:2037072 (82318), A:2170938 (75222) |
| `isBLCLaunchedOnBoot` | `()` awaited boolean | settings initialValues; compared strictly with `!0`/`!1`; the actual OS registration travels the separate `start-on-system-boot` channel | A:2059777 (53833), A:1697697 (89219) |
| `openPathSelector` | `()` awaited `{errorcode, path?, javaPath?}` | native folder dialog: 2 = silent cancel, 1 = sanitized override (javaPath written into the input), 0 = proceed into setMinecraftDir/setJavaDir | A:1690083 + A:1690652 (module 89219) |
| `suicide` | `(cb[0])` | teardown before `quitAndInstall` (update-downloaded, non-mac) and updater-window close; renderer-reachable via preload `shutdown()`; callback consumes nothing | background.js:1199-1204, :1803-1807, preload.js:228-230 |
| `sendScreenshot` | `(boolean, cb[1])` | `copy-image` DLL event ack (true = image copied, false = invalid image); callback no-op | background.js:1884-1908 |
| `sendAnalyticStats` | `(json string {isVisible}, cb[1])` | 1s main-window visibility poll (fires only on transitions); callback is "not doing anything atm" | background.js:1063-1072 |
| `launchBLCOnBoot` | `(string, cb[1])` | string gate `typeof val === 'string' && isWindows` (mac uses `setLoginItemSettings` instead); values 'yes'/'no'/'minimized' from `start-on-system-boot` or the `--setlogin` argv token; callback logs only | background.js:1367-1375, :1692-1704 |
| `checkForJavaVersion` | `(cb[0] progress, cb[1] code)` | 0 -> resolve(false), -1 -> reject, other -> resolve(true); progress `extra_data.java` = backup/alpha/alpha21 | main.ce9e20dd.js:1947359, :1958632 |
| `closeClient` | `(cb[0] code)` | BOTH channels consumed: the resolved value is `0===`-tested AND the callback codes 0/-1/-2 quiet, -3 "Minecraft failed to force quit.", default unknown | A:11100-11215 (module 7643) |
| `customJarVersion` | `(versionHash string, cb[1] {err})` | err 0 -> "Jar Version Set!" success alert; isTester-gated screen; the ack value is native-determined | A:1824504 (module 7968) |
| `getAlts` | `(cb[0] JSON)` | `{profiles, activeProfile}` (failure variant `{error:-3}` -> mc-auth-modal); the durable store is NATIVE-side — the renderer mirrors it in the Redux altManager slice (module 21566), no jsonStorage keys exist | A:1812919 (69672), A:2094093 (63293) |
| `getAuthStatus` | `(cb[0] integer)` | 0/-11 healthy (silent), anything else -> mc-auth-modal; re-run on every `check-auth` broker event | A:1945619 (module 13716) |
| `getAvailableVersions` | `(cb[0] JSON)` | `{versions:[...]}`; renderer prunes stale `recently_used_versions` keys and falls back to the default version when the current one is absent | A:1994607 (module 34380) |
| `isAnticheatInstalled` | `(cb[0] integer)` | 0 = installed -> bac-uninstallation-modal unless `bac-uninstall-initiated`; Windows-gated | A:1732837 (module 7742) |
| `uninstallAnticheat` | `(cb[0] integer)` | 2 = in use, -2/1 = pending machine restart (-> restart-machine-modal-uninstall), 0 = done, default error | A:1734107 (module 7742) |
| `restartMachine` | `(cb[0] empty ack)` | "Restart Now" in the restart-machine modals; callback empty, resolved value ignored | A:1999098 (module 98285) |
| `submitLogs` | `(cb[0] (code, link))` | 0 -> navigate `/bug-report?link=<link>`, else `/bug-report`; gated by `appLoaded()` | A:1655660 (module 70402) |
| `validateSession` | `(username string, cb[1] integer)` | 0 -> continue into registerAccount, -1/-2 -> register modal + ERR_CANT_PARSE, -11/-107 -> cant-contact-Mojang, -108 -> session expired, -200 -> Microsoft server error, default generic | A:2095074 (module 63293) |
| `registerAccount` | `(username, password, cb[2] (code, err?))` | 0 -> "Registration Email Sent" screen, -5 -> Badlion servers unreachable, -108 -> session expired, default switches the err enum (INVALID_DATA / INVALID_EMAIL / BLOCKED_EMAIL / EMAIL_ALREADY_IN_USE / ALREADY_ACTIVATED / EMAIL_SENDING_FAILED / ALREADY_REGISTERED -> badlion.net/forgot/password) — the enum can only originate from Badlion's registration servers | A:2095164 (module 63293) |
| `saveActiveAlt` | `(uuid string, userID string, cb[2] JSON {success, error?})` | NOTE the arity is 3 (the uuid and userID are separate arguments); success re-dispatches the 5-field profile {uuid, userID, displayName, email, accessToken}; blocked while a launch is in progress | A:1757039 (module 41612), A:1816397 (module 69672) |
| `removeAlt` | `(uuid string, cb[1] JSON {success, error?})` | success rebuilds the profiles list; removing the last alt -> mc-auth-modal | A:1759577 (module 41612), A:1818058 (module 69672) |
| `launchClient` | `(version string, optifine bool, betaJar bool, testJar bool, blcVersionNumber number, progress cb[5], done cb[6], quickLaunchServer string)` | full argument provenance recovered: optifine = `jsonStorage.get("optifine")` or the installOptifine done-code, beta/testJar = jsonStorage, blcVersionNumber = the BLC enum (BLC2=2/BLC3=3/BLC4=4), quickLaunchServer = "" or `singleplayer:<id>`/`multiplayer:<ip>`; done code routes through the XU enum (module 51401) -> decision table (module 4236) -> handler (module 51488) | A:1644697 (module 73952 wrapper), enum A:1827392, decision chain A:1645013/A:1648304 |
| `installOptifine` | `(mcVersion string, betaJar bool, testJar bool, blcVersionNumber number, progress cb[4], done cb[5])` | done 0 -> `optifine = true` and the flow continues into launchClient; progress types optifineDownloadPercentComplete / mojangJar* / mojangJSON* | A:1652732 (module 63016) |
| `hasOptifineInstalled` | `(mcVersion string, betaJar bool, testJar bool, blcVersionNumber number, cb[4] integer)` | 0 = installed -> launch immediately, else "optifine-installer" modal + installOptifine | A:1652230 (module 63016) |
| `setJWT` | `(jwt string, cb[1] success)` — NEW name | preload's own `setJWT` bridge: the callback value is forwarded verbatim to `backend-auth-state-complete` and the invoke promise; no decode anywhere (forwarded-verbatim rejection) | preload.js:316-321 |

The renderer-side dispatch mechanism is generic: preload matches callbacks by `(invocationHash, argIndex)` against an append-only `launchAppCallbackHandlers` array with no unregistration path (preload.js:168-195), mirroring the main process's own unpruned `callbacks` Map (background.js:2416 TODO). Neither leak is reconstructed.

New additive catalog entries this round: `getAlts`[0], `saveActiveAlt`[2], `removeAlt`[1] (`GetAltsPayload` / `AltResultPayload`), `isAnticheatInstalled`[0], `uninstallAnticheat`[0] (integers), plus the explicit rejections `restartMachine`[0] (no-consumption) and `setJWT`[1] (forwarded-verbatim). `setMinecraftDir`'s callbackIndex -1 rejection entry remains accurate — the round-4 implementation reproduces its no-callback contract.

## Loading

Two interchangeable topologies, both exercised by tests:

1. **Own dispatching fork entry** — `dist/src/child.js`. It reports `{ type: 'node_child_process_load', status: 'loaded' }` unconditionally: a JS host always loads. `WING_NATIVE_MODULE_PATH` is still honored — when it points at a loadable `launcher.node`, its exported functions override the JS implementations per name; when it is set but unloadable, the JS core continues (reported on stderr) instead of taking the original load-error exit path.
2. **launcher.node substitute module** — `dist/src/launchapp.js` exports the registry as the plain function map the recovered skeleton's own child host (`reconstructed/launcher/src/child-process.ts`) expects from `WING_NATIVE_MODULE_PATH`. Pointing that env var at it drives the reconstructed core through the unmodified recovered skeleton code path (skeleton `NativeClient` forks skeleton `child-process.js`, which requires the module), exactly like the original `background.js -> app/child-process.js -> native-modules/launcher.node` topology.

## Verify

```sh
npm install
npm test           # setup:grpc (sibling wing-grpc dependency, built with declarations) + build + integration + streams/OAuth + broker + end-to-end tests
npm run typecheck
```

The suite is 58 tests across six files. `test/callback-schemas.test.ts` pins every recovered callback payload schema: each entry is asserted to carry bundle evidence (file + offset), decoded examples must expose exactly the declared field names (nested containers included), the recovered call shapes (arity + callback indexes) must be fully covered by schemas or explicit rejections, the jar-update walks must emit only schema fields with per-state keys matching `STATE_PAYLOAD_SHAPES`, and the `native_callback` wire message is asserted unchanged (additive-only guarantee). `test/broker.test.ts` covers the broker catalog, per-event serialization shapes, the buffer-until-registration policy, and delivery ordering through the registry wire. `test/streams-auth.test.ts` covers the streams bridge round trip through the REAL recovered codecs over an in-memory Channel, the documented error codes, and the OAuth driver control flow with injected fakes — no network. `test/launchapp-surface.test.ts` pins the round-4 surface sweep: the call-shape table's coverage and evidence, every implemented command's validation and decision table (setJavaDir through a temp-dir java probe), the cancelBackgroundPatching walk cancellation, and every guard's wrong-arity/wrong-type/correct-shape behavior. The end-to-end test (`test/e2e-skeleton.test.ts`) compiles the sibling skeleton's `native-client.ts` and `child-process.ts` into a gitignored build dir and runs load report, the full 54-state `checkForJarUpdates` walk, a stub rejection, and an unknown-function rejection through the real skeleton client and child host over real Node IPC. It skips when the sibling `reconstructed/launcher` sources are not present.

## Layout

```
src/protocol.ts             wire message types + skeleton/original mapping + recovered callback payload schemas
src/registry.ts             function registry (46 recovered names), guards + reconstructed surfaces, launcher.node overlay
src/jar-update.ts           checkForJarUpdates 54-state machine + shared event payloads
src/jar-update-background.ts checkForBackgroundJarUpdates multi-version variant
src/broker.ts               broker event catalog, serialization, emission + registration policy
src/streams-bridge.ts       streams service bridge (sendStreamsMessage / setStreamsCallback / messageBroker)
src/oauth.ts                Microsoft OAuth flow driver (microsoftOAuth / newMicrosoftOAuth / cancelMicrosoftOAuth)
src/launchapp-surface.ts    recovered launchApp call-shape table + guards + the js-determined commands
src/host.ts                 RPC dispatch (NativeHost, async native_result) + child entry wiring
src/child.ts                fork entry (topology 1)
src/launchapp.ts            launcher.node substitute module export (topology 2)
test/                       integration tests + streams/OAuth/broker suites (node:test) + recovered-skeleton end-to-end
```
