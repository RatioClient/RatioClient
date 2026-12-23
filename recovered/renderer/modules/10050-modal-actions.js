/**
 * Recovery of module 10050 (main.a563641a.js) - formatted copy.
 * Modal redux actions: showModal/hideModal/clearModals dispatching
 * UI_MODAL_SHOW/HIDE/CLEAR (type strings from module 76315).
 */
var webpackModule10050 = {
  10050: function (e, t, n) {
    "use strict";
    var r =
      (this && this.__importDefault) ||
      function (e) {
        return e && e.__esModule ? e : { default: e };
      };
    (Object.defineProperty(t, "__esModule", { value: !0 }),
      (t.clearModals = t.hideModal = t.showModal = void 0));
    const o = r(n(76315));
    t.showModal = (e) => ({ type: o.default.UI_MODAL_SHOW, payload: e });
    t.hideModal = (e) => ({ type: o.default.UI_MODAL_HIDE, payload: e });
    t.clearModals = () => ({ type: o.default.UI_MODAL_CLEAR });
  },
};
