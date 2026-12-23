/**
 * Recovery of module 63016 (main.a563641a.js) - client launch orchestrator.
 * Export A (launchClient) is the Play-button entry: refuses to run when
 * invokeLaunchAppMethod("isClientOpen") reports the client is open (error code
 * constant og = "Client is already open."), reads betaJar/testJar/optifine from
 * jsonStorage, checks invokeLaunchAppMethod("hasOptifineInstalled", ...) and if
 *         needed runs invokeLaunchAppMethod("installOptifine", ...) with its progress
 * events (optifineDownloadPercentComplete, mojangJar/JSONDownload*,
 * checkingOptifineUrl, parsingOptifineWebsite, checkingVanillaVersion,
 * installingOptifine), then starts the jar update through 65094 and hands over to
 * the launchClient module 24076 with {version, betaJar, testJar, blcVersionNumber
 * (clientVersions.Q.BLC4), optifine, progress, callback, quickLaunchServer}.
 * Naming note: inner minified locals e/t/n/r/o/a/s/c of runJarUpdateAndLaunch are
 * (uuid, mcVersion, betaJar, testJar, blcVersionNumber, optifine,
 * setProgressMessage, quickLaunchServer) per the launchClient call; they stay
 * minified because they shadow the module-scope requires.
 */
var webpackModule63016 = {
    63016: (e, t, n) => {
    "use strict";
    n.a(e, async (e, r) => {
      try {
        n.d(t, { A: () => launchClient });
        var appUtils = n(55799),
          a = n(35908),
          i = n(65094),
          s = n(59063),
          l = n(24076),
          appEntry = n(80434),
          c = n(50188),
          i18n = n(38516),
          formatters = n(15166),
          h = n(81839),
          mcUpdaterSlice = n(69448),
          clientVersions = n(10194),
          asyncImports = e([i, s, l, appEntry, clientVersions]);
        [i, s, l, appEntry, clientVersions] = asyncImports.then ? (await asyncImports)() : asyncImports;
        const { showModal: showModal, hideModal: hideModal } = a.modalModule,
          runJarUpdateAndLaunch = (e, t, n, r, appUtils, a, s, c) => {
            (0, i.Ay)(e, t, n, r, appUtils, a, () => {
              (launcherApp.logger.info("completed jarUpdate call"), appEntry.M.dispatch((0, h.nV)()));
              let e = !1;
              return (0, l.Ay)({
                version: t,
                optifine: a,
                betaJar: n,
                testJar: r,
                blcVersionNumber: appUtils,
                progress: (t) => {
                  const n = JSON.parse(t),
                    r = n.type;
                  switch (
                    (console.log("jsonData", n, Date.now()),
                    e ||
                      "assetsUpdateFound" !== r ||
                      appEntry.M.getState().minecraftUpdater.BLUpdatingAfterJar ||
                      (appEntry.M.dispatch(showModal("launch-message")), (e = !0)),
                    r)
                  ) {
                    case "assetsUpdateFound":
                      (appEntry.M.dispatch((0, h.Ts)()),
                        appEntry.M.dispatch((0, mcUpdaterSlice.Oe)(!1)),
                        appEntry.M.dispatch((0, mcUpdaterSlice.Hf)(!0)),
                        appEntry.M.dispatch((0, mcUpdaterSlice.uP)(!1)),
                        appEntry.M.dispatch((0, mcUpdaterSlice.N9)(!1)),
                        s(
                          i18n.A.t(
                            "Applying new Badlion asset patch... this may take a few minutes. Please be patient.",
                          ),
                        ));
                      break;
                    case "readingBadlionAssetsJson":
                      return s(i18n.A.t("Reading Badlion assets data..."));
                    case "downloadBadlionAssetsJson":
                    case "downloadBadlionAssetsJsonDownloadReceiveRate":
                    case "downloadBadlionAssetsJsonDownloadPercentComplete":
                      return s(
                        i18n.A.t("Downloading Badlion assets json file: "),
                        (0, formatters.z)(n.bytesPerSec),
                      );
                    case "readingCache":
                      return s(i18n.A.t("Reading Badlion assets cache..."));
                    case "loadingCache":
                      return s(i18n.A.t("Loading Badlion assets cache..."));
                    case "cleanupOldFiles":
                      return s(i18n.A.t("Cleaning assets directory..."));
                    case "checkingCache":
                      return s(
                        i18n.A.t("Loading Badlion assets cache: {percent}{/percent}%...", {
                          percent: () => n.percent,
                        }),
                      );
                    case "downloadBadlionAssets":
                    case "downloadBadlionAssetsDownloadReceiveRate":
                    case "downloadBadlionAssetsDownloadPercentComplete":
                      return s(
                        i18n.A.t(
                          "Downloading Badlion asset file: {name}{/name}: {percent}{/percent}%...",
                          { name: () => n.name, percent: () => n.percent },
                        ),
                        (0, formatters.z)(n.bytesPerSec),
                      );
                    case "downloadBadlionAssetPatch":
                    case "downloadBadlionAssetPatchDownloadReceiveRate":
                    case "downloadBadlionAssetPatchDownloadPercentComplete":
                      return s(
                        i18n.A.t(
                          "Downloading Badlion asset patch: {name}{/name}: {percent}{/percent}%...",
                          { name: () => n.name, percent: () => n.percent },
                        ),
                        (0, formatters.z)(n.bytesPerSec),
                      );
                    case "patchBadlionAssetFile":
                      return s(
                        i18n.A.t("Patching Badlion Asset: {name}{/name}", { name: () => n.name }),
                      );
                    case "buildingCache":
                      return s(i18n.A.t("Building assets cache for faster startup time..."));
                  }
                },
                callback: () => {
                  (launcherApp.logger.info("Badlion Assets are done updating"),
                    appEntry.M.dispatch((0, mcUpdaterSlice.Hf)(!1)),
                    appEntry.M.dispatch(hideModal("launch-message")),
                    appEntry.M.getState().minecraft.stopLaunch
                      ? appEntry.M.dispatch((0, h.Vw)())
                      : appEntry.M.dispatch((0, h.hu)()));
                },
                quickLaunchServer: c,
              });
            });
          },
          launchClient = async (e, t, n, r) => {
            if (await launcherApp.invokeLaunchAppMethod("isClientOpen"))
              return void (0, s.ui)(c.og);
            const a = appUtils.jsonStorage.get("betaJar"),
              i = appUtils.jsonStorage.get("testJar"),
              l = clientVersions.Q.BLC4,
              h = appUtils.jsonStorage.get("optifine");
            launcherApp.invokeLaunchAppMethod("hasOptifineInstalled", t, a, i, l, (appUtils) => {
              if ((launcherApp.logger.info("hasOptifineInstalled result", appUtils), 0 === appUtils))
                return (
                  launcherApp.logger.info("optifine already installed, launching client"),
                  void b(e, t, a, i, l, h, n, r)
                );
              (launcherApp.logger.info("patching optifine"),
                n(
                  i18n.A.t(
                    "Downloading and installing optifine... this may take a few minutes. Please be patient.",
                  ),
                ),
                appEntry.M.dispatch(showModal("optifine-installer")),
                appEntry.M.dispatch((0, mcUpdaterSlice.Oe)(!1)),
                appEntry.M.dispatch((0, mcUpdaterSlice.Hf)(!1)),
                appEntry.M.dispatch((0, mcUpdaterSlice.uP)(!0)));
              launcherApp.invokeLaunchAppMethod(
                "installOptifine",
                t,
                a,
                i,
                l,
                (e) => {
                  const t = JSON.parse(e);
                  switch (t.type) {
                    case "optifineDownloadPercentComplete":
                      return n(
                        i18n.A.t(
                          "Downloading Optifine: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
                          { percent: () => t.percent, bytesPerSecond: () => (0, formatters.z)(0) },
                        ),
                      );
                    case "mojangJarDownloadPercentComplete":
                      return n(
                        i18n.A.t(
                          "Downloading vanilla jar: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
                          { percent: () => t.percent, bytesPerSecond: () => (0, formatters.z)(0) },
                        ),
                      );
                    case "mojangJSONDownloadPercentComplete":
                      return n(
                        i18n.A.t(
                          "Downloading vanilla json: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
                          { percent: () => t.percent, bytesPerSecond: () => (0, formatters.z)(0) },
                        ),
                      );
                    case "optifineDownloadReceiveRate":
                      return n(
                        i18n.A.t(
                          "Downloading Optifine: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
                          { percent: () => 0, bytesPerSecond: () => (0, formatters.z)(t.bytesPerSec) },
                        ),
                      );
                    case "mojangJarDownloadReceiveRate":
                      return n(
                        i18n.A.t(
                          "Downloading vanilla jar: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
                          { percent: () => 0, bytesPerSecond: () => (0, formatters.z)(t.bytesPerSec) },
                        ),
                      );
                    case "mojangJSONDownloadReceiveRate":
                      return n(
                        i18n.A.t(
                          "Downloading vanilla json: {percent}{/percent}% ({bytesPerSecond}{/bytesPerSecond})...",
                          { percent: () => 0, bytesPerSecond: () => (0, formatters.z)(t.bytesPerSec) },
                        ),
                      );
                    case "checkingOptifineUrl":
                      return n(
                        i18n.A.t(
                          "Checking the Optifine website to find the latest Badlion Client compatible Optifine version...",
                        ),
                      );
                    case "parsingOptifineWebsite":
                      return n(i18n.A.t("Parsing the Optifine website information we received..."));
                    case "checkingVanillaVersion":
                      return n(i18n.A.t("Checking if vanilla Minecraft is installed..."));
                    case "installingOptifine":
                      return n(
                        i18n.A.t(
                          "Running Optifine installer...this may take a few minutes. Please be patient.",
                        ),
                      );
                  }
                },
                (appUtils) => {
                  (launcherApp.logger.info(
                    "optifine has been installed, launching client, result: ",
                    appUtils,
                  ),
                    appEntry.M.dispatch(hideModal("optifine-installer")),
                    appEntry.M.dispatch((0, mcUpdaterSlice.uP)(!1)),
                    b(e, t, a, i, l, 0 === appUtils, n, r));
                },
              );
            });
          };
        r();
      } catch (showModal) {
        r(showModal);
      }
    });
  },
};
