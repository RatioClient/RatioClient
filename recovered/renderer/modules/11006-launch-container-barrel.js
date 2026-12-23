/**
 * Recovery of module 11006 (main.a563641a.js) - formatted copy.
 * Launch-container re-export barrel: F5 -> 34380.A (version select),
 * Nu -> 55928.A (play panel), Y9 -> 10194.A (banner).
 */
var webpackModule11006 = {
  11006: (e, t, n) => {
    "use strict";
    n.a(e, async (e, r) => {
      try {
        n.d(t, { F5: () => i.A, Nu: () => a.A, Y9: () => o.A });
        var o = n(10194),
          a = n(55928),
          i = n(34380),
          s = e([o, a, i]);
        (([o, a, i] = s.then ? (await s)() : s), r());
      } catch (l) {
        r(l);
      }
    });
  },
};
