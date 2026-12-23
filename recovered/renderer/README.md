# Renderer recovery (Badlion Client 4.5.12)

Recovered, readable modules from the minified renderer bundles of the 4.5.12
reference installation (`app/static/js/`). Every file under `modules/` states
its source module id and evidence; string literals and control flow are
preserved, uncertain names are left minified and flagged in the file header.

## Extraction method

1. `scripts/renderer_module_scan.py` parses each bundle with the acorn AST
    parser (auto-installed into the gitignored `reference/renderer-scratch/`
    scratch directory) and enumerates every object literal whose properties
    are numeric-keyed factory functions. Tables nested inside a module body
    (the core-js polyfill sub-bundle embedded in module 78174) are counted
    but not listed as launcher modules. Per-module metadata (params, deps,
    export keys, string literals, bridge flags) comes from the same AST.
2. `scripts/renderer_extract.py` dumps raw module entries byte-exact into the
    scratch directory; `scripts/renderer_format.py` runs prettier over the
    wrapped entry for a readable base (formatting never touches literals).
3. `scripts/renderer_recover.py` applies the reviewed identifier renames;
    string/template regions are spliced out to markers during identifier
    renames so names can never leak into string text.
4. `scripts/renderer_verify.py` re-parses each recovered file and compares
    the ordered sequence of string/template literals and the number-literal
    multiset against the original module; `node --check` runs over every
    recovered file. 39/39 recovered files pass both checks (19 hand-recovered
    + 20 round-3 formatted copies).
5. Reproducibility: re-running the extraction yields byte-identical module
    text, and each entry text appears verbatim inside the bundle.

## Bundle summary

| File | Bytes | Modules | Notes |
| --- | --- | --- | --- |
| main.a563641a.js | 7,976,213 | 1751 | app/boot window bundle; entry module 80434; 61 modules in 2 nested table(s) (module 78174 payload) |
| main.ce9e20dd.js | 1,967,113 | 301 | chat window bundle |
| reactPlayerDailyMotion.1aa17954.chunk.js | 2,667 | 1 | react-player chunk |
| reactPlayerFacebook.b6114fcb.chunk.js | 2,928 | 1 | react-player chunk |
| reactPlayerFilePlayer.a5e7faf2.chunk.js | 8,941 | 1 | react-player chunk |
| reactPlayerKaltura.859a8666.chunk.js | 2,510 | 1 | react-player chunk |
| reactPlayerMixcloud.a5152ac3.chunk.js | 2,356 | 1 | react-player chunk |
| reactPlayerMux.c2becf75.chunk.js | 5,232 | 1 | react-player chunk |
| reactPlayerPreview.70d29cf0.chunk.js | 2,676 | 1 | react-player chunk |
| reactPlayerSoundCloud.d7512759.chunk.js | 2,651 | 1 | react-player chunk |
| reactPlayerStreamable.0717de1a.chunk.js | 2,664 | 1 | react-player chunk |
| reactPlayerTwitch.7d1f02e6.chunk.js | 2,769 | 1 | react-player chunk |
| reactPlayerVidyard.92c86c60.chunk.js | 2,576 | 1 | react-player chunk |
| reactPlayerVimeo.e7d207a0.chunk.js | 3,378 | 1 | react-player chunk |
| reactPlayerWistia.dae99e7d.chunk.js | 3,328 | 1 | react-player chunk |
| reactPlayerYouTube.bb3b28d2.chunk.js | 4,167 | 1 | react-player chunk |
| **total** | | **2066** | +61 nested-sub-bundle modules |

The app bundle registers `self.webpackChunk_badlion_launcher` and boots via
`n(80434)`. The chat bundle is a separate webpack build sharing the same
chunk namespace.

## Window-role globals and the launcherApp bridge

The original preload (`reference/asar/app/preload.js`, readable) exposes
`window.launcherApp` with `versions.{system,app,node,chrome,electron}`,
`process.{platform,arch}`, `appLoaded`, `appLoadError`, `restart`, `shutdown`,
`logger`, `openExternalLink`, `ipcBridge.{invoke,sendSync,receive,
removeListener,removeListeners}` (whitelisted channels only),
`invokeLaunchAppMethod` (callback args serialized over IPC with an md5
invocation hash), `setJWT` and `streams.{request,send,listen,unlisten}`.

Renderer-side window globals observed in the bundle:

- `window.electronMode` - electron renderer guard used by most bridge calls.
- `window.electronAppOrUpdater` - window role: `"app"` (main window) or
  `"updater"`; guards the updater UI (49051), OAuth polling (13716), setJWT
  (35943) and the entry (80434).
- `window.electronIsChatWindow` - chat window flag; switches title-bar events
  (17685) and disables jsonStorage writes (64294).
- `window.launcherLoadAdditionalArgs` - function defined by the entry (80434),
  called by the main process side to push launch args into the native core.
- `window.setShowConfirmShutdownPopup` - set by `app.js`, used by the bundle.

### launchApp methods invoked from the renderer (invokeLaunchAppMethod)

| launchApp method | renderer call sites (module ids) |
| --- | --- |
| `cancelBackgroundPatching` | 75097 |
| `checkForBackgroundJarUpdates` | 65094 |
| `checkForJarUpdates` | 65094 |
| `closeClient` | 7643 |
| `customJarVersion` | 7968 |
| `getAlts` | 63293, 69672 |
| `getAuthStatus` | 13716 |
| `getAvailableVersions` | 34380 |
| `getDefaultJavaDir` | 44743 |
| `getDefaultMemory` | 44743 |
| `getDefaultMinecraftDir` | 44743 |
| `getDesktopDimensions` | 44743 |
| `getJavaDir` | 44743 |
| `getMaxMemory` | 44743 |
| `getMinecraftDir` | 40703, 44743, 53813, 94523 |
| `getOperatingSystemInfo` | 41362, 52234 |
| `hasOptifineInstalled` | 63016 |
| `installOptifine` | 63016 |
| `isAnticheatInstalled` | 7742 |
| `isBLCLaunchedOnBoot` | 53833 |
| `isClientOpen` | 29179, 63016, 75222, 82318 |
| `launchClient` | 73952 |
| `logout` | 83586 |
| `openPathSelector` | 89219 |
| `registerAccount` | 63293 |
| `removeAlt` | 41612, 69672 |
| `restartMachine` | 98285 |
| `saveActiveAlt` | 41612, 69672 |
| `setAdditionalArgs` | 40703, 55928, 80434, 89219 |
| `setJavaDir` | 80434, 89219 |
| `setMinecraftDir` | 80434, 89219 |
| `submitLogs` | 70402 |
| `uninstallAnticheat` | 7742 |
| `validateSession` | 63293 |

### Whitelisted IPC channels used from the renderer

| channel | invoke/sendSync | receive |
| --- | --- | --- |
| `backend-auth-state-complete` | - | 41362, 82318 |
| `chat-settings-update` | 59160 | 82318 |
| `chat-window-set-view` | - | 52234 |
| `check-auth` | - | 13716 |
| `check-for-updates` | 49051 | - |
| `dispatch-auth-change-to-windows` | 83586 | - |
| `echo` | 89219 | - |
| `error` | - | 49051 |
| `get-chat-window-focused` | 82318 | - |
| `get-chat-window-open` | 41362, 59160, 82318 | - |
| `get-main-window-focused` | 82318 | - |
| `get-main-window-open` | 82318 | - |
| `get-server-list-file` | 53813 | - |
| `hide-chat-window` | 82318 | - |
| `json-storage-get-database` | 4294, 64294 | - |
| `json-storage-set-value` | 4294, 64294 | - |
| `kill-application` | 41362 | - |
| `launcher-error` | - | 94692 |
| `main-window-hide` | 41362 | - |
| `main-window-show` | 29179, 41362, 59160, 82318 | - |
| `microsoft-new-oauth-flow-account-info` | 9269, 28307, 35943, 55484, 88997 | - |
| `microsoft-new-oauth-flow-end` | - | 35943 |
| `microsoft-new-oauth-flow-end-with-info` | - | 35943 |
| `microsoft-new-oauth-flow-start` | 5065, 35943 | - |
| `microsoft-oauth-cancel` | 13716 | - |
| `microsoft-oauth-flow-end` | - | 13716 |
| `microsoft-oauth-flow-start` | 13716 | - |
| `open-about-modal` | - | 41362 |
| `receive-auth-change` | - | 4294, 64294, 83586 |
| `router-navigate` | 59160 | - |
| `router-navigate-received` | - | 41362 |
| `sanity-error` | - | 49682 |
| `server-list-error` | - | 53813 |
| `server-list-received` | - | 53813 |
| `set-single-player-worlds-json` | 40703, 94523 | - |
| `settings-update` | 9209 | 9209 |
| `show-chat-window` | 41362, 48373, 59160, 82318 | - |
| `start-on-system-boot` | 41362, 89219 | - |
| `update-available` | - | 49051 |
| `update-not-available` | - | 49051 |
| `webview-mouseup-receive` | - | 54218 |
| `window-focus` | - | 10194 |

### Other launcherApp API call sites (non-invokeLaunchAppMethod)

| `launcherApp.restart` | 15041, 49051, 69448, 75222, 83245, 83315, 89219 |
| `launcherApp.shutdown` | 29179 |
| `launcherApp.appLoaded` | 41362, 70402 |
| `launcherApp.appLoadError` | 41362 |
| `launcherApp.setJWT` | 9269, 28307, 35943, 55484, 83586, 88997 |
| `launcherApp.openExternalLink` | 4699, 9269, 28307, 59160, 71304 |
| `launcherApp.logger` | 7968, 24076, 24836, 26813, 34380, 40703, 41362, 53813, 63016, 65094, 80066, 86376 |

(`launcherApp.logger` is used for diagnostics in the bridge-heavy modules;
 `streams.*` call sites are documented in reconnaissance/NETWORK.md.)

### Recovered modules

| File | Module | Role |
| --- | --- | --- |
| `modules/13716-*.js` | 13716 | legacy Microsoft OAuth modal (mc-auth-modal) |
| `modules/15041-*.js` | 15041 | error modal family (incl. error-modal-handler-jar-update) |
| `modules/17685-*.js` | 17685 | frameless title bar |
| `modules/34205-*.js` | 34205 | jar-patcher state->phase map (54 states, 9 phases) |
| `modules/35943-*.js` | 35943 | new Microsoft OAuth login flow (grpc microsoftAuth stream) |
| `modules/44743-*.js` | 44743 | game settings bootstrap (7 launchApp getters) |
| `modules/49051-*.js` | 49051 | electron-updater modal (check-for-updates poller) |
| `modules/52234-*.js` | 52234 | chat window root (two-panel layout, divider persistence) |
| `modules/62186-*.js` | 62186 | jar-patcher progress modal (consumes 34205) |
| `modules/63016-*.js` | 63016 | launch orchestrator (isClientOpen / hasOptifineInstalled / installOptifine) |
| `modules/64294-*.js` | 64294 | jsonStorage bridge singleton + legacy migration |
| `modules/65094-*.js` | 65094 | jar-update controller (checkForJarUpdates / checkForBackgroundJarUpdates) |
| `modules/69448-*.js` | 69448 | minecraft updater Redux slice |
| `modules/70402-*.js` | 70402 | bug report navigation (submitLogs) |
| `modules/75097-*.js` | 75097 | cancel background patching |
| `modules/80434-*.js` | 80434 | application entry (store, history, launcherLoadAdditionalArgs) |
| `modules/83245-*.js` | 83245 | minecraft-update-available modal |
| `modules/83315-*.js` | 83315 | MC update thunks (duplicate of 69448 logic) |
| `modules/98285-*.js` | 98285 | restart-machine modals (restart_machine channel) |

### Round-3 additions (formatted copies, verified 20/20)

The one-paragraph annotation per module (role, exports, offsets, link to any
reconstructed surface) is in each file's header; the pipeline is the same
extract -> prettier -> verify chain without hand renames (identifiers stay
minified).

| File | Module | Role |
| --- | --- | --- |
| `modules/10194-launcher-banner.js` | 10194 | launcher banner + play-section shell; exports A (component) and Q (BLC enum); constructs the banner `<video>` elements itself (offsets 1831105/1833205) with `launcher_play_animation` display toggling, the window-focus/minecraft_start/minecraft_stop receive pair, the RUNNING persist effect and the minecraft-running-modal toggle gate; reconstructed in `reconstructed/renderer/src/banner.js` |
| `modules/82998-ui-kit-barrel.js` | 82998 | UI-kit re-export barrel (function-form decl @5511621): Object.defineProperty getters for DarkModal/DarkBox/Block/Flex/Heading/Button/Icon/Alert/Accordion/... from dep modules 3671..14020; no component bodies — the earlier "the banner videos are part of ui-kit 82998" attribution was imprecise and is corrected |
| `modules/71039-jar-patcher-modal.js` | 71039 | jar-patcher DarkModal ("Update Available", hideJarPatcherModal checkbox = `client_hide_jar_patching`, store utm link); premium banner video @1766494 |
| `modules/57141-home-data-slice.js` | 57141 | premium.home slice: HOME_DATA_* types, `Home.getData({exclude_blogs: true})` thunk, cd selector, AQ reducer default state, ZJ numeric button enum {MICRO:0, SUB:1, OTHER:2} |
| `modules/11006-launch-container-barrel.js` | 11006 | launch-container barrel: F5 -> 34380 (version select), Nu -> 55928 (play panel), Y9 -> 10194 (banner) |
| `modules/92451-banner-arrow.js` | 92451 | carousel prev/next arrow presenter (storeLeftArrow/storeRightArrow 60px icons, hover scale) |
| `modules/92593-banner-dot.js` | 92593 | carousel dot indicator (70x6px bar, accent var colors, scaleY active) |
| `modules/4201-launch-status-dropdown.js` | 4201 | launch-container status dropdown (click-outside, getDropdown + 81839 background-patch selectors) |
| `modules/55928-play-panel.js` | 55928 | play panel: launch orchestrator (63016), closeClient (7643), presence/updater selectors; one of the setAdditionalArgs call sites |
| `modules/34380-version-select.js` | 34380 | version select component; `getAvailableVersions` call site, isTester gate, 56492 "1.8.9" default |
| `modules/26463-version-compare.js` | 26463 | gn version comparator (prefix-dash then numeric localeCompare), W5 truncation, Bx color; reconstructed in src/server-list.js |
| `modules/18755-quick-launch-error-tables.js` | 18755 | quick-launch error table s (12 codes) + icon-error table r (4 codes); rendered by 15174 as `table[code] || code` |
| `modules/81839-presence-actions.js` | 81839 | presence/status slice: $4 enum, MINECRAFT_* types/creators (RC/hu/Vw/nV...), selectors, reducer default; reconstructed in src/broker-events.js |
| `modules/32777-error-message-table.js` | 32777 | server error-message table (export A, ~50 codes incl. ERR_CANT_PARSE / ERR_CANT_CONTACT_MOJANG); consumed by 63293 |
| `modules/36916-version-slice-barrel.js` | 36916 | version-slice re-export barrel (Bn/Kq/Pg from 73891, CA/HF/QL/su/tn from 68462) |
| `modules/10050-modal-actions.js` | 10050 | modal redux actions: showModal/hideModal/clearModals -> UI_MODAL_SHOW/HIDE/CLEAR (types from 76315) |
| `modules/25073-modal-reducer.js` | 25073 | modal reducer: a modal stack (SHOW prepends + dedupes, HIDE removes, CLEAR empties) |
| `modules/14563-auth-selectors.js` | 14563 | auth/account selectors: getJwt/getMicrosoftJWT/getUuid, permission/role flags, hasBlc2/3/4Access |
| `modules/36863-minecraft-status-actions.js` | 36863 | parallel minecraft status creators mapped to ClientLauncherState (91633) + the 96176 type table |
| `modules/55799-bl-utils-barrel.js` | 55799 | BL gRPC namespace + jsonStorage (64294) + the utils barrel every component imports through |

Not yet recovered by hand (documented only, priority P0): module 89219 - the
31 KB game settings page; its bridge calls (start-on-system-boot x3,
openPathSelector x2, setMinecraftDir, setJavaDir, setAdditionalArgs, echo)
are listed in the catalog below; the jar-patcher settings modal (71039) is
now available as a round-3 formatted copy.

## Module inventory (all ids)

### main.a563641a.js

