/**
 * Recovery of module 26463 (main.a563641a.js) - formatted copy.
 * Version utilities: gn comparator (prefix-dash check then numeric
 * localeCompare with caseFirst "upper"), W5 text truncation, Bx color hex.
 * Reconstructed in reconstructed/renderer/src/server-list.js.
 */
var webpackModule26463 = {
  26463: (e, t, n) => {
    "use strict";
    n.d(t, { Bx: () => a, W5: () => o, gn: () => r });
    const r = (e, t) =>
        e.startsWith(`${t}-`)
          ? -1
          : t.startsWith(`${e}-`)
            ? 1
            : e.localeCompare(t, void 0, { numeric: !0, sensitivity: "case", caseFirst: "upper" }),
      o = (e, t) => {
        const n = e.indexOf(" ", t);
        return -1 === n ? e : `${e.substring(0, n)}...`;
      },
      a = (e) => `#${e.toString(16).padEnd(6, "0")}`;
  },
};
