/**
 * Recovery of module 75097 (main.a563641a.js) - cancel background patching action.
 * Calls launcherApp.invokeLaunchAppMethod("cancelBackgroundPatching") and clears
 * the background-patch UI state through the minecraft slice action _L (81839).
 * This is the entry point for the "cancellingBackgroundPatching" patcher state
 * documented in reconnaissance/RENDERER.md.
 */
var webpackModule75097 = {
    75097: (e, t, n) => {
    "use strict";
    n.a(e, async (e, r) => {
      try {
        n.d(t, { A: () => cancelBackgroundPatching });
        var appEntry = n(80434),
          minecraftSlice = n(81839),
          asyncImport = e([appEntry]);
        appEntry = (asyncImport.then ? (await asyncImport)() : asyncImport)[0];
        const cancelBackgroundPatching = async () => {
          ("undefined" !== typeof launcherApp &&
            launcherApp &&
            (await launcherApp.invokeLaunchAppMethod("cancelBackgroundPatching")),
            appEntry.M.dispatch((0, minecraftSlice._L)()));
        };
        r();
      } catch (s) {
        r(s);
      }
    });
  },
};
