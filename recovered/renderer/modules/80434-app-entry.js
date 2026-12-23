/**
 * Recovery of module 80434 (main.a563641a.js) - application entry (n(80434) at the
 * bundle tail). Builds the Redux store and router history (electron history when
 * window.electronMode, web history otherwise), defines the global
 * window.launcherLoadAdditionalArgs which pushes memory/resolution/logging args
 * into the native core via invokeLaunchAppMethod("setAdditionalArgs", ...) and
 * syncs minecraft/java directories ("setMinecraftDir", "setJavaDir"), then mounts
 * the root component and registers auth callbacks (initLogoutCallback -> /login).
 * Evidence: the launchApp method names and jsonStorage keys are read directly
 * from the call sites; exports M (store) and b (history) are used across the app.
 */
var webpackModule80434 = {
    80434: (e, t, n) => {
    "use strict";
    n.a(e, async (e, r) => {
      try {
        n.d(t, { M: () => store, b: () => history });
        var react = n(50016),
          reactDom = n(39013),
          router = n(20381),
          connectedRouter = n(33985),
          storeModules = n(35908),
          appUtils = n(55799),
          storeFactory = n(38086),
          rootComponent = n(28468),
          gameSettingsLoader = n(44743),
          asyncImports = e([storeFactory, rootComponent, gameSettingsLoader]);
        [storeFactory, rootComponent, gameSettingsLoader] = asyncImports.then ? (await asyncImports)() : asyncImports;
        const history = window.electronMode ? router.RL : router.Nc,
          store = (0, storeFactory.A)()(),
          connectedHistory = (0, connectedRouter.td)(history, store),
          rootElement = document.getElementById("root");
        (window.electronMode &&
          "app" === window.electronAppOrUpdater &&
          launcherApp &&
          ((window.launcherLoadAdditionalArgs = () => {
            var e, t, n, r, react, reactDom, router, connectedRouter, storeModules, storeFactory, rootComponent;
            const h = appUtils.jsonStorage.get("client_memory");
            launcherApp.invokeLaunchAppMethod(
              "setAdditionalArgs",
              h ? `-Xmx${h}M` : "",
              null !== (e = appUtils.jsonStorage.get("client_resolution_width")) && void 0 !== e
                ? e
                : gameSettingsLoader.J.width,
              null !== (t = appUtils.jsonStorage.get("client_resolution_height")) && void 0 !== t
                ? t
                : gameSettingsLoader.J.height,
              null === (n = appUtils.jsonStorage.get("client_show_servers")) || void 0 === n || n,
              null !== (r = appUtils.jsonStorage.get("client_debug_mode")) && void 0 !== r && r,
              null === (react = appUtils.jsonStorage.get("client_offline_mode")) || void 0 === react || react,
              null !== (reactDom = appUtils.jsonStorage.get("client_blc_log_retention")) && void 0 !== reactDom
                ? reactDom
                : "forever",
              null !== (router = appUtils.jsonStorage.get("client_mc_log_retention")) && void 0 !== router
                ? router
                : "forever",
              null !== (connectedRouter = appUtils.jsonStorage.get("client_backup_java")) && void 0 !== connectedRouter && connectedRouter,
              null === (storeModules = appUtils.jsonStorage.get("client_show_blc_in_discord")) || void 0 === storeModules || storeModules,
              null === (storeFactory = appUtils.jsonStorage.get("client_enable_garbage_collector")) ||
                void 0 === storeFactory ||
                storeFactory,
              1024 *
                (null !== (rootComponent = appUtils.jsonStorage.get("client_background_download_speed")) &&
                void 0 !== rootComponent
                  ? rootComponent
                  : 100),
            );
          }),
          window.launcherLoadAdditionalArgs(),
          launcherApp.invokeLaunchAppMethod(
            "setMinecraftDir",
            appUtils.jsonStorage.get("client_mc_path") || "",
          ),
          launcherApp.invokeLaunchAppMethod(
            "setJavaDir",
            appUtils.jsonStorage.get("client_java_path") || "",
            () => {},
          )),
          storeModules.coreModule.initLogoutCallback(() => {
            history.push("/login");
          }, store.dispatch),
          storeModules.coreModule.initAuth(store.getState().core.auth, store.dispatch),
          reactDom.render(react.createElement(rootComponent.A, { history: connectedHistory, store: store }), rootElement),
          r());
      } catch (m) {
        r(m);
      }
    });
  },
};
