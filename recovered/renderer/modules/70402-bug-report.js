/**
 * Recovery of module 70402 (main.a563641a.js) - bug report navigation helper.
 * If the app loaded (launcherApp.appLoaded()), invokes launchApp "submitLogs" and
 * navigates to /bug-report?link=<uploaded-url> through the entry history (80434
 * export b); otherwise navigates to /bug-report directly. Used by the error modal
 * family (15041).
 */
var webpackModule70402 = {
    70402: (e, t, n) => {
    "use strict";
    n.a(e, async (e, r) => {
      try {
        n.d(t, { A: () => submitLogs });
        var appEntry = n(80434),
          asyncImport = e([appEntry]);
        appEntry = (asyncImport.then ? (await asyncImport)() : asyncImport)[0];
        const bugReportPath = "/bug-report",
          submitLogs = async (onCancelled) => {
            "undefined" !== typeof launcherApp && (await launcherApp.appLoaded())
              ? launcherApp.invokeLaunchAppMethod("submitLogs", (resultCode, uploadUrl) => {
                  if ((onCancelled && onCancelled(), 0 === resultCode)) {
                    let link = "";
                    ((link = encodeURI(`${bugReportPath}?link=${uploadUrl}`)), appEntry.b.push(link));
                  } else appEntry.b.push(bugReportPath);
                })
              : (onCancelled && onCancelled(), appEntry.b.push(bugReportPath));
          };
        r();
      } catch (i) {
        r(i);
      }
    });
  },
};
