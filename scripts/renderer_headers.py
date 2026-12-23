#!/usr/bin/env python3
"""Prepend provenance headers to recovered module files (idempotent)."""

import os

REPO = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
OUT = os.path.join(REPO, "recovered", "renderer", "modules")

HEADERS = {
    "69448-minecraft-updater-slice.js": (
        "Recovery of module 69448 (main.a563641a.js) - minecraft updater Redux slice.\n"
        " Role: selectors, action creators and reducer for the MC-update/jar-patch state\n"
        " (mcSeconds countdown, mcInProgress, mcUpdatingJar, blUpdatingAssets,\n"
        " OPUpdatingAssets, BLUpdatingAfterJar). Consumed by 65094, 63016, 83245, 49051,\n"
        " 55928 (Play button) via the minified export keys preserved below\n"
        " (S2/gi/hy/b7/WK = selectors, Qg/Oe/Hf/uP/N9 = actions, Tk = reducer).\n"
        " triggerMcUpdate shows the \"minecraft-update-available\" modal and restarts the\n"
        " app through launcherApp.restart() once the countdown hits zero.\n"
        " Evidence: action-type strings, state field names and the modal name string.\n"
        " Factory params kept as (e, t, n) = (module, exports, __webpack_require__).\n"
    ),
    "83315-mc-update-thunks.js": (
        "Recovery of module 83315 (main.a563641a.js) - MC update thunks (CommonJS style).\n"
        " Exports triggerMcUpdate / setMcUpdateCheckInProgress; duplicate of the logic in\n"
        " module 69448 (both were kept by the bundler). The countdown thunk decrements\n"
        " MC_DECREMENT_SECONDS once per second and calls launcherApp.restart() at zero.\n"
        " Evidence: export assignments t.triggerMcUpdate/t.setMcUpdateCheckInProgress and\n"
        " the action-type constants imported from module 40500.\n"
    ),
    "83245-mc-update-modal.js": (
        "Recovery of module 83245 (main.a563641a.js) - \"minecraft-update-available\" modal.\n"
        " Renders the DarkModal shown by triggerMcUpdate; the restart button calls\n"
        " launcherApp.restart() directly. Countdown seconds come from the 69448 selector\n"
        " S2. Strings preserved verbatim, including \"A new Minecraft or Optifine update\n"
        " is available!\" flagged in reconnaissance/RENDERER.md.\n"
    ),
    "49051-updater-modal.js": (
        "Recovery of module 49051 (main.a563641a.js) - electron-updater UI (app window).\n"
        " Active only when window.electronMode is set and window.electronAppOrUpdater ===\n"
        " \"app\" (window-role global, see README). Polls check-for-updates every 5 minutes\n"
        " (3e5 ms), listens to the whitelisted receive channels update-available /\n"
        " update-not-available / error, and auto-hides the banner after 60 s (6e4 ms).\n"
        " Evidence: resolves RENDERER.md's open question about updater-event consumption:\n"
        " only these three channels are consumed; checking-for-update / download-progress /\n"
        " update-downloaded have no renderer consumer in this component.\n"
    ),
    "75097-cancel-background-patching.js": (
        "Recovery of module 75097 (main.a563641a.js) - cancel background patching action.\n"
        " Calls launcherApp.invokeLaunchAppMethod(\"cancelBackgroundPatching\") and clears\n"
        " the background-patch UI state through the minecraft slice action _L (81839).\n"
        " This is the entry point for the \"cancellingBackgroundPatching\" patcher state\n"
        " documented in reconnaissance/RENDERER.md.\n"
    ),
    "70402-bug-report.js": (
        "Recovery of module 70402 (main.a563641a.js) - bug report navigation helper.\n"
        " If the app loaded (launcherApp.appLoaded()), invokes launchApp \"submitLogs\" and\n"
        " navigates to /bug-report?link=<uploaded-url> through the entry history (80434\n"
        " export b); otherwise navigates to /bug-report directly. Used by the error modal\n"
        " family (15041).\n"
    ),
    "17685-titlebar.js": (
        "Recovery of module 17685 (main.a563641a.js) - frameless-window title bar.\n"
        " Three window buttons wired to whitelisted IPC channels; in the chat window\n"
        " (detected through window.electronIsChatWindow) close/minimize are rerouted to\n"
        " hide-chat-window / minimize-chat-window, and the resize button is omitted.\n"
        " Evidence: channel strings titlebar-minimize/titlebar-close/titlebar-resize and\n"
        " the chat-window variants from the preload whitelist.\n"
    ),
    "44743-game-settings-loader.js": (
        "Recovery of module 44743 (main.a563641a.js) - game settings bootstrap.\n"
        " Loads launcher settings through seven launchApp methods (getMaxMemory,\n"
        " getDefaultMemory, getMinecraftDir, getJavaDir, getDefaultMinecraftDir,\n"
        " getDefaultJavaDir, getDesktopDimensions) with jsonStorage fallbacks\n"
        " (client_mc_path, client_java_path), then renders the game settings page\n"
        " (module 89219) with settingsPageName \"game\". Export J is the minimum\n"
        " window dimension {854x480}.\n"
    ),
    "80434-app-entry.js": (
        "Recovery of module 80434 (main.a563641a.js) - application entry (n(80434) at the\n"
        " bundle tail). Builds the Redux store and router history (electron history when\n"
        " window.electronMode, web history otherwise), defines the global\n"
        " window.launcherLoadAdditionalArgs which pushes memory/resolution/logging args\n"
        " into the native core via invokeLaunchAppMethod(\"setAdditionalArgs\", ...) and\n"
        " syncs minecraft/java directories (\"setMinecraftDir\", \"setJavaDir\"), then mounts\n"
        " the root component and registers auth callbacks (initLogoutCallback -> /login).\n"
        " Evidence: the launchApp method names and jsonStorage keys are read directly\n"
        " from the call sites; exports M (store) and b (history) are used across the app.\n"
    ),
    "98285-restart-machine-modals.js": (
        "Recovery of module 98285 (main.a563641a.js) - computer-restart modals.\n"
        " Listens to the whitelisted channel restart_machine and shows\n"
        " restart-machine-modal-update (BAC update) / restart-machine-modal-uninstall;\n"
        " both offer launcherApp.invokeLaunchAppMethod(\"restartMachine\"). The uninstall\n"
        " variant sets the jsonStorage flag bac-uninstall-initiated when postponed.\n"
    ),
    "64294-json-storage.js": (
        "Recovery of module 64294 (main.a5563641a placeholder - actual file\n"
        " main.a563641a.js) - the jsonStorage bridge singleton (export jsonStorage).\n"
        " Loads the whole settings database synchronously through\n"
        " ipcBridge.sendSync(\"json-storage-get-database\"), persists single keys through\n"
        " ipcBridge.invoke(\"json-storage-set-value\", key, value), keeps per-key change\n"
        " listeners, migrates legacy localStorage keys (full key list preserved below,\n"
        " including defaults client_memory 2048, resolution 1280x720, blcVersion 4,\n"
        " mcVersion 1.8.9) and upgrades config_version 1 -> 2. On receive-auth-change it\n"
        " clears jwt/ms_jwt on logout. Database loading is skipped when the bundle runs\n"
        " with RunAsType.CLIENT !== \"2\" (module 34869) or outside electronMode.\n"
        " Evidence: every method name is readable in the original; only parameter names\n"
        " were recovered from usage.\n"
    ),
    "63016-launch-orchestrator.js": (
        "Recovery of module 63016 (main.a563641a.js) - client launch orchestrator.\n"
        " Export A (launchClient) is the Play-button entry: refuses to run when\n"
        " invokeLaunchAppMethod(\"isClientOpen\") reports the client is open (error code\n"
        " constant og = \"Client is already open.\"), reads betaJar/testJar/optifine from\n"
        " jsonStorage, checks invokeLaunchAppMethod(\"hasOptifineInstalled\", ...) and if\n        " 
        " needed runs invokeLaunchAppMethod(\"installOptifine\", ...) with its progress\n"
        " events (optifineDownloadPercentComplete, mojangJar/JSONDownload*,\n"
        " checkingOptifineUrl, parsingOptifineWebsite, checkingVanillaVersion,\n"
        " installingOptifine), then starts the jar update through 65094 and hands over to\n"
        " the launchClient module 24076 with {version, betaJar, testJar, blcVersionNumber\n"
        " (clientVersions.Q.BLC4), optifine, progress, callback, quickLaunchServer}.\n"
        " Naming note: inner minified locals e/t/n/r/o/a/s/c of runJarUpdateAndLaunch are\n"
        " (uuid, mcVersion, betaJar, testJar, blcVersionNumber, optifine,\n"
        " setProgressMessage, quickLaunchServer) per the launchClient call; they stay\n"
        " minified because they shadow the module-scope requires.\n"
    ),
    "13716-mc-auth-modal.js": (
        "Recovery of module 13716 (main.a563641a.js) - Microsoft OAuth modal\n"
        " (\"mc-auth-modal\"). Starts the legacy OAuth flow through\n"
        " ipcBridge.invoke(\"microsoft-oauth-flow-start\"), consumes\n"
        " microsoft-oauth-flow-end payloads ({err, xstsPayload, profile...}), cancels\n"
        " through ipcBridge.invoke(\"microsoft-oauth-cancel\") on close, polls\n"
        " invokeLaunchAppMethod(\"getAuthStatus\") on the check-auth channel, and stores\n"
        " the resulting profile into the auth slice (x1/MX). The error-code table\n"
        " (Mojang -1..-9, Microsoft -20..-24/-50/-100, Xbox 5000/5001/8000/\n"
        " 2148916233/2315/238) and the per-code help links are preserved verbatim.\n"
        " Naming note: message consts launcherProfilesError/mojangServerError/\n"
        " genericErrorText/premiumOnlyError are named after their strings; the inner\n"
        " useState pairs keep their minified names where they shadow those consts.\n"
    ),
    "35943-login-screen.js": (
        "Recovery of module 35943 (main.a563641a.js) - \"Sign up / Login with Microsoft\"\n"
        " login flow (new OAuth). Opens the OAuth window through\n"
        " ipcBridge.invoke(\"microsoft-new-oauth-flow-start\"), consumes\n"
        " microsoft-new-oauth-flow-end / -end-with-info, forwards the auth token into the\n"
        " gRPC stream appUtils.BL.grpc.auth.Auth.microsoftAuth.stream({auth_token,\n"
        " fill_ip: true, source: \"mwlauncher\"}) and handles NEED_2FA / NEED_BIRTHDATE /\n"
        " NEED_PARENT_EMAIL / NEED_AFFILIATE_CODE / NEED_CONFIRM branches (ms-auth-*\n"
        " modals). On success: ipcBridge.invoke(\"microsoft-new-oauth-flow-account-info\",\n"
        " account_info), jsonStorage ms_jwt write, BL.auth.authenticate, setJWT (guarded\n"
        " by window.electronAppOrUpdater === \"app\") and mixpanel identifyUser.\n"
        " Naming note: t (mixpanel distinct id), n (core auth state) and the four child\n"
        " modal components (55484/9269/88997/28307) keep minified names; their exact\n"
        " mapping is unresolved.\n"
    ),
    "52234-chat-window.js": (
        "Recovery of module 52234 (main.a563641a.js) - chat window root component.\n"
        " Two-panel chat layout with a draggable divider (25-50% clamp, debounced\n"
        " persistence into jsonStorage key chat_window_left_panel_width, default 30),\n"
        " consumes ipcBridge.receive(\"chat-window-set-view\"), loads OS info through\n"
        " invokeLaunchAppMethod(\"getOperatingSystemInfo\") and renders the title bar\n"
        " (17685) plus the chat frame (59160) and message list (48373). osFlag is the\n"
        " selector f.oQ (module 80344) that tightens title-bar padding on macOS-style\n"
        " chrome. Accent colour applies only for insiders (isInsider + s0 selector).\n"
    ),
    "15041-error-modal-handler.js": (
        "Recovery of module 15041 (main.a563641a.js) - error modal family (redux-connected).\n"
        " Renders the modal set error-modal-handler-dialog-box, -error-box (with Submit\n"
        " Bug Report -> module 70402 submitLogs), -error-box-no-bug-report,\n"
        " -error-modal-restart, -error-modal-handler-jar-update (the jar-update failure\n"
        " modal: title \"Updater\", no close, Restart Now -> launcherApp.restart()),\n"
        " -error-modal-handler-yes-no-dialog and submitting-logs. State comes from the\n"
        " errorModalHandler slice (35908 storeModules.errorModalHandler).\n"
    ),
    "65094-jar-update-controller.js": (
        "Recovery of module 65094 (main.a563641a.js) - jar-update controller (core\n"
        " evidence for the jar-update UI). Two wrappers around the launchApp bridge:\n"
        " checkForJarUpdates (export Ay) - invokeLaunchAppMethod(\"checkForJarUpdates\",\n"
        " uuid, mcVersion, betaJar, testJar, blcVersionNumber, optifine, onSuccess);\n"
        " checkForBackgroundJarUpdates (export Hm) - invokeLaunchAppMethod(\n"
        " \"checkForBackgroundJarUpdates\", uuid, versions[], 4, ...) against versions\n"
        " launched within the last 30 days (2592e6 ms) from jsonStorage key\n"
        " recently_used_versions, skipped when client_background_patching_behaviour is\n"
        " \"off\" or \"pauseWhilePlaying\" while Minecraft runs. Both register four module-\n"
        " level listeners consumed elsewhere: modalProgressListener/modalResetListener\n"
        " (sz/v, registered by the jar-patcher modal 62186) and\n"
        " backgroundProgressListener/backgroundResetListener (a5/$g, registered by the\n"
        " background-patching indicator 32324). The data callbacks parse JSON\n"
        " {type, extra_data, mcVersion} and translate every patcher state into its i18n\n"
        " progress string (all strings preserved verbatim); the done callbacks route\n"
        " integer result codes: 0 = success, -23/-29 -> Qg modal, -25/-33/-34 -> ui\n"
        " modal, -9/-13/-26 -> Xk modal, -27 -> mcUpdaterSlice.Qg, -31 -> beta-access\n"
        " modal, -32 -> offline-mode-modal (53184), -36 -> silent, default -> si error.\n"
        " Error-code string constants come from module 50188 (Dn/u6/rh/k7/si/g2/VK/og).\n"
        " NOTE: statically, the background listener receives scalar (message, state)\n"
        " pairs from this module, while 32324's handler expects arrays for its percent\n"
        " display - flagged as an unresolved observation, behavior preserved as-is.\n"
        " Inner payload locals (t = JSON payload, n = event type, r = extra_data,\n"
        " o = file name / mcVersion) keep minified names because they shadow the\n"
        " module-scope requires; their meanings are stated per header above.\n"
    ),
}

for name, header in HEADERS.items():
    path = os.path.join(OUT, name)
    if not os.path.exists(path):
        print(f"missing: {name}")
        continue
    body = open(path, encoding="utf8").read()
    if body.startswith("/**"):
        print(f"already has header: {name}")
        continue
    header_text = "/**\n * " + header.rstrip().replace("\n ", "\n * ").replace("\n * \n", "\n *\n") + "\n */\n"
    open(path, "w", encoding="utf8").write(header_text + body)
    print(f"header added: {name}")