| id | size | inferred role | key exports | bridge refs | priority | recovered |
| --- | --- | --- | --- | --- | --- | --- |
| 27 | 93 | vendor/data | - | 0 | P3 |  |
| 189 | 862 | vendor/data | - | 0 | P3 |  |
| 213 | 670 | exports: A | A | 0 | P3 |  |
| 412 | 167 | vendor/data | - | 0 | P3 |  |
| 453 | 232 | exports: A | A | 0 | P3 |  |
| 577 | 126 | vendor/data | - | 0 | P3 |  |
| 638 | 349 | exports: __esModule, default | __esModule, default | 0 | P3 |  |
| 664 | 38.8k | exports: EnhancerArray, MiddlewareArray, SHOULD_AUTOBATCH, TaskAbortError | EnhancerArray, MiddlewareArray, SHOULD_AUTOBATCH, TaskAbortError, _, __DO_NOT_USE__ActionTypes | 0 | P3 |  |
| 672 | 468 | exports: default | default | 0 | P3 |  |
| 851 | 102 | vendor/data | - | 0 | P3 |  |
| 884 | 8.2k | history (vendor) | Context, ErrorBoundary, LEVEL_CRITICAL, LEVEL_DEBUG, LEVEL_ERROR, LEVEL_INFO | 0 | P2 |  |
| 994 | 3.8k | i18n/data ('use strict') | - | 0 | P3 |  |
| 1025 | 522 | exports: checkIsTouchEventsSupported | checkIsTouchEventsSupported | 0 | P3 |  |
| 1087 | 166 | exports: A | A | 0 | P3 |  |
| 1119 | 132 | vendor/data | - | 0 | P3 |  |
| 1157 | 135 | vendor/data | - | 0 | P3 |  |
| 1176 | 335 | exports: AutoFocusPlugin | AutoFocusPlugin | 0 | P3 |  |
| 1340 | 75 | vendor/data | - | 0 | P3 |  |
| 1492 | 1.4k | exports: A | A | 0 | P3 |  |
| 1561 | 92 | vendor/data | - | 0 | P3 |  |
| 1590 | 652 | exports: A | A | 0 | P3 |  |
| 1663 | 47 | vendor/data | - | 0 | P3 |  |
| 1691 | 720 | i18n/data ('Primitive') | - | 0 | P3 |  |
| 1721 | 88 | vendor/data | - | 0 | P3 |  |
| 1748 | 4.4k | i18n/data ('use strict') | - | 0 | P3 |  |
| 1928 | 524 | exports: compile, default, generate, parse | compile, default, generate, parse, sequence | 0 | P3 |  |
| 1982 | 529 | exports: addEvent, getEvents, hasPixel, pixelInit | addEvent, getEvents, hasPixel, pixelInit, removeEvents | 0 | P3 |  |
| 2031 | 1.1k | vendor/data | - | 0 | P3 |  |
| 2128 | 2.0k | react (vendor) | - | 0 | P2 |  |
| 2135 | 317 | exports: getCodesError, getCodesList, getCodesRequested, getCodesRequesting | getCodesError, getCodesList, getCodesRequested, getCodesRequesting | 0 | P3 |  |
| 2224 | 205 | vendor/data | - | 0 | P3 |  |
| 2246 | 1.0k | exports: PaymentsState, paymentsReducer | PaymentsState, paymentsReducer | 0 | P3 |  |
| 2292 | 580 | history (vendor) | OnChangePlugin | 0 | P2 |  |
| 2317 | 692 | i18n/data ('use strict') | - | 0 | P3 |  |
| 2350 | 5.7k | i18n/data ('use strict') | - | 0 | P3 |  |
| 2370 | 2.5k | i18n/data ('attr-name') | - | 0 | P3 |  |
| 2442 | 1.8k | exports: applyCoupon, applyCouponCheckout, resetCoupon, timeResetCoupon | applyCoupon, applyCouponCheckout, resetCoupon, timeResetCoupon | 0 | P3 |  |
| 2474 | 168 | exports: A | A | 0 | P3 |  |
| 2490 | 6.1k | i18n/data ('use strict') | - | 0 | P3 |  |
| 2657 | 10.3k | exports: $addNodeStyle, $cloneWithProperties, $getSelectionStyleValueForProperty, $isAtNodeEnd | $addNodeStyle, $cloneWithProperties, $getSelectionStyleValueForProperty, $isAtNodeEnd, $isParentElementRTL, $moveCaretSelection | 0 | P3 |  |
| 2709 | 202 | lodash (vendor) | - | 0 | P2 |  |
| 2788 | 437 | exports: $isDecoratorBlockNode, DecoratorBlockNode | $isDecoratorBlockNode, DecoratorBlockNode | 0 | P3 |  |
| 2880 | 117 | exports: default | default | 0 | P3 |  |
| 2945 | 56 | vendor/data | - | 0 | P3 |  |
| 3023 | 436 | exports: yesNoDialogReducer | yesNoDialogReducer | 0 | P3 |  |
| 3142 | 784 | exports: fetchCheckout | fetchCheckout | 0 | P3 |  |
| 3186 | 976 | vendor/data | - | 0 | P3 |  |
| 3204 | 263 | exports: MainColumn | MainColumn | 0 | P3 |  |
| 3265 | 75 | vendor/data | - | 0 | P3 |  |
| 3270 | 890 | vendor/data | - | 0 | P3 |  |
| 3307 | 1.6k | exports: disable, enable, enabled, formatters | disable, enable, enabled, formatters, humanize, instances | 0 | P3 |  |
| 3330 | 1.4k | exports: default | default | 0 | P3 |  |
| 3370 | 104 | vendor/data | - | 0 | P3 |  |
| 3373 | 113 | vendor/data | - | 0 | P3 |  |
| 3408 | 595 | exports: __esModule, getCurrentLocation, getUserConfirmation, go | __esModule, getCurrentLocation, getUserConfirmation, go, pushLocation, replaceLocation | 0 | P3 |  |
| 3472 | 883 | vendor/data | - | 0 | P3 |  |
| 3532 | 971 | vendor/data | - | 0 | P3 |  |
| 3584 | 2.4k | i18n/data ('use strict') | - | 0 | P3 |  |
| 3589 | 1.1k | exports: aliases | aliases | 0 | P3 |  |
| 3624 | 655 | exports: PairRecipientState, pairRecipientReducer | PairRecipientState, pairRecipientReducer | 0 | P3 |  |
| 3647 | 114 | vendor/data | - | 0 | P3 |  |
| 3671 | 1.9k | exports: default | default | 0 | P3 |  |
| 3817 | 64 | vendor/data | - | 0 | P3 |  |
| 3958 | 592 | exports: fetchCodes | fetchCodes | 0 | P3 |  |
| 3991 | 6.2k | exports: CDATA, Comment, DataNode, Document | CDATA, Comment, DataNode, Document, Element, Node | 0 | P3 |  |
| 4032 | 574 | vendor/data | - | 0 | P3 |  |
| 4037 | 15.2k | exports: DiffEditor, Editor, current, default | DiffEditor, Editor, current, default, loader, src | 0 | P3 |  |
| 4134 | 981 | vendor/data | - | 0 | P3 |  |
| 4201 | 2.4k | exports: A | A | 0 | P3 |  |
| 4236 | 3.3k | exports: A | A | 0 | P3 |  |
| 4293 | 121 | vendor/data | - | 0 | P3 |  |
| 4397 | 135 | vendor/data | - | 0 | P3 |  |
| 4411 | 302 | exports: AnimationModelInfo | AnimationModelInfo | 0 | P3 |  |
| 4465 | 75 | vendor/data | - | 0 | P3 |  |
| 4535 | 2.5k | exports: A | A | 0 | P3 |  |
| 4571 | 316 | vendor/data | - | 0 | P3 |  |
| 4577 | 695 | exports: useLexicalNodeSelection | useLexicalNodeSelection | 0 | P3 |  |
| 4634 | 3.2k | exports: DarkPagerArrows, default | DarkPagerArrows, default | 0 | P3 |  |
| 4658 | 833 | exports: default | default | 0 | P3 |  |
| 4664 | 220 | vendor/data | - | 0 | P3 |  |
| 4699 | 4.1k | launcherApp bridge | A | 2 | P1 |  |
| 4754 | 312 | vendor/data | - | 0 | P3 |  |
| 4755 | 2.2k | i18n/data ('use strict') | - | 0 | P3 |  |
| 4877 | 491 | vendor/data | - | 0 | P3 |  |
| 4962 | 122 | exports: A | A | 0 | P3 |  |
| 5043 | 2.8k | socket/transport (vendor) | writable | 0 | P2 |  |
| 5065 | 9.2k | Microsoft OAuth | A | 2 | P0 |  |
| 5069 | 615 | exports: RecipientState, recipientReducer | RecipientState, recipientReducer | 0 | P3 |  |
| 5091 | 2.2k | i18n/data ('object') | - | 0 | P3 |  |
| 5154 | 1.6k | exports: disable, enable, enabled, formatters | disable, enable, enabled, formatters, humanize, instances | 0 | P3 |  |
| 5255 | 89 | vendor/data | - | 0 | P3 |  |
| 5427 | 571 | vendor/data | - | 0 | P3 |  |
| 5543 | 1.8k | exports: AnimatedPetRenderer | AnimatedPetRenderer | 0 | P3 |  |
| 5545 | 197 | exports: A | A | 0 | P3 |  |
| 5550 | 178 | vendor/data | - | 0 | P3 |  |
| 5579 | 955 | exports: getInnerHTML, getOuterHTML, getText, innerText | getInnerHTML, getOuterHTML, getText, innerText, textContent | 0 | P3 |  |
| 5591 | 766 | i18n/data ('use strict') | - | 0 | P3 |  |
| 5628 | 191 | vendor/data | - | 0 | P3 |  |
| 5698 | 773 | react (vendor) | - | 0 | P2 |  |
| 5703 | 560 | vendor/data | - | 0 | P3 |  |
| 5709 | 103 | vendor/data | - | 0 | P3 |  |
| 5771 | 849 | i18n/data ('use strict') | - | 0 | P3 |  |
| 5855 | 88.2k | i18n/data ('object') | - | 0 | P3 |  |
| 5972 | 1.2k | exports: StatsState, statsReducer | StatsState, statsReducer | 0 | P3 |  |
| 5991 | 344 | exports: FlowerParticle | FlowerParticle | 0 | P3 |  |
| 6010 | 666 | exports: WingParticleSpawner, focus | WingParticleSpawner, focus | 0 | P3 |  |
| 6063 | 285 | exports: passCallbackSetState | passCallbackSetState | 0 | P3 |  |
| 6113 | 129 | exports: getVersion | getVersion | 0 | P3 |  |
| 6372 | 2.5k | exports: s | s | 0 | P3 |  |
| 6435 | 1.2k | exports: __esModule, addQueryStringValueToPath, createPath, getQueryStringValueFromPath | __esModule, addQueryStringValueToPath, createPath, getQueryStringValueFromPath, parsePath, stripQueryStringValueFromPath | 0 | P3 |  |
| 6565 | 108 | vendor/data | - | 0 | P3 |  |
| 6614 | 502 | exports: __esModule, default | __esModule, default | 0 | P3 |  |
| 6729 | 768 | exports: default | default | 0 | P3 |  |
| 6736 | 1.2k | i18n/data ('use strict') | - | 0 | P3 |  |
| 6745 | 75 | vendor/data | - | 0 | P3 |  |
| 6883 | 1.7k | exports: __esModule, createLocation, createQuery, locationsAreEqual | __esModule, createLocation, createQuery, locationsAreEqual, statesAreEqual | 0 | P3 |  |
| 7059 | 1.7k | exports: A | A | 0 | P3 |  |
| 7294 | 1.2k | vendor/data | - | 0 | P3 |  |
| 7332 | 141 | vendor/data | - | 0 | P3 |  |
| 7418 | 1.7k | exports: default | default | 0 | P3 |  |
| 7432 | 203 | exports: checkIsMoreThanSingleTouches | checkIsMoreThanSingleTouches | 0 | P3 |  |
| 7517 | 575 | vendor/data | - | 0 | P3 |  |
| 7570 | 76 | vendor/data | - | 0 | P3 |  |
| 7588 | 200 | vendor/data | - | 0 | P3 |  |
| 7643 | 518 | launcherApp bridge | A | 3 | P0 |  |
| 7647 | 85 | exports: g | g | 0 | P3 |  |
| 7736 | 320 | exports: __esModule, default | __esModule, default | 0 | P3 |  |
| 7742 | 2.4k | launcherApp bridge | A | 5 | P0 |  |
| 7757 | 885 | exports: addLocale | addLocale | 0 | P3 |  |
| 7810 | 3.4k | exports: default | default | 0 | P3 |  |
| 7903 | 4.7k | i18n/data ('clike') | - | 0 | P3 |  |
| 7968 | 1.5k | launcherApp bridge | A | 4 | P0 |  |
| 7985 | 431 | vendor/data | - | 0 | P3 |  |
| 8001 | 3.9k | socket/transport (vendor) | - | 0 | P2 |  |
| 8018 | 1.6k | i18n/data ('use strict') | - | 0 | P3 |  |
| 8109 | 138 | vendor/data | - | 0 | P3 |  |
| 8146 | 1.7k | exports: useMixpanel | useMixpanel | 0 | P3 |  |
| 8202 | 985 | i18n/data ('use strict') | - | 0 | P3 |  |
| 8206 | 158 | lodash (vendor) | - | 0 | P2 |  |
| 8216 | 1.2k | exports: ModelLoader | ModelLoader | 0 | P3 |  |
| 8261 | 93 | vendor/data | - | 0 | P3 |  |
| 8290 | 291 | exports: default, getProperError | default, getProperError | 0 | P3 |  |
| 8425 | 77 | vendor/data | - | 0 | P3 |  |
| 8428 | 1.5k | exports: RichTextPlugin | RichTextPlugin | 0 | P3 |  |
| 8614 | 320 | vendor/data | - | 0 | P3 |  |
| 8667 | 1.8k | exports: A | A | 0 | P3 |  |
| 8669 | 190 | exports: default, extendSxProp, unstable_createStyleFunctionSx, unstable_defaultSxConfig | default, extendSxProp, unstable_createStyleFunctionSx, unstable_defaultSxConfig | 0 | P3 |  |
| 8765 | 882 | exports: Ay, BO, Yn | Ay, BO, Yn | 0 | P3 |  |
| 8781 | 166 | exports: _, m | _, m | 0 | P3 |  |
| 8984 | 225 | vendor/data | - | 0 | P3 |  |
| 9020 | 575 | vendor/data | - | 0 | P3 |  |
| 9044 | 746 | i18n/data ('use strict') | - | 0 | P3 |  |
| 9144 | 4.6k | launcherApp bridge | A | 2 | P1 |  |
| 9185 | 3.1k | exports: default | default | 0 | P3 |  |
| 9209 | 1.3k | launcherApp bridge | A | 4 | P1 |  |
| 9269 | 5.6k | Microsoft OAuth | A | 5 | P0 |  |
| 9344 | 460 | exports: passCallbackReducer | passCallbackReducer | 0 | P3 |  |
| 9416 | 783 | i18n/data ('use strict') | - | 0 | P3 |  |
| 9626 | 960 | exports: getPairRecipient, getPairRecipientError, getPairRecipientIsSelf, getPairRecipientSet | getPairRecipient, getPairRecipientError, getPairRecipientIsSelf, getPairRecipientSet, getPairRecipientUsername, getPairRecipientUuid | 0 | P3 |  |
| 9628 | 201 | vendor/data | - | 0 | P3 |  |
| 9732 | 88 | exports: POP, PUSH, REPLACE, __esModule | POP, PUSH, REPLACE, __esModule | 0 | P3 |  |
| 9751 | 683 | socket/transport (vendor) | - | 0 | P2 |  |
| 9939 | 115 | exports: getFaces | getFaces | 0 | P3 |  |
| 10050 | 401 | exports: clearModals, hideModal, showModal | clearModals, hideModal, showModal | 0 | P3 |  |
| 10100 | 1.4k | exports: default, getBrowserName, getBrowserVersion, getOS | default, getBrowserName, getBrowserVersion, getOS | 0 | P3 |  |
| 10123 | 50.2k | moment (vendor) | - | 0 | P2 |  |
| 10145 | 112 | vendor/data | - | 0 | P3 |  |
| 10162 | 1.3k | i18n/data (' ') | - | 0 | P3 |  |
| 10194 | 9.7k | launcherApp bridge | A, Q | 7 | P1 |  |
| 10257 | 1.8k | i18n/data ('use strict') | - | 0 | P3 |  |
| 10264 | 562 | vendor/data | - | 0 | P3 |  |
| 10346 | 146 | exports: calculateVelocity | calculateVelocity | 0 | P3 |  |
| 10436 | 1.2k | exports: default | default | 0 | P3 |  |
| 10499 | 904 | exports: default | default | 0 | P3 |  |
| 10514 | 398 | exports: clear, default, get, getMS | clear, default, get, getMS, onChange, save | 0 | P3 |  |
| 10571 | 1.8k | i18n/data ('use strict') | - | 0 | P3 |  |
| 10765 | 2.8k | exports: colors, formatArgs, load, save | colors, formatArgs, load, save, storage, useColors | 0 | P3 |  |
| 10884 | 397 | exports: HatParticleSpawner, focus | HatParticleSpawner, focus | 0 | P3 |  |
| 10910 | 933 | vendor/data | - | 0 | P3 |  |
| 10929 | 25.4k | exports: backgroundPatternString | backgroundPatternString | 0 | P3 |  |
| 11006 | 196 | exports: F5, Nu, Y9 | F5, Nu, Y9 | 0 | P3 |  |
| 11028 | 340 | exports: calculateDirection | calculateDirection | 0 | P3 |  |
| 11176 | 310 | exports: default | default | 0 | P3 |  |
| 11270 | 76 | vendor/data | - | 0 | P3 |  |
| 11272 | 1.0k | exports: default | default | 0 | P3 |  |
| 11278 | 93 | vendor/data | - | 0 | P3 |  |
| 11357 | 453 | material-ui (vendor) | Ay, li | 0 | P2 |  |
| 11369 | 391 | exports: A | A | 0 | P3 |  |
| 11538 | 935 | exports: ProductsState, productsReducer | ProductsState, productsReducer | 0 | P3 |  |
| 11592 | 204 | exports: default | default | 0 | P3 |  |
| 11837 | 81 | exports: L | L | 0 | P3 |  |
| 11842 | 104 | vendor/data | - | 0 | P3 |  |
| 11858 | 2.4k | exports: default | default | 0 | P3 |  |
| 11904 | 1.9k | exports: default | default | 0 | P3 |  |
| 12041 | 3.6k | exports: currentHeight, currentWidth, default, isResizing | currentHeight, currentWidth, default, isResizing, ratio, startHeight | 0 | P3 |  |
| 12089 | 5.9k | exports: A, D, contrastText, main | A, D, contrastText, main | 0 | P3 |  |
| 12169 | 5.0k | exports: BaseMainMenuItem, default | BaseMainMenuItem, default | 0 | P3 |  |
| 12212 | 1.5k | exports: default | default | 0 | P3 |  |
| 12272 | 96 | vendor/data | - | 0 | P3 |  |
| 12341 | 1.5k | exports: ContentEditable | ContentEditable | 0 | P3 |  |
| 12405 | 100 | vendor/data | - | 0 | P3 |  |
| 12480 | 720 | exports: default | default | 0 | P3 |  |
| 12508 | 429 | exports: errorModalHandlerReducer | errorModalHandlerReducer | 0 | P3 |  |
| 12523 | 411 | vendor/data | - | 0 | P3 |  |
| 12535 | 180 | vendor/data | - | 0 | P3 |  |
| 12536 | 576 | vendor/data | - | 0 | P3 |  |
| 12654 | 1.6k | exports: default | default | 0 | P3 |  |
| 12715 | 92 | vendor/data | - | 0 | P3 |  |
| 12725 | 576 | vendor/data | - | 0 | P3 |  |
| 12738 | 890 | exports: default | default | 0 | P3 |  |
| 12740 | 86 | vendor/data | - | 0 | P3 |  |
| 12930 | 512 | exports: A | A | 0 | P3 |  |
| 12944 | 65 | exports: A | A | 0 | P3 |  |
| 13030 | 65 | exports: A | A | 0 | P3 |  |
| 13036 | 517 | exports: getPathMatch | getPathMatch | 0 | P3 |  |
| 13104 | 1.4k | exports: cartReducer | cartReducer | 0 | P3 |  |
| 13210 | 872 | i18n/data ('use strict') | - | 0 | P3 |  |
| 13330 | 89 | vendor/data | - | 0 | P3 |  |
| 13403 | 2.6k | i18n/data ('c') | - | 0 | P3 |  |
| 13472 | 108 | vendor/data | - | 0 | P3 |  |
| 13555 | 1.6k | i18n/data ('use strict') | - | 0 | P3 |  |
| 13603 | 859 | exports: registerDragonSupport | registerDragonSupport | 0 | P3 |  |
| 13608 | 254 | exports: calculateMovingPosition | calculateMovingPosition | 0 | P3 |  |
| 13650 | 1.1k | exports: ModelUtil | ModelUtil | 0 | P3 |  |
| 13716 | 5.3k | Microsoft OAuth | A | 10 | P0 | yes |
| 13822 | 472 | exports: default | default | 0 | P3 |  |
| 13823 | 834 | exports: A | A | 0 | P3 |  |
| 13957 | 1.4k | exports: default | default | 0 | P3 |  |
| 13970 | 829 | exports: default | default | 0 | P3 |  |
| 14020 | 8.6k | exports: KEYS, default | KEYS, default | 0 | P3 |  |
| 14141 | 192 | exports: default | default | 0 | P3 |  |
| 14277 | 986 | vendor/data | - | 0 | P3 |  |
| 14335 | 180k | moment (vendor) | - | 0 | P2 |  |
| 14342 | 271 | exports: getCurrentOverlay, getOverlays, getPreviousOverlay | getCurrentOverlay, getOverlays, getPreviousOverlay | 0 | P3 |  |
| 14350 | 318 | react (vendor) | - | 0 | P2 |  |
| 14375 | 839 | exports: default | default | 0 | P3 |  |
| 14533 | 2.3k | i18n/data ('use strict') | - | 0 | P3 |  |
| 14563 | 1.8k | launcherApp bridge | getAuth, getBirthdateError, getJwt, getMicrosoftJWT, getPermissions, getSsoTokens | 0 | P3 |  |
| 14599 | 492 | vendor/data | - | 0 | P3 |  |
| 14862 | 95 | vendor/data | - | 0 | P3 |  |
| 14956 | 1.5k | exports: AnimationParser | AnimationParser | 0 | P3 |  |
| 14975 | 2.0k | exports: GiveawayButton | GiveawayButton | 0 | P3 |  |
| 15041 | 5.8k | jar-patcher UI/state | A | 2 | P0 | yes |
| 15064 | 3.1k | i18n/data ('object') | - | 0 | P3 |  |
| 15106 | 547 | exports: BowRenderer | BowRenderer | 0 | P3 |  |
| 15166 | 158 | exports: z | z | 0 | P3 |  |
| 15169 | 188 | exports: HeadManagerContext | HeadManagerContext | 0 | P3 |  |
| 15174 | 749 | exports: A | A | 0 | P3 |  |
| 15253 | 86 | vendor/data | - | 0 | P3 |  |
| 15254 | 934 | exports: SkinFixer, leftArm, leftLeg, legacy | SkinFixer, leftArm, leftLeg, legacy | 0 | P3 |  |
| 15270 | 1.6k | exports: default | default | 0 | P3 |  |
| 15290 | 17.7k | exports: UAParser | UAParser | 0 | P3 |  |
| 15336 | 4.8k | exports: onerror, onload, onreadystatechange, responseType | onerror, onload, onreadystatechange, responseType, timeout, withCredentials | 0 | P3 |  |
| 15342 | 986 | i18n/data ('use strict') | - | 0 | P3 |  |
| 15351 | 1.8k | react (vendor) | - | 0 | P2 |  |
| 15410 | 2.9k | exports: default | default | 0 | P3 |  |
| 15575 | 732 | i18n/data ('use strict') | - | 0 | P3 |  |
| 15598 | 295 | vendor/data | - | 0 | P3 |  |
| 15815 | 61 | vendor/data | - | 0 | P3 |  |
| 15877 | 96 | vendor/data | - | 0 | P3 |  |
| 15879 | 479 | react (vendor) | - | 0 | P2 |  |
| 16043 | 46 | vendor/data | - | 0 | P3 |  |
| 16271 | 630 | material-ui (vendor) | A, W | 0 | P2 |  |
| 16283 | 493 | exports: getServer, getServerFromProps, getServerFromState, getYoutuberFromProps | getServer, getServerFromProps, getServerFromState, getYoutuberFromProps | 0 | P3 |  |
| 16325 | 567 | vendor/data | - | 0 | P3 |  |
| 16330 | 11.5k | history (vendor) | acceptFriendRequest, addChatMessage, addChatThread, addFriend, addReceivedStreamMessageId, cancelOutgoingFriendRequest | 0 | P2 |  |
| 16346 | 1.4k | exports: byteLength, fromByteArray, toByteArray | byteLength, fromByteArray, toByteArray | 0 | P3 |  |
| 16462 | 1.9k | exports: PLACEHOLDER_ELEMENT, ensureIsTag, getNextSiblings, subselects | PLACEHOLDER_ELEMENT, ensureIsTag, getNextSiblings, subselects | 0 | P3 |  |
| 16505 | 472 | exports: default | default | 0 | P3 |  |
| 16555 | 439 | vendor/data | - | 0 | P3 |  |
| 16684 | 954 | exports: getAttributeValue, getChildren, getName, getParent | getAttributeValue, getChildren, getName, getParent, getSiblings, hasAttrib | 0 | P3 |  |
| 16704 | 323 | exports: decode, encode | decode, encode | 0 | P3 |  |
| 16755 | 63 | vendor/data | - | 0 | P3 |  |
| 16776 | 95 | vendor/data | - | 0 | P3 |  |
| 16814 | 1.2k | exports: default | default | 0 | P3 |  |
| 16936 | 15.2k | react (vendor) | - | 0 | P2 |  |
| 17142 | 195 | exports: Model | Model | 0 | P3 |  |
| 17211 | 170 | vendor/data | - | 0 | P3 |  |
| 17280 | 73 | vendor/data | - | 0 | P3 |  |
| 17391 | 2.5k | exports: default | default | 0 | P3 |  |
| 17502 | 183 | exports: A | A | 0 | P3 |  |
| 17545 | 276 | exports: A | A | 0 | P3 |  |
| 17640 | 555 | vendor/data | - | 0 | P3 |  |
| 17685 | 1.3k | chat window | A | 2 | P0 | yes |
| 17686 | 3.0k | exports: default | default | 0 | P3 |  |
| 17717 | 1.1k | vendor/data | - | 0 | P3 |  |
| 17725 | 20.7k | i18n/data ('use strict') | - | 0 | P3 |  |
| 17802 | 497 | exports: fetchServers, getStoreIds, setServer | fetchServers, getStoreIds, setServer | 0 | P3 |  |
| 17900 | 411 | exports: __esModule, currentTarget, default | __esModule, currentTarget, default | 0 | P3 |  |
| 18102 | 194 | exports: default | default | 0 | P3 |  |
| 18197 | 1.6k | exports: adminReducer | adminReducer | 0 | P3 |  |
| 18203 | 380 | vendor/data | - | 0 | P3 |  |
| 18309 | 574 | vendor/data | - | 0 | P3 |  |
| 18607 | 475 | vendor/data | - | 0 | P3 |  |
| 18666 | 7.7k | exports: default | default | 0 | P3 |  |
| 18675 | 961 | exports: AnimatedWingRenderer | AnimatedWingRenderer | 0 | P3 |  |
| 18747 | 2.0k | exports: MeshParser | MeshParser | 0 | P3 |  |
| 18755 | 1.6k | exports: r, s | r, s | 0 | P3 |  |
| 18909 | 1.0k | exports: CheckoutState, checkoutReducer | CheckoutState, checkoutReducer | 0 | P3 |  |
| 18915 | 289 | exports: default | default | 0 | P3 |  |
| 18928 | 811 | history (vendor) | camelToUnderscore, filterProps, popupCenter | 0 | P2 |  |
| 19060 | 132 | exports: default | default | 0 | P3 |  |
| 19115 | 3.1k | i18n/data ('use strict') | - | 0 | P3 |  |
| 19124 | 1.2k | i18n/data ('use strict') | - | 0 | P3 |  |
| 19162 | 33 | vendor/data | - | 0 | P3 |  |
| 19178 | 6.3k | exports: MD5Renderer | MD5Renderer | 0 | P3 |  |
| 19198 | 2.9k | exports: l | l | 0 | P3 |  |
| 19274 | 1.0k | vendor/data | - | 0 | P3 |  |
| 19569 | 1.9k | exports: extract, parse, stringify | extract, parse, stringify | 0 | P3 |  |
| 19606 | 17.2k | exports: N9, br, className, current | N9, br, className, current, oR | 0 | P3 |  |
| 19613 | 221 | exports: A, f | A, f | 0 | P3 |  |
| 19651 | 59 | vendor/data | - | 0 | P3 |  |
| 19685 | 976 | vendor/data | - | 0 | P3 |  |
| 19715 | 592 | vendor/data | - | 0 | P3 |  |
| 19720 | 307 | exports: formatTime | formatTime | 0 | P3 |  |
| 19740 | 1.5k | exports: checkIsTheLastDotIndex, getDotsNavigationLength, getItemIndexForDotNavigation, hasDotForEachSlide | checkIsTheLastDotIndex, getDotsNavigationLength, getItemIndexForDotNavigation, hasDotForEachSlide, isStrategy, shouldCancelAutoPlayOnAction | 0 | P3 |  |
| 19752 | 1.2k | exports: ReferralState, referralsReducer | ReferralState, referralsReducer | 0 | P3 |  |
| 19795 | 106 | vendor/data | - | 0 | P3 |  |
| 20041 | 1.0k | exports: default | default | 0 | P3 |  |
| 20059 | 953 | vendor/data | - | 0 | P3 |  |
| 20160 | 1.3k | history (vendor) | LexicalComposer | 0 | P2 |  |
| 20264 | 268 | exports: A | A | 0 | P3 |  |
| 20281 | 1.0k | exports: default | default | 0 | P3 |  |
| 20358 | 699 | exports: default | default | 0 | P3 |  |
| 20381 | 20.7k | exports: Ix, N_, Nc, RL | Ix, N_, Nc, RL, hooks, indexRoute | 0 | P3 |  |
| 20397 | 154 | vendor/data | - | 0 | P3 |  |
| 20491 | 165 | exports: A | A | 0 | P3 |  |
| 20588 | 99 | vendor/data | - | 0 | P3 |  |
| 20649 | 124 | vendor/data | - | 0 | P3 |  |
| 20677 | 556 | vendor/data | - | 0 | P3 |  |
| 20681 | 455 | exports: ServerState, serverReducer | ServerState, serverReducer | 0 | P3 |  |
| 20771 | 76 | vendor/data | - | 0 | P3 |  |
| 20777 | 80 | vendor/data | - | 0 | P3 |  |
| 20842 | 1.2k | i18n/data ('use strict') | - | 0 | P3 |  |
| 20861 | 2.5k | i18n/data ('use strict') | - | 0 | P3 |  |
| 20930 | 65.5k | moment (vendor) | - | 0 | P2 |  |
| 20942 | 232 | exports: addPathSuffix | addPathSuffix | 0 | P3 |  |
| 21074 | 3.1k | exports: MAIN_MENU_TRUNCATED_DROPDOWN_NAME, MainMenu, default | MAIN_MENU_TRUNCATED_DROPDOWN_NAME, MainMenu, default | 0 | P3 |  |
| 21087 | 1.0k | exports: getAdminDetails, getAdminError, getAdminInitialized, getAdminOrderDetails | getAdminDetails, getAdminError, getAdminInitialized, getAdminOrderDetails, getAdminOverview, getAdminPages | 0 | P3 |  |
| 21119 | 1.0k | exports: BaseCosmeticRenderer | BaseCosmeticRenderer | 0 | P3 |  |
| 21156 | 349 | exports: __esModule, default | __esModule, default | 0 | P3 |  |
| 21235 | 629 | exports: default, xDown, xUp | default, xDown, xUp | 0 | P3 |  |
| 21250 | 260 | exports: A | A | 0 | P3 |  |
| 21279 | 2.5k | exports: _compileToken, _compileUnsafe, aliases, compile | _compileToken, _compileUnsafe, aliases, compile, default, filters | 0 | P3 |  |
| 21308 | 92 | vendor/data | - | 0 | P3 |  |
| 21328 | 554k | exports: default | default | 0 | P3 |  |
| 21402 | 1.4k | exports: A | A | 0 | P3 |  |
| 21467 | 392 | exports: SimpleModel | SimpleModel | 0 | P3 |  |
| 21566 | 964 | exports: BY, MX, jH, pR | BY, MX, jH, pR, tS, wH | 0 | P3 |  |
| 21686 | 176 | exports: default | default | 0 | P3 |  |
| 21781 | 33 | vendor/data | - | 0 | P3 |  |
| 21823 | 51 | vendor/data | - | 0 | P3 |  |
| 21824 | 683 | exports: default | default | 0 | P3 |  |
| 21927 | 176 | vendor/data | - | 0 | P3 |  |
| 22061 | 721 | exports: A | A | 0 | P3 |  |
| 22119 | 160 | exports: A | A | 0 | P3 |  |
| 22166 | 408 | exports: default | default | 0 | P3 |  |
| 22313 | 1.0k | exports: default | default | 0 | P3 |  |
| 22330 | 255 | exports: A | A | 0 | P3 |  |
| 22545 | 6.3k | socket/transport (vendor) | encoding | 0 | P2 |  |
| 22598 | 3.4k | launcherApp bridge | - | 0 | P2 |  |
| 22659 | 135 | exports: A | A | 0 | P3 |  |
| 22788 | 75.0k | moment (vendor) | - | 0 | P2 |  |
| 22812 | 2.8k | exports: colors, formatArgs, load, save | colors, formatArgs, load, save, storage, useColors | 0 | P3 |  |
| 22815 | 5.6k | exports: addOnlyRecurringItem, correctCartItemsWhenLoggingIn, correctCartItemsWithProductChanges, getShopCart | addOnlyRecurringItem, correctCartItemsWhenLoggingIn, correctCartItemsWithProductChanges, getShopCart, product, shopAddCartItem | 0 | P3 |  |
| 22828 | 2.2k | exports: SimpleWingRenderer | SimpleWingRenderer | 0 | P3 |  |
| 22863 | 128 | vendor/data | - | 0 | P3 |  |
| 22917 | 1.3k | i18n/data ('@[\\w-](?:') | - | 0 | P3 |  |
| 22923 | 619 | exports: Point, isPoint | Point, isPoint | 0 | P3 |  |
| 22941 | 650 | exports: useSticky | useSticky | 0 | P3 |  |
| 22954 | 539 | exports: A, E | A, E | 0 | P3 |  |
| 22994 | 2.0k | exports: AnimatedCapeParticleSpawner | AnimatedCapeParticleSpawner | 0 | P3 |  |
| 23026 | 283 | exports: h | h | 0 | P3 |  |
| 23035 | 102 | vendor/data | - | 0 | P3 |  |
| 23066 | 1.0k | exports: A | A | 0 | P3 |  |
| 23073 | 4.4k | exports: default | default | 0 | P3 |  |
| 23117 | 94 | vendor/data | - | 0 | P3 |  |
| 23135 | 886 | i18n/data ('use strict') | - | 0 | P3 |  |
| 23161 | 95 | vendor/data | - | 0 | P3 |  |
| 23187 | 283 | vendor/data | - | 0 | P3 |  |
| 23214 | 23 | vendor/data | - | 0 | P3 |  |
| 23224 | 395 | exports: default | default | 0 | P3 |  |
| 23232 | 2.1k | exports: getBacCategory, getCategories, getCategoriesRestrictions, getCategory | getBacCategory, getCategories, getCategoriesRestrictions, getCategory, getCategoryFixed, getCategoryFootnote | 0 | P3 |  |
| 23340 | 76 | exports: default | default | 0 | P3 |  |
| 23350 | 190 | exports: A | A | 0 | P3 |  |
| 23354 | 4.7k | i18n/data ('use strict') | - | 0 | P3 |  |
| 23365 | 450 | exports: Rk, SF, sk | Rk, SF, sk | 0 | P3 |  |
| 23386 | 625 | exports: __unsafeCreateTrustedScriptURL | __unsafeCreateTrustedScriptURL | 0 | P3 |  |
| 23445 | 2.1k | exports: SocialSidebarButton | SocialSidebarButton | 0 | P3 |  |
| 23519 | 590 | vendor/data | - | 0 | P3 |  |
| 23582 | 826 | exports: A | A | 0 | P3 |  |
| 23640 | 76 | vendor/data | - | 0 | P3 |  |
| 23685 | 204 | vendor/data | - | 0 | P3 |  |
| 23696 | 29.8k | exports: AppTree, createKey, default, interpolateAs | AppTree, createKey, default, interpolateAs, isLocalURL, matchesMiddleware | 0 | P3 |  |
| 23726 | 276 | vendor/data | - | 0 | P3 |  |
| 23745 | 771 | exports: default | default | 0 | P3 |  |
| 23757 | 842 | exports: CodesState, codesReducer | CodesState, codesReducer | 0 | P3 |  |
| 23817 | 61 | vendor/data | - | 0 | P3 |  |
| 23844 | 3.2k | i18n/data ('use strict') | - | 0 | P3 |  |
| 23908 | 54 | vendor/data | - | 0 | P3 |  |
| 23914 | 575 | vendor/data | - | 0 | P3 |  |
| 23915 | 1.7k | exports: useAdminPanelForm | useAdminPanelForm | 0 | P3 |  |
| 24005 | 694 | exports: default | default | 0 | P3 |  |
| 24076 | 732 | launcherApp bridge | Ay | 1 | P1 |  |
| 24150 | 757 | exports: Gl, vE | Gl, vE | 0 | P3 |  |
| 24202 | 63.3k | moment (vendor) | - | 0 | P2 |  |
| 24207 | 994 | exports: Ay, cz, p0 | Ay, cz, p0 | 0 | P3 |  |
| 24222 | 328 | exports: c, q | c, q | 0 | P3 |  |
| 24384 | 556 | exports: default | default | 0 | P3 |  |
| 24406 | 47.7k | exports: default | default | 0 | P3 |  |
| 24447 | 1.3k | vendor/data | - | 0 | P3 |  |
| 24481 | 158 | vendor/data | - | 0 | P3 |  |
| 24501 | 779 | exports: WaterSplashParticle | WaterSplashParticle | 0 | P3 |  |
| 24505 | 352 | vendor/data | - | 0 | P3 |  |
| 24586 | 193 | exports: A | A | 0 | P3 |  |
| 24633 | 1.4k | exports: AH, Y, i7, mL | AH, Y, i7, mL | 0 | P3 |  |
| 24831 | 2.0k | exports: default | default | 0 | P3 |  |
| 24836 | 8.1k | launcherApp bridge | A | 4 | P1 |  |
| 24981 | 733 | exports: default | default | 0 | P3 |  |
| 25073 | 669 | exports: ModalState, modalReducer | ModalState, modalReducer | 0 | P3 |  |
| 25155 | 6.5k | i18n/data ('use strict') | - | 0 | P3 |  |
| 25183 | 349 | material-ui (vendor) | A, E | 0 | P2 |  |
| 25222 | 3.2k | exports: MD5MeshInstance | MD5MeshInstance | 0 | P3 |  |
| 25243 | 560 | exports: A | A | 0 | P3 |  |
| 25250 | 2.1k | vendor/data | - | 0 | P3 |  |
| 25254 | 97 | exports: A | A | 0 | P3 |  |
| 25405 | 574 | exports: MoneyParticles | MoneyParticles | 0 | P3 |  |
| 25485 | 663 | exports: default, getFunctionName | default, getFunctionName | 0 | P3 |  |
| 25590 | 5.1k | exports: default | default | 0 | P3 |  |
| 25655 | 478 | exports: compareRouterStates | compareRouterStates | 0 | P3 |  |
| 25688 | 165k | moment (vendor) | - | 0 | P2 |  |
| 25713 | 541 | vendor/data | - | 0 | P3 |  |
| 25723 | 302 | vendor/data | - | 0 | P3 |  |
| 25769 | 76 | exports: default | default | 0 | P3 |  |
| 25817 | 678 | i18n/data ('[object Float32Array]') | - | 0 | P3 |  |
| 25836 | 2.0k | i18n/data ('use strict') | - | 0 | P3 |  |
| 25927 | 1.8k | i18n/data ('use strict') | - | 0 | P3 |  |
| 25939 | 3.6k | i18n/data ('use strict') | - | 0 | P3 |  |
| 25965 | 135 | vendor/data | - | 0 | P3 |  |
| 25979 | 2.9k | react (vendor) | - | 0 | P2 |  |
| 26112 | 9.5k | exports: default | default | 0 | P3 |  |
| 26125 | 45 | vendor/data | - | 0 | P3 |  |
| 26229 | 86 | exports: A | A | 0 | P3 |  |
| 26288 | 1.9k | exports: __esModule, createSelector, createSelectorCreator, createStructuredSelector | __esModule, createSelector, createSelectorCreator, createStructuredSelector, defaultMemoize | 0 | P3 |  |
| 26292 | 3.7k | exports: INSERT_VIDEO_PLAYER_MODAL_NAME, default | INSERT_VIDEO_PLAYER_MODAL_NAME, default | 0 | P3 |  |
| 26341 | 262 | exports: A | A | 0 | P3 |  |
| 26342 | 120 | vendor/data | - | 0 | P3 |  |
| 26380 | 776 | exports: SunSquareParticle | SunSquareParticle | 0 | P3 |  |
| 26389 | 461 | exports: l | l | 0 | P3 |  |
| 26412 | 143 | exports: removeTrailingSlash | removeTrailingSlash | 0 | P3 |  |
| 26463 | 321 | exports: Bx, W5, gn | Bx, W5, gn | 0 | P3 |  |
| 26498 | 2.3k | exports: default | default | 0 | P3 |  |
| 26517 | 422 | vendor/data | - | 0 | P3 |  |
| 26630 | 658 | i18n/data ('use strict') | - | 0 | P3 |  |
| 26670 | 1.8k | exports: default | default | 0 | P3 |  |
| 26730 | 106 | vendor/data | - | 0 | P3 |  |
| 26813 | 7.6k | launcherApp bridge | A | 6 | P1 |  |
| 26839 | 93 | vendor/data | - | 0 | P3 |  |
| 26846 | 141 | vendor/data | - | 0 | P3 |  |
| 26847 | 1.8k | exports: RightColumn | RightColumn | 0 | P3 |  |
| 26880 | 1.2k | exports: A | A | 0 | P3 |  |
| 26946 | 3.3k | exports: INSERT_IMAGE_COMMAND, default | INSERT_IMAGE_COMMAND, default | 0 | P3 |  |
| 26993 | 421 | exports: default | default | 0 | P3 |  |
| 27187 | 2.2k | exports: compileGeneralSelector, name | compileGeneralSelector, name | 0 | P3 |  |
| 27348 | 794 | exports: default | default | 0 | P3 |  |
| 27354 | 1.9k | launcherApp bridge | A | 0 | P3 |  |
| 27383 | 885 | exports: getRecipient, getRecipientError, getRecipientIsSelf, getRecipientSet | getRecipient, getRecipientError, getRecipientIsSelf, getRecipientSet, getRecipientUsername, getRecipientUuid | 0 | P3 |  |
| 27549 | 432 | exports: HorizontalRulePlugin | HorizontalRulePlugin | 0 | P3 |  |
| 27583 | 117 | vendor/data | - | 0 | P3 |  |
| 27589 | 76 | vendor/data | - | 0 | P3 |  |
| 27717 | 417 | exports: AuraRenderer | AuraRenderer | 0 | P3 |  |
| 27855 | 2.1k | exports: getFeed | getFeed | 0 | P3 |  |
| 27882 | 3.6k | exports: getAffiliateRewards, getAffiliateSteps, getClaimRewardErrors | getAffiliateRewards, getAffiliateSteps, getClaimRewardErrors | 0 | P3 |  |
| 27896 | 76 | vendor/data | - | 0 | P3 |  |
| 27914 | 1.8k | exports: CloakParticle | CloakParticle | 0 | P3 |  |
| 27921 | 938 | exports: defaultProps | defaultProps | 0 | P3 |  |
| 27977 | 89 | vendor/data | - | 0 | P3 |  |
| 27985 | 345 | exports: A | A | 0 | P3 |  |
| 28021 | 61 | vendor/data | - | 0 | P3 |  |
| 28052 | 897 | i18n/data ('use strict') | - | 0 | P3 |  |
| 28100 | 3.6k | redux (vendor) | __DO_NOT_USE__ActionTypes, applyMiddleware, bindActionCreators, combineReducers, compose, createStore | 0 | P2 |  |
| 28132 | 175 | exports: yesNoDialogSetState | yesNoDialogSetState | 0 | P3 |  |
| 28263 | 341 | vendor/data | - | 0 | P3 |  |
| 28307 | 4.3k | Microsoft OAuth | A | 5 | P0 |  |
| 28318 | 1.8k | i18n/data ('use strict') | - | 0 | P3 |  |
| 28366 | 1.0k | exports: fetchSubscriptions, setSubscriptionCancelled | fetchSubscriptions, setSubscriptionCancelled | 0 | P3 |  |
| 28457 | 142k | moment (vendor) | - | 0 | P2 |  |
| 28468 | 709 | exports: A | A | 0 | P3 |  |
| 28610 | 3.2k | i18n/data ('use strict') | - | 0 | P3 |  |
| 28876 | 269 | exports: default | default | 0 | P3 |  |
| 28880 | 1.1k | vendor/data | - | 0 | P3 |  |
| 28963 | 301 | exports: x_ | x_ | 0 | P3 |  |
| 29156 | 2.0k | exports: $createYouTubeNode, $isYouTubeNode, YouTubeNode | $createYouTubeNode, $isYouTubeNode, YouTubeNode | 0 | P3 |  |
| 29165 | 42 | vendor/data | - | 0 | P3 |  |
| 29177 | 1.1k | exports: TreeView, contentEditable | TreeView, contentEditable | 0 | P3 |  |
| 29179 | 2.0k | updater UI/state | A, current | 6 | P0 |  |
| 29217 | 2.5k | exports: default, defaultHead, href | default, defaultHead, href | 0 | P3 |  |
| 29289 | 266 | exports: A | A | 0 | P3 |  |
| 29293 | 471 | exports: SkullSmokeParticle | SkullSmokeParticle | 0 | P3 |  |
| 29296 | 346 | exports: A | A | 0 | P3 |  |
| 29326 | 220 | exports: PinkFlowerParticle | PinkFlowerParticle | 0 | P3 |  |
| 29585 | 423k | exports: Accordion, AccordionActions, AccordionDetails, AccordionSummary | Accordion, AccordionActions, AccordionDetails, AccordionSummary, Alert, AlertTitle | 0 | P3 |  |
| 29599 | 2.1k | exports: ShieldRenderer | ShieldRenderer | 0 | P3 |  |
| 29613 | 478 | exports: PixelHeartParticle | PixelHeartParticle | 0 | P3 |  |
| 29646 | 576 | vendor/data | - | 0 | P3 |  |
| 29656 | 571 | vendor/data | - | 0 | P3 |  |
| 29717 | 128 | exports: z | z | 0 | P3 |  |
| 29766 | 861 | exports: __esModule, addEventListener, isExtraneousPopstateEvent, removeEventListener | __esModule, addEventListener, isExtraneousPopstateEvent, removeEventListener, supportsGoWithoutReloadUsingHash, supportsHistory | 0 | P3 |  |
| 29779 | 92 | vendor/data | - | 0 | P3 |  |
| 29931 | 451 | exports: isBot | isBot | 0 | P3 |  |
| 30180 | 174 | vendor/data | - | 0 | P3 |  |
| 30244 | 1.5k | exports: default | default | 0 | P3 |  |
| 30322 | 161 | exports: default, private_createBreakpoints, unstable_applyStyles | default, private_createBreakpoints, unstable_applyStyles | 0 | P3 |  |
| 30334 | 1.4k | exports: SmoothRotation2D | SmoothRotation2D | 0 | P3 |  |
| 30337 | 12 | vendor/data | - | 0 | P3 |  |
| 30410 | 499 | exports: formatNextPathnameInfo | formatNextPathnameInfo | 0 | P3 |  |
| 30414 | 345 | exports: A | A | 0 | P3 |  |
| 30460 | 279 | vendor/data | - | 0 | P3 |  |
| 30577 | 211 | exports: A | A | 0 | P3 |  |
| 30623 | 687 | exports: default | default | 0 | P3 |  |
| 30681 | 9.7k | exports: A, flush, hydrate, insert | A, flush, hydrate, insert | 0 | P3 |  |
| 30985 | 4.4k | i18n/data ('use strict') | - | 0 | P3 |  |
| 30992 | 644 | vendor/data | - | 0 | P3 |  |
| 31034 | 929 | vendor/data | - | 0 | P3 |  |
| 31050 | 3.1k | exports: default | default | 0 | P3 |  |
| 31111 | 3.4k | react (vendor) | - | 0 | P2 |  |
| 31124 | 299 | exports: getSelectedNode | getSelectedNode | 0 | P3 |  |
| 31155 | 138 | vendor/data | - | 0 | P3 |  |
| 31198 | 2.2k | i18n/data ('use strict') | - | 0 | P3 |  |
| 31216 | 10.3k | exports: A | A | 0 | P3 |  |
| 31271 | 621 | exports: VersionState, versionReducer | VersionState, versionReducer | 0 | P3 |  |
| 31359 | 1.3k | exports: default | default | 0 | P3 |  |
| 31365 | 629 | exports: CustomTableCellNode | CustomTableCellNode | 0 | P3 |  |
| 31583 | 214 | exports: A, current | A, current | 0 | P3 |  |
| 31615 | 234 | exports: default | default | 0 | P3 |  |
| 31627 | 1.4k | exports: normalizePathTrailingSlash | normalizePathTrailingSlash | 0 | P3 |  |
| 31635 | 419 | exports: clearOverlays, hideOverlay, showOverlay | clearOverlays, hideOverlay, showOverlay | 0 | P3 |  |
| 31643 | 57.5k | moment (vendor) | - | 0 | P2 |  |
| 31658 | 657 | exports: calculateTraceDirections | calculateTraceDirections | 0 | P3 |  |
| 31785 | 1.9k | exports: MCCloakParticle | MCCloakParticle | 0 | P3 |  |
| 31792 | 914 | exports: PetParticleSpawner, focusRotation | PetParticleSpawner, focusRotation | 0 | P3 |  |
| 31808 | 1.6k | i18n/data ('use strict') | - | 0 | P3 |  |
| 31825 | 1.6k | exports: default | default | 0 | P3 |  |
| 31929 | 676 | exports: A, Q | A, Q | 0 | P3 |  |
| 31971 | 206 | exports: i, s | i, s | 0 | P3 |  |
| 32009 | 1.3k | exports: Ai, Ww, XL, gN | Ai, Ww, XL, gN, gy, kX | 0 | P3 |  |
| 32104 | 336 | exports: Modal, ModalContent, ModalTitle | Modal, ModalContent, ModalTitle | 0 | P3 |  |
| 32131 | 294 | exports: addLocale | addLocale | 0 | P3 |  |
| 32190 | 835 | vendor/data | - | 0 | P3 |  |
| 32324 | 2.9k | exports: A | A | 0 | P3 |  |
| 32332 | 83 | vendor/data | - | 0 | P3 |  |
| 32409 | 120 | exports: default | default | 0 | P3 |  |
| 32520 | 148 | exports: Ll | Ll | 0 | P3 |  |
| 32581 | 1.8k | exports: default | default | 0 | P3 |  |
| 32591 | 498 | vendor/data | - | 0 | P3 |  |
| 32634 | 2.5k | i18n/data ('use strict') | - | 0 | P3 |  |
| 32653 | 694 | exports: default | default | 0 | P3 |  |
| 32695 | 80 | vendor/data | - | 0 | P3 |  |
| 32722 | 391 | vendor/data | - | 0 | P3 |  |
| 32777 | 5.5k | exports: A | A | 0 | P3 |  |
| 32986 | 1.4k | exports: useIntersection | useIntersection | 0 | P3 |  |
| 32990 | 164 | vendor/data | - | 0 | P3 |  |
| 32992 | 217 | exports: default | default | 0 | P3 |  |
| 33007 | 1.4k | exports: TextureLoader | TextureLoader | 0 | P3 |  |
| 33049 | 350 | exports: default | default | 0 | P3 |  |
| 33120 | 65 | exports: A | A | 0 | P3 |  |
| 33132 | 1.2k | exports: l | l | 0 | P3 |  |
| 33172 | 251 | exports: A | A | 0 | P3 |  |
| 33272 | 578 | exports: ShieldParticleSpawner | ShieldParticleSpawner | 0 | P3 |  |
| 33289 | 2.1k | exports: default | default | 0 | P3 |  |
| 33486 | 417 | vendor/data | - | 0 | P3 |  |
| 33638 | 508 | vendor/data | - | 0 | P3 |  |
| 33652 | 192 | exports: default | default | 0 | P3 |  |
| 33954 | 1.1k | exports: default | default | 0 | P3 |  |
| 33985 | 269 | exports: C_, td | C_, td | 0 | P3 |  |
| 34165 | 2.1k | exports: default | default | 0 | P3 |  |
| 34172 | 1.7k | exports: A | A | 0 | P3 |  |
| 34184 | 6.1k | react (vendor) | default | 0 | P2 |  |
| 34205 | 3.0k | jar-patcher UI/state | C, S | 0 | P0 | yes |
| 34221 | 3.0k | i18n/data ('string-literal') | - | 0 | P3 |  |
| 34247 | 190 | vendor/data | - | 0 | P3 |  |
| 34297 | 2.2k | i18n/data ('use strict') | - | 0 | P3 |  |
| 34380 | 4.5k | launcherApp bridge | A | 5 | P0 |  |
| 34449 | 374 | exports: A | A | 0 | P3 |  |
| 34451 | 118k | react (vendor) | __SECRET_INTERNALS_DO_NOT_USE_OR_YOU_WILL_BE_FIRED, _reactInternals, _stringRef, _workInProgressVersionPrimary, alternate, baseQueue | 0 | P2 |  |
| 34692 | 164 | exports: A | A | 0 | P3 |  |
| 34796 | 338 | exports: versionChange | versionChange | 0 | P3 |  |
| 34803 | 99 | vendor/data | - | 0 | P3 |  |
| 34869 | 187 | exports: RunAsType | RunAsType | 0 | P3 |  |
| 34949 | 4.0k | i18n/data ('use strict') | - | 0 | P3 |  |
| 35028 | 100 | vendor/data | - | 0 | P3 |  |
| 35068 | 2.5k | launcherApp bridge | A | 0 | P3 |  |
| 35132 | 2.6k | exports: A, getDerivedStateFromProps | A, getDerivedStateFromProps | 0 | P3 |  |
| 35245 | 916 | i18n/data ('use strict') | - | 0 | P3 |  |
| 35264 | 220 | exports: A | A | 0 | P3 |  |
| 35271 | 1.2k | exports: DocumentPosition, compareDocumentPosition, removeSubsets, uniqueSort | DocumentPosition, compareDocumentPosition, removeSubsets, uniqueSort | 0 | P3 |  |
| 35399 | 252 | exports: default | default | 0 | P3 |  |
| 35408 | 3.4k | exports: default | default | 0 | P3 |  |
| 35413 | 413 | exports: SocialMediaButtons | SocialMediaButtons | 0 | P3 |  |
| 35522 | 1.4k | i18n/data ('use strict') | - | 0 | P3 |  |
| 35547 | 980 | exports: getPromoStatsGrpc, setOnlinePlayerCount | getPromoStatsGrpc, setOnlinePlayerCount | 0 | P3 |  |
| 35588 | 719 | vendor/data | - | 0 | P3 |  |
| 35659 | 1.7k | exports: default | default | 0 | P3 |  |
| 35668 | 799 | i18n/data ('use strict') | - | 0 | P3 |  |
| 35731 | 1.9k | exports: calculateInitialState, concatClassnames, getIsStageContentPartial | calculateInitialState, concatClassnames, getIsStageContentPartial | 0 | P3 |  |
| 35908 | 3.5k | mixpanel (vendor) | account, alertModule, alerts, checkout, checkoutModule, core | 0 | P2 |  |
| 35909 | 98 | vendor/data | - | 0 | P3 |  |
| 35936 | 2.3k | socket/transport (vendor) | async, onerror, src | 0 | P2 |  |
| 35943 | 5.2k | Microsoft OAuth | A | 14 | P0 | yes |
| 36049 | 463 | exports: getCommunityDataError, getCommunityDataRequest, getCommunityDataSuccess | getCommunityDataError, getCommunityDataRequest, getCommunityDataSuccess | 0 | P3 |  |
| 36111 | 143 | exports: updateTrace | updateTrace | 0 | P3 |  |
| 36125 | 606 | exports: A | A | 0 | P3 |  |
| 36177 | 491 | exports: SwordItemRenderer | SwordItemRenderer | 0 | P3 |  |
| 36256 | 622 | vendor/data | - | 0 | P3 |  |
| 36284 | 530 | exports: default | default | 0 | P3 |  |
| 36322 | 5.1k | launcherApp bridge | A | 14 | P1 |  |
| 36336 | 76 | vendor/data | - | 0 | P3 |  |
| 36470 | 223 | exports: pathHasPrefix | pathHasPrefix | 0 | P3 |  |
| 36534 | 1.2k | exports: hasChildren, isCDATA, isComment, isDocument | hasChildren, isCDATA, isComment, isDocument, isTag, isText | 0 | P3 |  |
| 36610 | 8.7k | exports: ThemeWrapper, default, defaultThemeProps | ThemeWrapper, default, defaultThemeProps | 0 | P3 |  |
| 36782 | 739 | exports: assign, searchParamsToUrlQuery, urlQueryToSearchParams | assign, searchParamsToUrlQuery, urlQueryToSearchParams | 0 | P3 |  |
| 36808 | 91.0k | moment (vendor) | - | 0 | P2 |  |
| 36863 | 914 | exports: minecraftLaunching, minecraftPatchingFailed, minecraftPatchingStarted, minecraftStarted | minecraftLaunching, minecraftPatchingFailed, minecraftPatchingStarted, minecraftStarted, minecraftStopped | 0 | P3 |  |
| 36906 | 152 | vendor/data | - | 0 | P3 |  |
| 36916 | 254 | exports: Bn, CA, HF, Kq | Bn, CA, HF, Kq, Pg, QL | 0 | P3 |  |
| 36965 | 262 | exports: setAlerts | setAlerts | 0 | P3 |  |
| 36982 | 287 | vendor/data | - | 0 | P3 |  |
| 36997 | 48 | vendor/data | - | 0 | P3 |  |
| 37126 | 264 | exports: default | default | 0 | P3 |  |
| 37148 | 632 | i18n/data ('[object Symbol]') | - | 0 | P3 |  |
| 37172 | 48.5k | exports: default | default | 0 | P3 |  |
| 37185 | 264 | vendor/data | - | 0 | P3 |  |
| 37198 | 90 | vendor/data | - | 0 | P3 |  |
| 37215 | 164 | exports: default | default | 0 | P3 |  |
| 37225 | 8.1k | exports: default | default | 0 | P3 |  |
| 37293 | 524 | exports: BadlionUIProvider, useBadlionUI | BadlionUIProvider, useBadlionUI | 0 | P3 |  |
| 37323 | 1.4k | exports: A | A | 0 | P3 |  |
| 37356 | 284 | exports: default | default | 0 | P3 |  |
| 37367 | 875 | vendor/data | - | 0 | P3 |  |
| 37420 | 3.2k | grpc-web (vendor) | default | 0 | P2 |  |
| 37503 | 13.0k | exports: $createListItemNode, $createListNode, $getListDepth, $handleListInsertParagraph | $createListItemNode, $createListNode, $getListDepth, $handleListInsertParagraph, $isListItemNode, $isListNode | 0 | P3 |  |
| 37543 | 546 | vendor/data | - | 0 | P3 |  |
| 37560 | 1.3k | launcherApp bridge | r | 2 | P1 |  |
| 37709 | 941 | exports: default | default | 0 | P3 |  |
| 37733 | 575 | vendor/data | - | 0 | P3 |  |
| 37800 | 226 | exports: OrangeFlowerParticle | OrangeFlowerParticle | 0 | P3 |  |
| 37844 | 280 | vendor/data | - | 0 | P3 |  |
| 37855 | 395 | vendor/data | - | 0 | P3 |  |
| 37888 | 119 | exports: A | A | 0 | P3 |  |
| 37902 | 501 | vendor/data | - | 0 | P3 |  |
| 37956 | 1.2k | exports: MatrixManager, MatrixMode | MatrixManager, MatrixMode | 0 | P3 |  |
| 37985 | 35 | vendor/data | - | 0 | P3 |  |
| 38024 | 266 | vendor/data | - | 0 | P3 |  |
| 38032 | 486 | exports: bannerReducer | bannerReducer | 0 | P3 |  |
| 38086 | 342 | exports: A | A | 0 | P3 |  |
| 38087 | 1.1k | exports: getInitialProps | getInitialProps | 0 | P3 |  |
| 38160 | 76 | vendor/data | - | 0 | P3 |  |
| 38282 | 82 | vendor/data | - | 0 | P3 |  |
| 38283 | 82 | vendor/data | - | 0 | P3 |  |
| 38294 | 910 | exports: categoriesReducer, categoriesState | categoriesReducer, categoriesState | 0 | P3 |  |
| 38335 | 2.7k | exports: TablePlugin | TablePlugin | 0 | P3 |  |
| 38396 | 668 | exports: SnowSpeckParticle | SnowSpeckParticle | 0 | P3 |  |
| 38470 | 83 | vendor/data | - | 0 | P3 |  |
| 38473 | 2.3k | exports: ModelBufferRenderer | ModelBufferRenderer | 0 | P3 |  |
| 38497 | 576 | vendor/data | - | 0 | P3 |  |
| 38516 | 1610k | react (vendor) | A, b | 0 | P2 |  |
| 38519 | 389 | exports: A | A | 0 | P3 |  |
| 38530 | 2.7k | exports: compile, compileToken, compileUnsafe | compile, compileToken, compileUnsafe | 0 | P3 |  |
| 38628 | 98 | vendor/data | - | 0 | P3 |  |
| 38687 | 820 | exports: A | A | 0 | P3 |  |
| 38793 | 575 | vendor/data | - | 0 | P3 |  |
| 39013 | 255 | vendor/data | - | 0 | P3 |  |
| 39116 | 119 | exports: getAlerts | getAlerts | 0 | P3 |  |
| 39145 | 5.2k | react (vendor) | - | 0 | P2 |  |
| 39189 | 1.7k | exports: default | default | 0 | P3 |  |
| 39194 | 1.4k | history (vendor) | default | 0 | P2 |  |
| 39199 | 165 | vendor/data | - | 0 | P3 |  |
| 39350 | 743 | exports: default | default | 0 | P3 |  |
| 39356 | 218 | vendor/data | - | 0 | P3 |  |
| 39447 | 402 | vendor/data | - | 0 | P3 |  |
| 39482 | 356 | exports: S | S | 0 | P3 |  |
| 39528 | 602 | vendor/data | - | 0 | P3 |  |
| 39532 | 112 | vendor/data | - | 0 | P3 |  |
| 39575 | 700 | exports: DotsNavigation, PlayPauseButton, PrevNextButton, SlideInfo | DotsNavigation, PlayPauseButton, PrevNextButton, SlideInfo, StageItem | 0 | P3 |  |
| 39675 | 123 | vendor/data | - | 0 | P3 |  |
| 39709 | 1.4k | exports: X5, f0 | X5, f0 | 0 | P3 |  |
| 39729 | 5.0k | exports: __esModule, _cancelCheckWindowScroll, _checkWindowScrollHandle, _getDefaultScrollTarget | __esModule, _cancelCheckWindowScroll, _checkWindowScrollHandle, _getDefaultScrollTarget, _getSavedScrollTarget, _getScrollTarget | 0 | P3 |  |
| 39792 | 946 | exports: DragonFireParticle | DragonFireParticle | 0 | P3 |  |
| 39810 | 435 | exports: Face | Face | 0 | P3 |  |
| 39812 | 150 | vendor/data | - | 0 | P3 |  |
| 39850 | 293 | exports: A | A | 0 | P3 |  |
| 39882 | 709 | i18n/data ('use strict') | - | 0 | P3 |  |
| 39907 | 164 | vendor/data | - | 0 | P3 |  |
| 39938 | 936 | exports: AuraParticleSpawner, focus | AuraParticleSpawner, focus | 0 | P3 |  |
| 39973 | 3.3k | exports: J | J | 0 | P3 |  |
| 40048 | 318 | exports: accountReducer | accountReducer | 0 | P3 |  |
| 40059 | 54 | vendor/data | - | 0 | P3 |  |
| 40088 | 552 | exports: __esModule, default | __esModule, default | 0 | P3 |  |
| 40099 | 41 | vendor/data | - | 0 | P3 |  |
| 40100 | 2.5k | i18n/data ('use strict') | - | 0 | P3 |  |
| 40230 | 1.8k | exports: A | A | 0 | P3 |  |
| 40321 | 576 | vendor/data | - | 0 | P3 |  |
| 40479 | 4.0k | react (vendor) | - | 0 | P2 |  |
| 40500 | 190 | exports: default | default | 0 | P3 |  |
| 40675 | 411 | exports: A | A | 0 | P3 |  |
| 40687 | 421 | exports: getActiveGiveaway, giveawayReducer, setActiveGiveaway | getActiveGiveaway, giveawayReducer, setActiveGiveaway | 0 | P3 |  |
| 40696 | 85 | vendor/data | - | 0 | P3 |  |
| 40703 | 11.1k | launcherApp bridge | A | 15 | P0 |  |
| 40769 | 4.1k | exports: A | A | 0 | P3 |  |
| 40777 | 235 | exports: default | default | 0 | P3 |  |
| 40820 | 725 | vendor/data | - | 0 | P3 |  |
| 40836 | 1.0k | exports: A | A | 0 | P3 |  |
| 40837 | 6.0k | i18n/data ('use strict') | - | 0 | P3 |  |
| 40892 | 42 | vendor/data | - | 0 | P3 |  |
| 40933 | 101 | exports: Y | Y | 0 | P3 |  |
| 41016 | 939 | exports: default | default | 0 | P3 |  |
| 41081 | 127 | vendor/data | - | 0 | P3 |  |
| 41085 | 127 | exports: A | A | 0 | P3 |  |
| 41090 | 2.2k | exports: A | A | 0 | P3 |  |
| 41136 | 221 | vendor/data | - | 0 | P3 |  |
| 41223 | 128 | exports: getDropdown | getDropdown | 0 | P3 |  |
| 41225 | 323 | material-ui (vendor) | A, b | 0 | P2 |  |
| 41254 | 95 | vendor/data | - | 0 | P3 |  |
| 41257 | 234 | exports: A | A | 0 | P3 |  |
| 41284 | 559 | vendor/data | - | 0 | P3 |  |
| 41362 | 13.2k | updater UI/state | Ay, Tt | 40 | P0 |  |
| 41409 | 197 | vendor/data | - | 0 | P3 |  |
| 41423 | 281 | exports: getABTestFeatureFlags, getDistinctID | getABTestFeatureFlags, getDistinctID | 0 | P3 |  |
| 41434 | 576 | vendor/data | - | 0 | P3 |  |
| 41461 | 484 | exports: MathHelper | MathHelper | 0 | P3 |  |
| 41522 | 4.4k | exports: createRouteLoader, crossOrigin, getClientBuildManifest, isAssetError | createRouteLoader, crossOrigin, getClientBuildManifest, isAssetError, markAssetError, onerror | 0 | P3 |  |
| 41525 | 724 | vendor/data | - | 0 | P3 |  |
| 41538 | 317 | exports: getDOMRangeRect | getDOMRangeRect | 0 | P3 |  |
| 41576 | 1.6k | exports: __esModule, default | __esModule, default | 0 | P3 |  |
| 41586 | 2.4k | exports: $createImageABComparisonNode, $isImageABComparisonNode, ImageABComparisonNode | $createImageABComparisonNode, $isImageABComparisonNode, ImageABComparisonNode | 0 | P3 |  |
| 41612 | 4.9k | launcherApp bridge | A | 4 | P0 |  |
| 41681 | 812 | i18n/data ('use strict') | - | 0 | P3 |  |
| 41770 | 473 | exports: SocialSidebarButtons | SocialSidebarButtons | 0 | P3 |  |
| 41854 | 309 | exports: parsePath | parsePath | 0 | P3 |  |
| 41913 | 61 | vendor/data | - | 0 | P3 |  |
| 41949 | 132 | vendor/data | - | 0 | P3 |  |
| 41996 | 16.1k | exports: default | default | 0 | P3 |  |
| 42066 | 240 | exports: __actions__, __index__, __values__ | __actions__, __index__, __values__ | 0 | P3 |  |
| 42070 | 1.1k | exports: p | p | 0 | P3 |  |
| 42107 | 693 | i18n/data ('use strict') | - | 0 | P3 |  |
| 42119 | 696 | exports: getCheckout, getCheckoutError, getCheckoutRequested, getCheckoutRequesting | getCheckout, getCheckoutError, getCheckoutRequested, getCheckoutRequesting, getOrderID | 0 | P3 |  |
| 42274 | 689 | exports: default | default | 0 | P3 |  |
| 42305 | 1.1k | i18n/data ('use strict') | - | 0 | P3 |  |
| 42369 | 626 | exports: CDATA, Comment, Directive, Doctype | CDATA, Comment, Directive, Doctype, ElementType, Root | 0 | P3 |  |
| 42576 | 1.1k | i18n/data ('use strict') | - | 0 | P3 |  |
| 42591 | 371 | exports: addRollbarError, getRollbarErrors, rollbarReducer | addRollbarError, getRollbarErrors, rollbarReducer | 0 | P3 |  |
| 42672 | 178 | exports: A | A | 0 | P3 |  |
| 42700 | 141 | exports: default, getTooltipUtilityClass, tooltipClasses | default, getTooltipUtilityClass, tooltipClasses | 0 | P3 |  |
| 42702 | 562 | vendor/data | - | 0 | P3 |  |
| 42712 | 2.5k | exports: SelectorCarouselDirection, default | SelectorCarouselDirection, default | 0 | P3 |  |
| 42742 | 1.5k | exports: pseudos, verifyPseudoArgs | pseudos, verifyPseudoArgs | 0 | P3 |  |
| 42809 | 23 | vendor/data | - | 0 | P3 |  |
| 42868 | 548 | exports: DoubleDotHeartParticle | DoubleDotHeartParticle | 0 | P3 |  |
| 43115 | 8.8k | material-ui (vendor) | A | 0 | P2 |  |
| 43223 | 3.3k | exports: default | default | 0 | P3 |  |
| 43272 | 763 | vendor/data | - | 0 | P3 |  |
| 43323 | 76 | vendor/data | - | 0 | P3 |  |
| 43458 | 284 | exports: getClientLauncherState, isMinecraftRunning | getClientLauncherState, isMinecraftRunning | 0 | P3 |  |
| 43487 | 774 | exports: WaterParticle | WaterParticle | 0 | P3 |  |
| 43493 | 770 | exports: FacebookState, facebookReducer | FacebookState, facebookReducer | 0 | P3 |  |
| 43503 | 82.3k | moment (vendor) | - | 0 | P2 |  |
| 43509 | 562 | exports: A | A | 0 | P3 |  |
| 43513 | 2.9k | material-ui (vendor) | A | 0 | P2 |  |
| 43532 | 1.0k | exports: TexturedBox | TexturedBox | 0 | P3 |  |
| 43639 | 814 | vendor/data | - | 0 | P3 |  |
| 43644 | 171 | vendor/data | - | 0 | P3 |  |
| 43710 | 566 | vendor/data | - | 0 | P3 |  |
| 43743 | 169 | exports: debug | debug | 0 | P3 |  |
| 43767 | 748 | exports: setFloatingElemPosition | setFloatingElemPosition | 0 | P3 |  |
| 43789 | 809 | exports: A | A | 0 | P3 |  |
| 43837 | 1.2k | i18n/data ('use strict') | - | 0 | P3 |  |
| 43878 | 81 | exports: A | A | 0 | P3 |  |
| 43930 | 3.2k | exports: default | default | 0 | P3 |  |
| 43980 | 76 | vendor/data | - | 0 | P3 |  |
| 43996 | 724 | exports: MinecraftUpdaterState, minecraftUpdaterReducer | MinecraftUpdaterState, minecraftUpdaterReducer | 0 | P3 |  |
| 44087 | 1.2k | i18n/data ('use strict') | - | 0 | P3 |  |
| 44093 | 1.9k | exports: hideOthers, inertOthers, supportsInert, suppressOthers | hideOthers, inertOthers, supportsInert, suppressOthers | 0 | P3 |  |
| 44156 | 529 | exports: DotHeartParticle | DotHeartParticle | 0 | P3 |  |
| 44226 | 1.7k | i18n/data ('use strict') | - | 0 | P3 |  |
| 44236 | 350 | vendor/data | - | 0 | P3 |  |
| 44253 | 547 | exports: DropdownState, dropdownReducer | DropdownState, dropdownReducer | 0 | P3 |  |
| 44416 | 1.5k | exports: A | A | 0 | P3 |  |
| 44500 | 1.1k | vendor/data | - | 0 | P3 |  |
| 44568 | 842 | exports: default, useCookies | default, useCookies | 0 | P3 |  |
| 44576 | 113 | vendor/data | - | 0 | P3 |  |
| 44691 | 656 | exports: PlayPauseButton | PlayPauseButton | 0 | P3 |  |
| 44710 | 5.4k | exports: default | default | 0 | P3 |  |
| 44712 | 2.1k | exports: default | default | 0 | P3 |  |
| 44743 | 1.3k | launcherApp bridge | A, J | 15 | P0 | yes |
| 44753 | 1.9k | exports: HatRenderer | HatRenderer | 0 | P3 |  |
| 44763 | 76 | vendor/data | - | 0 | P3 |  |
| 44920 | 6.7k | i18n/data ('use strict') | - | 0 | P3 |  |
| 45097 | 207 | exports: createAdminPanelContext | createAdminPanelContext | 0 | P3 |  |
| 45176 | 733 | i18n/data ('use strict') | - | 0 | P3 |  |
| 45242 | 2.9k | exports: INSERT_CUSTOM_TABLE_COMMAND, INSERT_TABLE_MODAL_NAME, default | INSERT_CUSTOM_TABLE_COMMAND, INSERT_TABLE_MODAL_NAME, default | 0 | P3 |  |
| 45362 | 377 | vendor/data | - | 0 | P3 |  |
| 45516 | 881 | exports: read, write | read, write | 0 | P3 |  |
| 45538 | 8.4k | exports: TreeView, generateContent, registerLexicalCommandLogger, useLexicalCommandsLog | TreeView, generateContent, registerLexicalCommandLogger, useLexicalCommandsLog, value | 0 | P3 |  |
| 45685 | 104 | vendor/data | - | 0 | P3 |  |
| 45743 | 309 | vendor/data | - | 0 | P3 |  |
| 45803 | 4.0k | exports: abbrNum, currency, default, prettyTimestamp | abbrNum, currency, default, prettyTimestamp, secsToDigital, timeDifference | 0 | P3 |  |
| 45915 | 937 | vendor/data | - | 0 | P3 |  |
| 45921 | 204 | material-ui (vendor) | A | 0 | P2 |  |
| 45974 | 4.0k | exports: INSERT_AB_IMAGE_MODAL_NAME, default | INSERT_AB_IMAGE_MODAL_NAME, default | 0 | P3 |  |
| 46047 | 522 | vendor/data | - | 0 | P3 |  |
| 46061 | 1.1k | exports: DotsNavigation | DotsNavigation | 0 | P3 |  |
| 46079 | 1.6k | exports: Rect | Rect | 0 | P3 |  |
| 46195 | 563 | vendor/data | - | 0 | P3 |  |
| 46416 | 255 | exports: A | A | 0 | P3 |  |
| 46427 | 973 | exports: default | default | 0 | P3 |  |
| 46468 | 98 | vendor/data | - | 0 | P3 |  |
| 46473 | 3.3k | i18n/data ('use strict') | - | 0 | P3 |  |
| 46530 | 1.4k | exports: A | A | 0 | P3 |  |
| 46598 | 407 | exports: hideDropdown, showDropdown | hideDropdown, showDropdown | 0 | P3 |  |
| 46610 | 4.7k | exports: default | default | 0 | P3 |  |
| 46651 | 1.6k | exports: getReferralsCreateError, getReferralsCreateRequesting, getReferralsLinkTime, getReferralsLinksError | getReferralsCreateError, getReferralsCreateRequesting, getReferralsLinkTime, getReferralsLinksError, getReferralsLinksList, getReferralsLinksRequested | 0 | P3 |  |
| 46726 | 218 | vendor/data | - | 0 | P3 |  |
| 46895 | 1.2k | exports: MODAL_NAME, default | MODAL_NAME, default | 0 | P3 |  |
| 46930 | 1.4k | exports: default | default | 0 | P3 |  |
| 47166 | 95 | vendor/data | - | 0 | P3 |  |
| 47177 | 576 | vendor/data | - | 0 | P3 |  |
| 47196 | 93 | vendor/data | - | 0 | P3 |  |
| 47312 | 626 | vendor/data | - | 0 | P3 |  |
| 47343 | 79 | exports: A | A | 0 | P3 |  |
| 47371 | 810 | vendor/data | - | 0 | P3 |  |
| 47384 | 94 | lodash (vendor) | - | 0 | P2 |  |
| 47458 | 23.8k | exports: A, bottom, centerOffset, left | A, bottom, centerOffset, left, placement, reset | 0 | P3 |  |
| 47552 | 2.8k | exports: colors, formatArgs, load, save | colors, formatArgs, load, save, storage, useColors | 0 | P3 |  |
| 47737 | 212 | exports: A | A | 0 | P3 |  |
| 47743 | 287 | exports: bannerDataSuccess | bannerDataSuccess | 0 | P3 |  |
| 47829 | 3.4k | exports: DropDownItem, default | DropDownItem, default | 0 | P3 |  |
| 47874 | 102 | vendor/data | - | 0 | P3 |  |
| 47884 | 5.9k | exports: default | default | 0 | P3 |  |
| 48137 | 433 | exports: Table, Tbody, Td, Th | Table, Tbody, Td, Th, Thead, Tr | 0 | P3 |  |
| 48179 | 88 | vendor/data | - | 0 | P3 |  |
| 48213 | 15.9k | i18n/data ('use strict') | - | 0 | P3 |  |
| 48258 | 693 | vendor/data | - | 0 | P3 |  |
| 48367 | 237 | exports: getEventState, getFacebookState, getInitState | getEventState, getFacebookState, getInitState | 0 | P3 |  |
| 48368 | 6.1k | i18n/data ('use strict') | - | 0 | P3 |  |
| 48373 | 7.6k | chat window | A, getClassNames, onEnter, onEntered, onEntering, onExit | 2 | P0 |  |
| 48428 | 2.7k | moment (vendor) | Y | 0 | P2 |  |
| 48429 | 172 | vendor/data | - | 0 | P3 |  |
| 48535 | 247 | exports: A | A | 0 | P3 |  |
| 48610 | 822 | exports: BeamSwordRenderer | BeamSwordRenderer | 0 | P3 |  |
| 48728 | 257 | exports: A | A | 0 | P3 |  |
| 48808 | 70 | vendor/data | - | 0 | P3 |  |
| 48850 | 281 | vendor/data | - | 0 | P3 |  |
| 48904 | 936 | vendor/data | - | 0 | P3 |  |
| 48952 | 692 | exports: default | default | 0 | P3 |  |
| 49051 | 1.7k | updater UI/state | A | 6 | P1 | yes |
| 49067 | 851 | exports: AnimatedCapeRenderer | AnimatedCapeRenderer | 0 | P3 |  |
| 49105 | 191 | exports: A | A | 0 | P3 |  |
| 49155 | 2.9k | exports: default | default | 0 | P3 |  |
| 49201 | 8.6k | exports: PlayerViewer, onreadystatechange, responseType | PlayerViewer, onreadystatechange, responseType | 0 | P3 |  |
| 49281 | 1.3k | exports: default | default | 0 | P3 |  |
| 49361 | 193 | exports: A | A | 0 | P3 |  |
| 49457 | 1.7k | exports: CosmeticParticleProvider | CosmeticParticleProvider | 0 | P3 |  |
| 49673 | 1.1k | i18n/data ('use strict') | - | 0 | P3 |  |
| 49682 | 4.4k | launcherApp bridge | A | 2 | P1 |  |
| 49745 | 76 | vendor/data | - | 0 | P3 |  |
| 49749 | 436 | exports: Axis, Direction, TraceDirectionKey | Axis, Direction, TraceDirectionKey | 0 | P3 |  |
| 49869 | 269 | vendor/data | - | 0 | P3 |  |
| 49950 | 2.3k | mixpanel (vendor) | mixpanelSendEvent, mixpanelSetDistinctID, mixpanelSetFeatureFlags, validateMixpanelAnonymousID | 0 | P2 |  |
| 49995 | 5.4k | exports: animate, canUseDOM, createAutowidthTransformationSet, createClones | animate, canUseDOM, createAutowidthTransformationSet, createClones, createDefaultTransformationSet, getAutoheightProperty | 0 | P3 |  |
| 49999 | 944 | exports: A | A | 0 | P3 |  |
| 50002 | 3.8k | exports: UsernameSearch, default | UsernameSearch, default | 0 | P3 |  |
| 50016 | 48 | vendor/data | - | 0 | P3 |  |
| 50176 | 961 | vendor/data | - | 0 | P3 |  |
| 50188 | 1.0k | exports: Dn, VK, g2, k7 | Dn, VK, g2, k7, og, rh | 0 | P3 |  |
| 50220 | 13.1k | exports: default | default | 0 | P3 |  |
| 50292 | 575 | vendor/data | - | 0 | P3 |  |
| 50302 | 60 | vendor/data | - | 0 | P3 |  |
| 50325 | 123 | vendor/data | - | 0 | P3 |  |
| 50380 | 170 | exports: Ay | Ay | 0 | P3 |  |
| 50556 | 283 | exports: default | default | 0 | P3 |  |
| 50684 | 2.0k | exports: default | default | 0 | P3 |  |
| 50706 | 836 | exports: default | default | 0 | P3 |  |
| 50710 | 3.0k | exports: A | A | 0 | P3 |  |
| 50865 | 255 | exports: A | A | 0 | P3 |  |
| 50917 | 115 | exports: m | m | 0 | P3 |  |
| 50933 | 574 | vendor/data | - | 0 | P3 |  |
| 50953 | 802 | exports: fetchPayments, paymentsSetActive | fetchPayments, paymentsSetActive | 0 | P3 |  |
| 50977 | 1.6k | exports: default | default | 0 | P3 |  |
| 51047 | 1.3k | exports: __esModule, getCurrentLocation, getUserConfirmation, go | __esModule, getCurrentLocation, getUserConfirmation, go, pushLocation, replaceLocation | 0 | P3 |  |
| 51112 | 208 | vendor/data | - | 0 | P3 |  |
| 51132 | 3.8k | exports: CopyToClipboard | CopyToClipboard | 0 | P3 |  |
| 51142 | 256 | vendor/data | - | 0 | P3 |  |
| 51165 | 1.4k | exports: deconstructPacket, reconstructPacket, removeBlobs | deconstructPacket, reconstructPacket, removeBlobs | 0 | P3 |  |
| 51193 | 133 | vendor/data | - | 0 | P3 |  |
| 51234 | 382 | vendor/data | - | 0 | P3 |  |
| 51242 | 2.9k | exports: CosmeticType, ParticleMoveType, ParticleType, ParticleTypeData | CosmeticType, ParticleMoveType, ParticleType, ParticleTypeData, PetAnimationType | 0 | P3 |  |
| 51360 | 1.3k | vendor/data | - | 0 | P3 |  |
| 51368 | 911 | exports: LeftColumn | LeftColumn | 0 | P3 |  |
| 51401 | 3.8k | moment (vendor) | DZ, XU, o1 | 0 | P2 |  |
| 51433 | 576 | vendor/data | - | 0 | P3 |  |
| 51456 | 89 | vendor/data | - | 0 | P3 |  |
| 51463 | 813 | i18n/data ('use strict') | - | 0 | P3 |  |
| 51488 | 1.1k | exports: A | A | 0 | P3 |  |
| 51489 | 754 | exports: editorConfig | editorConfig | 0 | P3 |  |
| 51552 | 1.5k | exports: EU, NI, iZ, kW | EU, NI, iZ, kW, vf, zu | 0 | P3 |  |
| 51598 | 63 | vendor/data | - | 0 | P3 |  |
| 51599 | 411 | exports: DarkBox, DarkBoxContent, DarkBoxFooter, DarkBoxTitle | DarkBox, DarkBoxContent, DarkBoxFooter, DarkBoxTitle | 0 | P3 |  |
| 51611 | 86 | vendor/data | - | 0 | P3 |  |
| 51668 | 9.8k | react (vendor) | Provider, ReactReduxContext, batch, connect, connectAdvanced, createDispatchHook | 0 | P2 |  |
| 51765 | 521 | lodash (vendor) | - | 0 | P2 |  |
| 51849 | 681 | exports: default | default | 0 | P3 |  |
| 51953 | 282 | vendor/data | - | 0 | P3 |  |
| 51985 | 98 | vendor/data | - | 0 | P3 |  |
| 52057 | 928 | vendor/data | - | 0 | P3 |  |
| 52097 | 701 | exports: setFloatingElemPositionForLinkEditor | setFloatingElemPositionForLinkEditor | 0 | P3 |  |
| 52222 | 76 | vendor/data | - | 0 | P3 |  |
| 52234 | 4.2k | chat window | A, current | 4 | P0 | yes |
| 52265 | 92 | vendor/data | - | 0 | P3 |  |
| 52372 | 140 | vendor/data | - | 0 | P3 |  |
| 52383 | 176 | exports: X | X | 0 | P3 |  |
| 52401 | 621 | history (vendor) | __esModule, readState, saveState | 0 | P2 |  |
| 52404 | 88 | vendor/data | - | 0 | P3 |  |
| 52437 | 583 | exports: default | default | 0 | P3 |  |
| 52463 | 2.9k | exports: $createMarkNode, $getMarkIDs, $isMarkNode, $unwrapMarkNode | $createMarkNode, $getMarkIDs, $isMarkNode, $unwrapMarkNode, $wrapSelectionInMarkNode, MarkNode | 0 | P3 |  |
| 52510 | 1.1k | exports: getRenderStageItemClasses, isActiveItem, isClonedItem, isTargetItem | getRenderStageItemClasses, isActiveItem, isClonedItem, isTargetItem | 0 | P3 |  |
| 52591 | 8.2k | exports: $dfs, $filter, $findMatchingParent, $getNearestBlockElementAncestorOrThrow | $dfs, $filter, $findMatchingParent, $getNearestBlockElementAncestorOrThrow, $getNearestNodeOfType, $getNextRightPreorderNode | 0 | P3 |  |
| 52645 | 3.4k | exports: DecodingMode, EncodingMode, EntityDecoder, EntityLevel | DecodingMode, EncodingMode, EntityDecoder, EntityLevel, decode, decodeHTML | 0 | P3 |  |
| 52657 | 719 | exports: default | default | 0 | P3 |  |
| 52694 | 505 | exports: MoneyParticle | MoneyParticle | 0 | P3 |  |
| 52721 | 487 | vendor/data | - | 0 | P3 |  |
| 52733 | 1.6k | exports: ConfirmModal, default | ConfirmModal, default | 0 | P3 |  |
| 52805 | 925 | vendor/data | - | 0 | P3 |  |
| 53009 | 220 | vendor/data | - | 0 | P3 |  |
| 53083 | 182 | exports: AmpStateContext | AmpStateContext | 0 | P3 |  |
| 53124 | 237 | vendor/data | - | 0 | P3 |  |
| 53184 | 109 | exports: a | a | 0 | P3 |  |
| 53304 | 76 | vendor/data | - | 0 | P3 |  |
| 53327 | 604 | exports: AnimatedSwordRenderer | AnimatedSwordRenderer | 0 | P3 |  |
| 53404 | 240 | vendor/data | - | 0 | P3 |  |
| 53448 | 2.1k | i18n/data ('use strict') | - | 0 | P3 |  |
| 53460 | 576 | vendor/data | - | 0 | P3 |  |
| 53514 | 4.6k | exports: default, y | default, y | 0 | P3 |  |
| 53515 | 909 | i18n/data ('use strict') | - | 0 | P3 |  |
| 53542 | 318 | exports: default | default | 0 | P3 |  |
| 53565 | 2.2k | vendor/data | - | 0 | P3 |  |
| 53577 | 12 | vendor/data | - | 0 | P3 |  |
| 53616 | 925 | vendor/data | - | 0 | P3 |  |
| 53617 | 955 | vendor/data | - | 0 | P3 |  |
| 53786 | 2.2k | i18n/data ('use strict') | - | 0 | P3 |  |
| 53794 | 4.2k | exports: AutoLinkPlugin, createLinkMatcherWithRegExp | AutoLinkPlugin, createLinkMatcherWithRegExp | 0 | P3 |  |
| 53813 | 10.6k | launcherApp bridge | Ay, Io | 24 | P0 |  |
| 53833 | 858 | launcherApp bridge | A | 3 | P0 |  |
| 53863 | 19.4k | exports: Link, default, defaultProps, prototype | Link, default, defaultProps, prototype | 0 | P3 |  |
| 54045 | 101 | vendor/data | - | 0 | P3 |  |
| 54050 | 1.8k | exports: default | default | 0 | P3 |  |
| 54091 | 984 | exports: LinkPlugin | LinkPlugin | 0 | P3 |  |
| 54109 | 449 | exports: getRouteMatcher | getRouteMatcher | 0 | P3 |  |
| 54140 | 109 | vendor/data | - | 0 | P3 |  |
| 54158 | 122 | vendor/data | - | 0 | P3 |  |
| 54171 | 225 | exports: ImageConfigContext | ImageConfigContext | 0 | P3 |  |
| 54193 | 695 | exports: PowerUpParticle | PowerUpParticle | 0 | P3 |  |
| 54218 | 1.2k | launcherApp bridge | A | 2 | P1 |  |
| 54273 | 83 | vendor/data | - | 0 | P3 |  |
| 54372 | 180 | exports: RouterContext | RouterContext | 0 | P3 |  |
| 54509 | 575 | vendor/data | - | 0 | P3 |  |
| 54516 | 568 | vendor/data | - | 0 | P3 |  |
| 54521 | 76 | vendor/data | - | 0 | P3 |  |
| 54806 | 52.3k | exports: glMatrix, mat2, mat2d, mat3 | glMatrix, mat2, mat2d, mat3, mat4, quat | 0 | P3 |  |
| 54844 | 5.4k | exports: default | default | 0 | P3 |  |
| 54850 | 196 | exports: VertexInstance | VertexInstance | 0 | P3 |  |
| 54962 | 76 | vendor/data | - | 0 | P3 |  |
| 55005 | 831 | exports: default | default | 0 | P3 |  |
| 55069 | 733 | exports: LexicalComposerContext, createLexicalComposerContext, useLexicalComposerContext | LexicalComposerContext, createLexicalComposerContext, useLexicalComposerContext | 0 | P3 |  |
| 55152 | 140 | exports: A | A | 0 | P3 |  |
| 55254 | 685 | exports: default | default | 0 | P3 |  |
| 55267 | 236 | exports: A | A | 0 | P3 |  |
| 55270 | 576 | vendor/data | - | 0 | P3 |  |
| 55283 | 4.0k | exports: MD5AnimationInstance | MD5AnimationInstance | 0 | P3 |  |
| 55311 | 575 | vendor/data | - | 0 | P3 |  |
| 55348 | 770 | i18n/data ('use strict') | - | 0 | P3 |  |
| 55398 | 830 | exports: default | default | 0 | P3 |  |
| 55435 | 8.8k | i18n/data ('use strict') | - | 0 | P3 |  |
| 55484 | 3.4k | Microsoft OAuth | A | 4 | P0 |  |
| 55492 | 285 | exports: normalizeLocalePath | normalizeLocalePath | 0 | P3 |  |
| 55497 | 80 | vendor/data | - | 0 | P3 |  |
| 55502 | 89 | vendor/data | - | 0 | P3 |  |
| 55609 | 2.0k | exports: ModelRenderer | ModelRenderer | 0 | P3 |  |
| 55648 | 582 | vendor/data | - | 0 | P3 |  |
| 55678 | 5.9k | exports: MAIN_MENU_RESPONSIVE_BREAKPOINT, default | MAIN_MENU_RESPONSIVE_BREAKPOINT, default | 0 | P3 |  |
| 55799 | 1.7k | jsonStorage | BL, RunAsType, camelToUnderscore, currency, getBrowserName, getBrowserVersion | 0 | P0 |  |
| 55845 | 7.5k | exports: GlobalStyles, StyledEngineProvider, ThemeContext, css | GlobalStyles, StyledEngineProvider, ThemeContext, css, default, internal_processStyles | 0 | P3 |  |
| 55853 | 59 | vendor/data | - | 0 | P3 |  |
| 55877 | 678 | vendor/data | - | 0 | P3 |  |
| 55891 | 576 | vendor/data | - | 0 | P3 |  |
| 55928 | 6.7k | launcherApp bridge | A | 3 | P0 |  |
| 56041 | 228 | exports: default | default | 0 | P3 |  |
| 56094 | 1.1k | i18n/data ('source') | - | 0 | P3 |  |
| 56143 | 2.2k | i18n/data ('use strict') | - | 0 | P3 |  |
| 56173 | 220 | exports: isInAmpMode | isInAmpMode | 0 | P3 |  |
| 56189 | 5.1k | exports: decodeBase64Packet, decodePacket, decodePayload, decodePayloadAsBinary | decodeBase64Packet, decodePacket, decodePayload, decodePayloadAsBinary, encodeBase64Packet, encodePacket | 0 | P3 |  |
| 56192 | 1.1k | exports: existsOne, filter, find, findAll | existsOne, filter, find, findAll, findOne, findOneChild | 0 | P3 |  |
| 56228 | 942 | exports: getInitialState | getInitialState | 0 | P3 |  |
| 56310 | 76 | exports: default | default | 0 | P3 |  |
| 56320 | 10.1k | react (vendor) | EIO, code, hostname, pingTimeoutTimer, port, query | 0 | P2 |  |
| 56323 | 753 | exports: hasBasePath | hasBasePath | 0 | P3 |  |
| 56492 | 62 | exports: j | j | 0 | P3 |  |
| 56524 | 612 | exports: MainSidebarFooter | MainSidebarFooter | 0 | P3 |  |
| 56536 | 216 | exports: A | A | 0 | P3 |  |
| 56567 | 108 | vendor/data | - | 0 | P3 |  |
| 56638 | 81 | vendor/data | - | 0 | P3 |  |
| 56660 | 716 | exports: default | default | 0 | P3 |  |
| 56705 | 590 | exports: A | A | 0 | P3 |  |
| 56815 | 1.5k | exports: getElementById, getElements, getElementsByTagName, getElementsByTagType | getElementById, getElements, getElementsByTagName, getElementsByTagType, testElement | 0 | P3 |  |
| 56924 | 1.6k | react (vendor) | - | 0 | P2 |  |
| 56956 | 3.4k | exports: getActiveIndex, getFadeoutAnimationIndex, getFadeoutAnimationPosition, getIsLeftDirection | getActiveIndex, getFadeoutAnimationIndex, getFadeoutAnimationPosition, getIsLeftDirection, getItemCoords, getShiftIndex | 0 | P3 |  |
| 56988 | 420 | exports: checkIsPassiveSupported, noop | checkIsPassiveSupported, noop | 0 | P3 |  |
| 57046 | 75 | vendor/data | - | 0 | P3 |  |
| 57092 | 12.3k | exports: default | default | 0 | P3 |  |
| 57123 | 112 | vendor/data | - | 0 | P3 |  |
| 57131 | 2.1k | react (vendor) | AsyncMode, ConcurrentMode, ContextConsumer, ContextProvider, Element, ForwardRef | 0 | P2 |  |
| 57140 | 241 | exports: Y | Y | 0 | P3 |  |
| 57141 | 971 | exports: AQ, OO, ZJ, cd | AQ, OO, ZJ, cd | 0 | P3 |  |
| 57166 | 68.2k | jed i18n (vendor) | - | 0 | P2 |  |
| 57211 | 2.5k | exports: A | A | 0 | P3 |  |
| 57231 | 62.6k | classnames (vendor) | NonceProvider, components, createFilter, default, defaultTheme, mergeStyles | 0 | P2 |  |
| 57250 | 684 | exports: shopReducer | shopReducer | 0 | P3 |  |
| 57256 | 3.9k | react (vendor) | - | 0 | P2 |  |
| 57300 | 885 | exports: default | default | 0 | P3 |  |
| 57303 | 35.3k | styled-components (vendor) | adjustHue, animation, backgroundImages, backgrounds, between, border | 0 | P3 |  |
| 57317 | 712 | exports: getHomepageData, homepageDataError, homepageDataRequest, homepageDataSucces | getHomepageData, homepageDataError, homepageDataRequest, homepageDataSucces | 0 | P3 |  |
| 57356 | 305 | exports: getObjectClassLabel, isPlainObject | getObjectClassLabel, isPlainObject | 0 | P3 |  |
| 57490 | 61 | vendor/data | - | 0 | P3 |  |
| 57534 | 1.9k | exports: default | default | 0 | P3 |  |
| 57625 | 12 | vendor/data | - | 0 | P3 |  |
| 57663 | 637 | exports: Shader | Shader | 0 | P3 |  |
| 57679 | 2.9k | exports: $generateHtmlFromNodes, $generateNodesFromDOM | $generateHtmlFromNodes, $generateNodesFromDOM | 0 | P3 |  |
| 57687 | 613 | vendor/data | - | 0 | P3 |  |
| 57693 | 50 | vendor/data | - | 0 | P3 |  |
| 57767 | 785 | exports: ListPlugin | ListPlugin | 0 | P3 |  |
| 57786 | 709 | exports: default | default | 0 | P3 |  |
| 57807 | 1.7k | exports: default | default | 0 | P3 |  |
| 57822 | 3.5k | exports: arrow, autoPlacement, autoUpdate, computePosition | arrow, autoPlacement, autoUpdate, computePosition, current, detectOverflow | 0 | P3 |  |
| 57933 | 649 | exports: INSERT_VIDEO_PLAYER_COMMAND, default | INSERT_VIDEO_PLAYER_COMMAND, default | 0 | P3 |  |
| 58064 | 943 | vendor/data | - | 0 | P3 |  |
| 58151 | 228 | exports: default | default | 0 | P3 |  |
| 58160 | 473 | exports: shopFetchTax | shopFetchTax | 0 | P3 |  |
| 58245 | 1.2k | exports: MoonSmokeParticle | MoonSmokeParticle | 0 | P3 |  |
| 58413 | 615 | vendor/data | - | 0 | P3 |  |
| 58473 | 2.2k | i18n/data ('use strict') | - | 0 | P3 |  |
| 58518 | 5.0k | exports: default | default | 0 | P3 |  |
| 58523 | 2.8k | exports: Button, default | Button, default | 0 | P3 |  |
| 58623 | 2.2k | vendor/data | - | 0 | P3 |  |
| 58667 | 821 | vendor/data | - | 0 | P3 |  |
| 58832 | 1.7k | exports: attributeNames, elementNames | attributeNames, elementNames | 0 | P3 |  |
| 58950 | 881 | exports: default | default | 0 | P3 |  |
| 58960 | 4.4k | exports: mcParticleTexture | mcParticleTexture | 0 | P3 |  |
| 58964 | 2.7k | exports: $createImageNode, $isImageNode, className, default | $createImageNode, $isImageNode, className, default | 0 | P3 |  |
| 59046 | 735 | i18n/data ('use strict') | - | 0 | P3 |  |
| 59063 | 730 | exports: Qg, Xk, lD, ui | Qg, Xk, lD, ui | 0 | P3 |  |
| 59096 | 96.2k | launcherApp bridge | A, bottom, boundaries, eventsEnabled, left, listener | 1 | P1 |  |
| 59160 | 4.1k | updater UI/state | A | 28 | P0 |  |
| 59183 | 6.0k | exports: A | A | 0 | P3 |  |
| 59258 | 1.6k | vendor/data | - | 0 | P3 |  |
| 59455 | 1.3k | vendor/data | - | 0 | P3 |  |
| 59539 | 80 | vendor/data | - | 0 | P3 |  |
| 59550 | 2.6k | exports: default, handleClientScriptLoad, initScriptLoader | default, handleClientScriptLoad, initScriptLoader | 0 | P3 |  |
| 59569 | 3.0k | exports: A | A | 0 | P3 |  |
| 59623 | 461 | exports: A | A | 0 | P3 |  |
| 59631 | 3.2k | exports: Cg, Me, Nd, X4 | Cg, Me, Nd, X4, Y9, YL | 0 | P3 |  |
| 59643 | 537 | vendor/data | - | 0 | P3 |  |
| 59652 | 2.3k | exports: getBacProducts, getInsiderProducts, getLionPlusProduct, getProduct | getBacProducts, getInsiderProducts, getLionPlusProduct, getProduct, getProductError, getProducts | 0 | P3 |  |
| 59796 | 2.2k | history (vendor) | createRouter, default, makePublicRouterInstance, useRouter | 0 | P2 |  |
| 59823 | 222 | exports: default | default | 0 | P3 |  |
| 59865 | 706 | exports: default | default | 0 | P3 |  |
| 60071 | 5.3k | exports: CosmeticManager | CosmeticManager | 0 | P3 |  |
| 60095 | 1.6k | exports: A, default | A, default | 0 | P3 |  |
| 60275 | 2.7k | exports: DEFAULT_BUBBLE_COLOUR, default | DEFAULT_BUBBLE_COLOUR, default | 0 | P3 |  |
| 60286 | 1.8k | react (vendor) | getDerivedStateFromError, resetErrorBoundary | 0 | P2 |  |
| 60314 | 567 | exports: mapPartialCoords, mapPositionCoords | mapPartialCoords, mapPositionCoords | 0 | P3 |  |
| 60400 | 792 | exports: MinecraftState, minecraftReducer | MinecraftState, minecraftReducer | 0 | P3 |  |
| 60404 | 4.2k | exports: convert, placeholder | convert, placeholder | 0 | P3 |  |
| 60433 | 1.6k | exports: default | default | 0 | P3 |  |
| 60490 | 759 | i18n/data ('use strict') | - | 0 | P3 |  |
| 60494 | 213 | exports: l | l | 0 | P3 |  |
| 60503 | 76 | vendor/data | - | 0 | P3 |  |
| 60563 | 9.1k | i18n/data ('use strict') | - | 0 | P3 |  |
| 60565 | 970 | exports: SubscriptionsState, subscriptionsReducer | SubscriptionsState, subscriptionsReducer | 0 | P3 |  |
| 60688 | 908 | vendor/data | - | 0 | P3 |  |
| 60709 | 12 | vendor/data | - | 0 | P3 |  |
| 60773 | 583 | exports: parseRelativeUrl | parseRelativeUrl | 0 | P3 |  |
| 60788 | 842 | exports: A | A | 0 | P3 |  |
| 60795 | 16.4k | exports: Jed | Jed | 0 | P3 |  |
| 60818 | 256 | vendor/data | - | 0 | P3 |  |
| 60877 | 3.4k | history (vendor) | createEmptyHistoryState, current, redoStack, registerHistory, undoStack | 0 | P2 |  |
| 60891 | 672 | exports: getCouponApplied, getCouponAppliedID, getCouponAppliedTime, getCouponApplyError | getCouponApplied, getCouponAppliedID, getCouponAppliedTime, getCouponApplyError, getCouponApplyRequested | 0 | P3 |  |
| 60913 | 2.4k | exports: INSERT_IMAGE_MODAL_NAME, default | INSERT_IMAGE_MODAL_NAME, default | 0 | P3 |  |
| 60998 | 690 | exports: default | default | 0 | P3 |  |
| 61027 | 253 | exports: getCurrentModal, getModals, getPreviousModal | getCurrentModal, getModals, getPreviousModal | 0 | P3 |  |
| 61037 | 200 | vendor/data | - | 0 | P3 |  |
| 61050 | 688 | exports: default | default | 0 | P3 |  |
| 61061 | 1.2k | exports: aliases, compilePseudoSelector, filters, pseudos | aliases, compilePseudoSelector, filters, pseudos | 0 | P3 |  |
| 61129 | 96 | exports: A | A | 0 | P3 |  |
| 61184 | 226 | exports: PurpleFlowerParticle | PurpleFlowerParticle | 0 | P3 |  |
| 61273 | 493 | vendor/data | - | 0 | P3 |  |
| 61312 | 344 | exports: debounce | debounce | 0 | P3 |  |
| 61317 | 221 | vendor/data | - | 0 | P3 |  |
| 61394 | 1.2k | exports: default | default | 0 | P3 |  |
| 61415 | 2.5k | exports: applyReferralCode, checkIfActiveReferralHasStreamAlerts, clearReferralCode, getActiveReferralCode | applyReferralCode, checkIfActiveReferralHasStreamAlerts, clearReferralCode, getActiveReferralCode, referralApplySuccess | 0 | P3 |  |
| 61468 | 685 | exports: OverlayState, overlayReducer | OverlayState, overlayReducer | 0 | P3 |  |
| 61692 | 106 | vendor/data | - | 0 | P3 |  |
| 61854 | 204 | vendor/data | - | 0 | P3 |  |
| 61893 | 177 | vendor/data | - | 0 | P3 |  |
| 61998 | 217 | vendor/data | - | 0 | P3 |  |
| 62031 | 141 | vendor/data | - | 0 | P3 |  |
| 62050 | 112 | exports: default | default | 0 | P3 |  |
| 62104 | 214 | exports: escapeStringRegexp | escapeStringRegexp | 0 | P3 |  |
| 62186 | 2.5k | exports: A | A | 0 | P3 | yes |
| 62199 | 128 | vendor/data | - | 0 | P3 |  |
| 62222 | 1.7k | i18n/data ('use strict') | - | 0 | P3 |  |
| 62341 | 3.4k | history (vendor) | A | 0 | P2 |  |
| 62474 | 3.2k | exports: default | default | 0 | P3 |  |
| 62494 | 1.2k | exports: getActiveSlideDotsLength, getActiveSlideIndex, getSlideIndexForMultipleItems, getSlideIndexForNonMultipleItems | getActiveSlideDotsLength, getActiveSlideIndex, getSlideIndexForMultipleItems, getSlideIndexForNonMultipleItems, getSlideInfo, getSlideItemInfo | 0 | P3 |  |
| 62599 | 2.9k | exports: DomHandler, data, default, endIndex | DomHandler, data, default, endIndex | 0 | P3 |  |
| 62626 | 255 | exports: A | A | 0 | P3 |  |
| 62800 | 707 | exports: NewIcon | NewIcon | 0 | P3 |  |
| 62836 | 76 | vendor/data | - | 0 | P3 |  |
| 62874 | 2.0k | exports: CloakRenderer | CloakRenderer | 0 | P3 |  |
| 62906 | 505 | exports: AlertState, alertReducer | AlertState, alertReducer | 0 | P3 |  |
| 62928 | 2.0k | exports: OnlinePlayers, default | OnlinePlayers, default | 0 | P3 |  |
| 62958 | 1.3k | i18n/data (' ') | - | 0 | P3 |  |
| 63016 | 5.3k | jar-patcher UI/state | A | 12 | P0 | yes |
| 63028 | 570 | exports: default | default | 0 | P3 |  |
| 63105 | 11.8k | i18n/data ('use strict') | - | 0 | P3 |  |
| 63132 | 76 | vendor/data | - | 0 | P3 |  |
| 63169 | 90 | vendor/data | - | 0 | P3 |  |
| 63179 | 250 | exports: denormalizePagePath | denormalizePagePath | 0 | P3 |  |
| 63219 | 2.4k | exports: default | default | 0 | P3 |  |
| 63293 | 9.4k | launcherApp bridge | A | 9 | P0 |  |
| 63309 | 3.5k | exports: TutorialModal, default | TutorialModal, default | 0 | P3 |  |
| 63345 | 262 | material-ui (vendor) | A | 0 | P2 |  |
| 63388 | 196 | vendor/data | - | 0 | P3 |  |
| 63433 | 825 | i18n/data ('use strict') | - | 0 | P3 |  |
| 63536 | 489 | exports: getPaymentsActiveId, getPaymentsError, getPaymentsFetched, getPaymentsHasPayments | getPaymentsActiveId, getPaymentsError, getPaymentsFetched, getPaymentsHasPayments, getPaymentsList, getPaymentsRequesting | 0 | P3 |  |
| 63545 | 3.0k | exports: compileNonPath, matchHas, prepareDestination | compileNonPath, matchHas, prepareDestination | 0 | P3 |  |
| 63577 | 5.7k | exports: default | default | 0 | P3 |  |
| 63611 | 572 | exports: A | A | 0 | P3 |  |
| 63702 | 3.0k | exports: default | default | 0 | P3 |  |
| 63756 | 136 | exports: __esModule, canUseDOM | __esModule, canUseDOM | 0 | P3 |  |
| 63809 | 17.4k | exports: base_parse, default, parse, prototype | base_parse, default, parse, prototype | 0 | P3 |  |
| 63882 | 2.8k | exports: default | default | 0 | P3 |  |
| 63934 | 622 | exports: SnowflakeParticle | SnowflakeParticle | 0 | P3 |  |
| 63989 | 2.5k | i18n/data ('use strict') | - | 0 | P3 |  |
| 64080 | 696 | vendor/data | - | 0 | P3 |  |
| 64142 | 2.0k | exports: default | default | 0 | P3 |  |
| 64236 | 511 | exports: A | A | 0 | P3 |  |
| 64294 | 5.9k | jar-patcher UI/state | jsonStorage | 9 | P0 | yes |
| 64583 | 570 | vendor/data | - | 0 | P3 |  |
| 64619 | 451 | exports: A | A | 0 | P3 |  |
| 64655 | 84 | exports: F | F | 0 | P3 |  |
| 64687 | 1.6k | exports: __esModule, getCurrentLocation, getUserConfirmation, go | __esModule, getCurrentLocation, getUserConfirmation, go, pushLocation, replaceLocation | 0 | P3 |  |
| 64748 | 18.9k | exports: next | next | 0 | P3 |  |
| 64802 | 511 | vendor/data | - | 0 | P3 |  |
| 65094 | 15.4k | jar-patcher UI/state | $g, Ay, Hm, a5, sz, v | 13 | P0 | yes |
| 65361 | 12 | vendor/data | - | 0 | P3 |  |
| 65426 | 101 | vendor/data | - | 0 | P3 |  |
| 65429 | 3.7k | exports: RIGHT_CLICK_IMAGE_COMMAND, default | RIGHT_CLICK_IMAGE_COMMAND, default | 0 | P3 |  |
| 65481 | 619 | exports: Z | Z | 0 | P3 |  |
| 65649 | 798 | vendor/data | - | 0 | P3 |  |
| 65663 | 1.6k | exports: disable, enable, enabled, formatters | disable, enable, enabled, formatters, humanize, instances | 0 | P3 |  |
| 65667 | 1.5k | i18n/data ('[object Arguments]') | - | 0 | P3 |  |
| 65776 | 98 | vendor/data | - | 0 | P3 |  |
| 65791 | 1.1k | exports: default, isTraversal | default, isTraversal | 0 | P3 |  |
| 65818 | 150 | vendor/data | - | 0 | P3 |  |
| 65874 | 4.3k | exports: $generateJSONFromSelectedNodes, $generateNodesFromSerializedNodes, $getHtmlContent, $getLexicalContent | $generateJSONFromSelectedNodes, $generateNodesFromSerializedNodes, $getHtmlContent, $getLexicalContent, $insertDataTransferForPlainText, $insertDataTransferForRichText | 0 | P3 |  |
| 65980 | 87 | vendor/data | - | 0 | P3 |  |
| 65994 | 1.3k | i18n/data ('use strict') | - | 0 | P3 |  |
| 66048 | 299 | exports: A, I | A, I | 0 | P3 |  |
| 66092 | 293 | vendor/data | - | 0 | P3 |  |
| 66128 | 130 | exports: default | default | 0 | P3 |  |
| 66161 | 2.9k | exports: createSelector, createSelectorCreator, createStructuredSelector, defaultEqualityCheck | createSelector, createSelectorCreator, createStructuredSelector, defaultEqualityCheck, defaultMemoize | 0 | P3 |  |
| 66197 | 219 | exports: getTax | getTax | 0 | P3 |  |
| 66277 | 78 | vendor/data | - | 0 | P3 |  |
| 66323 | 552 | exports: default, getInitialProps, origGetInitialProps | default, getInitialProps, origGetInitialProps | 0 | P3 |  |
| 66385 | 4.7k | exports: default | default | 0 | P3 |  |
| 66407 | 1.9k | exports: getUsernameFromUuid, shopRecipientClearError, shopRecipientSet | getUsernameFromUuid, shopRecipientClearError, shopRecipientSet | 0 | P3 |  |
| 66672 | 222 | exports: removePathPrefix | removePathPrefix | 0 | P3 |  |
| 66690 | 272 | exports: StageItem | StageItem | 0 | P3 |  |
| 66815 | 23.5k | exports: default | default | 0 | P3 |  |
| 66857 | 3.6k | exports: Ay | Ay | 0 | P3 |  |
| 66879 | 129 | vendor/data | - | 0 | P3 |  |
| 66906 | 856 | exports: homepageReducer | homepageReducer | 0 | P3 |  |
| 66910 | 613 | exports: INSERT_YOUTUBE_COMMAND, default | INSERT_YOUTUBE_COMMAND, default | 0 | P3 |  |
| 66927 | 622 | vendor/data | - | 0 | P3 |  |
| 67067 | 696 | exports: default | default | 0 | P3 |  |
| 67084 | 76 | vendor/data | - | 0 | P3 |  |
| 67245 | 65 | core-js polyfill (vendor) | - | 0 | P2 |  |
| 67320 | 262 | vendor/data | - | 0 | P3 |  |
| 67483 | 70 | vendor/data | - | 0 | P3 |  |
| 67533 | 1.6k | exports: default | default | 0 | P3 |  |
| 67641 | 66 | vendor/data | - | 0 | P3 |  |
| 67644 | 105 | vendor/data | - | 0 | P3 |  |
| 67682 | 12 | vendor/data | - | 0 | P3 |  |
| 67684 | 645 | react (vendor) | - | 0 | P2 |  |
| 67831 | 999 | exports: MD5Animation | MD5Animation | 0 | P3 |  |
| 67855 | 1.7k | exports: A | A | 0 | P3 |  |
| 67873 | 700 | exports: facesReducer | facesReducer | 0 | P3 |  |
| 67900 | 35 | vendor/data | - | 0 | P3 |  |
| 68021 | 11.0k | exports: RemoveScroll, current, options | RemoveScroll, current, options | 0 | P3 |  |
| 68111 | 35 | vendor/data | - | 0 | P3 |  |
| 68180 | 457 | exports: calculateDirectionDelta | calculateDirectionDelta | 0 | P3 |  |
| 68308 | 11.0k | exports: PlayerModel, onreadystatechange, responseType | PlayerModel, onreadystatechange, responseType | 0 | P3 |  |
| 68332 | 67 | exports: A | A | 0 | P3 |  |
| 68367 | 255 | exports: A | A | 0 | P3 |  |
| 68375 | 388 | exports: getBalance, setBalance, virtualCurrencyReducer | getBalance, setBalance, virtualCurrencyReducer | 0 | P3 |  |
| 68428 | 499 | vendor/data | - | 0 | P3 |  |
| 68431 | 523 | exports: Q | Q | 0 | P3 |  |
| 68446 | 874 | i18n/data ('use strict') | - | 0 | P3 |  |
| 68462 | 237 | exports: CA, HF, QL, su | CA, HF, QL, su, tn | 0 | P3 |  |
| 68476 | 759 | exports: communityDataError, communityDataRequest, communityDataSuccess, getCommunityData | communityDataError, communityDataRequest, communityDataSuccess, getCommunityData | 0 | P3 |  |
| 68708 | 1.8k | exports: AnimationType, AutoPlayStrategy, AutoplayDirection, Classnames | AnimationType, AutoPlayStrategy, AutoplayDirection, Classnames, ControlsStrategy, EventType | 0 | P3 |  |
| 68970 | 3.4k | exports: default | default | 0 | P3 |  |
| 69021 | 121 | vendor/data | - | 0 | P3 |  |
| 69032 | 942 | exports: formatUrl, formatWithValidation, urlObjectKeys | formatUrl, formatWithValidation, urlObjectKeys | 0 | P3 |  |
| 69071 | 773 | vendor/data | - | 0 | P3 |  |
| 69175 | 376 | mixpanel (vendor) | default | 0 | P2 |  |
| 69239 | 65 | exports: A | A | 0 | P3 |  |
| 69240 | 652 | exports: default | default | 0 | P3 |  |
| 69373 | 76 | vendor/data | - | 0 | P3 |  |
| 69403 | 2.3k | exports: default | default | 0 | P3 |  |
| 69448 | 1.7k | jar-patcher UI/state | Hf, N9, Oe, Qg, S2, Tk | 2 | P0 | yes |
| 69520 | 976 | vendor/data | - | 0 | P3 |  |
| 69568 | 76 | vendor/data | - | 0 | P3 |  |
| 69575 | 144 | exports: A | A | 0 | P3 |  |
| 69635 | 708 | i18n/data ('[object ArrayBuffer]') | - | 0 | P3 |  |
| 69646 | 1.2k | exports: getOrderDetailsGrpc, getOrdersOverviewGrpc | getOrderDetailsGrpc, getOrdersOverviewGrpc | 0 | P3 |  |
| 69672 | 7.1k | launcherApp bridge | A | 7 | P0 |  |
| 69740 | 643 | exports: A | A | 0 | P3 |  |
| 69834 | 99 | vendor/data | - | 0 | P3 |  |
| 69859 | 1.7k | exports: A | A | 0 | P3 |  |
| 69923 | 2.1k | exports: readyState, writable | readyState, writable | 0 | P3 |  |
| 69933 | 576 | vendor/data | - | 0 | P3 |  |
| 69952 | 1.5k | vendor/data | - | 0 | P3 |  |
| 69972 | 536 | exports: default | default | 0 | P3 |  |
| 70005 | 2.4k | exports: Particle | Particle | 0 | P3 |  |
| 70013 | 397 | vendor/data | - | 0 | P3 |  |
| 70057 | 1.1k | exports: CouponsState, couponsReducer | CouponsState, couponsReducer | 0 | P3 |  |
| 70058 | 592 | vendor/data | - | 0 | P3 |  |
| 70097 | 565 | exports: LOCATION_CHANGE, routerReducer | LOCATION_CHANGE, routerReducer | 0 | P3 |  |
| 70125 | 392 | exports: Timer | Timer | 0 | P3 |  |
| 70182 | 576 | vendor/data | - | 0 | P3 |  |
| 70215 | 1.6k | i18n/data ('use strict') | - | 0 | P3 |  |
| 70236 | 1.4k | vendor/data | - | 0 | P3 |  |
| 70282 | 1.6k | exports: A | A | 0 | P3 |  |
| 70357 | 228 | vendor/data | - | 0 | P3 |  |
| 70402 | 408 | launcherApp bridge | A | 4 | P0 | yes |
| 70503 | 538 | exports: A | A | 0 | P3 |  |
| 70580 | 364 | exports: parseUrl | parseUrl | 0 | P3 |  |
| 70604 | 657 | exports: INSERT_AB_IMAGE_COMMAND, default | INSERT_AB_IMAGE_COMMAND, default | 0 | P3 |  |
| 70719 | 692 | exports: default | default | 0 | P3 |  |
| 70785 | 273 | exports: $n, Ay, N_, _2 | $n, Ay, N_, _2, ms, y | 0 | P3 |  |
| 70879 | 232 | exports: addPathPrefix | addPathPrefix | 0 | P3 |  |
| 70930 | 5.0k | exports: default | default | 0 | P3 |  |
| 70996 | 69.8k | moment (vendor) | - | 0 | P2 |  |
| 71020 | 2.9k | i18n/data ('internal-subset') | - | 0 | P3 |  |
| 71039 | 3.3k | jar-patcher UI/state | A | 0 | P0 |  |
| 71140 | 422 | exports: polling, websocket | polling, websocket | 0 | P3 |  |
| 71178 | 879 | exports: SocialMediaButton | SocialMediaButton | 0 | P3 |  |
| 71233 | 617 | mixpanel (vendor) | useAdminPanelForm, useMixpanel, useSticky, useWindowSize | 0 | P2 |  |
| 71245 | 57 | vendor/data | - | 0 | P3 |  |
| 71304 | 4.1k | launcherApp bridge | A | 1 | P1 |  |
| 71373 | 2.1k | exports: DragonWingRenderer | DragonWingRenderer | 0 | P3 |  |
| 71431 | 2.6k | i18n/data ('use strict') | - | 0 | P3 |  |
| 71455 | 1.0k | exports: getSubscriptionsError, getSubscriptionsHasActive, getSubscriptionsInitialized, getSubscriptionsList | getSubscriptionsError, getSubscriptionsHasActive, getSubscriptionsInitialized, getSubscriptionsList, getSubscriptionsRequesting, getSubscriptionsTimes | 0 | P3 |  |
| 71522 | 357 | exports: Dropdown, DropdownInput, DropdownMenuItem | Dropdown, DropdownInput, DropdownMenuItem | 0 | P3 |  |
| 71558 | 5.3k | exports: default | default | 0 | P3 |  |
| 71619 | 171 | exports: A | A | 0 | P3 |  |
| 71632 | 160 | exports: isHTMLElement | isHTMLElement | 0 | P3 |  |
| 71654 | 68 | vendor/data | - | 0 | P3 |  |
| 71659 | 721 | exports: default | default | 0 | P3 |  |
| 71713 | 1.6k | material-ui (vendor) | BLCStyle, VideoPlayerStyle | 0 | P2 |  |
| 71866 | 96 | vendor/data | - | 0 | P3 |  |
| 71905 | 282 | vendor/data | - | 0 | P3 |  |
| 72018 | 170 | vendor/data | - | 0 | P3 |  |
| 72081 | 245 | exports: calculateDuration | calculateDuration | 0 | P3 |  |
| 72082 | 565 | vendor/data | - | 0 | P3 |  |
| 72086 | 134 | vendor/data | - | 0 | P3 |  |
| 72139 | 15.2k | exports: AndroidView, BrowserTypes, BrowserView, ConsoleView | AndroidView, BrowserTypes, BrowserView, ConsoleView, CustomView, IEView | 0 | P3 |  |
| 72254 | 12 | vendor/data | - | 0 | P3 |  |
| 72259 | 272 | exports: A | A | 0 | P3 |  |
| 72336 | 1.0k | exports: getDifference, getDirectionKey, getDirectionValue, resolveAxisDirection | getDifference, getDirectionKey, getDirectionValue, resolveAxisDirection | 0 | P3 |  |
| 72371 | 247 | exports: default | default | 0 | P3 |  |
| 72474 | 1.3k | exports: BlockWithAlignableContents | BlockWithAlignableContents | 0 | P3 |  |
| 72478 | 156 | exports: __esModule, default | __esModule, default | 0 | P3 |  |
| 72516 | 76 | vendor/data | - | 0 | P3 |  |
| 72518 | 88 | vendor/data | - | 0 | P3 |  |
| 72535 | 848 | exports: MainSidebarToggle | MainSidebarToggle | 0 | P3 |  |
| 72542 | 333 | exports: __esModule, loopAsync | __esModule, loopAsync | 0 | P3 |  |
| 72563 | 6.0k | react (vendor) | Children, Component, Fragment, Profiler, PureComponent, StrictMode | 0 | P2 |  |
| 72614 | 683 | exports: default | default | 0 | P3 |  |
| 72689 | 90 | vendor/data | - | 0 | P3 |  |
| 72715 | 183 | exports: A | A | 0 | P3 |  |
| 72782 | 779 | exports: MoonStarParticle | MoonStarParticle | 0 | P3 |  |
| 72924 | 16.9k | exports: default | default | 0 | P3 |  |
| 73065 | 168 | exports: FriendsChatContext | FriendsChatContext | 0 | P3 |  |
| 73224 | 2.5k | exports: WX, Xm, d, ir | WX, Xm, d, ir | 0 | P3 |  |
| 73349 | 14.1k | i18n/data ('use strict') | - | 0 | P3 |  |
| 73472 | 672 | react (vendor) | Fragment, jsx, jsxs | 0 | P2 |  |
| 73514 | 764 | exports: detectDomainLocale | detectDomainLocale | 0 | P3 |  |
| 73528 | 254 | exports: default | default | 0 | P3 |  |
| 73717 | 53 | vendor/data | - | 0 | P3 |  |
| 73891 | 404 | exports: Bn, Kq, Pg | Bn, Kq, Pg | 0 | P3 |  |
| 73941 | 202 | exports: A | A | 0 | P3 |  |
| 73952 | 604 | launcherApp bridge | A | 2 | P0 |  |
| 73972 | 132 | vendor/data | - | 0 | P3 |  |
| 73995 | 4.9k | exports: default | default | 0 | P3 |  |
| 74011 | 4.7k | exports: $createAutoLinkNode, $createLinkNode, $isAutoLinkNode, $isLinkNode | $createAutoLinkNode, $createLinkNode, $isAutoLinkNode, $isLinkNode, $toggleLink, AutoLinkNode | 0 | P3 |  |
| 74041 | 1.7k | exports: A | A | 0 | P3 |  |
| 74153 | 117k | moment (vendor) | - | 0 | P2 |  |
| 74210 | 1.7k | vendor/data | - | 0 | P3 |  |
| 74234 | 102 | vendor/data | - | 0 | P3 |  |
| 74235 | 1.6k | i18n/data ('function') | - | 0 | P3 |  |
| 74283 | 214 | vendor/data | - | 0 | P3 |  |
| 74287 | 937 | exports: DropdownInput, default | DropdownInput, default | 0 | P3 |  |
| 74395 | 961 | vendor/data | - | 0 | P3 |  |
| 74453 | 253 | vendor/data | - | 0 | P3 |  |
| 74498 | 905 | vendor/data | - | 0 | P3 |  |
| 74524 | 85 | vendor/data | - | 0 | P3 |  |
| 74543 | 365 | vendor/data | - | 0 | P3 |  |
| 74547 | 414 | exports: HistoryPlugin, createEmptyHistoryState | HistoryPlugin, createEmptyHistoryState | 0 | P3 |  |
| 74557 | 6.6k | exports: AttributeAction, IgnoreCaseMode, SelectorType, isTraversal | AttributeAction, IgnoreCaseMode, SelectorType, isTraversal, parse, stringify | 0 | P3 |  |
| 74574 | 6.7k | exports: aliasToReal, aryMethod, aryRearg, iterateeAry | aliasToReal, aryMethod, aryRearg, iterateeAry, iterateeRearg, methodRearg | 0 | P3 |  |
| 74662 | 2.5k | exports: $4, CP, L9, Lv | $4, CP, L9, Lv, Tc, Tf | 0 | P3 |  |
| 74736 | 376 | exports: default | default | 0 | P3 |  |
| 74764 | 141 | vendor/data | - | 0 | P3 |  |
| 74833 | 5.5k | i18n/data ('use strict') | - | 0 | P3 |  |
| 74839 | 699 | exports: decode, encode | decode, encode | 0 | P3 |  |
| 74952 | 720 | exports: default | default | 0 | P3 |  |
| 74999 | 864 | exports: communityReducer | communityReducer | 0 | P3 |  |
| 75097 | 314 | launcherApp bridge | A | 4 | P0 | yes |
| 75200 | 279 | vendor/data | - | 0 | P3 |  |
| 75222 | 1.1k | updater UI/state | BP, Cv, G4, Ro, jA | 5 | P0 |  |
| 75307 | 105 | vendor/data | - | 0 | P3 |  |
| 75338 | 100 | vendor/data | - | 0 | P3 |  |
| 75473 | 4.2k | exports: default | default | 0 | P3 |  |
| 75482 | 97 | vendor/data | - | 0 | P3 |  |
| 75488 | 377 | exports: default | default | 0 | P3 |  |
| 75676 | 186 | exports: __esModule, isMobileSafari | __esModule, isMobileSafari | 0 | P3 |  |
| 75700 | 774 | exports: default | default | 0 | P3 |  |
| 75717 | 57 | vendor/data | - | 0 | P3 |  |
| 75761 | 37 | vendor/data | - | 0 | P3 |  |
| 76086 | 1.8k | exports: getUsernameFromUuid, shopRecipientClearError, shopRecipientSet | getUsernameFromUuid, shopRecipientClearError, shopRecipientSet | 0 | P3 |  |
| 76096 | 144 | vendor/data | - | 0 | P3 |  |
| 76101 | 3.2k | exports: StaticCloak | StaticCloak | 0 | P3 |  |
| 76205 | 12 | vendor/data | - | 0 | P3 |  |
| 76234 | 1.1k | exports: default | default | 0 | P3 |  |
| 76235 | 830 | exports: encodeHTML, encodeNonAsciiHTML | encodeHTML, encodeNonAsciiHTML | 0 | P3 |  |
| 76257 | 38.4k | exports: $computeTableMap, $computeTableMapSkipCellCheck, $createTableCellNode, $createTableNode | $computeTableMap, $computeTableMapSkipCellCheck, $createTableCellNode, $createTableNode, $createTableNodeWithDimensions, $createTableRowNode | 0 | P3 |  |
| 76315 | 180 | exports: default | default | 0 | P3 |  |
| 76411 | 129 | vendor/data | - | 0 | P3 |  |
| 76473 | 5.3k | exports: default | default | 0 | P3 |  |
| 76482 | 1.4k | exports: A | A | 0 | P3 |  |
| 76519 | 25.0k | exports: SortableContainer, SortableElement, SortableHandle, _awaitingUpdateBeforeSortStart | SortableContainer, SortableElement, SortableHandle, _awaitingUpdateBeforeSortStart, arrayMove, axis | 0 | P3 |  |
| 76554 | 429 | exports: TexturedQuad | TexturedQuad | 0 | P3 |  |
| 76743 | 565 | vendor/data | - | 0 | P3 |  |
| 76796 | 145 | vendor/data | - | 0 | P3 |  |
| 76941 | 669 | exports: default | default | 0 | P3 |  |
| 77000 | 60.1k | classnames (vendor) | Ay, name | 0 | P2 |  |
| 77036 | 721 | exports: CommentNode, HTMLElement, Node, NodeType | CommentNode, HTMLElement, Node, NodeType, TextNode, default | 0 | P3 |  |
| 77045 | 658 | vendor/data | - | 0 | P3 |  |
| 77200 | 853 | react (vendor) | - | 0 | P2 |  |
| 77247 | 740 | i18n/data ('use strict') | - | 0 | P3 |  |
| 77314 | 507 | vendor/data | - | 0 | P3 |  |
| 77324 | 82 | exports: A | A | 0 | P3 |  |
| 77451 | 1.3k | exports: SkeleJoint | SkeleJoint | 0 | P3 |  |
| 77538 | 222 | exports: default | default | 0 | P3 |  |
| 77564 | 88 | vendor/data | - | 0 | P3 |  |
| 77567 | 759 | i18n/data ('use strict') | - | 0 | P3 |  |
| 77581 | 5.2k | exports: compile, match, parse, pathToRegexp | compile, match, parse, pathToRegexp, regexpToFunction, tokensToFunction | 0 | P3 |  |
| 77639 | 208 | vendor/data | - | 0 | P3 |  |
| 77661 | 1.6k | exports: A | A | 0 | P3 |  |
| 78171 | 2.7k | vendor/data | - | 0 | P3 |  |
| 78174 | 79.6k | i18n/data ('use strict') | - | 0 | P3 |  |
| 78230 | 844 | react (vendor) | - | 0 | P2 |  |
| 78260 | 76 | vendor/data | - | 0 | P3 |  |
| 78408 | 3.6k | exports: default | default | 0 | P3 |  |
| 78410 | 1.6k | exports: fetchReferralStats, fetchReferrals, referrallsStatsRequest, referralsStatsError | fetchReferralStats, fetchReferrals, referrallsStatsRequest, referralsStatsError, referralsStatsSuccess, setReferralLinksTime | 0 | P3 |  |
| 78607 | 202 | exports: A | A | 0 | P3 |  |
| 78678 | 830 | exports: default | default | 0 | P3 |  |
| 78682 | 1.9k | exports: DecodeError, MiddlewareNotFoundError, MissingStaticPage, NormalizeError | DecodeError, MiddlewareNotFoundError, MissingStaticPage, NormalizeError, PageNotFoundError, SP | 0 | P3 |  |
| 78795 | 1.5k | i18n/data ('use strict') | - | 0 | P3 |  |
| 78817 | 8.6k | exports: default | default | 0 | P3 |  |
| 78837 | 83 | exports: A | A | 0 | P3 |  |
| 79014 | 1.1k | vendor/data | - | 0 | P3 |  |
| 79025 | 1.7k | exports: default | default | 0 | P3 |  |
| 79100 | 491 | exports: resolveDirection | resolveDirection | 0 | P3 |  |
| 79140 | 155 | exports: A | A | 0 | P3 |  |
| 79201 | 489 | exports: VE, ZH | VE, ZH | 0 | P3 |  |
| 79220 | 576 | vendor/data | - | 0 | P3 |  |
| 79270 | 53 | vendor/data | - | 0 | P3 |  |
| 79271 | 374 | vendor/data | - | 0 | P3 |  |
| 79471 | 6.2k | exports: default | default | 0 | P3 |  |
| 79619 | 966 | i18n/data ('use strict') | - | 0 | P3 |  |
| 79689 | 181 | exports: A | A | 0 | P3 |  |
| 79795 | 290 | exports: setResponseMessage | setResponseMessage | 0 | P3 |  |
| 79838 | 65 | exports: A | A | 0 | P3 |  |
| 79839 | 14.0k | exports: $createCodeHighlightNode, $createCodeNode, $isCodeHighlightNode, $isCodeNode | $createCodeHighlightNode, $createCodeNode, $isCodeHighlightNode, $isCodeNode, CODE_LANGUAGE_FRIENDLY_NAME_MAP, CODE_LANGUAGE_MAP | 0 | P3 |  |
| 79863 | 809 | vendor/data | - | 0 | P3 |  |
| 79956 | 25.0k | react (vendor) | ServerStyleSheet, StyleSheetManager, ThemeProvider, css, default, injectGlobal | 0 | P2 |  |
| 79972 | 916 | exports: removeLocale | removeLocale | 0 | P3 |  |
| 79978 | 21.1k | exports: scrollTop | scrollTop | 0 | P3 |  |
| 79992 | 853 | exports: _pendingUpdate, default | _pendingUpdate, default | 0 | P3 |  |
| 80030 | 3.2k | exports: attributeRules | attributeRules | 0 | P3 |  |
| 80066 | 15.6k | launcherApp bridge | A | 4 | P1 |  |
| 80131 | 2.2k | i18n/data ('use strict') | - | 0 | P3 |  |
| 80149 | 179 | exports: __esModule, default | __esModule, default | 0 | P3 |  |
| 80188 | 128 | vendor/data | - | 0 | P3 |  |
| 80283 | 1.3k | i18n/data ('use strict') | - | 0 | P3 |  |
| 80285 | 981 | exports: SunFireParticle | SunFireParticle | 0 | P3 |  |
| 80311 | 347 | exports: Circle, G, Path, Svg | Circle, G, Path, Svg | 0 | P3 |  |
| 80344 | 531 | exports: DC, ac, as, nj | DC, ac, as, nj, oQ, z8 | 0 | P3 |  |
| 80347 | 2.2k | i18n/data ('use strict') | - | 0 | P3 |  |
| 80434 | 1.8k | launcherApp bridge | M, b | 7 | P0 | yes |
| 80465 | 71 | exports: A | A | 0 | P3 |  |
| 80519 | 580 | exports: default | default | 0 | P3 |  |
| 80659 | 101 | vendor/data | - | 0 | P3 |  |
| 80716 | 2.0k | exports: A | A | 0 | P3 |  |
| 80912 | 99 | vendor/data | - | 0 | P3 |  |
| 80939 | 1.9k | exports: containerCss, datePickerCss, dayHeaderCss, inputCss | containerCss, datePickerCss, dayHeaderCss, inputCss, monthToggleCss, timezonePickerContainerCss | 0 | P3 |  |
| 80967 | 691 | vendor/data | - | 0 | P3 |  |
| 81044 | 90.9k | exports: $addUpdateTag, $applyNodeReplacement, $copyNode, $createLineBreakNode | $addUpdateTag, $applyNodeReplacement, $copyNode, $createLineBreakNode, $createNodeSelection, $createParagraphNode | 0 | P3 |  |
| 81073 | 68 | vendor/data | - | 0 | P3 |  |
| 81093 | 1.1k | exports: A, current | A, current | 0 | P3 |  |
| 81289 | 2.0k | exports: ReferralsState, referralsReducer | ReferralsState, referralsReducer | 0 | P3 |  |
| 81304 | 189 | exports: A | A | 0 | P3 |  |
| 81363 | 2.2k | exports: default, prototype | default, prototype | 0 | P3 |  |
| 81372 | 495 | vendor/data | - | 0 | P3 |  |
| 81395 | 112 | exports: default | default | 0 | P3 |  |
| 81401 | 3.8k | exports: ParticleRenderer | ParticleRenderer | 0 | P3 |  |
| 81406 | 131 | vendor/data | - | 0 | P3 |  |
| 81445 | 550 | exports: VALID_LOADERS, imageConfigDefault | VALID_LOADERS, imageConfigDefault | 0 | P3 |  |
| 81493 | 64.6k | jed i18n (vendor) | - | 0 | P2 |  |
| 81500 | 1.0k | exports: Spinner, default | Spinner, default | 0 | P3 |  |
| 81529 | 1.8k | i18n/data ('use strict') | - | 0 | P3 |  |
| 81595 | 1.9k | i18n/data ('clike') | - | 0 | P3 |  |
| 81641 | 4.5k | exports: default | default | 0 | P3 |  |
| 81827 | 2.0k | i18n/data ('use strict') | - | 0 | P3 |  |
| 81839 | 2.4k | exports: $4, A$, Bj, DI | $4, A$, Bj, DI, M6, RC | 0 | P3 |  |
| 81992 | 1.0k | exports: default | default | 0 | P3 |  |
| 82000 | 62.8k | jed i18n (vendor) | - | 0 | P2 |  |
| 82111 | 1.9k | exports: __esModule, default | __esModule, default | 0 | P3 |  |
| 82174 | 320 | exports: getStats, getStatsError, getStatsRequested, getStatsRequesting | getStats, getStatsError, getStatsRequested, getStatsRequesting | 0 | P3 |  |
| 82303 | 2.8k | exports: default | default | 0 | P3 |  |
| 82318 | 13.7k | updater UI/state | A | 23 | P0 |  |
| 82380 | 3.0k | exports: HatManipulator | HatManipulator | 0 | P3 |  |
| 82453 | 2.7k | exports: NavItem | NavItem | 0 | P3 |  |
| 82564 | 1.9k | i18n/data ('use strict') | - | 0 | P3 |  |
| 82704 | 37 | vendor/data | - | 0 | P3 |  |
| 82791 | 346 | exports: A | A | 0 | P3 |  |
| 82794 | 739 | exports: A | A | 0 | P3 |  |
| 82824 | 1.0k | i18n/data ('use strict') | - | 0 | P3 |  |
| 82835 | 374 | exports: default | default | 0 | P3 |  |
| 82874 | 1.3k | exports: getActiveReferralID, getActiveReferralProducts, getReferralApplyError, getReferralApplying | getActiveReferralID, getActiveReferralProducts, getReferralApplyError, getReferralApplying, getReferralDisplayName, getReferralStreamAlerts | 0 | P3 |  |
| 82911 | 1.1k | exports: CosmeticParticle | CosmeticParticle | 0 | P3 |  |
| 82931 | 1.2k | exports: default, prototype | default, prototype | 0 | P3 |  |
| 82966 | 76 | vendor/data | - | 0 | P3 |  |
| 82998 | 9.9k | mixpanel (vendor) | Accordion, AdminActiveStatusBadge, AdminJSONEditor, AdminPanelFormInput, AffiliateProgramBanner, AffiliateRulesModal | 0 | P2 |  |
| 83002 | 3.3k | vendor/data | - | 0 | P3 |  |
| 83035 | 737 | vendor/data | - | 0 | P3 |  |
| 83047 | 1.5k | exports: default | default | 0 | P3 |  |
| 83090 | 93 | vendor/data | - | 0 | P3 |  |
| 83167 | 241 | vendor/data | - | 0 | P3 |  |
| 83170 | 10.2k | exports: default | default | 0 | P3 |  |
| 83172 | 282 | exports: A | A | 0 | P3 |  |
| 83245 | 904 | jar-patcher UI/state | A | 1 | P0 | yes |
| 83315 | 793 | jar-patcher UI/state | setMcUpdateCheckInProgress, triggerMcUpdate | 2 | P0 | yes |
| 83356 | 1.0k | vendor/data | - | 0 | P3 |  |
| 83439 | 160 | exports: default | default | 0 | P3 |  |
| 83451 | 944 | exports: ProgramLoader | ProgramLoader | 0 | P3 |  |
| 83531 | 46 | vendor/data | - | 0 | P3 |  |
| 83586 | 4.4k | launcherApp bridge | clearSsoToken, initAuth, initLoginCallback, initLogoutCallback, login, loginError | 9 | P0 |  |
| 83643 | 62.3k | moment (vendor) | - | 0 | P2 |  |
| 83654 | 693 | vendor/data | - | 0 | P3 |  |
| 83753 | 1.9k | exports: default | default | 0 | P3 |  |
| 83839 | 186 | vendor/data | - | 0 | P3 |  |
| 83876 | 76 | vendor/data | - | 0 | P3 |  |
| 84034 | 103 | vendor/data | - | 0 | P3 |  |
| 84171 | 1.8k | exports: LX, Lc, MA, Ms | LX, Lc, MA, Ms, _W | 0 | P3 |  |
| 84186 | 2.1k | exports: __esModule, default | __esModule, default | 0 | P3 |  |
| 84220 | 798 | react (vendor) | ForwardRef, Memo | 0 | P2 |  |
| 84249 | 106 | exports: A | A | 0 | P3 |  |
| 84393 | 1.8k | react (vendor) | A, z | 0 | P2 |  |
| 84395 | 783 | exports: cancelIdleCallback, requestIdleCallback | cancelIdleCallback, requestIdleCallback | 0 | P3 |  |
| 84478 | 167 | vendor/data | - | 0 | P3 |  |
| 84529 | 120 | exports: default | default | 0 | P3 |  |
| 84604 | 786 | i18n/data ('use strict') | - | 0 | P3 |  |
| 84637 | 87 | exports: h | h | 0 | P3 |  |
| 84747 | 884 | react (vendor) | - | 0 | P2 |  |
| 84773 | 136 | exports: normalizePathSep | normalizePathSep | 0 | P3 |  |
| 84957 | 780 | exports: default | default | 0 | P3 |  |
| 85049 | 108 | vendor/data | - | 0 | P3 |  |
| 85207 | 1.8k | exports: LayeredWingRenderer, rotateAngleX, rotateAngleZ | LayeredWingRenderer, rotateAngleX, rotateAngleZ | 0 | P3 |  |
| 85251 | 217 | vendor/data | - | 0 | P3 |  |
| 85412 | 2.9k | exports: default | default | 0 | P3 |  |
| 85442 | 767 | i18n/data ('use strict') | - | 0 | P3 |  |
| 85495 | 1.1k | exports: A, default | A, default | 0 | P3 |  |
| 85565 | 2.6k | exports: default | default | 0 | P3 |  |
| 85607 | 1.1k | vendor/data | - | 0 | P3 |  |
| 85763 | 2.2k | exports: A | A | 0 | P3 |  |
| 85808 | 879 | exports: AnimatedBowRenderer | AnimatedBowRenderer | 0 | P3 |  |
| 85829 | 1.2k | exports: ModelBuffer, onreadystatechange | ModelBuffer, onreadystatechange | 0 | P3 |  |
| 85849 | 562 | exports: MainSidebarNavigation | MainSidebarNavigation | 0 | P3 |  |
| 85862 | 256 | exports: getMcSecondsRemaining, getMcUpdateCheckInProgress | getMcSecondsRemaining, getMcUpdateCheckInProgress | 0 | P3 |  |
| 85871 | 86 | vendor/data | - | 0 | P3 |  |
| 85897 | 135 | vendor/data | - | 0 | P3 |  |
| 85914 | 222 | exports: default | default | 0 | P3 |  |
| 85958 | 1.2k | exports: default | default | 0 | P3 |  |
| 85966 | 19.4k | exports: BN, ER, Ej, RK | BN, ER, Ej, RK, UE, UU | 0 | P3 |  |
| 86004 | 1.6k | exports: $createHorizontalRuleNode, $isHorizontalRuleNode, HorizontalRuleNode, INSERT_HORIZONTAL_RULE_COMMAND | $createHorizontalRuleNode, $isHorizontalRuleNode, HorizontalRuleNode, INSERT_HORIZONTAL_RULE_COMMAND | 0 | P3 |  |
| 86071 | 263 | exports: A | A | 0 | P3 |  |
| 86171 | 6.4k | i18n/data ('use strict') | - | 0 | P3 |  |
| 86196 | 537 | exports: SmoothValue | SmoothValue | 0 | P3 |  |
| 86203 | 205 | vendor/data | - | 0 | P3 |  |
| 86284 | 148 | exports: A | A | 0 | P3 |  |
| 86299 | 758 | exports: parse | parse | 0 | P3 |  |
| 86339 | 98 | exports: default, isPlainObject | default, isPlainObject | 0 | P3 |  |
| 86376 | 6.1k | launcherApp bridge | A | 6 | P1 |  |
| 86421 | 5.2k | i18n/data ('(?:') | - | 0 | P3 |  |
| 86466 | 3.1k | exports: default, render | default, render | 0 | P3 |  |
| 86484 | 3.7k | exports: Editor, Parser, parseBBCode | Editor, Parser, parseBBCode | 0 | P3 |  |
| 86517 | 244 | vendor/data | - | 0 | P3 |  |
| 86617 | 814 | exports: compile, generate | compile, generate | 0 | P3 |  |
| 86643 | 3.9k | exports: default | default | 0 | P3 |  |
| 86733 | 2.2k | exports: shopFetchPrices, shopFetchProducts, shopFetchProductsByList | shopFetchPrices, shopFetchProducts, shopFetchProductsByList | 0 | P3 |  |
| 86821 | 676 | vendor/data | - | 0 | P3 |  |
| 86851 | 738 | exports: TaxState, taxReducer | TaxState, taxReducer | 0 | P3 |  |
| 86859 | 95 | vendor/data | - | 0 | P3 |  |
| 86861 | 843 | vendor/data | - | 0 | P3 |  |
| 86880 | 460 | exports: A | A | 0 | P3 |  |
| 87054 | 11.9k | exports: $createHeadingNode, $createQuoteNode, $isHeadingNode, $isQuoteNode | $createHeadingNode, $createQuoteNode, $isHeadingNode, $isQuoteNode, DRAG_DROP_PASTE, HeadingNode | 0 | P3 |  |
| 87121 | 47 | vendor/data | - | 0 | P3 |  |
| 87300 | 62 | vendor/data | - | 0 | P3 |  |
| 87333 | 255 | exports: A | A | 0 | P3 |  |
| 87395 | 361 | exports: DarkModal, DarkModalContent, DarkModalTitle | DarkModal, DarkModalContent, DarkModalTitle | 0 | P3 |  |
| 87417 | 3.9k | exports: Ay, getDerivedStateFromProps, nextCallback | Ay, getDerivedStateFromProps, nextCallback | 0 | P3 |  |
| 87464 | 63 | vendor/data | - | 0 | P3 |  |
| 87510 | 210 | vendor/data | - | 0 | P3 |  |
| 87606 | 615 | exports: __esModule, default | __esModule, default | 0 | P3 |  |
| 87636 | 2.4k | launcherApp bridge | default | 0 | P3 |  |
| 87702 | 495 | exports: default, onclick | default, onclick | 0 | P3 |  |
| 87937 | 2.4k | exports: DOMAttributeNames, default, isEqualNode | DOMAttributeNames, default, isEqualNode | 0 | P3 |  |
| 88014 | 3.7k | exports: default | default | 0 | P3 |  |
| 88024 | 510 | exports: A | A | 0 | P3 |  |
| 88178 | 61 | vendor/data | - | 0 | P3 |  |
| 88361 | 301 | material-ui (vendor) | A | 0 | P2 |  |
| 88604 | 1.7k | exports: getNamedMiddlewareRegex, getNamedRouteRegex, getRouteRegex | getNamedMiddlewareRegex, getNamedRouteRegex, getRouteRegex | 0 | P3 |  |
| 88806 | 894 | i18n/data ('use strict') | - | 0 | P3 |  |
| 88809 | 921 | react (vendor) | isContextConsumer | 0 | P2 |  |
| 88856 | 73 | vendor/data | - | 0 | P3 |  |
| 88965 | 3.1k | exports: getSortedRoutes | getSortedRoutes | 0 | P3 |  |
| 88997 | 2.8k | Microsoft OAuth | A | 4 | P0 |  |
| 89160 | 706 | exports: MainSidebarLogo | MainSidebarLogo | 0 | P3 |  |
| 89219 | 31.2k | jar-patcher UI/state | A | 24 | P0 |  |
| 89277 | 822 | exports: default | default | 0 | P3 |  |
| 89309 | 393 | exports: default | default | 0 | P3 |  |
| 89354 | 242 | exports: A | A | 0 | P3 |  |
| 89373 | 76 | vendor/data | - | 0 | P3 |  |
| 89396 | 3.8k | exports: NOTIFICATION_TABLE_CSS, default | NOTIFICATION_TABLE_CSS, default | 0 | P3 |  |
| 89575 | 262 | exports: A | A | 0 | P3 |  |
| 89590 | 3.1k | socket/transport (vendor) | ACK, BINARY_ACK, BINARY_EVENT, CONNECT, DISCONNECT, Decoder | 0 | P2 |  |
| 89607 | 494 | exports: default | default | 0 | P3 |  |
| 89656 | 571 | vendor/data | - | 0 | P3 |  |
| 89688 | 596 | i18n/data ('use strict') | - | 0 | P3 |  |
| 89703 | 1.2k | exports: removeBasePath | removeBasePath | 0 | P3 |  |
| 89789 | 76 | vendor/data | - | 0 | P3 |  |
| 89847 | 824 | exports: A | A | 0 | P3 |  |
| 89871 | 291 | exports: A | A | 0 | P3 |  |
| 90064 | 330 | vendor/data | - | 0 | P3 |  |
| 90070 | 453 | vendor/data | - | 0 | P3 |  |
| 90076 | 48 | vendor/data | - | 0 | P3 |  |
| 90123 | 597 | exports: WaterDropParticle | WaterDropParticle | 0 | P3 |  |
| 90239 | 1.7k | exports: FooterItem | FooterItem | 0 | P3 |  |
| 90306 | 1.2k | exports: C, E, T, c | C, E, T, c, h, w | 0 | P3 |  |
| 90330 | 662 | vendor/data | - | 0 | P3 |  |
| 90367 | 146 | exports: Vector2 | Vector2 | 0 | P3 |  |
| 90514 | 518 | vendor/data | - | 0 | P3 |  |
| 90576 | 1.1k | i18n/data ('[object Arguments]') | - | 0 | P3 |  |
| 90584 | 898 | i18n/data ('use strict') | - | 0 | P3 |  |
| 90617 | 89 | vendor/data | - | 0 | P3 |  |
| 90820 | 62 | vendor/data | - | 0 | P3 |  |
| 90857 | 278 | exports: A | A | 0 | P3 |  |
| 90958 | 619 | exports: calculatePosition | calculatePosition | 0 | P3 |  |
| 90983 | 3.6k | exports: A | A | 0 | P3 |  |
| 90988 | 918 | vendor/data | - | 0 | P3 |  |
| 91066 | 1.2k | exports: encodeXML, escape, escapeAttribute, escapeText | encodeXML, escape, escapeAttribute, escapeText, escapeUTF8, getCodePoint | 0 | P3 |  |
| 91070 | 1.8k | exports: default | default | 0 | P3 |  |
| 91091 | 960 | i18n/data ('use strict') | - | 0 | P3 |  |
| 91101 | 66.6k | react (vendor) | - | 0 | P2 |  |
| 91192 | 610 | exports: imageURLIsValid, sanitizeUrl, validateUrl | imageURLIsValid, sanitizeUrl, validateUrl | 0 | P3 |  |
| 91338 | 3.1k | exports: default | default | 0 | P3 |  |
| 91341 | 477 | vendor/data | - | 0 | P3 |  |
| 91350 | 127 | vendor/data | - | 0 | P3 |  |
| 91373 | 70.3k | react (vendor) | I18nContext, Trans, Translation, appWithTranslation, components, defaultNS | 0 | P3 |  |
| 91461 | 1.2k | exports: generateMixpanelID, mixpanelReducer | generateMixpanelID, mixpanelReducer | 0 | P3 |  |
| 91633 | 201 | exports: ClientLauncherState | ClientLauncherState | 0 | P3 |  |
| 91720 | 5.2k | react (vendor) | defaultProps, prototype | 0 | P2 |  |
| 91826 | 101 | vendor/data | - | 0 | P3 |  |
| 91873 | 910 | exports: TabIndentationPlugin, registerTabIndentation | TabIndentationPlugin, registerTabIndentation | 0 | P3 |  |
| 91887 | 1.0k | exports: PrevNextButton | PrevNextButton | 0 | P3 |  |
| 91900 | 98 | vendor/data | - | 0 | P3 |  |
| 91907 | 255 | exports: A | A | 0 | P3 |  |
| 91939 | 460 | exports: default | default | 0 | P3 |  |
| 91977 | 1.8k | exports: INSERT_YOUTUBE_MODAL_NAME, default | INSERT_YOUTUBE_MODAL_NAME, default | 0 | P3 |  |
| 92002 | 2.2k | i18n/data ('use strict') | - | 0 | P3 |  |
| 92054 | 1.3k | exports: A | A | 0 | P3 |  |
| 92112 | 945 | vendor/data | - | 0 | P3 |  |
| 92120 | 576 | vendor/data | - | 0 | P3 |  |
| 92190 | 21.3k | exports: Ay, OQ, Ww, d6 | Ay, OQ, Ww, d6, g1, hB | 0 | P3 |  |
| 92285 | 264 | vendor/data | - | 0 | P3 |  |
| 92320 | 73 | vendor/data | - | 0 | P3 |  |
| 92326 | 90 | vendor/data | - | 0 | P3 |  |
| 92346 | 48 | vendor/data | - | 0 | P3 |  |
| 92348 | 2.8k | i18n/data ('clike') | - | 0 | P3 |  |
| 92403 | 212 | vendor/data | - | 0 | P3 |  |
| 92410 | 12 | vendor/data | - | 0 | P3 |  |
| 92413 | 1.4k | exports: A | A | 0 | P3 |  |
| 92451 | 649 | exports: A | A | 0 | P3 |  |
| 92467 | 4.4k | react (vendor) | sortIndex, unstable_IdlePriority, unstable_ImmediatePriority, unstable_LowPriority, unstable_NormalPriority, unstable_Profiling | 0 | P2 |  |
| 92544 | 709 | exports: default | default | 0 | P3 |  |
| 92561 | 575 | vendor/data | - | 0 | P3 |  |
| 92563 | 2.5k | vendor/data | - | 0 | P3 |  |
| 92593 | 1.0k | exports: A | A | 0 | P3 |  |
| 92766 | 1.1k | exports: default | default | 0 | P3 |  |
| 92799 | 192 | exports: default | default | 0 | P3 |  |
| 92898 | 139 | exports: __esModule, default | __esModule, default | 0 | P3 |  |
| 93067 | 65 | exports: A | A | 0 | P3 |  |
| 93097 | 1.3k | vendor/data | - | 0 | P3 |  |
| 93199 | 111 | vendor/data | - | 0 | P3 |  |
| 93266 | 1.9k | launcherApp bridge | A | 2 | P1 |  |
| 93309 | 145 | exports: A | A | 0 | P3 |  |
| 93408 | 54 | vendor/data | - | 0 | P3 |  |
| 93567 | 141 | vendor/data | - | 0 | P3 |  |
| 93610 | 746 | exports: SlideInfo | SlideInfo | 0 | P3 |  |
| 93666 | 703 | exports: X_, eW, ws, yr | X_, eW, ws, yr | 0 | P3 |  |
| 93692 | 60.9k | react (vendor) | - | 0 | P2 |  |
| 93873 | 164 | lodash (vendor) | - | 0 | P2 |  |
| 93897 | 294 | exports: C | C | 0 | P3 |  |
| 94071 | 164 | exports: default | default | 0 | P3 |  |
| 94087 | 2.0k | exports: CloakParticleSpawner | CloakParticleSpawner | 0 | P3 |  |
| 94273 | 184 | vendor/data | - | 0 | P3 |  |
| 94290 | 796 | exports: default | default | 0 | P3 |  |
| 94301 | 146 | vendor/data | - | 0 | P3 |  |
| 94324 | 1.5k | i18n/data ('') | - | 0 | P3 |  |
| 94393 | 281 | exports: A | A | 0 | P3 |  |
| 94464 | 1.2k | exports: default | default | 0 | P3 |  |
| 94522 | 226 | vendor/data | - | 0 | P3 |  |
| 94523 | 7.6k | launcherApp bridge | A | 5 | P0 |  |
| 94534 | 2.0k | i18n/data ('use strict') | - | 0 | P3 |  |
| 94607 | 1.1k | exports: default | default | 0 | P3 |  |
| 94608 | 3.9k | exports: A | A | 0 | P3 |  |
| 94692 | 7.5k | launcherApp bridge | A | 2 | P1 |  |
| 94841 | 184 | vendor/data | - | 0 | P3 |  |
| 94877 | 875 | i18n/data ('use strict') | - | 0 | P3 |  |
| 94899 | 850 | exports: SnowParticle | SnowParticle | 0 | P3 |  |
| 95208 | 890 | i18n/data ('use strict') | - | 0 | P3 |  |
| 95246 | 633 | exports: default | default | 0 | P3 |  |
| 95309 | 259 | exports: A | A | 0 | P3 |  |
| 95480 | 850 | vendor/data | - | 0 | P3 |  |
| 95588 | 1.9k | launcherApp bridge | A | 0 | P3 |  |
| 95650 | 453 | history (vendor) | CALL_HISTORY_METHOD, go, goBack, goForward, push, replace | 0 | P2 |  |
| 95741 | 687 | exports: default | default | 0 | P3 |  |
| 95788 | 170 | vendor/data | - | 0 | P3 |  |
| 95879 | 76 | vendor/data | - | 0 | P3 |  |
| 95887 | 1.6k | exports: A | A | 0 | P3 |  |
| 96078 | 5.7k | exports: A | A | 0 | P3 |  |
| 96121 | 988 | exports: default | default | 0 | P3 |  |
| 96157 | 576 | vendor/data | - | 0 | P3 |  |
| 96176 | 302 | exports: default | default | 0 | P3 |  |
| 96181 | 1.3k | i18n/data (' ') | - | 0 | P3 |  |
| 96196 | 831 | i18n/data ('use strict') | - | 0 | P3 |  |
| 96274 | 959 | exports: fetchFace, fetchFaceCache, fetchFaceError, fetchFaceRequest | fetchFace, fetchFaceCache, fetchFaceError, fetchFaceRequest, fetchFaceSuccess | 0 | P3 |  |
| 96289 | 575 | vendor/data | - | 0 | P3 |  |
| 96373 | 1.2k | exports: append, appendChild, next, parent | append, appendChild, next, parent, prepend, prependChild | 0 | P3 |  |
| 96405 | 4.0k | exports: RotatableBox, rotateAngleX, rotateAngleY, rotateAngleZ | RotatableBox, rotateAngleX, rotateAngleY, rotateAngleZ, rotationPointX, rotationPointY | 0 | P3 |  |
| 96495 | 1.4k | exports: A, k | A, k | 0 | P3 |  |
| 96500 | 1.2k | exports: default | default | 0 | P3 |  |
| 96504 | 379 | exports: Box, BoxContent, BoxFooter, BoxTitle | Box, BoxContent, BoxFooter, BoxTitle | 0 | P3 |  |
| 96520 | 86 | vendor/data | - | 0 | P3 |  |
| 96600 | 64 | vendor/data | - | 0 | P3 |  |
| 96697 | 5.3k | exports: shopCategoriesCheck, shopFetchCategories | shopCategoriesCheck, shopFetchCategories | 0 | P3 |  |
| 96706 | 244 | exports: default | default | 0 | P3 |  |
| 96726 | 3.5k | exports: default, getFriendStatusText | default, getFriendStatusText | 0 | P3 |  |
| 96781 | 41 | vendor/data | - | 0 | P3 |  |
| 96899 | 446 | vendor/data | - | 0 | P3 |  |
| 96914 | 2.0k | exports: default | default | 0 | P3 |  |
| 96945 | 509 | vendor/data | - | 0 | P3 |  |
| 97004 | 163 | vendor/data | - | 0 | P3 |  |
| 97060 | 1.6k | exports: A | A | 0 | P3 |  |
| 97144 | 697 | vendor/data | - | 0 | P3 |  |
| 97249 | 129 | vendor/data | - | 0 | P3 |  |
| 97308 | 1.2k | exports: addBasePath | addBasePath | 0 | P3 |  |
| 97337 | 143 | vendor/data | - | 0 | P3 |  |
| 97347 | 2.9k | exports: $canShowPlaceholder, $canShowPlaceholderCurry, $findTextIntersectionFromCharacters, $isRootTextContentEmpty | $canShowPlaceholder, $canShowPlaceholderCurry, $findTextIntersectionFromCharacters, $isRootTextContentEmpty, $isRootTextContentEmptyCurry, $rootTextContent | 0 | P3 |  |
| 97526 | 64.1k | moment (vendor) | - | 0 | P2 |  |
| 97582 | 91 | vendor/data | - | 0 | P3 |  |
| 97614 | 538 | socket/transport (vendor) | Manager, Socket, connect, managers, protocol, query | 0 | P2 |  |
| 97619 | 154 | exports: isDynamicRoute | isDynamicRoute | 0 | P3 |  |
| 97728 | 48 | vendor/data | - | 0 | P3 |  |
| 97743 | 1.5k | i18n/data ('use strict') | - | 0 | P3 |  |
| 97783 | 1.0k | exports: A | A | 0 | P3 |  |
| 97803 | 369 | vendor/data | - | 0 | P3 |  |
| 97841 | 434 | vendor/data | - | 0 | P3 |  |
| 97867 | 1.4k | exports: AnimatedHatRenderer | AnimatedHatRenderer | 0 | P3 |  |
| 97935 | 281 | exports: createOptions | createOptions | 0 | P3 |  |
| 98030 | 3.4k | exports: CameraController | CameraController | 0 | P3 |  |
| 98080 | 713 | exports: default | default | 0 | P3 |  |
| 98097 | 11.2k | exports: Cosmetic, onreadystatechange | Cosmetic, onreadystatechange | 0 | P3 |  |
| 98142 | 1.3k | exports: A | A | 0 | P3 |  |
| 98143 | 6.8k | exports: BinTrieFlags, DecodingMode, EntityDecoder, decodeCodePoint | BinTrieFlags, DecodingMode, EntityDecoder, decodeCodePoint, decodeHTML, decodeHTMLAttribute | 0 | P3 |  |
| 98214 | 185 | exports: coreReducer | coreReducer | 0 | P3 |  |
| 98274 | 765 | vendor/data | - | 0 | P3 |  |
| 98280 | 157 | exports: Vector3 | Vector3 | 0 | P3 |  |
| 98285 | 2.5k | jar-patcher UI/state | A | 5 | P0 | yes |
| 98381 | 807 | exports: default, fromCodePoint, replaceCodePoint | default, fromCodePoint, replaceCodePoint | 0 | P3 |  |
| 98416 | 2.2k | exports: default | default | 0 | P3 |  |
| 98468 | 197 | vendor/data | - | 0 | P3 |  |
| 98479 | 188 | exports: getOptions | getOptions | 0 | P3 |  |
| 98609 | 2.8k | exports: AuthState, authReducer | AuthState, authReducer | 0 | P3 |  |
| 98662 | 255 | exports: A | A | 0 | P3 |  |
| 98695 | 2.1k | exports: $createVideoPlayerNode, $isVideoPlayerNode, VideoPlayerNode | $createVideoPlayerNode, $isVideoPlayerNode, VideoPlayerNode | 0 | P3 |  |
| 98712 | 804 | exports: default | default | 0 | P3 |  |
| 98804 | 158 | vendor/data | - | 0 | P3 |  |
| 98821 | 1.9k | exports: A | A | 0 | P3 |  |
| 98839 | 2.2k | exports: A | A | 0 | P3 |  |
| 98874 | 464 | exports: SkullFireParticle | SkullFireParticle | 0 | P3 |  |
| 99135 | 865 | exports: current | current | 0 | P3 |  |
| 99160 | 294 | exports: rotateByAngle | rotateByAngle | 0 | P3 |  |
| 99271 | 3.2k | exports: CAN_USE_DOM, IS_APPLE, default | CAN_USE_DOM, IS_APPLE, default | 0 | P3 |  |
| 99315 | 783 | exports: getNextPathnameInfo | getNextPathnameInfo | 0 | P3 |  |
| 99329 | 939 | i18n/data ('use strict') | - | 0 | P3 |  |
| 99410 | 2.2k | exports: filters | filters | 0 | P3 |  |
| 99416 | 691 | exports: default | default | 0 | P3 |  |
| 99419 | 257 | exports: uiReducer | uiReducer | 0 | P3 |  |
| 99430 | 1.5k | exports: default | default | 0 | P3 |  |
| 99458 | 1.7k | exports: getCart, getCartCurrent, getCartHasBacSubscription, getCartHasInsider | getCart, getCartCurrent, getCartHasBacSubscription, getCartHasInsider, getCartHasRank, getCartHasWindowsOnlyCategory | 0 | P3 |  |
| 99484 | 573 | vendor/data | - | 0 | P3 |  |
| 99498 | 44.0k | exports: default, delayHideLoop, delayReshow, delayShowLoop | default, delayHideLoop, delayReshow, delayShowLoop, facade, intervalUpdateContent | 0 | P3 |  |
| 99595 | 100 | vendor/data | - | 0 | P3 |  |
| 99911 | 261 | exports: d | d | 0 | P3 |  |
| 99919 | 2.4k | exports: ModelData, parentModel | ModelData, parentModel | 0 | P3 |  |
| 99957 | 2.7k | exports: default | default | 0 | P3 |  |
| 99995 | 20.8k | exports: IS, hp | IS, hp | 0 | P3 |  |

