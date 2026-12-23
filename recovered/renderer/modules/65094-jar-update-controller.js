/**
 * Recovery of module 65094 (main.a563641a.js) - jar-update controller (core
 * evidence for the jar-update UI). Two wrappers around the launchApp bridge:
 * checkForJarUpdates (export Ay) - invokeLaunchAppMethod("checkForJarUpdates",
 * uuid, mcVersion, betaJar, testJar, blcVersionNumber, optifine, onSuccess);
 * checkForBackgroundJarUpdates (export Hm) - invokeLaunchAppMethod(
 * "checkForBackgroundJarUpdates", uuid, versions[], 4, ...) against versions
 * launched within the last 30 days (2592e6 ms) from jsonStorage key
 * recently_used_versions, skipped when client_background_patching_behaviour is
 * "off" or "pauseWhilePlaying" while Minecraft runs. Both register four module-
 * level listeners consumed elsewhere: modalProgressListener/modalResetListener
 * (sz/v, registered by the jar-patcher modal 62186) and
 * backgroundProgressListener/backgroundResetListener (a5/$g, registered by the
 * background-patching indicator 32324). The data callbacks parse JSON
 * {type, extra_data, mcVersion} and translate every patcher state into its i18n
 * progress string (all strings preserved verbatim); the done callbacks route
 * integer result codes: 0 = success, -23/-29 -> Qg modal, -25/-33/-34 -> ui
 * modal, -9/-13/-26 -> Xk modal, -27 -> mcUpdaterSlice.Qg, -31 -> beta-access
 * modal, -32 -> offline-mode-modal (53184), -36 -> silent, default -> si error.
 * Error-code string constants come from module 50188 (Dn/u6/rh/k7/si/g2/VK/og).
 * NOTE: statically, the background listener receives scalar (message, state)
 * pairs from this module, while 32324's handler expects arrays for its percent
 * display - flagged as an unresolved observation, behavior preserved as-is.
 * Inner payload locals (t = JSON payload, n = event type, r = extra_data,
 * o = file name / mcVersion) keep minified names because they shadow the
 * module-scope requires; their meanings are stated per header above.
 */
