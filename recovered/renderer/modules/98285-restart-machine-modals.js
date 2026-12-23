/**
 * Recovery of module 98285 (main.a563641a.js) - computer-restart modals.
 * Listens to the whitelisted channel restart_machine and shows
 * restart-machine-modal-update (BAC update) / restart-machine-modal-uninstall;
 * both offer launcherApp.invokeLaunchAppMethod("restartMachine"). The uninstall
 * variant sets the jsonStorage flag bac-uninstall-initiated when postponed.
 */
var webpackModule98285 = {
    98285: (e, t, n) => {
    "use strict";
    n.a(e, async (e, r) => {
      try {
        n.d(t, { A: () => RestartMachineModals });
        var react = n(50016),
          reactRedux = n(51668),
          ui = n(82998),
          storeModules = n(35908),
          appUtils = n(55799),
          i18n = n(38516),
          buttons = n(70785),
          asyncImport = e([buttons]);
        buttons = (asyncImport.then ? (await asyncImport)() : asyncImport)[0];
        const RestartMachineModals = () => {
          const dispatch = (0, reactRedux.useDispatch)();
          (0, react.useEffect)(() => {
            "undefined" !== typeof launcherApp &&
              launcherApp.ipcBridge.receive("restart_machine", () => {
                dispatch(storeModules.modalModule.showModal("restart-machine-modal-update"));
              });
          }, []);
          const hideModalByName = (modalName) => {
              dispatch(storeModules.modalModule.hideModal(modalName));
            },
            restartMachine = () => {
              (hideModalByName(), launcherApp && launcherApp.invokeLaunchAppMethod("restartMachine", () => {}));
            };
          return react.createElement(
            ui.Block,
            null,
            react.createElement(
              ui.DarkModal,
              { name: "restart-machine-modal-update", maxWidth: ui.v.breakpoints.sm, noClose: !0 },
              react.createElement(ui.DarkModalTitle, null, i18n.A.t("Computer Restart Required")),
              react.createElement(
                ui.DarkModalContent,
                null,
                react.createElement(
                  ui.Alert,
                  null,
                  i18n.A.t(
                    "Badlion Client Anticheat just received an update that requires you to restart your computer to play on BAC enabled servers.",
                  ),
                ),
                react.createElement(
                  ui.Block,
                  { RestartMachineModals: "lg" },
                  react.createElement(ui.P, null, i18n.A.t("Would you like to restart now or later?")),
                  react.createElement(
                    ui.Flex,
                    { mt: "sm", justifyContent: "center" },
                    react.createElement(
                      buttons.$n,
                      {
                        mt: "lg",
                        theme: "gray",
                        px: "lg",
                        py: "md",
                        rounded: !0,
                        fontWeight: "semibold",
                        type: "submit",
                        display: "block",
                        mr: "md",
                        onClick: () => hideModalByName("restart-machine-modal-update"),
                      },
                      i18n.A.t("Later"),
                    ),
                    react.createElement(
                      buttons.$n,
                      {
                        mt: "lg",
                        theme: "yellow",
                        px: "lg",
                        py: "md",
                        rounded: !0,
                        fontWeight: "semibold",
                        type: "submit",
                        display: "block",
                        onClick: () => restartMachine(),
                      },
                      i18n.A.t("Restart Now"),
                    ),
                  ),
                ),
              ),
            ),
            react.createElement(
              ui.DarkModal,
              {
                name: "restart-machine-modal-uninstall",
                maxWidth: ui.v.breakpoints.sm,
                noClose: !0,
              },
              react.createElement(ui.DarkModalTitle, null, i18n.A.t("Computer Restart Required")),
              react.createElement(
                ui.DarkModalContent,
                null,
                react.createElement(
                  ui.Alert,
                  null,
                  i18n.A.t(
                    "Badlion Client Anticheat has been uninstalled from your computer, but it requires a restart to complete the process.",
                  ),
                ),
                react.createElement(
                  ui.Block,
                  { RestartMachineModals: "lg" },
                  react.createElement(ui.P, null, i18n.A.t("Would you like to restart now or later?")),
                  react.createElement(
                    ui.Flex,
                    { mt: "sm", justifyContent: "center" },
                    react.createElement(
                      buttons.$n,
                      {
                        mt: "lg",
                        theme: "gray",
                        px: "lg",
                        py: "md",
                        rounded: !0,
                        fontWeight: "semibold",
                        type: "submit",
                        display: "block",
                        mr: "md",
                        onClick: () => {
                          (hideModalByName("restart-machine-modal-uninstall"),
                            appUtils.jsonStorage.set("bac-uninstall-initiated", !0));
                        },
                      },
                      i18n.A.t("Later"),
                    ),
                    react.createElement(
                      buttons.$n,
                      {
                        mt: "lg",
                        theme: "yellow",
                        px: "lg",
                        py: "md",
                        rounded: !0,
                        fontWeight: "semibold",
                        type: "submit",
                        display: "block",
                        onClick: () => restartMachine(),
                      },
                      i18n.A.t("Restart Now"),
                    ),
                  ),
                ),
              ),
            ),
          );
        };
        r();
      } catch (RestartMachineModals) {
        r(RestartMachineModals);
      }
    });
  },
};
