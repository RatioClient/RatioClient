/**
 * Recovery of module 71039 (main.a563641a.js) - formatted copy.
 * Jar-patcher modal (DarkModal name "jar-patcher", offset 1766494 for the
 * premium banner video): "Update Available" title, Minecraft Version line,
 * the hideJarPatcherModal checkbox (client_hide_jar_patching) and the
 * store.badlion.net premium link with the JarPatcher utm parameters.
 */
var webpackModule71039 = {
  71039: (e, t, n) => {
    "use strict";
    n.a(e, async (e, r) => {
      try {
        n.d(t, { A: () => x });
        var o = n(50016),
          a = n(51668),
          i = n(55799),
          s = n(82998),
          l = n(35908),
          u = n(7985),
          c = n.n(u),
          d = n(70785),
          p = n(38516),
          h = n(63169),
          m = n(12272),
          f = n(14862),
          g = n(97582),
          v = n(62186),
          y = n(36916),
          b = n(7643),
          w = n(81839),
          k = e([d, v, y, b]);
        [d, v, y, b] = k.then ? (await k)() : k;
        const C = [h, m, f, g],
          x = () => {
            const e = (0, a.useSelector)(y.HF),
              t = (0, a.useSelector)(l.coreModule.isInsider),
              n = (0, a.useSelector)(l.coreModule.isPremiumPlus),
              r = (0, a.useSelector)(w.XW),
              u = (0, o.useRef)();
            (0, o.useEffect)(() => {
              u.current && (u.current.checked = i.jsonStorage.get("client_hide_jar_patching"));
            }, []);
            const h = (0, o.useCallback)(() => {
                const e = u.current;
                e && (e.select(), i.jsonStorage.set("client_hide_jar_patching", e.checked));
              }, [u]),
              m = () =>
                o.createElement(
                  s.Block,
                  {
                    width: "708px",
                    maxWidth: "100%",
                    height: "200px",
                    position: "relative",
                    css: "\n        &:before {\n          content: '';\n          position: absolute;\n          background: rgba(0, 0, 0, 0.25);\n          top: 0;\n          right: 0;\n          bottom: 0;\n          left: 0;\n          border-radius: 8px;\n        }\n      ",
                  },
                  o.createElement(
                    s.Flex,
                    {
                      position: "absolute",
                      top: "0px",
                      left: t && !n ? "0px" : "10px",
                      zIndex: "1",
                      flexColumn: !0,
                    },
                    o.createElement(s.Icon, {
                      name: t && !n ? "premiumWithText" : "premiumPlusWithText",
                      width: "150px",
                    }),
                    !t &&
                      o.createElement(
                        s.Button,
                        {
                          theme: "blueLight",
                          fontWeight: "bold",
                          rounded: !0,
                          mx: "md",
                          css: "\n              padding: 8px 12px;\n              font-weight: bold;\n              font-size: 14px;\n            ",
                        },
                        p.A.t("Upgrade Now"),
                      ),
                  ),
                  o.createElement("video", {
                    muted: !0,
                    loop: !0,
                    autoPlay: !0,
                    style: {
                      width: "708px",
                      height: "200px",
                      borderRadius: 8,
                      border: "1px solid rgba(255, 255, 255, 0.2)",
                      objectFit: "cover",
                      objectPosition: "top",
                    },
                    src: C[c()(0, C.length - 1)],
                  }),
                );
            let f;
            return (
              (f = t
                ? o.createElement(m, null)
                : o.createElement(
                    d.N_,
                    {
                      to: "https://store.badlion.net/category/premium?utm_campaign=JarPatcher&utm_medium=launcher&utm_source=Patching-popup",
                      target: "_blank",
                      textDecoration: "none",
                    },
                    o.createElement(m, null),
                  )),
              o.createElement(
                s.DarkModal,
                { name: "jar-patcher", maxWidth: s.v.breakpoints.md },
                o.createElement(s.DarkModalTitle, null, p.A.t("Update Available")),
                o.createElement(
                  s.DarkModalContent,
                  { overflow: "hidden", css: "\n          background: var(--gray-3);\n        " },
                  o.createElement(
                    s.Block,
                    { backgroundColorDark: "darknight", width: "100%", p: "md" },
                    f,
                    o.createElement(
                      s.Flex,
                      { px: "md", mt: "md", fontSize: "md", alignItems: "center" },
                      o.createElement(
                        s.Block,
                        { mr: "sm", mt: "sm" },
                        o.createElement(s.Icon, { name: "jarPatcherIcon", width: "30px" }),
                      ),
                      o.createElement(
                        s.Block,
                        { flexGrow: !0 },
                        o.createElement(s.Block, null, p.A.t("Minecraft Version"), ": ", e),
                      ),
                      o.createElement(
                        s.Flex,
                        { alignItems: "center" },
                        o.createElement(s.Checkbox, {
                          name: "hideJarPatcherModal",
                          onClick: h,
                          hocRef: (e) => {
                            u.current = e;
                          },
                          css: "\n                  width: 20px;\n                  height: 20px;\n                  margin-top: 0px !important;\n                ",
                        }),
                        o.createElement(
                          s.Label,
                          {
                            htmlFor: "hideJarPatcherModal",
                            fontWeight: "normal",
                            color: "white",
                            fontSize: "md",
                            cursor: "pointer",
                            css: "\n                  padding-left: 8px;\n                ",
                          },
                          p.A.t("Hide this window when patching"),
                        ),
                        o.createElement(
                          s.Button,
                          {
                            theme: "red",
                            borderRadius: "8px",
                            ml: "lg",
                            px: "lg",
                            py: "md",
                            onClick: () => (0, b.A)(),
                            disabled: r,
                          },
                          r ? p.A.t("Patching...") : p.A.t("Cancel Launch"),
                        ),
                      ),
                    ),
                  ),
                  o.createElement(v.A, null),
                ),
              )
            );
          };
        r();
      } catch (C) {
        r(C);
      }
    });
  },
};
