/**
 * Recovery of module 17685 (main.a563641a.js) - frameless-window title bar.
 * Three window buttons wired to whitelisted IPC channels; in the chat window
 * (detected through window.electronIsChatWindow) close/minimize are rerouted to
 * hide-chat-window / minimize-chat-window, and the resize button is omitted.
 * Evidence: channel strings titlebar-minimize/titlebar-close/titlebar-resize and
 * the chat-window variants from the preload whitelist.
 */
var webpackModule17685 = {
    17685: (e, t, n) => {
    "use strict";
    n.a(e, async (e, r) => {
      try {
        n.d(t, { A: () => TitleBar });
        var react = n(50016),
          ui = n(82998),
          buttons = n(70785),
          asyncImport = e([buttons]);
        buttons = (asyncImport.then ? (await asyncImport)() : asyncImport)[0];
        const invokeChannel = (channel) => {
            launcherApp && launcherApp.ipcBridge.invoke(channel);
          },
          TitleBarButton = (props) => {
            let { background: t, name: n, event: r } = props;
            return react.createElement(
              buttons.$n,
              {
                color: "white",
                id: n,
                py: "sm",
                px: "md",
                fontWeight: "bold",
                transition: "background-color 0.2s ease",
                onClick: () => invokeChannel(r),
                css: `\n      float: right;\n\n      &:hover {\n        background-color: ${t};\n        transition: background-color 0.2s ease;\n      }\n    `,
              },
              react.createElement(ui.Icon, { name: n, width: "10px", fill: "white" }),
            );
          },
          TitleBar = () => {
            var e;
            const isChatWindow =
              "undefined" !==
              typeof (null === (e = window) || void 0 === e ? void 0 : e.electronIsChatWindow);
            return react.createElement(
              ui.Block,
              {
                position: "fixed",
                top: "0",
                left: "0",
                zIndex: "999",
                width: "100%",
                overflow: "hidden",
                id: "titleBar",
                css: "\n        background-color: #161616;\n      ",
              },
              react.createElement(TitleBarButton, {
                background: ui.v.newColors.dark.red,
                name: "titleBarClose",
                event: isChatWindow ? "hide-chat-window" : "titlebar-close",
              }),
              !isChatWindow &&
                react.createElement(TitleBarButton, {
                  background: ui.v.newColors.dark.darkgray,
                  name: "titleBarResize",
                  event: "titlebar-resize",
                }),
              react.createElement(TitleBarButton, {
                background: ui.v.newColors.dark.darkgray,
                name: "titleBarMinimize",
                event: isChatWindow ? "minimize-chat-window" : "titlebar-minimize",
              }),
            );
          };
        r();
      } catch (l) {
        r(l);
      }
    });
  },
};
