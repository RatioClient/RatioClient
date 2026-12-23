/**
 * Recovery of module 34380 (main.a563641a.js) - formatted copy.
 * Version select (11006 F5): fetches the version list via
 * invokeLaunchAppMethod("getAvailableVersions"), gates on the isTester
 * selector, defaults to module 56492's "1.8.9".
 */
var webpackModule34380 = {
  34380: (e, t, n) => {
    "use strict";
    n.a(e, async (e, r) => {
      try {
        n.d(t, { A: () => g });
        var o = n(50016),
          a = n(77e3),
          i = n(51668),
          s = n(82998),
          l = n(35908),
          u = n(55799),
          c = n(26517),
          d = n.n(c),
          p = n(36916),
          h = n(38516),
          m = n(56492),
          f = e([p]);
        p = (f.then ? (await f)() : f)[0];
        const g = () => {
          let e = "";
          const [t, n] = (0, o.useState)([]),
            [r, c] = (0, o.useState)(!0),
            f = (0, i.useDispatch)(),
            g = (0, i.useSelector)(l.coreModule.isTester),
            v = (0, i.useSelector)(l.coreModule.isInsider),
            y = (0, i.useSelector)(p.QL),
            b = (0, i.useSelector)(p.HF);
          (0, o.useEffect)(() => {
            try {
              "undefined" !== typeof launcherApp &&
                launcherApp.invokeLaunchAppMethod("getAvailableVersions", (e) => {
                  var t;
                  const r = JSON.parse(e).versions;
                  f((0, p.Pg)(r));
                  const o =
                    null !== (t = u.jsonStorage.get("recently_used_versions")) && void 0 !== t
                      ? t
                      : {};
                  let a = !1;
                  if (!d()(o)) {
                    const e = r.map((e) => e.version);
                    (Object.keys(o).forEach((t) => {
                      e.includes(t) || "snapshots" === t || (delete o[t], (a = !0));
                    }),
                      a && u.jsonStorage.set("recently_used_versions", o));
                  }
                  let i = !1;
                  n(r);
                  const s = u.jsonStorage.get("mcVersion");
                  (r.forEach((e) => {
                    e.version.includes(s) && (i = !0);
                  }),
                    i || w({ value: m.j, label: m.j }),
                    c(!1));
                });
            } catch (e) {
              "undefined" !== typeof launcherApp &&
                launcherApp.logger.error("error getting client variable bounds from electron", e);
            }
          }, []);
          const w = (e) => {
              k(e.value);
            },
            k = (t) => {
              const n = "latest" === t;
              let r = t;
              (n && (r = e), f((0, p.Bn)(r, n)));
            };
          let C = o.createElement(
            s.Flex,
            {
              px: "md",
              py: "sm",
              alignItems: "center",
              css: "\n        border-radius: 8px;\n        background: #1c1c1c;\n        border: solid 1px rgba(255, 255, 255, 0.2);\n        height: 38px;\n      ",
            },
            o.createElement(s.Spinner, { minWidth: "15px", maxWidth: "15px", mr: "sm" }),
            o.createElement(
              s.Block,
              { colorDark: "white", fontWeight: "semibold", fontSize: "lg" },
              h.A.t("Loading..."),
            ),
          );
          if (!r) {
            const n = [];
            let r = "";
            (t.forEach((t) => {
              const { buildType: o, latest: a, displayName: i } = t,
                s = (e, t) => {
                  n.map((e) => e.value).includes(e) ||
                    (e.match(/^(1.7.10|1.14.4|1.15.2|1.16.4|1.20.2|1.20.6|1.19.2|1.20)$/)
                      ? n.push({
                          value: e,
                          label: h.A.t("{version}{/version} (legacy)", { version: () => t || e }),
                        })
                      : n.push({ value: e, label: t || e }));
                };
              (!g || ("TEST" !== o && "TEST3" !== o) || s(t.version, i),
                !v || ("INSIDER" !== o && "INSIDER3" !== o) || s(t.version, i),
                !t.version ||
                  ("PRODUCTION" !== o && "PRODUCTION3" !== o && "PRODUCTION4" !== o) ||
                  s(t.version, i),
                a &&
                  ((r = t.version), (e = t.version), t.version !== r && f((0, p.Kq)(t.version))));
            }),
              r &&
                n.unshift({
                  value: "latest",
                  label: h.A.t("latest ({version}{/version})", { version: () => r }),
                }));
            let i = b || m.j,
              l = b || m.j;
            (l.match(/^(1.7.10|1.14.4|1.15.2|1.16.4|1.20.2|1.20.6|1.19.2|1.20)$/) &&
              (l = h.A.t("{version}{/version} (legacy)", { version: () => l })),
              y &&
                ((i = "latest"),
                (l = h.A.t("latest ({version}{/version})", { version: () => r })),
                k(i)));
            const u = { value: i, label: l };
            C = o.createElement(a.Ay, {
              key: b,
              name: "versions",
              onChange: w,
              defaultValue: u,
              options: n,
              isClearable: !1,
              isLoading: !1,
              isRtl: !1,
              isSearchable: !1,
              isDisabled: !1,
              components: { IndicatorSeparator: () => null },
              maxMenuHeight: 145,
              minMenuHeight: 145,
              menuPlacement: "auto",
              styles: {
                container: (e) => ({ ...e, width: "100%" }),
                control: (e) => ({
                  ...e,
                  backgroundColor: "#1C1C1C",
                  border: "solid 1px rgba(255,255,255,0.2)",
                  boxShadow: "none",
                  cursor: "pointer",
                  borderRadius: 8,
                  minHeight: 8,
                  textAlign: "end",
                  fontWeight: "semibold",
                  transition: "0.2s background ease-in-out",
                  ":hover": {
                    backgroundColor: "#303030",
                    borderRadius: 8,
                    border: "solid 1px rgba(255,255,255,0.2)",
                  },
                }),
                menuList: (e) => ({ ...e, paddingRight: 7 }),
                menu: (e) => ({
                  ...e,
                  backgroundColor: s.v.newColors.dark.night,
                  color: "white",
                  zIndex: 999,
                  borderRadius: 8,
                  padding: "9px 7px",
                  border: "solid 1px rgba(255,255,255,0.2)",
                }),
                option: (e, t) => {
                  let { isSelected: n } = t;
                  return {
                    ...e,
                    backgroundColor: s.v.newColors.dark.night,
                    cursor: "pointer",
                    borderRadius: 12,
                    marginTop: 3,
                    padding: "2px 7px",
                    transition: `border ${s.v.transitions.duration} ease-in-out`,
                    border: n
                      ? `1px solid var(--launcher-accent-colour, ${s.v.newColors.dark.blue})`
                      : "1px solid transparent",
                    ":hover": {
                      border: "1px solid #FFFFFF80",
                      backgroundColor: s.v.newColors.dark.night,
                    },
                    ":active": { backgroundColor: s.v.newColors.dark.night },
                  };
                },
                dropdownIndicator: (e) => ({ ...e, opacity: 0.5, ":hover": { opacity: 0.5 } }),
                singleValue: (e) => ({ ...e, color: "rgba(255, 255, 255, 0.5)", borderRadius: 8 }),
              },
            });
          }
          return o.createElement(
            s.Flex,
            { alignItems: "center", justifyContent: "center", width: "100%" },
            !r &&
              o.createElement(
                s.Block,
                {
                  flexGrow: !0,
                  whiteSpace: "nowrap",
                  fontWeight: "semibold",
                  zIndex: "1",
                  css: "\n            pointer-events: none;\n            user-select: none;\n            color: rgba(255, 255, 255, 0.5);\n            position: relative;\n            width: 0px;\n            left: 15px;\n            font-size: 16px;\n            text-transform: uppercase;\n          ",
                },
                h.A.t("Version"),
              ),
            o.createElement(
              s.Block,
              { backgroundColorDark: "darknight", width: "100%", borderRadius: "4px" },
              C,
            ),
          );
        };
        r();
      } catch (g) {
        r(g);
      }
    });
  },
};
