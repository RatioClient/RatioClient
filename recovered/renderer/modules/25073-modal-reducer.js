/**
 * Recovery of module 25073 (main.a563641a.js) - formatted copy.
 * Modal reducer (ModalState = []): UI_MODAL_SHOW prepends and dedupes,
 * UI_MODAL_HIDE removes, UI_MODAL_CLEAR empties - a modal stack, matching
 * the showModal/hideModal(name) call sites across the recovered components.
 */
var webpackModule25073 = {
  25073: function (e, t, n) {
    "use strict";
    var r =
      (this && this.__importDefault) ||
      function (e) {
        return e && e.__esModule ? e : { default: e };
      };
    (Object.defineProperty(t, "__esModule", { value: !0 }),
      (t.modalReducer = t.ModalState = void 0));
    const o = r(n(76315));
    t.ModalState = [];
    t.modalReducer = function () {
      let e = arguments.length > 0 && void 0 !== arguments[0] ? arguments[0] : t.ModalState,
        n = arguments.length > 1 ? arguments[1] : void 0;
      switch (n.type) {
        case o.default.UI_MODAL_SHOW:
          return [n.payload].concat(e.filter((e) => e !== n.payload));
        case o.default.UI_MODAL_HIDE:
          return n.payload && "string" === typeof n.payload
            ? e.filter((e) => e !== n.payload)
            : Array(0).concat(e.slice(1));
        case o.default.UI_MODAL_CLEAR:
          return [];
        default:
          return e;
      }
    };
  },
};
