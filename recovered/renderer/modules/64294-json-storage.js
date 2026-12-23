/**
 * Recovery of module 64294 (main.a5563641a placeholder - actual file
 * main.a563641a.js) - the jsonStorage bridge singleton (export jsonStorage).
 * Loads the whole settings database synchronously through
 * ipcBridge.sendSync("json-storage-get-database"), persists single keys through
 * ipcBridge.invoke("json-storage-set-value", key, value), keeps per-key change
 * listeners, migrates legacy localStorage keys (full key list preserved below,
 * including defaults client_memory 2048, resolution 1280x720, blcVersion 4,
 * mcVersion 1.8.9) and upgrades config_version 1 -> 2. On receive-auth-change it
 * clears jwt/ms_jwt on logout. Database loading is skipped when the bundle runs
 * with RunAsType.CLIENT !== "2" (module 34869) or outside electronMode.
 * Evidence: every method name is readable in the original; only parameter names
 * were recovered from usage.
 */
var webpackModule64294 = {
    64294: (e, t, n) => {
    "use strict";
    (Object.defineProperty(t, "__esModule", { value: !0 }), (t.jsonStorage = void 0));
    const runAsModule = n(34869);
    t.jsonStorage = new (class {
      constructor() {
        ((this.initialized = !1),
          (this.listeners = {}),
          (this.init = () => {
            try {
              const database =
                "undefined" !== typeof window && window.electronMode && launcherApp
                  ? launcherApp.ipcBridge.sendSync("json-storage-get-database")
                  : null;
              ((this.initialized = null !== database && void 0 !== database),
                this.initialized &&
                  ((this.jsonStorage = database),
                  this.convertLegacy(),
                  this.convertConfigToVersion2(),
                  window.electronMode &&
                    "undefined" !== typeof launcherApp &&
                    "undefined" !==
                      typeof (null === window || void 0 === window
                        ? void 0
                        : window.electronIsChatWindow) &&
                    launcherApp.ipcBridge.receive("receive-auth-change", (authChange) => {
                      (authChange || ((this.jsonStorage.jwt = null), (this.jsonStorage.ms_jwt = null)),
                        (null === authChange || void 0 === authChange ? void 0 : authChange.jwt) &&
                          ("jwt" === (null === authChange || void 0 === authChange ? void 0 : authChange.authTokenType) &&
                            (this.jsonStorage.jwt = null === authChange || void 0 === authChange ? void 0 : authChange.jwt),
                          "ms_jwt" === (null === authChange || void 0 === authChange ? void 0 : authChange.authTokenType) &&
                            (this.jsonStorage.ms_jwt =
                              null === authChange || void 0 === authChange ? void 0 : authChange.jwt)));
                    })));
            } catch (e) {
              console.error("error caught when loading database", e);
            }
          }),
          (this.convertLegacy = () => {
            if (
              (this.jsonStorage.converted ||
                (window.electronMode && launcherApp && console.log("converting database"),
                this.convertFromLocalStorage()),
              !this.jsonStorage.jwt)
            ) {
              const legacyJwt = localStorage.getItem("jwt");
              legacyJwt &&
                (window.electronMode && launcherApp && console.log("converting jwt manually"),
                this.set("jwt", legacyJwt),
                localStorage.removeItem("jwt"));
            }
          }),
          (this.convertConfigToVersion2 = () => {
            if (!this.jsonStorage.config_version || 1 === this.jsonStorage.config_version) {
              window.electronMode && launcherApp && console.log("converting config version to v2");
              try {
                (this.set("optifine", !0),
                  this.set("client_offline_mode", !0),
                  this.set("client_show_servers", !0),
                  this.set("launcher_play_animation", !0),
                  this.set("launcher_bac_animation", !0),
                  this.set("client_enable_garbage_collector", !0),
                  this.set("config_version", 2));
              } catch (e) {
                console.log("error when converting config to v2", e);
              }
            }
          }),
          (this.get = (key) => (
            this.initialized || this.init(),
            this.jsonStorage && key in this.jsonStorage ? this.jsonStorage[key] : void 0
          )),
          (this.set = (key, value) => {
            (this.initialized || this.init(),
              this.jsonStorage
                ? ((this.jsonStorage[key] = value),
                  key in this.listeners &&
                    this.listeners[key].forEach((listener) => {
                      listener(value);
                    }),
                  "undefined" !== typeof window &&
                    window.electronMode &&
                    "undefined" === typeof window.electronIsChatWindow &&
                    launcherApp &&
                    launcherApp.ipcBridge.invoke("json-storage-set-value", key, value))
                : console.warn(
                    "jsonStorage set: Could not set as jsonStorage was not initialized.",
                  ));
          }),
          (this.getDatabase = () => this.jsonStorage),
          (this.registerForChanges = (key, callback) => {
            key in this.listeners ? this.listeners[key].push(callback) : (this.listeners[key] = [callback]);
          }),
          (this.unregisterForChanges = (key, callback) => {
            if (key in this.listeners) {
              const index = this.listeners[key].indexOf(callback, 0);
              index > -1 && this.listeners[key].splice(index, 1);
            }
          }),
          (this.convertFromLocalStorage = () => {
            try {
              (localStorage.removeItem("no_optifine_prompt"),
                localStorage.removeItem("client_allow_friends_join"),
                localStorage.removeItem("bacAlwaysOn"),
                this.set("optifine", "true" === localStorage.getItem("optifine")),
                this.set("testJar", "true" === localStorage.getItem("testJar")),
                this.set(
                  "client_backup_java",
                  "true" === localStorage.getItem("client_backup_java"),
                ),
                this.set(
                  "always_shutdown_when_mc_is_running",
                  "true" === localStorage.getItem("always_shutdown_when_mc_is_running"),
                ),
                this.set(
                  "client_minimize_mc_running",
                  "true" === localStorage.getItem("client_minimize_mc_running"),
                ),
                this.set("client_debug_mode", "true" === localStorage.getItem("client_debug_mode")),
                this.set("blc3", !1),
                this.set(
                  "client_offline_mode",
                  "true" === localStorage.getItem("client_offline_mode"),
                ),
                this.set(
                  "client_windows_start",
                  "true" === localStorage.getItem("client_windows_start"),
                ),
                this.set(
                  "client_hide_jar_patching",
                  "true" === localStorage.getItem("client_hide_jar_patching"),
                ),
                this.set(
                  "client_close_mc_quit",
                  "true" === localStorage.getItem("client_close_mc_quit"),
                ),
                this.set("betaJar", "true" === localStorage.getItem("betaJar")),
                this.set(
                  "client_show_servers",
                  "true" === localStorage.getItem("client_show_servers"),
                ),
                this.set(
                  "client_show_blc_in_discord",
                  "true" === localStorage.getItem("client_show_blc_in_discord"),
                ),
                this.set(
                  "client_hide_bac_install",
                  "true" === localStorage.getItem("client_hide_bac_install"),
                ),
                this.set(
                  "launcher_play_animation",
                  "true" === localStorage.getItem("client_hide_bac_install"),
                ),
                this.set(
                  "launcher_bac_animation",
                  "true" === localStorage.getItem("client_hide_bac_install"),
                ),
                this.set(
                  "client_enable_garbage_collector",
                  "true" === localStorage.getItem("client_enable_garbage_collector"),
                ),
                this.set(
                  "disable_electron_gpu",
                  "true" === localStorage.getItem("disable_electron_gpu"),
                ),
                this.set(
                  "client_resolution_dimensions_locked",
                  "true" === localStorage.getItem("client_resolution_dimensions_locked"),
                ),
                void 0 !== localStorage.getItem("client_memory") &&
                  this.set(
                    "client_memory",
                    parseInt(localStorage.getItem("client_memory") || "2048", 10),
                  ),
                void 0 !== localStorage.getItem("client_resolution_width") &&
                  this.set(
                    "client_resolution_width",
                    parseInt(localStorage.getItem("client_resolution_width") || "1280", 10),
                  ),
                void 0 !== localStorage.getItem("client_resolution_height") &&
                  this.set(
                    "client_resolution_height",
                    parseInt(localStorage.getItem("client_resolution_height") || "720", 10),
                  ),
                void 0 !== localStorage.getItem("blcVersion") &&
                  this.set("blcVersion", parseInt(localStorage.getItem("blcVersion") || "4", 10)),
                this.set("mcVersion", localStorage.getItem("mcVersion") || "1.8.9"),
                this.set(
                  "client_blc_log_retention",
                  localStorage.getItem("client_blc_log_retention") || "forever",
                ),
                this.set(
                  "client_mc_log_retention",
                  localStorage.getItem("client_mc_log_retention") || "forever",
                ),
                this.set("client_mc_path", localStorage.getItem("client_mc_path") || ""),
                this.set("client_java_path", localStorage.getItem("client_java_path") || ""),
                this.set("jwt", localStorage.getItem("jwt") || ""),
                this.set("converted", !0));
            } catch (e) {
              console.log("error when converting database", e);
            }
          }),
          "2" === runAsModule.RunAsType.CLIENT && "undefined" !== typeof window && window.electronMode
            ? (console.log("loading database"), this.init())
            : (this.jsonStorage = {}));
      }
    })();
  },
};
