/**
 * Recovery of module 92593 (main.a563641a.js) - formatted copy.
 * Carousel dot indicator: 70px x 6px rounded bar, active color
 * var(--launcher-accent-colour, #1dc3ff), inactive #464646, scaleY(1.5)
 * when active.
 */
var webpackModule92593 = {
  92593: (e, t, n) => {
    "use strict";
    n.d(t, { A: () => a });
    var r = n(50016),
      o = n(82998);
    const a = (e) => {
      let { isActive: t } = e;
      return r.createElement(o.Block, {
        css: `\n      position: relative;\n      width: 70px;\n      height: 6px;\n      cursor: pointer;\n      border-radius: 8px;\n      background-color: ${t ? "var(--launcher-accent-colour, #1dc3ff)" : "var(--launcher-accent-contrast-colour, #464646)"};\n      box-shadow: 0px 3px 6px #00000080;\n      transition:\n        transform 0.2s ease-in-out,\n        background-color 0.2s ease-in-out;\n      transform: ${t ? "scaleY(1.5)" : "scaleY(1)"};\n      transform-origin: center;\n\n      &:hover {\n        transform: scaleY(1.5);\n        background-color: var(--launcher-accent-colour, #1dc3ff);\n      }\n\n      /* Extend clickable area */\n      &::before {\n        content: '';\n        position: absolute;\n        top: -15px;\n        bottom: -15px;\n        left: -5px;\n        right: -5px;\n        background: transparent;\n        cursor: pointer;\n      }\n    `,
      });
    };
  },
};
