/**
 * Recovery of module 10194 (main.a563641a.js) - formatted copy.
 * Launcher banner and play-section shell. Exports A (the component) and Q
 * (numeric BLC version enum {BLC2:2, BLC3:3, BLC4:4}). The banner <video>
 * elements are constructed here (offsets 1831105 fallback pair, 1833205
 * carousel map) with the launcher_play_animation display toggling, the
 * window-focus/minecraft_start/minecraft_stop receive pair, the RUNNING
 * persist effect and the minecraft-running-modal toggle gate. Reconstructed
 * as plain DOM in reconstructed/renderer/src/banner.js.
 */
var webpackModule10194 = {
  10194: (e, t, n) => {
    "use strict";
    n.a(e, async (e, r) => {
      try {
        n.d(t, { A: () => E, Q: () => S });
        var o = n(50016),
          a = n(51668),
          i = n(82998),
          s = n(35908),
          l = n(55799),
          u = n(60494),
          c = n(53863),
          d = n.n(c),
          p = n(84393),
          h = n(11006),
          m = n(70785),
          f = n(57141),
          g = n(5709),
          v = n(16776),
          y = n(42702),
          b = n(90064),
          w = n(81839),
          k = n(4201),
          C = n(92451),
          x = n(92593),
          A = e([h, m, k]);
        [h, m, k] = A.then ? (await A)() : A;
        let S = (function (e) {
          return (
            (e[(e.BLC2 = 2)] = "BLC2"),
            (e[(e.BLC3 = 3)] = "BLC3"),
            (e[(e.BLC4 = 4)] = "BLC4"),
            e
          );
        })({});
        const P = 240,
          E = () => {
            var e, t, n;
            const r = (0, o.useRef)(null),
              A = (0, o.useRef)([]),
              E = (0, o.useRef)(null),
              T = (0, o.useRef)(),
              B = (0, o.useRef)(),
              j = (0, o.useRef)(),
              [O, M] = (0, o.useState)(!l.jsonStorage.get("launcher_play_animation")),
              [I, R] = (0, o.useState)(l.jsonStorage.get("launcher_play_animation")),
              [L, D] = (0, o.useState)(0),
              [_, N] = (0, o.useState)(!1),
              [z, U] = (0, o.useState)("ltr"),
              F = (0, a.useDispatch)(),
              H = (0, a.useSelector)(f.cd),
              V = (0, a.useSelector)(w.h4),
              W = (0, a.useSelector)(s.coreModule.isSocial);
            (0, o.useEffect)(
              () => (
                window.electronMode &&
                  (l.jsonStorage.set("blc3", !1), l.jsonStorage.set("blcVersion", S.BLC4)),
                H.active_banners && H.active_banners.length > 0 && q(),
                I && V !== w.$4.RUNNING && X(),
                "undefined" !== typeof launcherApp &&
                  ((T.current = launcherApp.ipcBridge.receive("window-focus", (e) => {
                    I &&
                      V !== w.$4.RUNNING &&
                      ("lost-focus" === e ? (G(), M(!0)) : "gain-focus" === e && (X(), M(!1)));
                  })),
                  (B.current = launcherApp.ipcBridge.receive("minecraft_start", () => {
                    G();
                  })),
                  (j.current = launcherApp.ipcBridge.receive("minecraft_stop", () => {
                    I && X();
                  }))),
                () => {
                  (T.current && launcherApp.ipcBridge.removeListener("window-focus", T.current),
                    B.current && launcherApp.ipcBridge.removeListener("minecraft_start", B.current),
                    j.current && launcherApp.ipcBridge.removeListener("minecraft_stop", j.current));
                }
              ),
              [],
            );
            const q = () => {
              const { active_banners: e } = H;
              A.current = e.map(() => (0, o.createRef)());
            };
            ((0, o.useEffect)(() => {
              !_ && H.active_banners && H.active_banners.length > 0 && (q(), N(!0), Z({ item: 0 }));
            }, [H.active_banners]),
              (0, o.useEffect)(() => {
                V === w.$4.RUNNING &&
                  (R(!1), M(!0), G(), l.jsonStorage.set("launcher_play_animation", !1));
              }, [V]));
            const Y = () => H.active_banners[L],
              X = () => {
                var e, t, n;
                0 === H.active_banners.length
                  ? null === (e = r.current) ||
                    void 0 === e ||
                    e
                      .play()
                      .then(() => {})
                      .catch(() => {})
                  : null === (t = A.current[L]) ||
                    void 0 === t ||
                    null === (n = t.current) ||
                    void 0 === n ||
                    n
                      .play()
                      .then(() => {})
                      .catch(() => {});
              },
              G = () => {
                var e, t, n;
                0 === H.active_banners.length
                  ? null === (e = r.current) || void 0 === e || e.pause()
                  : null === (t = A.current[L]) ||
                    void 0 === t ||
                    null === (n = t.current) ||
                    void 0 === n ||
                    n.pause();
              },
              K = (e) => {
                V !== w.$4.RUNNING
                  ? (R(e), M(!e), e ? X() : G(), l.jsonStorage.set("launcher_play_animation", e))
                  : F(s.modalModule.showModal("minecraft-running-modal"));
              },
              Z = (e) => {
                (D(e.item),
                  V !== w.$4.RUNNING && K(I),
                  0 === e.item ? U("ltr") : e.item === H.active_banners.length - 1 && U("rtl"));
              },
              $ =
                !1 === (null === H || void 0 === H ? void 0 : H.requesting) &&
                A.current.length === H.active_banners.length;
            return o.createElement(
              o.Fragment,
              null,
              o.createElement(
                i.Block,
                { height: `${P}px`, width: "100%", css: "\n          padding: 0 20px;\n        " },
                !$ &&
                  o.createElement(
                    p.z,
                    { baseColor: "#161616", highlightColor: "rgba(255, 255, 255, 0.2)" },
                    o.createElement(p.A, {
                      height: P,
                      borderRadius: "8px",
                      style: { border: "1px solid rgba(255, 255, 255, 0.2)" },
                    }),
                  ),
                o.createElement(
                  i.Block,
                  {
                    className: $ ? "banner-media-loaded" : "",
                    css: "\n            visibility: hidden;\n            opacity: 0;\n            transition: opacity 0.2s ease-in-out;\n\n            &.banner-media-loaded {\n              visibility: visible;\n              opacity: 1;\n            }\n          ",
                  },
                  o.createElement(
                    i.Block,
                    {
                      css: `\n              overflow: hidden;\n\n              @media (max-width: ${i.v.breakpoints.sm}) {\n                height: fit-content;\n              }\n            `,
                    },
                    (() => {
                      const e = l.jsonStorage.get("ad_free_mode") && W;
                      let t = H.active_banners;
                      e && (t = []);
                      const n = Boolean(t.length > 1);
                      return (() => {
                        var a;
                        return 0 === t.length
                          ? o.createElement(
                              i.Block,
                              {
                                position: "relative",
                                css: "\n              border: 1px solid rgba(255, 255, 255, 0.2);\n              border-radius: 8px;\n              width: 100% !important;\n            ",
                              },
                              o.createElement("img", {
                                alt: "launcher-banner",
                                src: v,
                                draggable: !1,
                                style: {
                                  zIndex: -1,
                                  width: "100%",
                                  height: P,
                                  borderRadius: 8,
                                  objectFit: "cover",
                                  objectPosition: "top",
                                  display: I ? "none" : "block",
                                },
                              }),
                              o.createElement("video", {
                                muted: !0,
                                loop: !0,
                                draggable: !1,
                                src: g,
                                ref: r,
                                style: {
                                  zIndex: -1,
                                  width: "100%",
                                  height: P,
                                  borderRadius: 8,
                                  objectFit: "cover",
                                  objectPosition: "top",
                                  display: I ? "block" : "none",
                                },
                              }),
                            )
                          : o.createElement(
                              i.Block,
                              {
                                css: `\n            .alice-carousel__prev-btn,\n            .alice-carousel__next-btn {\n              display: ${n ? "contents" : "none"};\n            }\n\n            .alice-carousel__wrapper {\n              border: 1px solid rgba(255, 255, 255, 0.2);\n              border-radius: 8px;\n              width: 100% !important;\n            }\n\n            .alice-carousel__stage-item {\n              width: 100% !important;\n            }\n\n            .alice-carousel__dots {\n              position: absolute;\n              margin: 0px;\n              top: 220px;\n              left: 50%;\n              transform: translateX(-50%);\n              display: flex;\n              align-items: center;\n              gap: 8px;\n            }\n          `,
                              },
                              o.createElement(d(), {
                                keyboardNavigation: !0,
                                renderDotsItem: n ? x.A : () => o.createElement(o.Fragment, null),
                                mouseTracking: n,
                                ref: E,
                                autoPlay: !0,
                                autoPlayInterval: 15e3,
                                autoPlayDirection: z,
                                renderPrevButton: () =>
                                  (0, C.A)({
                                    slideTo: () => {
                                      var e;
                                      0 === L &&
                                        (null === E ||
                                          void 0 === E ||
                                          null === (e = E.current) ||
                                          void 0 === e ||
                                          e.slideTo(H.active_banners.length - 1));
                                    },
                                    isLeft: !0,
                                  }),
                                renderNextButton: () =>
                                  (0, C.A)({
                                    slideTo: () => {
                                      var e;
                                      L === H.active_banners.length - 1 &&
                                        (null === E ||
                                          void 0 === E ||
                                          null === (e = E.current) ||
                                          void 0 === e ||
                                          e.slideTo(0));
                                    },
                                    isLeft: !1,
                                  }),
                                onSlideChanged: Z,
                                items:
                                  null === (a = t) || void 0 === a
                                    ? void 0
                                    : a.map((t, n) => {
                                        const r =
                                            null !== t && void 0 !== t && t.banner_img_url && !e
                                              ? /^https?:\/\//.test(t.banner_img_url)
                                                ? t.banner_img_url
                                                : `http://localhost:6466/assets/${t.banner_img_url}`
                                              : v,
                                          a =
                                            null !== t && void 0 !== t && t.banner_video_url && !e
                                              ? /^https?:\/\//.test(t.banner_video_url)
                                                ? t.banner_video_url
                                                : `http://localhost:6466/assets/${t.banner_video_url}`
                                              : g,
                                          s = o.createElement(
                                            i.Block,
                                            { position: "relative" },
                                            o.createElement("img", {
                                              alt: "launcher-banner",
                                              src: r,
                                              draggable: !1,
                                              style: {
                                                zIndex: -1,
                                                width: "100%",
                                                height: P,
                                                borderRadius: 8,
                                                objectFit: "cover",
                                                objectPosition: "top",
                                                display: I ? "none" : "block",
                                              },
                                            }),
                                            o.createElement("video", {
                                              muted: !0,
                                              loop: !0,
                                              draggable: !1,
                                              src: a,
                                              ref: A.current[n],
                                              style: {
                                                zIndex: -1,
                                                width: "100%",
                                                height: P,
                                                borderRadius: 8,
                                                objectFit: "cover",
                                                objectPosition: "top",
                                                display: I ? "block" : "none",
                                              },
                                            }),
                                            o.createElement(i.Block, {
                                              position: "absolute",
                                              css: `\n                      top: 0;\n                      left: 0;\n                      right: 0;\n                      bottom: 0;\n                      height: ${P}px;\n                      background: linear-gradient(\n                        180deg,\n                        rgba(0, 0, 0, 0) 62.5%,\n                        #111111 100%\n                      );\n                    `,
                                            }),
                                          ),
                                          l = o.createElement(
                                            i.Block,
                                            {
                                              css: `\n                    position: absolute;\n                    top: ${P / 2}px;\n                    transform: translate(0%, -50%);\n                    left: 40px;\n                    color: white;\n                    max-width: 340px;\n                    background: transparent;\n                  `,
                                            },
                                            o.createElement(
                                              i.Heading,
                                              {
                                                css: "\n                      font-size: 32px;\n                      margin-bottom: 16px;\n                      line-height: 110%;\n                    ",
                                              },
                                              null === t || void 0 === t ? void 0 : t.banner_title,
                                            ),
                                            o.createElement(
                                              i.Heading,
                                              {
                                                css: "\n                      font-size: 14px;\n                      font-weight: 400;\n                    ",
                                              },
                                              null === t || void 0 === t
                                                ? void 0
                                                : t.banner_description,
                                            ),
                                            void 0 !==
                                              (null === t || void 0 === t
                                                ? void 0
                                                : t.button_type) &&
                                              o.createElement(
                                                i.Button,
                                                {
                                                  rounded: !0,
                                                  theme:
                                                    t.button_type === f.ZJ.SUB ? "yellow" : "blue",
                                                  css: "\n                        margin-top: 24px;\n                        padding: 8px 12px;\n                        font-weight: bold;\n                        font-size: 14px;\n                      ",
                                                },
                                                (null === t || void 0 === t
                                                  ? void 0
                                                  : t.button_type) === f.ZJ.MICRO &&
                                                  u.l.t("Buy Now"),
                                                (null === t || void 0 === t
                                                  ? void 0
                                                  : t.button_type) === f.ZJ.SUB && u.l.t("Upgrade"),
                                                (null === t || void 0 === t
                                                  ? void 0
                                                  : t.button_type) === f.ZJ.OTHER &&
                                                  u.l.t("Learn More"),
                                              ),
                                          );
                                        return null !== t && void 0 !== t && t.banner_url
                                          ? o.createElement(
                                              c.Link,
                                              { href: "#" },
                                              o.createElement(
                                                m.N_,
                                                {
                                                  target: "_blank",
                                                  to:
                                                    null === t || void 0 === t
                                                      ? void 0
                                                      : t.banner_url,
                                                },
                                                s,
                                                l,
                                              ),
                                            )
                                          : o.createElement(o.Fragment, null, s, l);
                                      }),
                              }),
                            );
                      })();
                    })(),
                  ),
                  o.createElement(
                    i.Block,
                    {
                      p: "lg",
                      borderRadius: "8px",
                      css: `\n              margin-top: -${P}px;\n            `,
                    },
                    o.createElement(
                      i.Flex,
                      {
                        css: "\n                position: absolute;\n                left: 30px;\n                top: 10px;\n              ",
                      },
                      (null === (e = Y()) || void 0 === e || !e.banner_video_url) &&
                        ((null !== (t = Y()) && void 0 !== t && t.banner_img_url) ||
                          (null !== (n = Y()) && void 0 !== n && n.banner_video_url))
                        ? o.createElement(i.Block, null)
                        : o.createElement(i.Block, {
                            backgroundColorDark: "darkgray",
                            color: "white",
                            rounded: !0,
                            p: "md",
                            zIndex: "2",
                            height: "fit-content",
                            width: "fit-content",
                            cursor: "pointer",
                            fontSize: "sm",
                            onClick: () => K(!I),
                            css: `\n                    background-image: url('${O ? y : b}');\n                    background-repeat: no-repeat;\n                    background-size: 50%;\n                    background-position: center;\n                  `,
                          }),
                      o.createElement(i.Block, { flexGrow: !0, css: "pointer-events: none;" }),
                    ),
                  ),
                ),
              ),
              o.createElement(
                i.Block,
                { className: "launch-container", css: "\n          margin-top: 24px;\n        " },
                o.createElement(
                  i.Flex,
                  {
                    justifyContent: "center",
                    css: "\n            margin-bottom: 8px;\n          ",
                  },
                  o.createElement(
                    i.Flex,
                    { width: "345px" },
                    o.createElement(h.F5, null),
                    o.createElement(k.A, null),
                  ),
                ),
                o.createElement(h.Nu, null),
              ),
            );
          };
        r();
      } catch (S) {
        r(S);
      }
    });
  },
};