var webpackModule65094 = {
    65094: (e, t, n) => {
    "use strict";
    n.a(e, async (e, resolve) => {
      try {
        n.d(t, { $g: () => setBackgroundResetListener, Ay: () => checkForJarUpdates, Hm: () => checkForBackgroundJarUpdates, a5: () => setBackgroundProgressListener, sz: () => setModalProgressListener, v: () => setModalResetListener });
        var o = n(35908),
          a = n(55799),
          appEntry = n(80434),
          mcUpdaterSlice = n(69448),
          l = n(53184),
          u = n(59063),
          errorCodes = n(50188),
          i18n = n(38516),
          formatters = n(15166),
          minecraftSlice = n(81839),
          asyncImports = e([appEntry, u]);
        [appEntry, u] = asyncImports.then ? (await asyncImports)() : asyncImports;
        const { showModal, hideModal } = o.modalModule;
        let modalProgressListener = function () {},
          backgroundProgressListener = function () {};
        const setModalProgressListener = (e) => {
            modalProgressListener = e;
          },
          setBackgroundProgressListener = (e) => {
            backgroundProgressListener = e;
          };
        let modalResetListener = () => {};
        const setModalResetListener = (e) => {
          modalResetListener = e;
        };
        let backgroundResetListener = () => {};
        const setBackgroundResetListener = (e) => {
            backgroundResetListener = e;
          },
          checkForBackgroundJarUpdates = async (e, t) => {
            var n;
            const { backgroundPatchInProgress: r, processStatus: o } = appEntry.M.getState().minecraft,
              { availableVersions: l } = appEntry.M.getState().version;
            if ("off" === a.jsonStorage.get("client_background_patching_behaviour")) return;
            if (
              "pauseWhilePlaying" === a.jsonStorage.get("client_background_patching_behaviour") &&
              o === minecraftSlice.$4.RUNNING
            )
              return;
            if (r) return;
            const u = a.jsonStorage.get("betaJar"),
              m = a.jsonStorage.get("testJar"),
              f = a.jsonStorage.get("optifine"),
              v =
                null !== (n = a.jsonStorage.get("recently_used_versions")) && void 0 !== n ? n : {};
            if (0 === Object.keys(v).length) return;
            const b = l.map((e) => e.version).filter((e) => /[a-zA-Z]/.test(e)),
              w = Object.keys(v)
                .filter((e) => {
                  const t = v[e].lastTimeLaunched;
                  return Date.now() - t <= 2592e6 && "snapshots" !== e;
                })
                .map((e) => ({ mcVersion: e, insiderBuild: u, testBuild: m, optifine: f }));
            (b.length > 0 &&
              "snapshots" in v &&
              b.forEach((e) => {
                w.push({ mcVersion: e, insiderBuild: u, testBuild: m, optifine: f });
              }),
              w.length < 1 ||
                (appEntry.M.dispatch((0, minecraftSlice.M6)("")),
                appEntry.M.dispatch((0, minecraftSlice.DI)("")),
                appEntry.M.dispatch((0, minecraftSlice.o_)()),
                window.electronMode &&
                  launcherApp &&
                  (await launcherApp.invokeLaunchAppMethod(
                    "checkForBackgroundJarUpdates",
                    e || "",
                    w,
                    4,
                    (e) => {
                      const t = JSON.parse(e),
                        n = t.type,
                        r = t.extra_data,
                        { mcVersion: o } = t;
                      (o && appEntry.M.dispatch((0, minecraftSlice.mE)(o)),
                        console.log("background patching jsonData", t, Date.now()));
                      let a = "BLClient.jar";
                      r && (a = r.fileName);
                      try {
                        switch (n) {
                          case "updateFound":
                            (launcherApp.logger.info("Update found for version", o),
                              backgroundResetListener(),
                              appEntry.M.dispatch((0, mcUpdaterSlice.Oe)(!0)),
                              appEntry.M.dispatch((0, mcUpdaterSlice.Hf)(!1)),
                              appEntry.M.dispatch((0, mcUpdaterSlice.uP)(!1)),
                              backgroundProgressListener(
                                i18n.A.t(
                                  "Applying new jar patch... this may take a few minutes. Please be patient.",
                                ),
                                "baseCheck",
                              ));
                            break;
                          case "assetsUpdateFound":
                            appEntry.M.dispatch((0, mcUpdaterSlice.N9)(!0));
                            break;
                          case "checkAssets":
                            return backgroundProgressListener(
                              i18n.A.t("Processing Minecraft assets {percent}{/percent}%...", {
                                percent: () => t.percent,
                              }),
                              n,
                            );
                          case "downloadAssets":
                            return backgroundProgressListener(
                              i18n.A.t("Downloading Minecraft assets {percent}{/percent}%...", {
                                percent: () => t.percent,
                              }),
                              n,
                            );
                          case "buildCache":
                            return backgroundProgressListener(
                              i18n.A.t(
                                "Building assets cache for faster startup time {percent}{/percent}%...",
                                { percent: () => t.percent },
                              ),
                              n,
                            );
                          case "patchDataProgress":
                            return backgroundProgressListener(
                              i18n.A.t(
                                "Reading {fileName}{/fileName} patch data {percent}{/percent}%...",
                                { fileName: () => a, percent: () => t.percent },
                              ),
                              n,
                              a,
                            );
                          case "loadOriginalJarProgress":
                            return backgroundProgressListener(
                              i18n.A.t(
                                "Loading {fileName}{/fileName} files to be patched {percent}{/percent}%...",
                                { fileName: () => a, percent: () => t.percent },
                              ),
                              n,
                              a,
                            );
                          case "copyJarProgress":
                            return backgroundProgressListener(
                              i18n.A.t(
                                "Loading {fileName}{/fileName} files to be copied {percent}{/percent}%...",
                                { fileName: () => a, percent: () => t.percent },
                              ),
                              n,
                              a,
                            );
                          case "patchFilesProgress":
                            return backgroundProgressListener(
                              i18n.A.t(
                                "Patching {fileName}{/fileName} files {percent}{/percent}%...",
                                { fileName: () => a, percent: () => t.percent },
                              ),
                              n,
                              a,
                            );
                          case "addFilesProgress":
                            return backgroundProgressListener(
                              i18n.A.t("Building {fileName}{/fileName} {percent}{/percent}%...", {
                                fileName: () => a,
                                percent: () => t.percent,
                              }),
                              n,
                              a,
                            );
                          case "writeJarPercentComplete":
                            return backgroundProgressListener(
                              i18n.A.t("Writing {fileName}{/fileName} {percent}{/percent}%...", {
                                fileName: () => a,
                                percent: () => t.percent,
                              }),
                              n,
                              a,
                            );
                          case "unzipBadlionAssetsReceiveRate":
                          case "unzipBadlionAssetsPercentComplete":
                            return backgroundProgressListener(
                              i18n.A.t("Unzipping Badlion assets {percent}{/percent}%...", {
                                percent: () => t.percent,
                              }),
                              n,
                            );
                          case "dependencyDownloadReceiveRate":
                          case "dependencyDownloadPercentComplete":
                          case "assetsDownloadReceiveRate":
                          case "assetsDownloadPercentComplete":
                            return backgroundProgressListener(
                              i18n.A.t(
                                "Downloading {name}{/name}: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
                                {
                                  percent: () => t.percent,
                                  name: () => t.name,
                                  bytesPerSecond: () => (0, formatters.z)(t.bytesPerSec),
                                },
                              ),
                              n,
                            );
                          case "checkNativeDependency":
                            return backgroundProgressListener(
                              i18n.A.t("Installing native dependencies for {name}{/name}...", {
                                name: () => t.name,
                              }),
                              n,
                            );
                          case "patchDownloadDownloadReceiveRate":
                          case "patchDownloadDownloadPercentComplete":
                            return backgroundProgressListener(
                              i18n.A.t(
                                "Downloading patch files: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
                                {
                                  percent: () => t.percent,
                                  bytesPerSecond: () => (0, formatters.z)(t.bytesPerSec),
                                },
                              ),
                              n,
                            );
                          case "downloadBadlionAssets":
                          case "downloadBadlionAssetsDownloadReceiveRate":
                          case "downloadBadlionAssetsDownloadPercentComplete":
                            return backgroundProgressListener(
                              i18n.A.t(
                                "Downloading Badlion asset file: {name}{/name} {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
                                {
                                  name: () => t.name,
                                  percent: () => t.percent,
                                  bytesPerSecond: () => (0, formatters.z)(t.bytesPerSec),
                                },
                              ),
                              n,
                            );
                          case "downloadBadlionAssetPatch":
                          case "downloadBadlionAssetPatchDownloadReceiveRate":
                          case "downloadBadlionAssetPatchDownloadPercentComplete":
                            return backgroundProgressListener(
                              i18n.A.t(
                                "Downloading Badlion asset patch: {name}{/name} {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
                                {
                                  name: () => t.name,
                                  percent: () => t.percent,
                                  bytesPerSecond: () => (0, formatters.z)(t.bytesPerSec),
                                },
                              ),
                              n,
                            );
                          case "patchBadlionAssetFile":
                            return backgroundProgressListener(
                              i18n.A.t("Patching Badlion Asset {name}{/name}", { name: () => t.name }),
                              n,
                            );
                          case "downloadBadlionAssetsJson":
                          case "downloadBadlionAssetsJsonDownloadReceiveRate":
                          case "downloadBadlionAssetsJsonDownloadPercentComplete":
                            return backgroundProgressListener(
                              i18n.A.t(
                                "Downloading Badlion assets json file: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
                                {
                                  percent: () => t.percent,
                                  bytesPerSecond: () => (0, formatters.z)(t.bytesPerSec),
                                },
                              ),
                              n,
                            );
                          case "downloadBadlionAssetsZipDownloadReceiveRate":
                          case "downloadBadlionAssetsZipDownloadPercentComplete":
                            return backgroundProgressListener(
                              i18n.A.t(
                                "Downloading Badlion assets zip file: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
                                {
                                  percent: () => t.percent,
                                  bytesPerSecond: () => (0, formatters.z)(t.bytesPerSec),
                                },
                              ),
                              n,
                            );
                          case "jarHashProgress":
                            return backgroundProgressListener(
                              i18n.A.t("Checking jar {percent}{/percent}%...", {
                                percent: () => t.percent,
                              }),
                              n,
                            );
                          case "checkTargetJarHashProgress":
                          case "checkBLJarHashProgress":
                          case "hashMojangJarHashProgress":
                            return backgroundProgressListener(
                              i18n.A.t("Hashing jar {percent}{/percent}%...", {
                                percent: () => t.percent,
                              }),
                              n,
                            );
                          case "readingCache":
                            return backgroundProgressListener(i18n.A.t("Reading Badlion assets cache..."), n);
                          case "loadingCache":
                            return backgroundProgressListener(i18n.A.t("Loading Badlion assets cache..."), n);
                          case "cleanupOldFiles":
                            return backgroundProgressListener(i18n.A.t("Cleaning assets directory..."), n);
                          case "checkingCache":
                            return backgroundProgressListener(
                              i18n.A.t("Loading Badlion assets cache {percent}{/percent}%...", {
                                percent: () => t.percent,
                              }),
                              n,
                            );
                          case "buildingCache":
                            return backgroundProgressListener(i18n.A.t("Building assets cache for faster startup time..."), n);
                          case "deletingBadlionAssetsZipFile":
                            return backgroundProgressListener(i18n.A.t("Cleaning up temporary Badlion assets files..."), n);
                          case "parsingAssets":
                            return backgroundProgressListener(i18n.A.t("Starting Mojang asset workers for downloading..."), n);
                          case "downloadIndividualBadlionAssets":
                            return backgroundProgressListener(
                              i18n.A.t("Downloading Badlion assets {percent}{/percent}%...", {
                                percent: () => t.percent,
                              }),
                              n,
                            );
                          case "scanningBadlionAssets":
                            return backgroundProgressListener(i18n.A.t("Checking Badlion assets..."), n);
                          case "readingBadlionAssetsJson":
                            return backgroundProgressListener(i18n.A.t("Reading Badlion assets data..."), n);
                          case "writingCache":
                            return backgroundProgressListener(i18n.A.t("Writing Badlion assets cache to disk..."), n);
                          case "parsingDependencies":
                            return backgroundProgressListener(
                              i18n.A.t("Parsing dependencies needed to launch Minecraft..."),
                              n,
                            );
                          case "verifyJar":
                            return backgroundProgressListener(
                              i18n.A.t("Verifying {fileName}{/fileName}...", { fileName: () => a }),
                              n,
                              a,
                            );
                          case "contactingPatchingServer":
                            return backgroundProgressListener(i18n.A.t("Contacting patch servers..."), n);
                          case "readingPatchData":
                            return backgroundProgressListener(i18n.A.t("Checking patch data..."), n);
                          case "checkingJSON":
                            return backgroundProgressListener(i18n.A.t("Loading json..."), n);
                          case "creatingDirectory":
                          case "creatingPatchingDirectory":
                            return backgroundProgressListener(i18n.A.t("Creating output directory..."), n);
                          case "writingJsonFile":
                            return backgroundProgressListener(i18n.A.t("Writing json file..."), n);
                          case "fetchingUpdateInformation":
                            return backgroundProgressListener("Fetching Update Information...", n);
                        }
                      } catch (l) {
                        (console.log("error with background jar progress callback", l),
                          launcherApp.logger.error(
                            "error with background jar progress callback",
                            l,
                          ));
                      }
                    },
                    (n) => {
                      (appEntry.M.dispatch(hideModal("jar-patcher")),
                        launcherApp.logger.verbose(
                          "checkForBackgroundJarUpdates called: uuid, res: ",
                          e,
                          n,
                        ));
                      const r = Object.keys(n).map((e) => e);
                      Object.values(n).forEach((e, n) => {
                        switch (e) {
                          case 0:
                            launcherApp.logger.info(
                              "Badlion Assets are done updating for version",
                              r[n],
                            );
                            break;
                          case -36:
                            break;
                          default:
                            (appEntry.M.dispatch((0, minecraftSlice.M6)(`${errorCodes.si} ${e} - MC Version: ${r[n]}`)),
                              launcherApp.logger.error(`${errorCodes.si} ${e} - MC Version: ${r[n]}`));
                        }
                        n === r.length - 1 &&
                          (appEntry.M.getState().minecraftUpdater.mcUpdatingJar &&
                            (appEntry.M.dispatch((0, mcUpdaterSlice.Oe)(!1)),
                            appEntry.M.dispatch(
                              (0, minecraftSlice.DI)(
                                r.length > 1
                                  ? i18n.A.t(
                                      "Background patching is complete for the following versions: %s.",
                                      r.join(", "),
                                    )
                                  : i18n.A.t(
                                      "Background patching is complete for Minecraft %s.",
                                      r.join(", "),
                                    ),
                              ),
                            )),
                          t(r));
                      });
                    },
                  ))));
          },
          checkForJarUpdates = async (e, t, n, r, o, m, onSuccess) => {
            window.electronMode &&
              launcherApp &&
              (await launcherApp.invokeLaunchAppMethod(
                "checkForJarUpdates",
                e || "",
                t,
                n,
                r,
                o,
                m,
                (e) => {
                  const t = JSON.parse(e),
                    n = t.type,
                    r = t.extra_data;
                  console.log("jsonData", t, Date.now());
                  let o = "BLClient.jar";
                  r && (o = r.fileName);
                  try {
                    switch (n) {
                      case "updateFound": {
                        modalResetListener();
                        const e = a.jsonStorage.get("client_hide_jar_patching");
                        (appEntry.M.dispatch((0, mcUpdaterSlice.Oe)(!0)),
                          appEntry.M.dispatch((0, mcUpdaterSlice.Hf)(!1)),
                          appEntry.M.dispatch((0, mcUpdaterSlice.uP)(!1)),
                          e || appEntry.M.dispatch(showModal("jar-patcher")),
                          appEntry.M.dispatch((0, minecraftSlice.Ts)()),
                          modalProgressListener(
                            i18n.A.t(
                              "Applying new jar patch... this may take a few minutes. Please be patient.",
                            ),
                            "baseCheck",
                          ));
                        break;
                      }
                      case "assetsUpdateFound":
                        appEntry.M.dispatch((0, mcUpdaterSlice.N9)(!0));
                        break;
                      case "checkAssets":
                        return modalProgressListener(
                          i18n.A.t("Processing Minecraft assets {percent}{/percent}%...", {
                            percent: () => t.percent,
                          }),
                          n,
                        );
                      case "downloadAssets":
                        return modalProgressListener(
                          i18n.A.t("Downloading Minecraft assets {percent}{/percent}%...", {
                            percent: () => t.percent,
                          }),
                          n,
                        );
                      case "buildCache":
                        return modalProgressListener(
                          i18n.A.t(
                            "Building assets cache for faster startup time {percent}{/percent}%...",
                            { percent: () => t.percent },
                          ),
                          n,
                        );
                      case "patchDataProgress":
                        return modalProgressListener(
                          i18n.A.t(
                            "Reading {fileName}{/fileName} patch data {percent}{/percent}%...",
                            { fileName: () => o, percent: () => t.percent },
                          ),
                          n,
                          o,
                        );
                      case "loadOriginalJarProgress":
                        return modalProgressListener(
                          i18n.A.t(
                            "Loading {fileName}{/fileName} files to be patched {percent}{/percent}%...",
                            { fileName: () => o, percent: () => t.percent },
                          ),
                          n,
                          o,
                        );
                      case "copyJarProgress":
                        return modalProgressListener(
                          i18n.A.t(
                            "Loading {fileName}{/fileName} files to be copied {percent}{/percent}%...",
                            { fileName: () => o, percent: () => t.percent },
                          ),
                          n,
                          o,
                        );
                      case "patchFilesProgress":
                        return modalProgressListener(
                          i18n.A.t("Patching {fileName}{/fileName} files {percent}{/percent}%...", {
                            fileName: () => o,
                            percent: () => t.percent,
                          }),
                          n,
                          o,
                        );
                      case "addFilesProgress":
                        return modalProgressListener(
                          i18n.A.t("Building {fileName}{/fileName} {percent}{/percent}%...", {
                            fileName: () => o,
                            percent: () => t.percent,
                          }),
                          n,
                          o,
                        );
                      case "writeJarPercentComplete":
                        return modalProgressListener(
                          i18n.A.t("Writing {fileName}{/fileName} {percent}{/percent}%...", {
                            fileName: () => o,
                            percent: () => t.percent,
                          }),
                          n,
                          o,
                        );
                      case "unzipBadlionAssetsReceiveRate":
                      case "unzipBadlionAssetsPercentComplete":
                        return modalProgressListener(
                          i18n.A.t("Unzipping Badlion assets {percent}{/percent}%...", {
                            percent: () => t.percent,
                          }),
                          n,
                        );
                      case "dependencyDownloadReceiveRate":
                      case "dependencyDownloadPercentComplete":
                      case "assetsDownloadReceiveRate":
                      case "assetsDownloadPercentComplete":
                        return modalProgressListener(
                          i18n.A.t(
                            "Downloading {name}{/name}: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
                            {
                              percent: () => t.percent,
                              name: () => t.name,
                              bytesPerSecond: () => (0, formatters.z)(t.bytesPerSec),
                            },
                          ),
                          n,
                        );
                      case "checkNativeDependency":
                        return modalProgressListener(
                          i18n.A.t("Installing native dependencies for {name}{/name}...", {
                            name: () => t.name,
                          }),
                          n,
                        );
                      case "patchDownloadDownloadReceiveRate":
                      case "patchDownloadDownloadPercentComplete":
                        return modalProgressListener(
                          i18n.A.t(
                            "Downloading patch files: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
                            {
                              percent: () => t.percent,
                              bytesPerSecond: () => (0, formatters.z)(t.bytesPerSec),
                            },
                          ),
                          n,
                        );
                      case "downloadBadlionAssets":
                      case "downloadBadlionAssetsDownloadReceiveRate":
                      case "downloadBadlionAssetsDownloadPercentComplete":
                        return modalProgressListener(
                          i18n.A.t(
                            "Downloading Badlion asset file: {name}{/name} {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
                            {
                              name: () => t.name,
                              percent: () => t.percent,
                              bytesPerSecond: () => (0, formatters.z)(t.bytesPerSec),
                            },
                          ),
                          n,
                        );
                      case "downloadBadlionAssetPatch":
                      case "downloadBadlionAssetPatchDownloadReceiveRate":
                      case "downloadBadlionAssetPatchDownloadPercentComplete":
                        return modalProgressListener(
                          i18n.A.t(
                            "Downloading Badlion asset patch: {name}{/name} {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
                            {
                              name: () => t.name,
                              percent: () => t.percent,
                              bytesPerSecond: () => (0, formatters.z)(t.bytesPerSec),
                            },
                          ),
                          n,
                        );
                      case "patchBadlionAssetFile":
                        return modalProgressListener(
                          i18n.A.t("Patching Badlion Asset {name}{/name}", { name: () => t.name }),
                          n,
                        );
                      case "downloadBadlionAssetsJson":
                      case "downloadBadlionAssetsJsonDownloadReceiveRate":
                      case "downloadBadlionAssetsJsonDownloadPercentComplete":
                        return modalProgressListener(
                          i18n.A.t(
                            "Downloading Badlion assets json file: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
                            {
                              percent: () => t.percent,
                              bytesPerSecond: () => (0, formatters.z)(t.bytesPerSec),
                            },
                          ),
                          n,
                        );
                      case "downloadBadlionAssetsZipDownloadReceiveRate":
                      case "downloadBadlionAssetsZipDownloadPercentComplete":
                        return modalProgressListener(
                          i18n.A.t(
                            "Downloading Badlion assets zip file: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
                            {
                              percent: () => t.percent,
                              bytesPerSecond: () => (0, formatters.z)(t.bytesPerSec),
                            },
                          ),
                          n,
                        );
                      case "jarHashProgress":
                        return modalProgressListener(
                          i18n.A.t("Checking jar {percent}{/percent}%...", {
                            percent: () => t.percent,
                          }),
                          n,
                        );
                      case "checkTargetJarHashProgress":
                      case "checkBLJarHashProgress":
                      case "hashMojangJarHashProgress":
                        return modalProgressListener(
                          i18n.A.t("Hashing jar {percent}{/percent}%...", {
                            percent: () => t.percent,
                          }),
                          n,
                        );
                      case "readingCache":
                        return modalProgressListener(i18n.A.t("Reading Badlion assets cache..."), n);
                      case "loadingCache":
                        return modalProgressListener(i18n.A.t("Loading Badlion assets cache..."), n);
                      case "cleanupOldFiles":
                        return modalProgressListener(i18n.A.t("Cleaning assets directory..."), n);
                      case "checkingCache":
                        return modalProgressListener(
                          i18n.A.t("Loading Badlion assets cache {percent}{/percent}%...", {
                            percent: () => t.percent,
                          }),
                          n,
                        );
                      case "buildingCache":
                        return modalProgressListener(i18n.A.t("Building assets cache for faster startup time..."), n);
                      case "deletingBadlionAssetsZipFile":
                        return modalProgressListener(i18n.A.t("Cleaning up temporary Badlion assets files..."), n);
                      case "parsingAssets":
                        return modalProgressListener(i18n.A.t("Starting Mojang asset workers for downloading..."), n);
                      case "downloadIndividualBadlionAssets":
                        return modalProgressListener(
                          i18n.A.t("Downloading Badlion assets {percent}{/percent}%...", {
                            percent: () => t.percent,
                          }),
                          n,
                        );
                      case "scanningBadlionAssets":
                        return modalProgressListener(i18n.A.t("Checking Badlion assets..."), n);
                      case "readingBadlionAssetsJson":
                        return modalProgressListener(i18n.A.t("Reading Badlion assets data..."), n);
                      case "writingCache":
                        return modalProgressListener(i18n.A.t("Writing Badlion assets cache to disk..."), n);
                      case "parsingDependencies":
                        return modalProgressListener(i18n.A.t("Parsing dependencies needed to launch Minecraft..."), n);
                      case "verifyJar":
                        return modalProgressListener(
                          i18n.A.t("Verifying {fileName}{/fileName}...", { fileName: () => o }),
                          n,
                          o,
                        );
                      case "contactingPatchingServer":
                        return modalProgressListener(i18n.A.t("Contacting patch servers..."), n);
                      case "readingPatchData":
                        return modalProgressListener(i18n.A.t("Checking patch data..."), n);
                      case "checkingJSON":
                        return modalProgressListener(i18n.A.t("Loading json..."), n);
                      case "creatingDirectory":
                      case "creatingPatchingDirectory":
                        return modalProgressListener(i18n.A.t("Creating output directory..."), n);
                      case "writingJsonFile":
                        return modalProgressListener(i18n.A.t("Writing json file..."), n);
                      case "cancellingBackgroundPatching":
                        return modalProgressListener(i18n.A.t("Waiting for background patching to stop..."), n);
                    }
                  } catch (l) {
                    (console.log("error with jar progress callback", l),
                      launcherApp.logger.error("error with jar progress callback", l));
                  }
                },
                (t) => {
                  if (
                    (modalProgressListener(i18n.A.t("Update done."), "updateDone"),
                    appEntry.M.dispatch((0, mcUpdaterSlice.Oe)(!1)),
                    appEntry.M.dispatch(hideModal("jar-patcher")),
                    launcherApp.logger.verbose("checkForJarUpdates called: uuid, res: ", e, t),
                    0 === t)
                  )
                    onSuccess();
                  else
                    switch ((appEntry.M.dispatch((0, minecraftSlice.Bj)()), t)) {
                      case -23:
                        return (0, u.Qg)(`${errorCodes.Dn} ${t}`);
                      case -25:
                        return (0, u.ui)(`${errorCodes.u6}`);
                      case -9:
                      case -13:
                      case -26:
                        return (0, u.Xk)(`${errorCodes.rh}`);
                      case -27:
                        return appEntry.M.dispatch((0, mcUpdaterSlice.Qg)());
                      case -31:
                        return appEntry.M.dispatch(showModal("beta-access"));
                      case -29:
                        return (0, u.Qg)(`${errorCodes.k7} ${t}`);
                      case -32:
                        return (
                          appEntry.M.dispatch((0, l.a)({ callback: backgroundProgressListener })),
                          void appEntry.M.dispatch(f("offline-mode-modal"))
                        );
                      case -33:
                        return (0, u.ui)(`${errorCodes.g2}`);
                      case -34:
                        return (0, u.ui)(`${errorCodes.VK}`);
                      case -36:
                        return;
                      default:
                        (0, u.Qg)(`${errorCodes.si} ${t}`);
                    }
                },
              ));
          };
        resolve();
      } catch (f) {
        resolve(f);
      }
    });
  },
};
