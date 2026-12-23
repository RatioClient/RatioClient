/**
 * Recovery of module 4201 (main.a563641a.js) - formatted copy.
 * Launch-container status dropdown (click-outside handling, getDropdown
 * selector, 81839 background-patching selectors j9/A$/tU). One of the
 * isBLCLaunchedOnBoot-adjacent surfaces; its menu items drive the
 * jar-patcher and update modals.
 */
var webpackModule4201 = {
  4201: (e, t, n) => {
    "use strict";
    n.a(e, async (e, r) => {
      try {
        n.d(t, { A: () => g });
        var o = n(50016),
          a = n(82998),
          i = n(51668),
          s = n(35908),
          l = n(60494),
          u = n(69672),
          c = n(70282),
          d = n(40836),
          p = n(81839),
          h = n(32324),
          m = e([u, c, h]);
        function g() {
          const [e, t] = (0, o.useState)(!1),
            [n, r] = (0, o.useState)(!1),
            m = (0, o.useRef)(null),
            f = (0, o.useRef)(null),
            g = (0, i.useSelector)(s.dropdownModule.getDropdown),
            v = (0, i.useSelector)(p.j9),
            y = (0, i.useSelector)(p.A$),
            b = (0, i.useSelector)(p.tU),
            w = (e) => {
              var n;
              !m.current ||
                (null !== (n = f.current) && void 0 !== n && n.contains(e.target)) ||
                m.current.contains(e.target) ||
                t(!1);
            };
          return (
            (0, o.useEffect)(
              () => (
                document.addEventListener("click", w),
                () => {
                  document.removeEventListener("click", w);
                }
              ),
              [g],
            ),
            (0, o.useEffect)(() => {
              b && r(!!e);
            }, [b]),
            o.createElement(
              o.Fragment,
              null,
              o.createElement(
                a.MuiTooltip,
                { title: l.l.t("Minecraft Settings"), placement: "right" },
                o.createElement(
                  a.Flex,
                  {
                    className: "mc-settings-dropdown",
                    hocRef: f,
                    minWidth: "38px",
                    height: "38px",
                    border: "solid 1px rgba(255, 255, 255, 0.2)",
                    borderRadius: "8px",
                    justifyContent: "center",
                    alignItems: "center",
                    cursor: "pointer",
                    onClick: () => {
                      (e || n || r(!0), t(!e));
                    },
                    css: "\n            margin-left: 8px;\n            background: #1c1c1c;\n          ",
                  },
                  o.createElement(
                    o.Fragment,
                    null,
                    o.createElement(a.Icon, {
                      name: "settings",
                      width: "20px",
                      height: "20px",
                      fill: "white",
                    }),
                    !n &&
                      (b || v || y) &&
                      o.createElement(a.NewIcon, {
                        size: 10,
                        css: "\n                    bottom: 18px;\n                    left: 4px;\n                  ",
                      }),
                  ),
                ),
              ),
              o.createElement(
                a.Block,
                { position: "relative", display: e ? "block" : "none" },
                o.createElement(
                  a.Block,
                  {
                    hocRef: m,
                    position: "absolute",
                    css: "\n            z-index: 16;\n            top: 45px;\n            left: -345px;\n            width: 345px;\n            padding: 20px;\n            background: #1c1c1c;\n            border: 1px solid #ffffff33;\n            border-radius: 8px;\n          ",
                  },
                  o.createElement(
                    a.Flex,
                    null,
                    o.createElement(
                      a.Flex,
                      { alignItems: "center", justifyContent: "center", width: "100%" },
                      o.createElement(
                        a.Block,
                        {
                          flexGrow: !0,
                          whiteSpace: "nowrap",
                          fontWeight: "semibold",
                          color: "white",
                          mr: "lg",
                          minWidth: "35%",
                          maxWidth: "35%",
                          css: "font-size: 16px;",
                        },
                        l.l.t("MC Account:"),
                      ),
                      o.createElement(u.A, null),
                    ),
                  ),
                  o.createElement(
                    a.Flex,
                    { mt: "lg", justifyContent: "space-between", alignItems: "center" },
                    o.createElement(a.Block, { width: "42%" }, o.createElement(c.A, null)),
                    o.createElement(a.Block, { width: "42%" }, o.createElement(d.A, null)),
                  ),
                  o.createElement(h.A, null),
                ),
              ),
            )
          );
        }
        (([u, c, h] = m.then ? (await m)() : m), r());
      } catch (f) {
        r(f);
      }
    });
  },
};
