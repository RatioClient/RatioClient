/**
 * Recovery of module 92451 (main.a563641a.js) - formatted copy.
 * Carousel prev/next arrow presenter: a positioned Block with the
 * storeLeftArrow/storeRightArrow 60px kit icons, fill rgba(70,70,70,1),
 * hover scale 1.2.
 */
var webpackModule92451 = {
  92451: (e, t, n) => {
    "use strict";
    n.d(t, { A: () => a });
    var r = n(50016),
      o = n(82998);
    const a = (e) => {
      let { slideTo: t, isLeft: n } = e;
      return r.createElement(
        o.Block,
        {
          position: "absolute",
          right: n ? "" : "-10px",
          left: n ? "-10px" : "",
          top: "0",
          bottom: "0",
          display: "flex",
          alignItems: "center",
          justifyContent: "center",
          cursor: "pointer",
          height: "100%",
          zIndex: "2",
          onClick: () => t(),
        },
        r.createElement(o.Icon, {
          name: n ? "storeLeftArrow" : "storeRightArrow",
          width: "60px",
          height: "60px",
          css: `\n        path {\n          fill: rgba(70, 70, 70, 1);\n        }\n        transition: transform ${o.v.transitions.duration} ease-in-out;\n        &:hover {\n          transform: scale(1.2);\n        }\n      `,
        }),
      );
    };
  },
};
