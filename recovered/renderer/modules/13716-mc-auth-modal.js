/**
 * Recovery of module 13716 (main.a563641a.js) - Microsoft OAuth modal
 * ("mc-auth-modal"). Starts the legacy OAuth flow through
 * ipcBridge.invoke("microsoft-oauth-flow-start"), consumes
 * microsoft-oauth-flow-end payloads ({err, xstsPayload, profile...}), cancels
 * through ipcBridge.invoke("microsoft-oauth-cancel") on close, polls
 * invokeLaunchAppMethod("getAuthStatus") on the check-auth channel, and stores
 * the resulting profile into the auth slice (x1/MX). The error-code table
 * (Mojang -1..-9, Microsoft -20..-24/-50/-100, Xbox 5000/5001/8000/
 * 2148916233/2315/238) and the per-code help links are preserved verbatim.
 * Naming note: message consts launcherProfilesError/mojangServerError/
 * genericErrorText/premiumOnlyError are named after their strings; the inner
 * useState pairs keep their minified names where they shadow those consts.
 */
var webpackModule13716 = {
    13716: (e, t, n) => {
    "use strict";
    n.a(e, async (e, r) => {
      try {
        n.d(t, { A: () => McAuthModal });
        var o = n(50016),
          reactRedux = n(51668),
          ui = n(82998),
          s = n(35908),
          authSlice = n(21566),
          i18n = n(38516),
          buttons = n(70785),
          d = n(71866),
          asyncImport = e([buttons]);
        buttons = (asyncImport.then ? (await asyncImport)() : asyncImport)[0];
        const launcherProfilesError = i18n.A.t(
            "Could not read or parse launcher_profiles.json from your Minecraft directory. If you have not run Minecraft before, please run it before using the Badlion Client or check your settings.",
          ),
          mojangServerError = i18n.A.t(
            "Cannot contact the Mojang Authentication Servers. Maybe they are down? Check your internet connection for any issues.",
          ),
          genericErrorText = i18n.A.t("Something went wrong"),
          premiumOnlyError = i18n.A.t(
            "The Badlion Client only supports premium (paid) Minecraft accounts at this time.",
          ),
          v = {
            "-1": launcherProfilesError,
            "-2": launcherProfilesError,
            "-3": launcherProfilesError,
            "-4": mojangServerError,
            "-5": mojangServerError,
            "-6": i18n.A.t("No response when contacting Mojang."),
            "-7": mojangServerError,
            "-8": genericErrorText,
            "-9": premiumOnlyError,
            "-20": i18n.A.t(
              "Failed to reach the Microsoft authentication servers. Check your internet connection for any issues.",
            ),
            "-21": genericErrorText,
            "-22": i18n.A.t("The server is busy right now, try again in a few moments."),
            "-23": i18n.A.t(
              "Something went wrong with the Microsoft login flow. Please contact a Badlion staff member for support if this issue persists.",
            ),
            "-24": i18n.A.t(
              "We could not upgrade you to the newest launcher profile format. Please open and update your regular Minecraft launcher and then try again.",
            ),
            "-50": "",
            "-100": i18n.A.t("Invalid login credentials."),
            5e3: i18n.A.t(
              "This account does not appear to own Minecraft or have PC Gamepass. Click here to go to www.minecraft.net and purchase the game.",
            ),
            5001: i18n.A.t(
              "This Microsoft account has never used Xbox services before. Please go to xbox.com and sign up for free.",
            ),
            8e3: i18n.A.t(
              "Mojang has disabled their authentication system for old accounts. Click here to migrate your account to a Microsoft account.",
            ),
            2148916233: i18n.A.t(
              "This account does not appear to own Minecraft or have PC Gamepass. Click here to go to www.minecraft.net and purchase the game.",
            ),
            2148916235: i18n.A.t(
              "You are trying to access Minecraft from a country that has been banned by Xbox Live.",
            ),
            2148916238: i18n.A.t(
              "Your Microsoft is under the age of 18 and requires parental permission to use the Badlion Client. Please click here for more information.",
            ),
            DEFAULT: i18n.A.t("Invalid login provided or something else went wrong."),
          },
          y = {
            5e3: "https://www.minecraft.net/",
            5001: "https://www.xbox.com/",
            8e3: "https://help.minecraft.net/hc/en-us/articles/4403181904525-How-to-Migrate-Your-Mojang-Account-to-a-Microsoft-Account",
            2148916233: "https://www.minecraft.net/",
            2148916238: "https://support.badlion.net/hc/articles/360018435560",
          },
          McAuthModal = (e) => {
            let { name: t, onAuth: n, useCustomError: r, customError: p } = e;
            const [h, m] = (0, o.useState)(!1),
              [f, g] = (0, o.useState)(0),
              [b, w] = (0, o.useState)(""),
              dispatch = (0, reactRedux.useDispatch)(),
              currentModal = (0, reactRedux.useSelector)(s.modalModule.getCurrentModal),
              authState = (0, reactRedux.useSelector)(authSlice.pR);
            (0, o.useEffect)(() => {
              window.electronMode &&
                window.electronAppOrUpdater &&
                "app" === window.electronAppOrUpdater &&
                launcherApp &&
                (registerOAuthFlowEnd(),
                n ||
                  (checkAuthStatus(),
                  launcherApp.ipcBridge.receive("check-auth", () => {
                    checkAuthStatus();
                  })));
            }, []);
            const checkAuthStatus = () => {
                "mc-auth-modal" !== currentModal &&
                  launcherApp.invokeLaunchAppMethod("getAuthStatus", (e) => {
                    switch (e) {
                      case 0:
                      case -11:
                        break;
                      default:
                        showAuthModal();
                    }
                  });
              },
              registerOAuthFlowEnd = () => {
                launcherApp &&
                  launcherApp.ipcBridge.receive("microsoft-oauth-flow-end", (e) => {
                    const r = JSON.parse(e),
                      { err: o } = r;
                    if ((m(!1), 0 === o))
                      ((e) => {
                        dispatch(s.modalModule.hideModal(t || "mc-auth-modal"));
                        const r = JSON.parse(e);
                        if (r) {
                          var o;
                          const e = [];
                          (null === (o = authState.profiles) ||
                            void 0 === o ||
                            o.forEach((t) => {
                              t.uuid !== r.uuid && e.push(t);
                            }),
                            e.push(r),
                            dispatch((0, authSlice.x1)({ profiles: e, activeProfile: r })),
                            dispatch((0, authSlice.MX)(r)));
                        }
                        n && n(JSON.parse(e));
                      })(e);
                    else if (1 === o);
                    else if (-50 === o) {
                      const { xstsPayload: e } = r;
                      if (e) {
                        const t = JSON.parse(e),
                          { XErr: n } = t;
                        g(n || -23);
                      } else g(-23);
                    } else g(o);
                  });
              },
              showAuthModal = () => {
                (currentModal && currentModal.includes("mc-auth-modal")) ||
                  dispatch(storeModules.modalModule.showModal(t || "mc-auth-modal"));
              };
            let errorMessage = b;
            b || (errorMessage = v[f] || v.DEFAULT);
            let errorContent = null;
            if (0 !== f)
              if (f > 1e3)
                if (((errorMessage = v[f]), b)) {
                  const e = y[f];
                  errorContent = o.createElement(
                    buttons.N_,
                    { to: e },
                    o.createElement(ui.Alert, { type: "error" }, errorMessage),
                  );
                } else ((errorMessage = v[-23]), (errorContent = o.createElement(ui.Alert, { type: "error" }, errorMessage)));
              else errorContent = o.createElement(ui.Alert, { type: "error" }, errorMessage);
            else r && (errorContent = o.createElement(ui.Alert, { type: "error" }, p));
            return (
              h &&
                (errorContent = o.createElement(
                  ui.Alert,
                  null,
                  i18n.A.t("Processing login request...this may take a few moments."),
                )),
              o.createElement(
                ui.DarkModal,
                {
                  name: t || "mc-auth-modal",
                  maxWidth: ui.v.breakpoints.sm,
                  onClose: () => {
                    (m(!1),
                      g(0),
                      w(""),
                      "undefined" !== typeof launcherApp &&
                        launcherApp.ipcBridge.invoke("microsoft-oauth-cancel"));
                  },
                },
                o.createElement(ui.DarkModalTitle, null, i18n.A.t("Login to Minecraft")),
                o.createElement(
                  ui.DarkModalContent,
                  {
                    p: "none",
                    css: `\n          background-image: url(${d});\n          background-size: cover;\n          background-repeat: no-repeat;\n          background-position: center;\n        `,
                  },
                  errorContent,
                  o.createElement(
                    ui.Flex,
                    {
                      justifyContent: "center",
                      onClick: () => {
                        h ||
                          (m(!0),
                          launcherApp &&
                            launcherApp.ipcBridge.invoke("microsoft-oauth-flow-start"));
                      },
                      px: "lg",
                    },
                    o.createElement(
                      buttons.$n,
                      {
                        flexGrow: !0,
                        justifyContent: "center",
                        whiteSpace: "nowrap",
                        fontWeight: "bold",
                        fontSize: "xl",
                        display: "flex",
                        alignItems: "center",
                        type: "submit",
                        py: "md",
                        px: "xxl",
                        circle: !0,
                        disabled: h,
                        loading: !!h && "white",
                        width: "100%",
                        my: "xl",
                        rounded: !0,
                        theme: "blueLight",
                        color: "white",
                      },
                      o.createElement(ui.Icon, {
                        name: "microsoft",
                        width: "30px",
                        height: "30px",
                        mr: "md",
                        css: "\n                rect {\n                  fill: white;\n                }\n              ",
                      }),
                      i18n.A.t("Login with Microsoft Account"),
                    ),
                  ),
                ),
              )
            );
          };
        r();
      } catch (h) {
        r(h);
      }
    });
  },
};
