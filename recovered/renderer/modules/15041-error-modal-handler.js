/**
 * Recovery of module 15041 (main.a563641a.js) - error modal family (redux-connected).
 * Renders the modal set error-modal-handler-dialog-box, -error-box (with Submit
 * Bug Report -> module 70402 submitLogs), -error-box-no-bug-report,
 * -error-modal-restart, -error-modal-handler-jar-update (the jar-update failure
 * modal: title "Updater", no close, Restart Now -> launcherApp.restart()),
 * -error-modal-handler-yes-no-dialog and submitting-logs. State comes from the
 * errorModalHandler slice (35908 storeModules.errorModalHandler).
 */
var webpackModule15041 = {
    15041: (e, t, n) => {
    "use strict";
    n.a(e, async (e, r) => {
      try {
        n.d(t, { A: () => ErrorModalHandler });
        var react = n(50016),
          reactRedux = n(51668),
          ui = n(82998),
          storeModules = n(35908),
          i18n = n(38516),
          submitLogs = n(70402),
          asyncImport = e([submitLogs]);
        submitLogs = (asyncImport.then ? (await asyncImport)() : asyncImport)[0];
        const { hideModal: hideModal } = storeModules.modalModule,
          ErrorModalHandlerView = (props) => {
            let { hideModal: t, responseMessage: n, yesNoDialog: r } = props;
            const [submittingLogs, setSubmittingLogs] = (0, react.useState)(!1);
            return react.createElement(
              ui.Block,
              null,
              react.createElement(
                ui.DarkModal,
                { name: "error-modal-handler-dialog-box", maxWidth: ui.v.containers.min },
                react.createElement(ui.DarkModalTitle, null, i18n.A.t("Warning")),
                react.createElement(
                  ui.DarkModalContent,
                  { ErrorModalHandlerView: "lg" },
                  react.createElement(
                    ui.Flex,
                    { flexColumn: !0, alignItems: "center" },
                    react.createElement(ui.Alert, { type: "error", mb: "md", rounded: !0 }, n),
                    react.createElement(
                      ui.Button,
                      {
                        theme: "blueLight",
                        px: "lg",
                        py: "md",
                        rounded: !0,
                        fontWeight: "semibold",
                        onClick: () => t("error-modal-handler-dialog-box"),
                      },
                      i18n.A.t("Understood"),
                    ),
                  ),
                ),
              ),
              react.createElement(
                ui.DarkModal,
                { name: "error-modal-handler-error-box", maxWidth: ui.v.containers.min },
                react.createElement(ui.DarkModalTitle, null, i18n.A.t("Error")),
                react.createElement(
                  ui.DarkModalContent,
                  { ErrorModalHandlerView: "lg" },
                  react.createElement(
                    ui.Flex,
                    { flexColumn: !0, alignItems: "center" },
                    react.createElement(ui.Alert, { type: "error", mb: "md", rounded: !0 }, n),
                    react.createElement(
                      ui.Button,
                      {
                        color: "white",
                        px: "lg",
                        py: "md",
                        fontWeight: "semibold",
                        css: `\n                border-radius: 8px;\n                background: var(\n                  --launcher-accent-colour,\n                  ${ui.v.newColors.dark.blue}\n                );\n                color: var(\n                  --launcher-accent-contrast-colour,\n                  ${ui.v.newColors.dark.white}\n                );\n\n                &:hover {\n                  background: var(\n                    --launcher-accent-colour-lightened,\n                    #83deff\n                  ) !important;\n                  color: ${ui.v.newColors.dark.white};\n                }\n              `,
                        onClick: (e) => {
                          (e.preventDefault(), (0, submitLogs.A)(null));
                        },
                      },
                      i18n.A.t("Submit Bug Report"),
                    ),
                  ),
                ),
              ),
              react.createElement(
                ui.DarkModal,
                {
                  name: "error-modal-handler-error-box-no-bug-report",
                  maxWidth: ui.v.containers.min,
                },
                react.createElement(ui.DarkModalTitle, null, i18n.A.t("Error")),
                react.createElement(
                  ui.DarkModalContent,
                  { ErrorModalHandlerView: "lg" },
                  react.createElement(
                    ui.Flex,
                    { flexColumn: !0, alignItems: "center" },
                    react.createElement(ui.Alert, { type: "error", mb: "md", rounded: !0 }, n),
                    react.createElement(
                      ui.Button,
                      {
                        theme: "blueLight",
                        px: "lg",
                        py: "md",
                        rounded: !0,
                        fontWeight: "semibold",
                        onClick: () => t("error-modal-handler-error-box-no-bug-report"),
                      },
                      i18n.A.t("Understood"),
                    ),
                  ),
                ),
              ),
              react.createElement(
                ui.DarkModal,
                { name: "error-modal-restart", noClose: !0, maxWidth: ui.v.containers.min },
                react.createElement(ui.DarkModalTitle, null, i18n.A.t("Restart Required")),
                react.createElement(
                  ui.DarkModalContent,
                  { ErrorModalHandlerView: "lg" },
                  react.createElement(
                    ui.Flex,
                    { flexColumn: !0, alignItems: "center" },
                    react.createElement(ui.Alert, { type: "error", mb: "md", rounded: !0 }, n),
                    react.createElement(
                      ui.Button,
                      {
                        theme: "blueLight",
                        px: "lg",
                        py: "md",
                        rounded: !0,
                        fontWeight: "semibold",
                        onClick: () => launcherApp.restart(),
                      },
                      i18n.A.t("Restart Now"),
                    ),
                  ),
                ),
              ),
              react.createElement(
                ui.DarkModal,
                {
                  name: "error-modal-handler-jar-update",
                  noClose: !0,
                  maxWidth: ui.v.containers.min,
                },
                react.createElement(ui.DarkModalTitle, null, i18n.A.t("Updater")),
                react.createElement(
                  ui.DarkModalContent,
                  { ErrorModalHandlerView: "lg" },
                  react.createElement(
                    ui.Flex,
                    { flexColumn: !0, alignItems: "center" },
                    react.createElement(ui.Alert, { type: "error", mb: "md", rounded: !0 }, n),
                    react.createElement(
                      ui.Button,
                      {
                        theme: "blueLight",
                        px: "lg",
                        py: "md",
                        rounded: !0,
                        fontWeight: "semibold",
                        onClick: () => launcherApp.restart(),
                      },
                      i18n.A.t("Restart Now"),
                    ),
                  ),
                ),
              ),
              react.createElement(
                ui.DarkModal,
                {
                  name: "error-modal-handler-yes-no-dialog",
                  noClose: !0,
                  maxWidth: ui.v.breakpoints.sm,
                },
                react.createElement(ui.DarkModalTitle, null, r.heading),
                react.createElement(
                  ui.DarkModalContent,
                  { ErrorModalHandlerView: "lg" },
                  react.createElement(
                    ui.Flex,
                    { flexColumn: !0, alignItems: "center" },
                    react.createElement(ui.Text, { mb: "md" }, r.content),
                    react.createElement(
                      ui.Flex,
                      { alignItems: "center" },
                      react.createElement(
                        ui.Button,
                        {
                          theme: "blueLight",
                          px: "lg",
                          py: "md",
                          mr: "sm",
                          rounded: !0,
                          fontWeight: "semibold",
                          onClick: r.yesCallback,
                        },
                        i18n.A.t("Yes"),
                        r.yesCallbackLoading && "...",
                      ),
                      react.createElement(
                        ui.Button,
                        {
                          theme: "charcoal",
                          px: "lg",
                          py: "md",
                          ml: "sm",
                          rounded: !0,
                          fontWeight: "semibold",
                          onClick: r.noCallback,
                        },
                        i18n.A.t("No"),
                        r.noCallbackLoading && "...",
                      ),
                    ),
                  ),
                ),
              ),
              react.createElement(
                ui.DarkModal,
                { name: "submitting-logs", maxWidth: ui.v.breakpoints.sm },
                react.createElement(
                  ui.DarkModalTitle,
                  null,
                  submittingLogs ? i18n.A.t("Submitting Logs") : i18n.A.t("Submit Logs?"),
                ),
                react.createElement(
                  ui.DarkModalContent,
                  null,
                  react.createElement(
                    ui.Flex,
                    {
                      flexColumn: !0,
                      alignItems: "center",
                      justifyContent: "center",
                      color: "white",
                      pt: "lg",
                    },
                    submittingLogs
                      ? react.createElement(
                          ui.DarkLoader,
                          null,
                          react.createElement(
                            ui.P,
                            { fontSize: "md" },
                            i18n.A.t(
                              "Submitting logs to Badlion servers... this may take a few minutes. Please be patient.",
                            ),
                          ),
                        )
                      : react.createElement(
                          ui.Flex,
                          { gap: "20px", justifyContent: "flex-end", mb: "lg" },
                          react.createElement(
                            ui.Button,
                            {
                              onClick: () => t("submitting-logs"),
                              theme: "brownishGray",
                              fontWeight: "bold",
                              fontSize: "lg",
                              css: "\n                    padding: 0px 40px;\n                    border-radius: 8px;\n                  ",
                            },
                            i18n.A.t("Cancel"),
                          ),
                          react.createElement(
                            ui.Button,
                            {
                              px: "lg",
                              py: "md",
                              fontWeight: "semibold",
                              css: `\n                    border-radius: 8px;\n                    background: var(\n                      --launcher-accent-colour,\n                      ${ui.v.newColors.dark.blue}\n                    );\n                    color: var(\n                      --launcher-accent-contrast-colour,\n                      ${ui.v.newColors.dark.white}\n                    );\n\n                    &:hover {\n                      background: var(\n                        --launcher-accent-colour-lightened,\n                        #83deff\n                      ) !important;\n                      color: ${ui.v.newColors.dark.white};\n                    }\n                  `,
                              onClick: (e) => {
                                (e.preventDefault(),
                                  setSubmittingLogs(!0),
                                  (0, submitLogs.A)(() => {
                                    (t("submitting-logs"), setSubmittingLogs(!1));
                                  }));
                              },
                            },
                            i18n.A.t("Submit Bug Report"),
                          ),
                        ),
                  ),
                ),
              ),
            );
          },
          mapStateToProps = (e) => ({ responseMessage: e.errorModalHandler, yesNoDialog: e.yesNoDialog }),
          mapDispatchToProps = { hideModal: hideModal },
          ErrorModalHandler = (0, reactRedux.connect)(mapStateToProps, mapDispatchToProps)(ErrorModalHandlerView);
        r();
      } catch (hideModal) {
        r(hideModal);
      }
    });
  },
};
