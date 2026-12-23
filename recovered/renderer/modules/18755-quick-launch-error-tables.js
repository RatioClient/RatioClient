/**
 * Recovery of module 18755 (main.a563641a.js) - formatted copy.
 * Quick-launch error tables: s (12 server-error strings incl.
 * VERSION_DOES_NOT_EXIST / BLC3_IN_USE) and r (4 icon-error "will use
 * placeholder image." strings). Rendered by the 15174 modal as
 * table[code] || code; reconstructed in src/server-list.js.
 */
var webpackModule18755 = {
  18755: (e, t, n) => {
    "use strict";
    n.d(t, { r: () => a, s: () => o });
    var r = n(60494);
    const o = {
        INVALID_JWT: r.l.t("Your JWT is invalid, you may need to re log in to fix quick launching"),
        BLC3_IN_USE: r.l.t(
          "Quick launching is a Badlion Client 4.0 feature, please change your BLC Version in your config.json!",
        ),
        INVALID_SERVER_NAME: r.l.t("Server name entered is not valid, please try something else"),
        INVALID_SERVER_IP: r.l.t("Server IP entered is not valid, please try something else"),
        INVALID_MC_VERSION: r.l.t(
          "Minecraft version entered is not valid, please try another one from the list",
        ),
        INVALID_POSITION: r.l.t(
          "Position in quick launching system is not valid, please try again",
        ),
        ALREADY_EXISTS: r.l.t("Quick launch item already exists, cannot create"),
        INTERNAL_ERROR: r.l.t("An internal error occurred within the Quick Launching Service"),
        MISSING_IP: r.l.t("Missing Server IP Address in quick launch item"),
        MISSING_MC_VERSION: r.l.t("Minecraft version missing in quick launch item"),
        NOT_EXISTS: r.l.t("Cannot delete this quick launch item, it does not exist"),
        VERSION_DOES_NOT_EXIST: r.l.t(
          "This Minecraft version is not supported anymore. Please change the version by clicking the edit button.",
        ),
      },
      a = {
        FAILED_ON_COOLDOWN: r.l.t(
          "One or more servers has a cooldown active for pinging it's ip to get it's icon, will use placeholder image.",
        ),
        FAILED_TO_PING: r.l.t(
          "One or more servers failed to ping to get icon, will use placeholder image.",
        ),
        NO_ICON: r.l.t(
          "One or more servers failed to ping to get icon, will use placeholder image.",
        ),
        PING_TIMEOUT: r.l.t(
          "One or more servers failed to load the server icon, will use placeholder image.",
        ),
      };
  },
};
