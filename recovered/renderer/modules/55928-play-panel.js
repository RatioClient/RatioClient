/**
 * Recovery of module 55928 (main.a563641a.js) - formatted copy.
 * Play panel (11006 Nu): wires the launch orchestrator (63016), closeClient
 * (7643), presence selectors (81839) and the updater slice (69448); one of
 * the setAdditionalArgs call sites (memory/args from 44743 defaults).
 */
var webpackModule55928 = {
  55928: (e, t, n) => {
    "use strict";
    n.a(e, async (e, r) => {
      try {
        n.d(t, { A: () => k });
        var o = n(50016),
          a = n(51668),
          i = n(20381),
          s = n(82998),
          l = n(35908),
          u = n(55799),
          c = n(59569),
          d = n(38516),
          p = n(36916),
          h = n(63016),
          m = n(70785),
          f = n(81839),
          g = n(69448),
          v = n(44743),
          y = n(41362),
          b = n(7643),
          w = e([c, p, h, m, v, y, b]);
        [c, p, h, m, v, y, b] = w.then ? (await w)() : w;
        const k = () => {
          const [e, t] = (0, o.useState)(""),
            [n, r] = (0, o.useState)(""),
            [w, k] = (0, o.useState)(!1),
            C = (0, a.useSelector)(l.coreModule.getUuid),
            x = (0, a.useSelector)(f.h4),
            A = (0, a.useSelector)(f.XW),
            S = (0, a.useSelector)(g.hy),
            P = (0, a.useSelector)(g.b7),
            E = (0, a.useSelector)(g.WK),
            T = (0, a.useSelector)(p.HF),
            B = (0, a.useDispatch)(),
            j = () => {
              var e, t, n, r, o, a, i, s, c, d, p;
              if (!window.electronMode || "undefined" === typeof launcherApp)
                return B(l.modalModule.showModal("launch-client"));
              (B((0, f.nV)()), A && B((0, f.RC)(!1)));
              const m = u.jsonStorage.get("client_memory");
              (launcherApp.invokeLaunchAppMethod(
                "setAdditionalArgs",
                m ? `-Xmx${m}M` : "",
                null !== (e = u.jsonStorage.get("client_resolution_width")) && void 0 !== e
                  ? e
                  : v.J.width,
                null !== (t = u.jsonStorage.get("client_resolution_height")) && void 0 !== t
                  ? t
                  : v.J.height,
                null === (n = u.jsonStorage.get("client_show_servers")) || void 0 === n || n,
                null !== (r = u.jsonStorage.get("client_debug_mode")) && void 0 !== r && r,
                null === (o = u.jsonStorage.get("client_offline_mode")) || void 0 === o || o,
                null !== (a = u.jsonStorage.get("client_blc_log_retention")) && void 0 !== a
                  ? a
                  : "forever",
                null !== (i = u.jsonStorage.get("client_mc_log_retention")) && void 0 !== i
                  ? i
                  : "forever",
                null !== (s = u.jsonStorage.get("client_backup_java")) && void 0 !== s && s,
                null === (c = u.jsonStorage.get("client_show_blc_in_discord")) || void 0 === c || c,
                null === (d = u.jsonStorage.get("client_enable_garbage_collector")) ||
                  void 0 === d ||
                  d,
                1024 *
                  (null !== (p = u.jsonStorage.get("client_background_download_speed")) &&
                  void 0 !== p
                    ? p
                    : 100),
              ),
                (0, h.A)(C || "", T || "", O, ""),
                B(
                  l.mixpanelModule.mixpanelSendEvent(
                    "LAUNCHER_LAUNCH_GAME",
                    JSON.stringify({
                      domain: "Launcher",
                      timestamp_web_event: Date.now(),
                      Screen_Width: window.innerWidth,
                      Screen_Height: window.innerHeight,
                      launch_type: "standard launch",
                      $mcVersion: T,
                    }),
                  ),
                ));
            },
            O = (n, o) => {
              (t(n || e), r(o || ""));
            },
            M =
              x === f.$4.RUNNING
                ? w
                  ? d.A.t("Quit")
                  : d.A.t("Running")
                : x === f.$4.LAUNCHING
                  ? A
                    ? d.A.t("Cancelling")
                    : w
                      ? d.A.t("Cancel")
                      : d.A.t("Launching")
                  : x === f.$4.IDLE
                    ? d.A.t("Play")
                    : x === f.$4.PATCHING
                      ? w
                        ? d.A.t("Cancel")
                        : d.A.t("Patching")
                      : d.A.t("Loading");
          return o.createElement(
            s.Flex,
            { justifyContent: "center" },
            o.createElement(
              m.$n,
              {
                onClick: () => {
                  if (((x === f.$4.IDLE || A) && k(!1), x === f.$4.RUNNING)) return;
                  ((window.electronMode
                    ? !(
                        u.jsonStorage.get("seen_legacy_warning") ||
                        !T.match(/^(1.7.10|1.14.4|1.15.2|1.16.4|1.20.2|1.20.6|1.19.2|1.20)$/)
                      ) && (B(l.modalModule.showModal("legacy-version-warning-modal")), !0)
                    : (B(l.modalModule.showModal("legacy-version-warning-modal")), !0)) ||
                    x !== f.$4.IDLE ||
                    j(),
                    x !== f.$4.IDLE && S
                      ? B(l.modalModule.showModal("jar-patcher"))
                      : x !== f.$4.IDLE && P
                        ? B(l.modalModule.showModal("launch-message"))
                        : x !== f.$4.IDLE && E && B(l.modalModule.showModal("optifine-installer")));
                },
                minWidth: "100%",
                height: "65px",
                textTransform: "uppercase",
                borderRadius: "10px",
                fontWeight: "bold",
                transition: `background-color ${s.v.transitions.duration}, color ${s.v.transitions.duration}`,
                lineHeight: "37.92px",
                css: `\n          position: relative;\n          border: 2px solid rgba(255, 255, 255, 0.4);\n          font-size: 33px;\n          min-width: 345px;\n\n          background-color: ${x !== f.$4.IDLE ? s.v.newColors.dark.gray : `var(--launcher-accent-colour, ${s.v.newColors.dark.blue})`};\n\n          color: var(--launcher-accent-contrast-colour, white);\n\n          &:hover {\n            ${x !== f.$4.IDLE ? `\n                  background-color: ${s.v.newColors.dark.night};\n                  color: ${s.v.newColors.dark.white};\n                  transition: background-color ${s.v.transitions.duration}, color ${s.v.transitions.duration};\n                ` : `\n                  background-color: var(--launcher-accent-colour-lightened, #83DEFF);\n                  transition: background-color ${s.v.transitions.duration}, color ${s.v.transitions.duration};\n                `}\n          }\n        `,
              },
              x !== f.$4.IDLE &&
                !A &&
                o.createElement(
                  s.Block,
                  {
                    left: "300px",
                    top: "10px",
                    position: "absolute",
                    backgroundColor: "transparent",
                    width: "20px",
                    zIndex: "2",
                    transition: `transform ${s.v.transitions.duration} ease-in-out`,
                    onMouseEnter: () => k(!0),
                    onMouseLeave: () => k(!1),
                    onClick: () => (0, b.A)(),
                    css: "\n              &:hover {\n                transform: scale(1.1);\n              }\n            ",
                  },
                  o.createElement(s.Icon, {
                    name: "close",
                    width: "20px",
                    height: "20px",
                    fill: "white",
                  }),
                ),
              o.createElement(
                s.Block,
                { position: "relative", display: "inline-block" },
                M,
                x !== f.$4.IDLE &&
                  x !== f.$4.RUNNING &&
                  o.createElement(
                    s.Block,
                    {
                      left: "100%",
                      top: "50%",
                      transform: "translateY(-50%)",
                      ml: "sm",
                      position: "absolute",
                      backgroundColor: "transparent",
                    },
                    o.createElement(s.Spinner, null),
                  ),
              ),
            ),
            o.createElement(c.A, { launchHandler: j }),
            o.createElement(
              s.DarkModal,
              { name: "launch-client", maxWidth: s.v.breakpoints.xs, portalDomNode: (0, y.Tt)() },
              o.createElement(s.DarkModalTitle, null, d.A.t("Client Required")),
              o.createElement(
                s.DarkModalContent,
                { textAlign: "center" },
                o.createElement(
                  s.Alert,
                  { type: "warning", mb: "none" },
                  d.A.t("The Badlion Client is required to launch!"),
                ),
                o.createElement(
                  s.Block,
                  { p: "lg" },
                  o.createElement(
                    m.$n,
                    {
                      as: i.N_,
                      to: "https://client.badlion.net/download",
                      target: "_blank",
                      py: "md",
                      px: "lg",
                      theme: "blueLight",
                      rounded: !0,
                      fontWeight: "semibold",
                    },
                    d.A.t("Download Client"),
                  ),
                ),
              ),
            ),
            o.createElement(
              s.DarkModal,
              {
                name: "launch-message",
                maxWidth: s.v.breakpoints.md,
                xCss: "display: none;",
                portalDomNode: (0, y.Tt)(),
              },
              o.createElement(
                s.DarkModalTitle,
                null,
                d.A.t("Badlion Asset Update Available. Please wait..."),
              ),
              o.createElement(
                s.DarkModalContent,
                null,
                o.createElement(
                  s.Flex,
                  {
                    flexColumn: !0,
                    alignItems: "center",
                    justifyContent: "center",
                    color: "white",
                    pt: "lg",
                  },
                  o.createElement(
                    s.DarkLoader,
                    null,
                    o.createElement(s.P, { fontSize: "md" }, e),
                    n && o.createElement(s.P, { fontSize: "md" }, d.A.t("Download Speed: ") + n),
                  ),
                ),
              ),
            ),
            o.createElement(
              s.DarkModal,
              { name: "launch-error", maxWidth: s.v.containers.min, portalDomNode: (0, y.Tt)() },
              o.createElement(s.DarkModalTitle, null, d.A.t("Error")),
              o.createElement(
                s.DarkModalContent,
                null,
                o.createElement(
                  s.Alert,
                  { type: "warning" },
                  d.A.t("There was an error launching Minecraft."),
                ),
                o.createElement(s.Block, { textAlign: "center", p: "lg" }, e),
              ),
            ),
            o.createElement(
              s.DarkModal,
              {
                name: "optifine-installer",
                maxWidth: s.v.containers.min,
                noClose: !0,
                portalDomNode: (0, y.Tt)(),
              },
              o.createElement(s.DarkModalTitle, null, d.A.t("Installing Optifine")),
              o.createElement(
                s.DarkModalContent,
                null,
                o.createElement(
                  s.Flex,
                  {
                    flexColumn: !0,
                    alignItems: "center",
                    justifyContent: "center",
                    color: "white",
                    pt: "lg",
                  },
                  o.createElement(
                    s.DarkLoader,
                    {
                      height: "auto",
                      backgroundColor: "transparent",
                      lineProps: { backgroundColor: "white" },
                      color: "white",
                    },
                    o.createElement(s.P, { fontSize: "md" }, e),
                  ),
                ),
              ),
            ),
          );
        };
        r();
      } catch (k) {
        r(k);
      }
    });
  },
};
