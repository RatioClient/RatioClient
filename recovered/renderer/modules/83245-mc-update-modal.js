/**
 * Recovery of module 83245 (main.a563641a.js) - "minecraft-update-available" modal.
 * Renders the DarkModal shown by triggerMcUpdate; the restart button calls
 * launcherApp.restart() directly. Countdown seconds come from the 69448 selector
 * S2. Strings preserved verbatim, including "A new Minecraft or Optifine update
 * is available!" flagged in reconnaissance/RENDERER.md.
 */
var webpackModule83245 = {
    83245: (e, t, n) => {
    "use strict";
    n.a(e, async (e, r) => {
      try {
        n.d(t, { A: () => McUpdateModal });
        var react = n(50016),
          reactRedux = n(51668),
          ui = n(82998),
          i18n = n(38516),
          mcUpdaterSlice = n(69448),
          buttons = n(70785),
          asyncImport = e([buttons]);
        buttons = (asyncImport.then ? (await asyncImport)() : asyncImport)[0];
        const McUpdateModal = () => {
          const mcSecondsRemaining = (0, reactRedux.useSelector)(mcUpdaterSlice.S2);
          return (0, reactRedux.useSelector)(mcUpdaterSlice.gi)
            ? react.createElement(
                ui.DarkModal,
                { name: "minecraft-update-available", maxWidth: ui.v.breakpoints.sm, noClose: !0 },
                react.createElement(ui.DarkModalTitle, null, i18n.A.t("Update Available")),
                react.createElement(
                  ui.DarkModalContent,
                  null,
                  react.createElement(
                    ui.Alert,
                    null,
                    i18n.A.t("A new Minecraft or Optifine update is available!"),
                  ),
                  react.createElement(
                    ui.Block,
                    { p: "lg" },
                    react.createElement(
                      ui.P,
                      null,
                      i18n.A.t("We will restart automatically to update to the latest version."),
                    ),
                    react.createElement(
                      buttons.$n,
                      {
                        mt: "lg",
                        theme: "yellow",
                        px: "lg",
                        py: "md",
                        circle: !0,
                        type: "submit",
                        display: "block",
                        width: "100%",
                        onClick: () => launcherApp.restart(),
                      },
                      i18n.A.t("Restarting in %s... seconds", `${mcSecondsRemaining}`),
                    ),
                  ),
                ),
              )
            : null;
        };
        r();
      } catch (McUpdateModal) {
        r(McUpdateModal);
      }
    });
  },
};
