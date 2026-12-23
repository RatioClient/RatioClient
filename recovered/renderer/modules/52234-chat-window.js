/**
 * Recovery of module 52234 (main.a563641a.js) - chat window root component.
 * Two-panel chat layout with a draggable divider (25-50% clamp, debounced
 * persistence into jsonStorage key chat_window_left_panel_width, default 30),
 * consumes ipcBridge.receive("chat-window-set-view"), loads OS info through
 * invokeLaunchAppMethod("getOperatingSystemInfo") and renders the title bar
 * (17685) plus the chat frame (59160) and message list (48373). osFlag is the
 * selector f.oQ (module 80344) that tightens title-bar padding on macOS-style
 * chrome. Accent colour applies only for insiders (isInsider + s0 selector).
 */
var webpackModule52234 = {
    52234: (e, t, n) => {
    "use strict";
    n.a(e, async (e, resolve) => {
      try {
        n.d(t, { A: () => ChatWindow });
        var react = n(50016),
          reactRedux = n(51668),
          debounce = n(53617),
          debounceDefault = n.n(debounce),
          loginI18n = n(60494),
          ui = n(82998),
          appUtils = n(55799),
          storeModules = n(35908),
          insiderSelectors = n(40321),
          chatViewSlice = n(16330),
          chatFrame = n(59160),
          chatSettingsSlice = n(80344),
          accentSelectors = n(32009),
          chatWindowManager = n(82318),
          titleBar = n(17685),
          chatMessagesList = n(48373),
          toastManager = n(13823),
          useChatSettings = n(9209),
          C = (n(30337), n(22598)),
          asyncImports = (n(65361), n(57625), e([chatFrame, titleBar, C]));
        [chatFrame, titleBar, C] = asyncImports.then ? (await asyncImports)() : asyncImports;
        const S = 30;
        function ChatWindow() {
          const dispatch = (0, reactRedux.useDispatch)(),
            receiveRef = (0, react.useRef)(),
            dividerRef = (0, react.useRef)(),
            r = (0, reactRedux.useSelector)(storeModules.coreModule.getUuid),
            osFlag = (0, reactRedux.useSelector)(chatSettingsSlice.oQ),
            C = (0, reactRedux.useSelector)(insiderSelectors.isInsider),
            accentColour = (0, reactRedux.useSelector)(accentSelectors.s0),
            viewingThreadId = (0, reactRedux.useSelector)(chatViewSlice.getViewingChatThreadId),
            P = (0, ui.useWindowSize)(),
            storedPanelWidth = appUtils.jsonStorage.get("chat_window_left_panel_width"),
            [isResizing, setIsResizing] = (0, react.useState)(!1),
            [leftPanelWidth, setLeftPanelWidth] = (0, react.useState)(null !== E && void 0 !== E ? E : S),
            [rightPanelWidth, setRightPanelWidth] = (0, react.useState)(100 - (null !== E && void 0 !== E ? E : S));
          ((0, useChatSettings.A)(),
            (0, react.useEffect)(
              () => (
                launcherApp.invokeLaunchAppMethod("getOperatingSystemInfo").then((t) => {
                  dispatch((0, chatSettingsSlice.zu)(t));
                }),
                (receiveRef.current = launcherApp.ipcBridge.receive("chat-window-set-view", (t) => {
                  dispatch((0, chatViewSlice.setViewActiveSection)(t));
                })),
                () => {
                  receiveRef.current &&
                    launcherApp.ipcBridge.removeListener("chat-window-set-view", receiveRef.current);
                }
              ),
              [],
            ),
            (0, react.useEffect)(() => {
              null !== P &&
                void 0 !== P &&
                P.width &&
                (P.width < parseInt(ui.v.breakpoints.md, 10)
                  ? setLeftPanelWidth(100)
                  : setLeftPanelWidth(null !== E && void 0 !== E ? E : S));
            }, [P]),
            (0, react.useEffect)(() => {
              dispatch((0, chatViewSlice.setViewActiveSection)({ section: "CHAT_MESSAGES_LIST" }));
            }, [r]));
          const onDividerMouseMove = (e) => {
              if (!dividerRef.current || isResizing) return;
              const { clientX: t } = e;
              let percent = (100 * (t - dividerRef.current.getBoundingClientRect().x)) / dividerRef.current.clientWidth;
              (percent < 25 && (percent = 25), percent > 50 && (percent = 50), setLeftPanelWidth(percent), setRightPanelWidth(100 - percent), persistPanelWidth(percent));
            },
            L = () => {
              T && B(!1);
            },
            persistPanelWidth = debounceDefault()((e) => {
              appUtils.jsonStorage.set("chat_window_left_panel_width", e);
            }, 200);
          return (
            (0, react.useEffect)(
              () => (
                document.addEventListener("mouseup", L),
                document.addEventListener("mousemove", R),
                () => {
                  (document.removeEventListener("mouseup", onMouseUp),
                    document.removeEventListener("mousemove", onDividerMouseMove));
                }
              ),
              [isResizing, dividerRef],
            ),
            (0, chatWindowManager.A)({
              rightDrawerExpanded: !0,
              onNavigateToChatThread: (t) => {
                dispatch(
                  (0, chatViewSlice.setViewActiveSection)({
                    section: "CHAT_CONVERSATION",
                    viewingChatThreadId: t,
                  }),
                );
              },
            }),
            react.createElement(
              ui.LauncherAccentColourProvider,
              { customAccentColour: C ? accentColour : "" },
              react.createElement(
                chatFrame.A,
                null,
                react.createElement(
                  ui.Flex,
                  { flexColumn: !0, overflow: "hidden", height: "100vh" },
                  window.electronMode &&
                    (debounce
                      ? react.createElement(ui.Block, {
                          minHeight: "22px",
                          backgroundColorDark: "darknight",
                          id: "titleBar",
                        })
                      : react.createElement(titleBar.A, null)),
                  react.createElement(
                    ui.Flex,
                    {
                      hocRef: (e) => {
                        n.current = e;
                      },
                      flex: "1",
                      overflow: "hidden",
                      position: "relative",
                      css: `\n              background-color: #111;\n              .left-panel-container,\n              .right-panel-container {\n                display: flex;\n                overflow: hidden;\n              }\n              .left-panel-container {\n                padding: ${osFlag ? "15px" : "35px"} 2px 2px 2px;\n                border-right: rgba(255, 255, 255, 0.1) 1px solid;\n              }\n              .right-panel-container {\n                padding: ${osFlag ? "15px" : "35px"} 10px 10px 10px;\n              }\n              .divider {\n                transition: background-color 0.2s ease-in-out;\n                position: absolute;\n                margin-left: -2px;\n                width: 4px;\n                height: 100%;\n                cursor: col-resize;\n                &:hover {\n                  background-color: var(\n                    --launcher-accent-colour,\n                    ${ui.v.newColors.dark.blue}\n                  );\n                }\n              }\n              @media (max-width: ${ui.v.breakpoints.md}) {\n                .divider,\n                .right-panel-container {\n                  display: none;\n                }\n              }\n            `,
                    },
                    react.createElement(
                      "div",
                      { className: "left-panel-container", style: { width: `${leftPanelWidth}%` } },
                      react.createElement(chatMessagesList.A, null),
                    ),
                    react.createElement("div", {
                      className: "divider",
                      onMouseDown: () => {
                        B(!0);
                      },
                      style: { left: `${leftPanelWidth}%` },
                    }),
                    react.createElement(
                      "div",
                      { className: "right-panel-container", style: { width: `${rightPanelWidth}%` } },
                      viewingThreadId
                        ? react.createElement(ui.ChatConversation, null)
                        : react.createElement(
                            ui.P,
                            {
                              css: "\n                    align-self: center;\n                    text-align: center;\n                    margin: 0 auto;\n                  ",
                            },
                            loginI18n.l.t("Select a friend to start a conversation."),
                          ),
                    ),
                  ),
                  react.createElement(toastManager.A, { position: "top-right" }),
                ),
              ),
            )
          );
        }
        resolve();
      } catch (A) {
        resolve(A);
      }
    });
  },
};
