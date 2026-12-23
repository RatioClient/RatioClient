/**
 * Recovery of module 57141 (main.a563641a.js) - formatted copy.
 * Premium home data slice: HOME_DATA_REQUEST/ERROR/SUCCESS types, the OO
 * thunk calling BL.grpc.premium.Home.getData({exclude_blogs: true}), the cd
 * selector (e.premium.home), the AQ reducer with default state
 * {requesting: false, error: "", news: [], recent: [], active_banners: []}
 * and the ZJ numeric button-type enum {MICRO:0, SUB:1, OTHER:2}.
 */
var webpackModule57141 = {
  57141: (e, t, n) => {
    "use strict";
    n.d(t, { ZJ: () => u, OO: () => a, cd: () => l, AQ: () => s });
    var r = n(55799);
    const o = {
        HOME_DATA_REQUEST: "HOME_DATA_REQUEST",
        HOME_DATA_ERROR: "HOME_DATA_ERROR",
        HOME_DATA_SUCCESS: "HOME_DATA_SUCCESS",
      },
      a = () => (e) => (
        e({ type: o.HOME_DATA_REQUEST }),
        r.BL.grpc.premium.Home.getData({ exclude_blogs: !0 })
          .then((t) => {
            return e(((n = t.payload), { type: o.HOME_DATA_SUCCESS, payload: n }));
            var n;
          })
          .catch((t) => {
            return e(((n = t), { type: o.HOME_DATA_ERROR, payload: n }));
            var n;
          })
      ),
      i = { requesting: !1, error: "", news: [], recent: [], active_banners: [] };
    function s() {
      let e = arguments.length > 0 && void 0 !== arguments[0] ? arguments[0] : i,
        t = arguments.length > 1 ? arguments[1] : void 0;
      switch (t.type) {
        case o.HOME_DATA_REQUEST:
          return { ...e, requesting: !0 };
        case o.HOME_DATA_ERROR:
          return { ...e, requesting: !1, ...t.payload };
        case o.HOME_DATA_SUCCESS:
          return { ...e, requesting: !1, error: "", ...t.payload };
        default:
          return e;
      }
    }
    const l = (e) => e.premium.home;
    let u = (function (e) {
      return (
        (e[(e.MICRO = 0)] = "MICRO"),
        (e[(e.SUB = 1)] = "SUB"),
        (e[(e.OTHER = 2)] = "OTHER"),
        e
      );
    })({});
  },
};
