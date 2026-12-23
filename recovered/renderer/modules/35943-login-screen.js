/**
 * Recovery of module 35943 (main.a563641a.js) - "Sign up / Login with Microsoft"
 * login flow (new OAuth). Opens the OAuth window through
 * ipcBridge.invoke("microsoft-new-oauth-flow-start"), consumes
 * microsoft-new-oauth-flow-end / -end-with-info, forwards the auth token into the
 * gRPC stream appUtils.BL.grpc.auth.Auth.microsoftAuth.stream({auth_token,
 * fill_ip: true, source: "mwlauncher"}) and handles NEED_2FA / NEED_BIRTHDATE /
 * NEED_PARENT_EMAIL / NEED_AFFILIATE_CODE / NEED_CONFIRM branches (ms-auth-*
 * modals). On success: ipcBridge.invoke("microsoft-new-oauth-flow-account-info",
 * account_info), jsonStorage ms_jwt write, BL.auth.authenticate, setJWT (guarded
 * by window.electronAppOrUpdater === "app") and mixpanel identifyUser.
 * Naming note: t (mixpanel distinct id), n (core auth state) and the four child
 * modal components (55484/9269/88997/28307) keep minified names; their exact
 * mapping is unresolved.
 */
var webpackModule35943 = {
    35943: (e, t, n) => {
    "use strict";
    n.a(e, async (e, resolve) => {
      try {
        n.d(t, { A: () => MicrosoftLoginFlow });
        var react = n(50016),
          ui = n(82998),
          loginI18n = n(60494),
          appUtils = n(55799),
          reactRedux = n(51668),
          storeModules = n(35908),
          authButton = n(40230),
          msAuthErrorMap = n(6372),
          p = n(55484),
          h = n(9269),
          m = n(88997),
          f = n(28307),
          asyncImports = e([authButton, p, h, m, f]);
        [authButton, p, h, m, f] = asyncImports.then ? (await asyncImports)() : asyncImports;
        const MicrosoftLoginFlow = () => {
          const dispatch = (0, reactRedux.useDispatch)(),
            t = (0, reactRedux.useSelector)(storeModules.mixpanelModule.getDistinctID),
            n = (0, reactRedux.useSelector)(storeModules.coreModule.getAuth),
            [authStream, setAuthStream] = (0, react.useState)(void 0);
          return (
            (0, react.useEffect)(() => {
              (dispatch(storeModules.coreModule.loginError({ loginError: "" })), authStream && authStream.end(), setAuthStream(void 0));
              return (
                "undefined" !== typeof launcherApp &&
                  launcherApp.ipcBridge.receive("microsoft-new-oauth-flow-end", (t) => {
                    if (-1 !== t.indexOf("err")) {
                      const { err: n } = JSON.parse(t);
                      (1 === n
                        ? e(
                            storeModules.coreModule.loginError({
                              loginError: loginI18n.l.t("Microsoft login window closed."),
                            }),
                          )
                        : 1 !== n &&
                          e(
                            storeModules.coreModule.loginError({
                              loginError: loginI18n.l.t("Microsoft login error: %s.", n),
                            }),
                          ),
                        authStream && authStream.end(),
                        setAuthStream(void 0));
                    } else
                      (dispatch(storeModules.coreModule.loginError({ loginError: "" })),
                        void 0 === authStream
                          ? (dispatch(storeModules.coreModule.loginRequest()),
                            setAuthStream(
                              appUtils.BL.grpc.auth.Auth.microsoftAuth.stream({
                                auth_token: t,
                                fill_ip: !0,
                                source: "mwlauncher",
                              }),
                            ))
                          : (authStream && authStream.end(), setAuthStream(void 0)));
                  }),
                "undefined" !== typeof launcherApp &&
                  launcherApp.ipcBridge.receive("microsoft-new-oauth-flow-end-with-info", () => {
                    (dispatch(storeModules.coreModule.loginError({ loginError: "" })), authStream && authStream.end(), setAuthStream(void 0));
                  }),
                () => {
                  ("undefined" !== typeof launcherApp &&
                    launcherApp.ipcBridge.removeListeners("microsoft-new-oauth-flow-end"),
                    "undefined" !== typeof launcherApp &&
                      launcherApp.ipcBridge.removeListeners(
                        "microsoft-new-oauth-flow-end-with-info",
                      ));
                }
              );
            }, []),
            (0, react.useEffect)(() => {
              void 0 !== authStream &&
                (authStream.onData((n) => {
                  if ("NEED_2FA" !== n.error)
                    if ("NEED_BIRTHDATE" !== n.error)
                      "NEED_PARENT_EMAIL" !== n.error
                        ? "NEED_AFFILIATE_CODE" !== n.error
                          ? msAuthErrorMap.s[n.error]
                            ? dispatch(storeModules.coreModule.loginError({ loginError: msAuthErrorMap.s[n.error] }))
                            : n.error
                              ? dispatch(storeModules.coreModule.loginError({ loginError: n.error }))
                              : (n.jwt && n.account_info
                                  ? (launcherApp &&
                                      launcherApp.ipcBridge.invoke(
                                        "microsoft-new-oauth-flow-account-info",
                                        n.account_info,
                                      ),
                                    appUtils.jsonStorage.set("ms_jwt", n.jwt),
                                    appUtils.jsonStorage.set("jwt", ""),
                                    dispatch(storeModules.coreModule.loginError({ loginError: "" })),
                                    appUtils.BL.auth.authenticate("", n.jwt),
                                    window.electronMode &&
                                      window.electronAppOrUpdater &&
                                      "app" === window.electronAppOrUpdater &&
                                      launcherApp &&
                                      launcherApp.setJWT(n.jwt),
                                    n.permissions
                                      ? e(
                                          storeModules.coreModule.updatePermissions({
                                            permissions: n.permissions,
                                          }),
                                        )
                                      : appUtils.BL.grpc.auth.Auth.microsoftVerify({ jwt: n.jwt }).then(
                                          (t) => {
                                            t.payload.permissions &&
                                              e(
                                                storeModules.coreModule.updatePermissions({
                                                  permissions: t.payload.permissions,
                                                }),
                                              );
                                          },
                                        ))
                                  : dispatch(storeModules.coreModule.loginError({ loginError: msAuthErrorMap.s.FAILED_MS_INFO })),
                                n.username &&
                                  n.uuid &&
                                  (dispatch(storeModules.coreModule.setAuth({ username: n.username, uuid: n.uuid })),
                                  dispatch(storeModules.coreModule.loginSuccess()),
                                  dispatch(storeModules.coreModule.loginError({ loginError: "" })),
                                  appUtils.BL.grpc.mixpanel.MixpanelService.identifyUser({
                                    uuid: n.uuid,
                                    distinct_ids: [t],
                                  })))
                          : dispatch(storeModules.modalModule.showModal("ms-auth-affiliate-code-modal"))
                        : dispatch(storeModules.modalModule.showModal("ms-auth-parent-email-modal"));
                    else {
                      dispatch(storeModules.modalModule.showModal("ms-auth-birthdate-modal"));
                      const n = JSON.stringify({
                        path: "/login",
                        domain: "Launcher",
                        timestamp_web_event: Date.now(),
                        Screen_Width: window.innerWidth,
                        Screen_Height: window.innerHeight,
                        event_version: 2,
                      });
                      appUtils.BL.grpc.mixpanel.MixpanelService.sendWebEvent({
                        anonymous_id: t,
                        fill_ip: !0,
                        type: "REGISTER_METHOD_SELECT",
                        data: n,
                      });
                    }
                  else dispatch(storeModules.modalModule.showModal("ms-auth-two-factor-modal"));
                }),
                authStream.onError((n) => {
                  if ("NEED_2FA" !== n.error)
                    if ("NEED_CONFIRM" !== n.error)
                      if ("NEED_BIRTHDATE" !== n.error)
                        "NEED_PARENT_EMAIL" !== n.error
                          ? msAuthErrorMap.s[n.error]
                            ? (dispatch(storeModules.modalModule.hideModal()),
                              dispatch(storeModules.coreModule.loginError({ loginError: msAuthErrorMap.s[n.error] })),
                              authStream && authStream.end(),
                              setAuthStream(void 0))
                            : dispatch(storeModules.coreModule.loginError({ loginError: n.error }))
                          : dispatch(storeModules.modalModule.showModal("ms-auth-parent-email-modal"));
                      else {
                        dispatch(storeModules.modalModule.showModal("ms-auth-birthdate-modal"));
                        const n = JSON.stringify({
                          path: "/login",
                          domain: "Launcher",
                          timestamp_web_event: Date.now(),
                          Screen_Width: window.innerWidth,
                          Screen_Height: window.innerHeight,
                          event_version: 2,
                        });
                        appUtils.BL.grpc.mixpanel.MixpanelService.sendWebEvent({
                          anonymous_id: t,
                          fill_ip: !0,
                          type: "REGISTER_METHOD_SELECT",
                          data: n,
                        });
                      }
                    else dispatch(storeModules.modalModule.showModal("ms-auth-confirm-modal"));
                  else dispatch(storeModules.modalModule.showModal("ms-auth-two-factor-modal"));
                }));
            }, [authStream]),
            react.createElement(
              react.Fragment,
              null,
              react.createElement(
                ui.Block,
                { textAlign: "center" },
                react.createElement(
                  authButton.A,
                  {
                    rounded: !0,
                    fontSize: "xl",
                    fontWeight: "semibold",
                    theme: "blueLight",
                    color: "white",
                    px: "lg",
                    py: "md",
                    width: "100%",
                    type: "button",
                    onClick: (t) => {
                      (t.preventDefault(),
                        dispatch(storeModules.coreModule.loginError({ loginError: "" })),
                        dispatch(storeModules.coreModule.loginRequest()),
                        launcherApp &&
                          launcherApp.ipcBridge.invoke("microsoft-new-oauth-flow-start"));
                    },
                    disabled: n.requesting,
                    loading: n.requesting,
                    display: "flex",
                    alignItems: "center",
                    justifyContent: "center",
                  },
                  react.createElement(ui.Icon, {
                    name: "microsoft",
                    width: "24px",
                    height: "24px",
                    mr: "md",
                    css: "\n              rect {\n                fill: white;\n              }\n            ",
                  }),
                  loginI18n.l.t("Sign up / Login with Microsoft"),
                ),
              ),
              react.createElement(p.A, {
                stream: authStream,
                setStream: setAuthStream,
                setErrorMsg: (t) => {
                  dispatch(storeModules.coreModule.loginError({ loginError: t }));
                },
              }),
              react.createElement(h.A, {
                stream: authStream,
                setStream: setAuthStream,
                setErrorMsg: (t) => {
                  dispatch(storeModules.coreModule.loginError({ loginError: t }));
                },
              }),
              react.createElement(m.A, {
                stream: authStream,
                setStream: setAuthStream,
                setErrorMsg: (t) => {
                  dispatch(storeModules.coreModule.loginError({ loginError: t }));
                },
              }),
              react.createElement(f.A, {
                stream: authStream,
                setStream: setAuthStream,
                setErrorMsg: (t) => {
                  dispatch(storeModules.coreModule.loginError({ loginError: t }));
                },
              }),
            )
          );
        };
        resolve();
      } catch (v) {
        resolve(v);
      }
    });
  },
};