Nested tables inside this bundle: 61 modules
(embedded sub-bundle, not part of the launcher module table).

### main.ce9e20dd.js

| id | size | inferred role | key exports | bridge refs | priority | recovered |
| --- | --- | --- | --- | --- | --- | --- |
| 13 | 394 | vendor/data | - | 0 | P3 |  |
| 16 | 44 | vendor/data | - | 0 | P3 |  |
| 59 | 51 | vendor/data | - | 0 | P3 |  |
| 99 | 38 | vendor/data | - | 0 | P3 |  |
| 100 | 1.4k | exports: default, getBrowserName, getBrowserVersion, getOS | default, getBrowserName, getBrowserVersion, getOS | 0 | P3 |  |
| 145 | 110 | vendor/data | - | 0 | P3 |  |
| 162 | 1.2k | i18n/data (' ') | - | 0 | P3 |  |
| 180 | 172 | vendor/data | - | 0 | P3 |  |
| 188 | 125 | vendor/data | - | 0 | P3 |  |
| 302 | 57 | vendor/data | - | 0 | P3 |  |
| 325 | 121 | vendor/data | - | 0 | P3 |  |
| 330 | 658 | vendor/data | - | 0 | P3 |  |
| 357 | 226 | vendor/data | - | 0 | P3 |  |
| 404 | 4.2k | exports: convert, placeholder | convert, placeholder | 0 | P3 |  |
| 412 | 167 | vendor/data | - | 0 | P3 |  |
| 460 | 277 | vendor/data | - | 0 | P3 |  |
| 514 | 396 | exports: clear, default, get, getMS | clear, default, get, getMS, onChange, save | 0 | P3 |  |
| 576 | 1.1k | i18n/data ('[object Arguments]') | - | 0 | P3 |  |
| 577 | 123 | vendor/data | - | 0 | P3 |  |
| 588 | 97 | vendor/data | - | 0 | P3 |  |
| 649 | 121 | vendor/data | - | 0 | P3 |  |
| 659 | 99 | vendor/data | - | 0 | P3 |  |
| 696 | 82 | vendor/data | - | 0 | P3 |  |
| 765 | 2.8k | exports: colors, formatArgs, load, save | colors, formatArgs, load, save, storage, useColors | 0 | P3 |  |
| 777 | 78 | vendor/data | - | 0 | P3 |  |
| 795 | 16.4k | exports: Jed | Jed | 0 | P3 |  |
| 818 | 243 | vendor/data | - | 0 | P3 |  |
| 820 | 60 | vendor/data | - | 0 | P3 |  |
| 851 | 100 | vendor/data | - | 0 | P3 |  |
| 892 | 40 | vendor/data | - | 0 | P3 |  |
| 912 | 95 | vendor/data | - | 0 | P3 |  |
| 949 | 85 | vendor/data | - | 0 | P3 |  |
| 1034 | 928 | vendor/data | - | 0 | P3 |  |
| 1037 | 199 | vendor/data | - | 0 | P3 |  |
| 1073 | 66 | vendor/data | - | 0 | P3 |  |
| 1136 | 220 | vendor/data | - | 0 | P3 |  |
| 1140 | 418 | exports: polling, websocket | polling, websocket | 0 | P3 |  |
| 1142 | 254 | vendor/data | - | 0 | P3 |  |
| 1155 | 137 | vendor/data | - | 0 | P3 |  |
| 1157 | 135 | vendor/data | - | 0 | P3 |  |
| 1165 | 1.4k | exports: deconstructPacket, reconstructPacket, removeBlobs | deconstructPacket, reconstructPacket, removeBlobs | 0 | P3 |  |
| 1193 | 131 | vendor/data | - | 0 | P3 |  |
| 1234 | 379 | vendor/data | - | 0 | P3 |  |
| 1245 | 54 | vendor/data | - | 0 | P3 |  |
| 1254 | 91 | vendor/data | - | 0 | P3 |  |
| 1278 | 92 | vendor/data | - | 0 | P3 |  |
| 1308 | 89 | vendor/data | - | 0 | P3 |  |
| 1317 | 218 | vendor/data | - | 0 | P3 |  |
| 1350 | 126 | vendor/data | - | 0 | P3 |  |
| 1406 | 130 | vendor/data | - | 0 | P3 |  |
| 1409 | 196 | vendor/data | - | 0 | P3 |  |
| 1561 | 92 | vendor/data | - | 0 | P3 |  |
| 1598 | 61 | vendor/data | - | 0 | P3 |  |
| 1611 | 83 | vendor/data | - | 0 | P3 |  |
| 1654 | 67 | vendor/data | - | 0 | P3 |  |
| 1692 | 103 | vendor/data | - | 0 | P3 |  |
| 1721 | 86 | vendor/data | - | 0 | P3 |  |
| 1765 | 518 | lodash (vendor) | - | 0 | P2 |  |
| 1781 | 32 | vendor/data | - | 0 | P3 |  |
| 1823 | 50 | vendor/data | - | 0 | P3 |  |
| 1842 | 102 | vendor/data | - | 0 | P3 |  |
| 1854 | 203 | vendor/data | - | 0 | P3 |  |
| 1900 | 97 | vendor/data | - | 0 | P3 |  |
| 1905 | 277 | vendor/data | - | 0 | P3 |  |
| 1913 | 60 | vendor/data | - | 0 | P3 |  |
| 1927 | 174 | vendor/data | - | 0 | P3 |  |
| 1949 | 128 | vendor/data | - | 0 | P3 |  |
| 1953 | 277 | vendor/data | - | 0 | P3 |  |
| 1985 | 96 | vendor/data | - | 0 | P3 |  |
| 1998 | 208 | vendor/data | - | 0 | P3 |  |
| 2018 | 166 | vendor/data | - | 0 | P3 |  |
| 2031 | 136 | vendor/data | - | 0 | P3 |  |
| 2086 | 133 | vendor/data | - | 0 | P3 |  |
| 2131 | 46 | vendor/data | - | 0 | P3 |  |
| 2190 | 827 | vendor/data | - | 0 | P3 |  |
| 2199 | 127 | vendor/data | - | 0 | P3 |  |
| 2224 | 204 | vendor/data | - | 0 | P3 |  |
| 2285 | 260 | vendor/data | - | 0 | P3 |  |
| 2326 | 87 | vendor/data | - | 0 | P3 |  |
| 2372 | 137 | vendor/data | - | 0 | P3 |  |
| 2403 | 210 | vendor/data | - | 0 | P3 |  |
| 2404 | 85 | vendor/data | - | 0 | P3 |  |
| 2405 | 98 | vendor/data | - | 0 | P3 |  |
| 2518 | 84 | vendor/data | - | 0 | P3 |  |
| 2523 | 405 | vendor/data | - | 0 | P3 |  |
| 2545 | 6.3k | socket/transport (vendor) | encoding | 0 | P2 |  |
| 2563 | 6.0k | react (vendor) | Children, Component, Fragment, Profiler, PureComponent, StrictMode | 0 | P2 |  |
| 2689 | 87 | vendor/data | - | 0 | P3 |  |
| 2704 | 34 | vendor/data | - | 0 | P3 |  |
| 2709 | 200 | lodash (vendor) | - | 0 | P2 |  |
| 2715 | 89 | vendor/data | - | 0 | P3 |  |
| 2722 | 382 | vendor/data | - | 0 | P3 |  |
| 2740 | 85 | vendor/data | - | 0 | P3 |  |
| 2766 | 1.1k | exports: default | default | 0 | P3 |  |
| 2809 | 22 | vendor/data | - | 0 | P3 |  |
| 2812 | 2.8k | exports: colors, formatArgs, load, save | colors, formatArgs, load, save, storage, useColors | 0 | P3 |  |
| 2863 | 126 | vendor/data | - | 0 | P3 |  |
| 2958 | 1.3k | i18n/data (' ') | - | 0 | P3 |  |
| 2990 | 159 | vendor/data | - | 0 | P3 |  |
| 3035 | 735 | vendor/data | - | 0 | P3 |  |
| 3090 | 92 | vendor/data | - | 0 | P3 |  |
| 3105 | 11.8k | i18n/data ('use strict') | - | 0 | P3 |  |
| 3124 | 236 | vendor/data | - | 0 | P3 |  |
| 3161 | 94 | vendor/data | - | 0 | P3 |  |
| 3167 | 239 | vendor/data | - | 0 | P3 |  |
| 3187 | 276 | vendor/data | - | 0 | P3 |  |
| 3199 | 107 | vendor/data | - | 0 | P3 |  |
| 3214 | 22 | vendor/data | - | 0 | P3 |  |
| 3307 | 1.6k | exports: disable, enable, enabled, formatters | disable, enable, enabled, formatters, humanize, instances | 0 | P3 |  |
| 3330 | 1.4k | exports: default | default | 0 | P3 |  |
| 3370 | 104 | vendor/data | - | 0 | P3 |  |
| 3373 | 111 | vendor/data | - | 0 | P3 |  |
| 3404 | 239 | vendor/data | - | 0 | P3 |  |
| 3408 | 52 | vendor/data | - | 0 | P3 |  |
| 3472 | 106 | vendor/data | - | 0 | P3 |  |
| 3567 | 138 | vendor/data | - | 0 | P3 |  |
| 3638 | 507 | vendor/data | - | 0 | P3 |  |
| 3644 | 169 | vendor/data | - | 0 | P3 |  |
| 3647 | 112 | vendor/data | - | 0 | P3 |  |
| 3726 | 273 | vendor/data | - | 0 | P3 |  |
| 3817 | 58 | vendor/data | - | 0 | P3 |  |
| 3839 | 185 | vendor/data | - | 0 | P3 |  |
| 3873 | 161 | lodash (vendor) | - | 0 | P2 |  |
| 3908 | 52 | vendor/data | - | 0 | P3 |  |
| 3972 | 130 | vendor/data | - | 0 | P3 |  |
| 4034 | 100 | vendor/data | - | 0 | P3 |  |
| 4045 | 97 | vendor/data | - | 0 | P3 |  |
| 4140 | 108 | vendor/data | - | 0 | P3 |  |
| 4158 | 121 | vendor/data | - | 0 | P3 |  |
| 4210 | 1.7k | vendor/data | - | 0 | P3 |  |
| 4234 | 101 | vendor/data | - | 0 | P3 |  |
| 4235 | 1.6k | i18n/data ('function') | - | 0 | P3 |  |
| 4236 | 348 | vendor/data | - | 0 | P3 |  |
| 4247 | 189 | vendor/data | - | 0 | P3 |  |
| 4273 | 177 | vendor/data | - | 0 | P3 |  |
| 4284 | 117k | react (vendor) | __SECRET_INTERNALS_DO_NOT_USE_OR_YOU_WILL_BE_FIRED, _reactInternalFiber, _stringRef, alternate, baseQueue, baseState | 0 | P2 |  |
| 4294 | 5.9k | jar-patcher UI/state | jsonStorage | 9 | P0 |  |
| 4301 | 145 | vendor/data | - | 0 | P3 |  |
| 4324 | 1.5k | i18n/data ('') | - | 0 | P3 |  |
| 4447 | 1.3k | vendor/data | - | 0 | P3 |  |
| 4453 | 245 | vendor/data | - | 0 | P3 |  |
| 4524 | 84 | vendor/data | - | 0 | P3 |  |
| 4568 | 807 | exports: default, useCookies | default, useCookies | 0 | P3 |  |
| 4571 | 316 | vendor/data | - | 0 | P3 |  |
| 4574 | 6.7k | exports: aliasToReal, aryMethod, aryRearg, iterateeAry | aliasToReal, aryMethod, aryRearg, iterateeAry, iterateeRearg, methodRearg | 0 | P3 |  |
| 4576 | 112 | vendor/data | - | 0 | P3 |  |
| 4664 | 218 | vendor/data | - | 0 | P3 |  |
| 4754 | 306 | vendor/data | - | 0 | P3 |  |
| 4764 | 137 | vendor/data | - | 0 | P3 |  |
| 4803 | 98 | vendor/data | - | 0 | P3 |  |
| 4839 | 698 | exports: decode, encode | decode, encode | 0 | P3 |  |
| 4869 | 186 | exports: RunAsType | RunAsType | 0 | P3 |  |
| 4899 | 71 | vendor/data | - | 0 | P3 |  |
| 5028 | 99 | vendor/data | - | 0 | P3 |  |
| 5043 | 2.8k | socket/transport (vendor) | writable | 0 | P2 |  |
| 5049 | 107 | vendor/data | - | 0 | P3 |  |
| 5154 | 1.6k | exports: disable, enable, enabled, formatters | disable, enable, enabled, formatters, humanize, instances | 0 | P3 |  |
| 5200 | 276 | vendor/data | - | 0 | P3 |  |
| 5251 | 214 | vendor/data | - | 0 | P3 |  |
| 5307 | 102 | vendor/data | - | 0 | P3 |  |
| 5336 | 4.7k | exports: onerror, onload, onreadystatechange, responseType | onerror, onload, onreadystatechange, responseType, timeout, withCredentials | 0 | P3 |  |
| 5338 | 97 | vendor/data | - | 0 | P3 |  |
| 5362 | 374 | vendor/data | - | 0 | P3 |  |
| 5416 | 101 | vendor/data | - | 0 | P3 |  |
| 5426 | 98 | vendor/data | - | 0 | P3 |  |
| 5482 | 94 | vendor/data | - | 0 | P3 |  |
| 5497 | 79 | vendor/data | - | 0 | P3 |  |
| 5550 | 176 | vendor/data | - | 0 | P3 |  |
| 5598 | 293 | vendor/data | - | 0 | P3 |  |
| 5628 | 188 | vendor/data | - | 0 | P3 |  |
| 5663 | 1.6k | exports: disable, enable, enabled, formatters | disable, enable, enabled, formatters, humanize, instances | 0 | P3 |  |
| 5667 | 1.5k | i18n/data ('[object Arguments]') | - | 0 | P3 |  |
| 5685 | 103 | vendor/data | - | 0 | P3 |  |
| 5713 | 534 | vendor/data | - | 0 | P3 |  |
| 5717 | 54 | vendor/data | - | 0 | P3 |  |
| 5743 | 300 | vendor/data | - | 0 | P3 |  |
| 5788 | 165 | vendor/data | - | 0 | P3 |  |
| 5799 | 1.7k | jsonStorage | BL, RunAsType, camelToUnderscore, currency, getBrowserName, getBrowserVersion | 0 | P0 |  |
| 5803 | 4.0k | exports: abbrNum, currency, default, prettyTimestamp | abbrNum, currency, default, prettyTimestamp, secsToDigital, timeDifference | 0 | P3 |  |
| 5815 | 60 | vendor/data | - | 0 | P3 |  |
| 5817 | 675 | i18n/data ('[object Float32Array]') | - | 0 | P3 |  |
| 5818 | 147 | vendor/data | - | 0 | P3 |  |
| 5853 | 56 | vendor/data | - | 0 | P3 |  |
| 5871 | 85 | vendor/data | - | 0 | P3 |  |
| 5877 | 676 | vendor/data | - | 0 | P3 |  |
| 5879 | 473 | react (vendor) | - | 0 | P2 |  |
| 5897 | 133 | vendor/data | - | 0 | P3 |  |
| 5909 | 97 | vendor/data | - | 0 | P3 |  |
| 5936 | 2.3k | socket/transport (vendor) | async, onerror, src | 0 | P2 |  |
| 5965 | 132 | vendor/data | - | 0 | P3 |  |
| 5980 | 82 | vendor/data | - | 0 | P3 |  |
| 6043 | 45 | vendor/data | - | 0 | P3 |  |
| 6092 | 289 | vendor/data | - | 0 | P3 |  |
| 6094 | 1.1k | i18n/data ('source') | - | 0 | P3 |  |
| 6164 | 253 | vendor/data | - | 0 | P3 |  |
| 6181 | 1.3k | i18n/data (' ') | - | 0 | P3 |  |
| 6189 | 5.1k | exports: decodeBase64Packet, decodePacket, decodePayload, decodePayloadAsBinary | decodeBase64Packet, decodePacket, decodePayload, decodePayloadAsBinary, encodeBase64Packet, encodePacket | 0 | P3 |  |
| 6198 | 64 | vendor/data | - | 0 | P3 |  |
| 6203 | 203 | vendor/data | - | 0 | P3 |  |
| 6205 | 11 | vendor/data | - | 0 | P3 |  |
| 6256 | 613 | vendor/data | - | 0 | P3 |  |
| 6277 | 76 | vendor/data | - | 0 | P3 |  |
| 6320 | 10.1k | react (vendor) | EIO, code, hostname, pingTimeoutTimer, port, query | 0 | P2 |  |
| 6342 | 118 | vendor/data | - | 0 | P3 |  |
| 6411 | 128 | vendor/data | - | 0 | P3 |  |
| 6468 | 97 | vendor/data | - | 0 | P3 |  |
| 6517 | 242 | vendor/data | - | 0 | P3 |  |
| 6520 | 83 | vendor/data | - | 0 | P3 |  |
| 6555 | 438 | vendor/data | - | 0 | P3 |  |
| 6567 | 107 | vendor/data | - | 0 | P3 |  |
| 6600 | 61 | vendor/data | - | 0 | P3 |  |
| 6638 | 80 | vendor/data | - | 0 | P3 |  |
| 6704 | 322 | exports: decode, encode | decode, encode | 0 | P3 |  |
| 6726 | 215 | vendor/data | - | 0 | P3 |  |
| 6730 | 104 | vendor/data | - | 0 | P3 |  |
| 6743 | 564 | vendor/data | - | 0 | P3 |  |
| 6755 | 60 | vendor/data | - | 0 | P3 |  |
| 6781 | 40 | vendor/data | - | 0 | P3 |  |
| 6796 | 143 | vendor/data | - | 0 | P3 |  |
| 6821 | 669 | vendor/data | - | 0 | P3 |  |
| 6846 | 139 | vendor/data | - | 0 | P3 |  |
| 6859 | 92 | vendor/data | - | 0 | P3 |  |
| 6879 | 127 | vendor/data | - | 0 | P3 |  |
| 6906 | 149 | vendor/data | - | 0 | P3 |  |
| 7046 | 73 | vendor/data | - | 0 | P3 |  |
| 7123 | 107 | vendor/data | - | 0 | P3 |  |
| 7148 | 618 | i18n/data ('[object Symbol]') | - | 0 | P3 |  |
| 7185 | 262 | vendor/data | - | 0 | P3 |  |
| 7198 | 89 | vendor/data | - | 0 | P3 |  |
| 7211 | 165 | vendor/data | - | 0 | P3 |  |
| 7245 | 63 | core-js polyfill (vendor) | - | 0 | P2 |  |
| 7249 | 127 | vendor/data | - | 0 | P3 |  |
| 7300 | 61 | vendor/data | - | 0 | P3 |  |
| 7320 | 257 | vendor/data | - | 0 | P3 |  |
| 7332 | 140 | vendor/data | - | 0 | P3 |  |
| 7337 | 140 | vendor/data | - | 0 | P3 |  |
| 7384 | 93 | lodash (vendor) | - | 0 | P2 |  |
| 7420 | 3.2k | grpc-web (vendor) | default | 0 | P2 |  |
| 7464 | 60 | vendor/data | - | 0 | P3 |  |
| 7483 | 69 | vendor/data | - | 0 | P3 |  |
| 7490 | 60 | vendor/data | - | 0 | P3 |  |
| 7552 | 2.8k | exports: colors, formatArgs, load, save | colors, formatArgs, load, save, storage, useColors | 0 | P3 |  |
| 7570 | 75 | vendor/data | - | 0 | P3 |  |
| 7583 | 116 | vendor/data | - | 0 | P3 |  |
| 7588 | 198 | vendor/data | - | 0 | P3 |  |
| 7614 | 533 | socket/transport (vendor) | Manager, Socket, connect, managers, protocol, query | 0 | P2 |  |
| 7636 | 2.2k | launcherApp bridge | default | 0 | P3 |  |
| 7639 | 204 | vendor/data | - | 0 | P3 |  |
| 7641 | 65 | vendor/data | - | 0 | P3 |  |
| 7644 | 101 | vendor/data | - | 0 | P3 |  |
| 7693 | 48 | vendor/data | - | 0 | P3 |  |
| 7844 | 279 | vendor/data | - | 0 | P3 |  |
| 7977 | 86 | vendor/data | - | 0 | P3 |  |
| 8001 | 3.9k | socket/transport (vendor) | - | 0 | P2 |  |
| 8014 | 3.7k | exports: default | default | 0 | P3 |  |
| 8021 | 60 | vendor/data | - | 0 | P3 |  |
| 8024 | 263 | vendor/data | - | 0 | P3 |  |
| 8064 | 942 | vendor/data | - | 0 | P3 |  |
| 8109 | 136 | vendor/data | - | 0 | P3 |  |
| 8151 | 227 | exports: default | default | 0 | P3 |  |
| 8178 | 60 | vendor/data | - | 0 | P3 |  |
| 8179 | 86 | vendor/data | - | 0 | P3 |  |
| 8203 | 377 | vendor/data | - | 0 | P3 |  |
| 8206 | 158 | lodash (vendor) | - | 0 | P2 |  |
| 8261 | 92 | vendor/data | - | 0 | P3 |  |
| 8263 | 338 | vendor/data | - | 0 | P3 |  |
| 8282 | 81 | vendor/data | - | 0 | P3 |  |
| 8283 | 81 | vendor/data | - | 0 | P3 |  |
| 8425 | 76 | vendor/data | - | 0 | P3 |  |
| 8429 | 171 | vendor/data | - | 0 | P3 |  |
| 8468 | 196 | vendor/data | - | 0 | P3 |  |
| 8470 | 79 | vendor/data | - | 0 | P3 |  |
| 8607 | 473 | vendor/data | - | 0 | P3 |  |
| 8804 | 150 | vendor/data | - | 0 | P3 |  |
| 8850 | 275 | vendor/data | - | 0 | P3 |  |
| 8856 | 72 | vendor/data | - | 0 | P3 |  |
| 8928 | 810 | history (vendor) | camelToUnderscore, filterProps, popupCenter | 0 | P2 |  |
| 8984 | 225 | vendor/data | - | 0 | P3 |  |
| 9021 | 117 | vendor/data | - | 0 | P3 |  |
| 9162 | 32 | vendor/data | - | 0 | P3 |  |
| 9165 | 41 | vendor/data | - | 0 | P3 |  |
| 9199 | 162 | vendor/data | - | 0 | P3 |  |
| 9271 | 370 | vendor/data | - | 0 | P3 |  |
| 9356 | 215 | vendor/data | - | 0 | P3 |  |
| 9532 | 111 | vendor/data | - | 0 | P3 |  |
| 9590 | 3.1k | socket/transport (vendor) | ACK, BINARY_ACK, BINARY_EVENT, CONNECT, DISCONNECT, Decoder | 0 | P2 |  |
| 9595 | 99 | vendor/data | - | 0 | P3 |  |
| 9628 | 199 | vendor/data | - | 0 | P3 |  |
| 9635 | 700 | i18n/data ('[object ArrayBuffer]') | - | 0 | P3 |  |
| 9643 | 533 | vendor/data | - | 0 | P3 |  |
| 9651 | 56 | vendor/data | - | 0 | P3 |  |
| 9675 | 122 | vendor/data | - | 0 | P3 |  |
| 9685 | 235 | exports: __actions__, __index__, __values__ | __actions__, __index__, __values__ | 0 | P3 |  |
| 9715 | 581 | vendor/data | - | 0 | P3 |  |
| 9751 | 681 | socket/transport (vendor) | - | 0 | P2 |  |
| 9834 | 96 | vendor/data | - | 0 | P3 |  |
| 9836 | 4.6k | react (vendor) | sortIndex, unstable_IdlePriority, unstable_ImmediatePriority, unstable_LowPriority, unstable_NormalPriority, unstable_Profiling | 0 | P2 |  |
| 9869 | 266 | vendor/data | - | 0 | P3 |  |
| 9907 | 159 | vendor/data | - | 0 | P3 |  |
| 9923 | 2.1k | exports: readyState, writable | readyState, writable | 0 | P3 |  |
| 9956 | 23.3k | react (vendor) | Ay, HO, type | 0 | P2 |  |

