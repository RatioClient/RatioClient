/**
 * Recovery of module 44743 (main.a563641a.js) - game settings bootstrap.
 * Loads launcher settings through seven launchApp methods (getMaxMemory,
 * getDefaultMemory, getMinecraftDir, getJavaDir, getDefaultMinecraftDir,
 * getDefaultJavaDir, getDesktopDimensions) with jsonStorage fallbacks
 * (client_mc_path, client_java_path), then renders the game settings page
 * (module 89219) with settingsPageName "game". Export J is the minimum
 * window dimension {854x480}.
 */
var webpackModule44743 = {
    44743: (e, t, n) => {
    "use strict";
    n.a(e, async (e, r) => {
      try {
        n.d(t, { A: () => GameSettingsLoader, J: () => minWindowDimensions });
        var react = n(50016),
          appUtils = n(55799),
          gameSettingsPage = n(89219),
          asyncImport = e([gameSettingsPage]);
        gameSettingsPage = (asyncImport.then ? (await asyncImport)() : asyncImport)[0];
        const minWindowDimensions = { width: 854, height: 480 },
          GameSettingsLoader = () => {
            const [settings, setSettings] = (0, react.useState)(null);
            return (
              (0, react.useEffect)(() => {
                if ("undefined" !== typeof launcherApp) {
                  (async () => ({
                    maxMemory: (await launcherApp.invokeLaunchAppMethod("getMaxMemory")) || 9999,
                    defaultMemory:
                      (await launcherApp.invokeLaunchAppMethod("getDefaultMemory")) || 1024,
                    minecraftDir:
                      (await launcherApp.invokeLaunchAppMethod("getMinecraftDir")) ||
                      appUtils.jsonStorage.get("client_mc_path") ||
                      "",
                    javaDir:
                      (await launcherApp.invokeLaunchAppMethod("getJavaDir")) ||
                      appUtils.jsonStorage.get("client_java_path") ||
                      "",
                    defaultMinecraftDir:
                      (await launcherApp.invokeLaunchAppMethod("getDefaultMinecraftDir")) || "",
                    defaultJavaDir:
                      (await launcherApp.invokeLaunchAppMethod("getDefaultJavaDir")) || "",
                    maxDimensions: (await launcherApp.invokeLaunchAppMethod(
                      "getDesktopDimensions",
                    )) || { width: 1200, height: 1e3 },
                    minDimensions: minWindowDimensions,
                  }))().then((value) => setSettings(value));
                } else
                  setSettings({
                    maxMemory: 9999,
                    defaultMemory: 1024,
                    minecraftDir: "",
                    javaDir: "",
                    defaultMinecraftDir: "",
                    defaultJavaDir: "",
                    maxDimensions: { width: 1920, height: 1080 },
                    minDimensions: minWindowDimensions,
                  });
              }, []),
              react.createElement(
                react.Fragment,
                null,
                settings && react.createElement(gameSettingsPage.A, { initialValues: settings, settingsPageName: "game" }),
              )
            );
          };
        r();
      } catch (minWindowDimensions) {
        r(minWindowDimensions);
      }
    });
  },
};
