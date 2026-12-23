/**
 * Recovery of module 49051 (main.a563641a.js) - electron-updater UI (app window).
 * Active only when window.electronMode is set and window.electronAppOrUpdater ===
 * "app" (window-role global, see README). Polls check-for-updates every 5 minutes
 * (3e5 ms), listens to the whitelisted receive channels update-available /
 * update-not-available / error, and auto-hides the banner after 60 s (6e4 ms).
 * Evidence: resolves RENDERER.md's open question about updater-event consumption:
 * only these three channels are consumed; checking-for-update / download-progress /
 * update-downloaded have no renderer consumer in this component.
 */
var webpackModule49051 = {
    49051: (e, t, n) => {
    "use strict";
    n.a(e, async (e, r) => {
      try {
        n.d(t, { A: () => UpdaterModal });
        var react = n(50016),
          reactRedux = n(51668),
          ui = n(82998),
          i18n = n(38516),
          updaterSlice = n(75222),
          buttons = n(70785),
          asyncImport = e([buttons]);
        buttons = (asyncImport.then ? (await asyncImport)() : asyncImport)[0];
        const UpdaterModal = () => {
          const secondsRemaining = (0, reactRedux.useSelector)(updaterSlice.G4),
            updateCheckInProgress = (0, reactRedux.useSelector)(updaterSlice.BP),
            dispatch = (0, reactRedux.useDispatch)(),
            pollIntervalRef = (0, react.useRef)(null),
            hideTimeoutRef = (0, react.useRef)(null);
          return (
            (0, react.useEffect)(() => {
              if (
                !window.electronMode ||
                !window.electronAppOrUpdater ||
                "app" !== window.electronAppOrUpdater ||
                !launcherApp
              )
                return;
              const clearHideTimer = () => {
                hideTimeoutRef.current && (window.clearTimeout(hideTimeoutRef.current), (hideTimeoutRef.current = null));
              };
              return (
                launcherApp.ipcBridge.receive("update-available", () => {
                  (clearHideTimer(), dispatch((0, updaterSlice.Ro)()));
                }),
                launcherApp.ipcBridge.receive("update-not-available", () => {
                  (clearHideTimer(), dispatch((0, updaterSlice.jA)(!1)));
                }),
                launcherApp.ipcBridge.receive("error", () => {
                  (clearHideTimer(), dispatch((0, updaterSlice.jA)(!1)));
                }),
                (pollIntervalRef.current = window.setInterval(() => {
                  if (t)
                    return (
                      e(),
                      void (c.current = window.setTimeout(() => {
                        dispatch((0, updaterSlice.jA)(!1));
                      }, 6e4))
                    );
                  (dispatch((0, updaterSlice.jA)(!0)), launcherApp.ipcBridge.invoke("check-for-updates"));
                }, 3e5)),
                () => {
                  (pollIntervalRef.current && (clearInterval(pollIntervalRef.current), (pollIntervalRef.current = null)), clearHideTimer());
                }
              );
            }, []),
            react.createElement(
              ui.DarkModal,
              { name: "update-available", maxWidth: ui.v.breakpoints.sm, noClose: !0 },
              react.createElement(ui.DarkModalTitle, null, i18n.A.t("Update Available")),
              react.createElement(
                ui.DarkModalContent,
                null,
                react.createElement(ui.Alert, null, i18n.A.t("An update is available for your client!")),
                react.createElement(
                  ui.Block,
                  { p: "lg" },
                  react.createElement(
                    ui.P,
                    null,
                    i18n.A.t("We will restart automatically to download and apply it."),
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
                      width: "100%",
                      onClick: () => launcherApp.restart(),
                    },
                    i18n.A.t("Restarting in %s seconds...", `${secondsRemaining}`),
                  ),
                ),
              ),
            )
          );
        };
        r();
      } catch (UpdaterModal) {
        r(UpdaterModal);
      }
    });
  },
};