### reactPlayerDailyMotion.1aa17954.chunk.js

| id | size | inferred role | key exports | bridge refs | priority | recovered |
| --- | --- | --- | --- | --- | --- | --- |
| 384 | 2.6k | i18n/data ('object') | - | 0 | P3 |  |

### reactPlayerFacebook.b6114fcb.chunk.js

| id | size | inferred role | key exports | bridge refs | priority | recovered |
| --- | --- | --- | --- | --- | --- | --- |
| 80635 | 2.8k | i18n/data ('object') | - | 0 | P3 |  |

### reactPlayerFilePlayer.a5e7faf2.chunk.js

| id | size | inferred role | key exports | bridge refs | priority | recovered |
| --- | --- | --- | --- | --- | --- | --- |
| 12628 | 8.8k | i18n/data ('object') | - | 0 | P3 |  |

### reactPlayerKaltura.859a8666.chunk.js

| id | size | inferred role | key exports | bridge refs | priority | recovered |
| --- | --- | --- | --- | --- | --- | --- |
| 83557 | 2.4k | i18n/data ('object') | - | 0 | P3 |  |

### reactPlayerMixcloud.a5152ac3.chunk.js

| id | size | inferred role | key exports | bridge refs | priority | recovered |
| --- | --- | --- | --- | --- | --- | --- |
| 6112 | 2.3k | i18n/data ('object') | - | 0 | P3 |  |

### reactPlayerMux.c2becf75.chunk.js

| id | size | inferred role | key exports | bridge refs | priority | recovered |
| --- | --- | --- | --- | --- | --- | --- |
| 19605 | 5.1k | i18n/data ('object') | - | 0 | P3 |  |

### reactPlayerPreview.70d29cf0.chunk.js

| id | size | inferred role | key exports | bridge refs | priority | recovered |
| --- | --- | --- | --- | --- | --- | --- |
| 77514 | 2.6k | react (vendor) | - | 0 | P2 |  |

### reactPlayerSoundCloud.d7512759.chunk.js

| id | size | inferred role | key exports | bridge refs | priority | recovered |
| --- | --- | --- | --- | --- | --- | --- |
| 2307 | 2.6k | i18n/data ('object') | - | 0 | P3 |  |

### reactPlayerStreamable.0717de1a.chunk.js

| id | size | inferred role | key exports | bridge refs | priority | recovered |
| --- | --- | --- | --- | --- | --- | --- |
| 30207 | 2.6k | i18n/data ('object') | - | 0 | P3 |  |

### reactPlayerTwitch.7d1f02e6.chunk.js

| id | size | inferred role | key exports | bridge refs | priority | recovered |
| --- | --- | --- | --- | --- | --- | --- |
| 78031 | 2.7k | i18n/data ('object') | - | 0 | P3 |  |

### reactPlayerVidyard.92c86c60.chunk.js

| id | size | inferred role | key exports | bridge refs | priority | recovered |
| --- | --- | --- | --- | --- | --- | --- |
| 81228 | 2.5k | i18n/data ('object') | - | 0 | P3 |  |

### reactPlayerVimeo.e7d207a0.chunk.js

| id | size | inferred role | key exports | bridge refs | priority | recovered |
| --- | --- | --- | --- | --- | --- | --- |
| 30515 | 3.3k | i18n/data ('object') | - | 0 | P3 |  |

### reactPlayerWistia.dae99e7d.chunk.js

| id | size | inferred role | key exports | bridge refs | priority | recovered |
| --- | --- | --- | --- | --- | --- | --- |
| 63390 | 3.2k | i18n/data ('object') | - | 0 | P3 |  |

### reactPlayerYouTube.bb3b28d2.chunk.js

| id | size | inferred role | key exports | bridge refs | priority | recovered |
| --- | --- | --- | --- | --- | --- | --- |
| 82906 | 4.1k | react (vendor) | - | 0 | P2 |  |

