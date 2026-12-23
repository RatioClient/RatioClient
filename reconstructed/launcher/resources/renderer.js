// Shared renderer slice for the reconstructed launcher.
//
// Mirrors the recovered 4.5.12 structure: the boot (updater) window role
// comes from the URL (index.html = boot/updater window). The window markup
// files are the original 4.5.12 markup copied verbatim from
// reference/asar/app (provenance in recovered/assets/README.md); every one
// of them loads this shim, but the original script bundles (app.js, chat.js,
// static/js/main.*.js) are not redistributed, so this shim injects the
// reconstructed bundles built by reconstructed/renderer/build.js instead.
// The honest status page is kept for windows with no reconstructed bundle.
(function () {
  'use strict';

  const root = document.getElementById('root');
  const path = location.pathname;
  const isBootWindow = path.endsWith('index.html');
  const isMainWindow = path.endsWith('app.html');
  const isChatWindow = path.endsWith('chat.html');

  function injectBundle(src) {
    const script = document.createElement('script');
    script.src = src;
    document.body.appendChild(script);
  }

  function el(tag, className, text) {
    const node = document.createElement(tag);
    if (className) node.className = className;
    if (text !== undefined) node.textContent = text;
    return node;
  }

  if (isMainWindow || isChatWindow) {
    // Main/chat window slice: the reconstructed renderer bundle renders the
    // full launcher UI into #root (renderer lane build artifacts, kept under
    // resources/ next to the markup they attach to).
    injectBundle(isMainWindow ? './renderer-app.js' : './chat-app.js');
    return;
  }

  if (!isBootWindow) {
    // Status page fallback: it reports the core state, runtime versions, and
    // the recovered IPC surface state (kept in sync with src/main.ts).
    (async () => {
      const box = el('div', 'box');
      box.appendChild(el('h1', undefined, 'Wing launcher'));
      const coreEl = el('p', undefined, 'checking launcher core…');
      box.appendChild(coreEl);
      try {
        const loaded = await window.launcherApp.appLoaded();
        coreEl.textContent = loaded
          ? 'launcher core: loaded'
          : 'launcher core: not available (boot gate routed here)';
      } catch (err) {
        coreEl.textContent = 'launcher core status unavailable: ' + err.message;
      }
      const v = window.launcherApp.versions;
      box.appendChild(el('p', 'surface',
        'app ' + (v.app() || 'n/a') + ' · electron ' + v.electron() +
        ' · chrome ' + v.chrome() + ' · node ' + v.node()));
      box.appendChild(el('h2', undefined, 'Recovered IPC surface'));
      box.appendChild(el('p', undefined,
        'State mirrors src/main.ts (source of truth). Not-reconstructed channels reject on call.'));
      const impl = el('ul', 'surface');
      const notImpl = el('ul', 'surface dim');
      // Keep in sync with registerIpc() in src/main.ts.
      ['echo', 'app-loaded', 'updater-mounted', 'check-for-updates', 'open-main-window',
        'kill-application', 'badlion-shutdown', 'titlebar-minimize', 'titlebar-close',
        'titlebar-resize', 'json-storage-get-database', 'json-storage-set-value',
        'invoke-launch-app-method', 'send-streams-request', 'show-chat-window',
        'hide-chat-window', 'minimize-chat-window', 'get-chat-window-open',
        'get-main-window-open', 'get-main-window-focused', 'get-chat-window-focused',
        'main-window-show', 'main-window-hide', 'dispatch-auth-change-to-windows',
      ].forEach((c) => impl.appendChild(el('li', undefined, c)));
      // Keep in sync with the notReconstructed set in src/main.ts.
      ['microsoft-oauth-flow-start', 'microsoft-oauth-cancel', 'microsoft-new-oauth-flow-start',
        'microsoft-new-oauth-flow-account-info', 'start-on-system-boot', 'get-server-list-file',
        'get-single-player-list-file', 'get-single-player-worlds-json',
        'set-single-player-worlds-json', 'settings-update', 'chat-settings-update',
        'router-navigate', 'backend-auth-state-complete',
      ].forEach((c) => notImpl.appendChild(el('li', undefined, c)));
      box.appendChild(el('p', 'surface-label', 'implemented:'));
      box.appendChild(impl);
      box.appendChild(el('p', 'surface-label', 'not reconstructed:'));
      box.appendChild(notImpl);
      root.appendChild(box);
    })();
    return;
  }

  // Boot window slice: recovered updater states (senders live in the original
  // main process bundle) plus the boot gate. Renderer-side literals exist only
  // for update-available / update-not-available in the original app bundle;
  // the remaining states are subscribed defensively (reconnaissance/RENDERER.md).
  const box = el('div', 'box');
  box.appendChild(el('h1', undefined, 'Wing launcher'));
  const statusEl = el('p', undefined, 'booting…');
  const bar = el('div', 'bar');
  bar.hidden = true;
  const barfill = el('div', 'barfill');
  bar.appendChild(barfill);
  const checkbtn = el('button', undefined, 'Check for updates');
  checkbtn.hidden = true;
  box.appendChild(statusEl);
  box.appendChild(bar);
  box.appendChild(checkbtn);
  root.appendChild(box);

  const setStatus = (line) => {
    statusEl.textContent = line;
  };

  const onUpdaterEvent = (channel, render) => {
    window.launcherApp.ipcBridge.on(channel, (data) => render(data));
  };

  onUpdaterEvent('checking-for-update', () => setStatus('Checking for updates…'));
  onUpdaterEvent('update-available', () => {
    setStatus('Update available — downloading…');
    bar.hidden = false;
  });
  onUpdaterEvent('update-not-available', () => {
    setStatus('No update available at this time');
    bar.hidden = true;
    checkbtn.hidden = false;
    runJarBtn.hidden = false;
  });
  onUpdaterEvent('download-progress', (data) => {
    const percent = Math.round((data && data.percent) || 0);
    setStatus('Downloading update… ' + percent + '%');
    barfill.style.width = percent + '%';
  });
  onUpdaterEvent('update-downloaded', () => {
    setStatus('Update downloaded — installing on next launch');
    bar.hidden = true;
  });
  onUpdaterEvent('error', () => {
    setStatus('Update check failed (non-fatal)');
    bar.hidden = true;
    checkbtn.hidden = false;
    runJarBtn.hidden = false;
  });

  checkbtn.addEventListener('click', () => {
    checkbtn.hidden = true;
    window.launcherApp.ipcBridge.invoke('check-for-updates');
  });

  // Jar-update phase machine (recovered from webpack module 34205; see
  // reconnaissance/RENDERER.md). The 54 raw patcher states in this order map
  // onto 9 UI phases; the patcher reports raw state names through the
  // checkForJarUpdates data callback as {type, extra_data} JSON.
  const JAR_RAW_STATES = [
    'baseCheck', 'cancellingBackgroundPatching',
    'hashMojangJarHashProgress', 'jarHashProgress', 'checkTargetJarHashProgress',
    'contactingPatchingServer', 'readingPatchData', 'checkingJSON',
    'creatingDirectory', 'creatingPatchingDirectory', 'writingJsonFile',
    'scanningBadlionAssets', 'readingBadlionAssetsJson', 'downloadBadlionAssetsJson',
    'downloadBadlionAssetsJsonDownloadReceiveRate', 'downloadBadlionAssetsJsonDownloadPercentComplete',
    'readingCache', 'loadingCache', 'cleanupOldFiles', 'checkingCache',
    'downloadBadlionAssets', 'downloadBadlionAssetsDownloadReceiveRate',
    'downloadBadlionAssetsDownloadPercentComplete', 'downloadBadlionAssetsZipDownloadReceiveRate',
    'downloadBadlionAssetsZipDownloadPercentComplete', 'downloadBadlionAssetPatch',
    'downloadBadlionAssetPatchDownloadReceiveRate', 'downloadBadlionAssetPatchDownloadPercentComplete',
    'patchBadlionAssetFile', 'unzipBadlionAssetsPercentComplete', 'deletingBadlionAssetsZipFile',
    'downloadIndividualBadlionAssets', 'buildingCache', 'buildCache', 'writingCache',
    'parsingDependencies', 'dependencyDownloadReceiveRate', 'dependencyDownloadPercentComplete',
    'checkNativeDependency',
    'assetsDownloadReceiveRate', 'assetsDownloadPercentComplete', 'parsingAssets',
    'checkAssets', 'downloadAssets',
    'patchDownloadDownloadReceiveRate', 'patchDownloadDownloadPercentComplete',
    'patchDataProgress', 'loadOriginalJarProgress', 'patchFilesProgress', 'copyJarProgress',
    'addFilesProgress', 'verifyJar', 'writeJarPercentComplete',
    'updateDone',
  ];
  const JAR_PHASES = [
    { key: 'baseCheck', count: 2 },
    { key: 'checkingVersion', count: 3 },
    { key: 'prepareForUpdate', count: 6 },
    { key: 'badlionAssets', count: 24 },
    { key: 'downloadMcDependencies', count: 4 },
    { key: 'downloadGameAssets', count: 5 },
    { key: 'downloadPatch', count: 2 },
    { key: 'patchFiles', count: 7 },
    { key: 'completed', count: 1 },
  ];

  const jarbox = el('div', 'jarphases');
  jarbox.hidden = true;
  box.appendChild(jarbox);
  const phaseRows = JAR_PHASES.map((phase) => {
    const row = el('div', 'phase');
    row.appendChild(el('span', 'phase-label', phase.key));
    const pbar = el('div', 'phase-bar');
    const pfill = el('div');
    pbar.appendChild(pfill);
    row.appendChild(pbar);
    jarbox.appendChild(row);
    return { phase, fill: pfill };
  });

  // Map a raw patcher state to per-phase progress: earlier phases full,
  // current phase partial, later phases empty. Unknown states are ignored.
  const onJarRawState = (rawName) => {
    const idx = JAR_RAW_STATES.indexOf(rawName);
    if (idx < 0) return;
    jarbox.hidden = false;
    let acc = 0;
    for (const { phase, fill } of phaseRows) {
      if (idx >= acc + phase.count) fill.style.width = '100%';
      else if (idx >= acc) fill.style.width = Math.round(((idx - acc + 1) / phase.count) * 100) + '%';
      else fill.style.width = '0%';
      acc += phase.count;
    }
  };

  // Run a jar update check through the recovered bridge. Argument semantics
  // for checkForJarUpdates beyond the trailing callbacks are not recovered
  // yet (RENDERER.md); neutral placeholders are sent. Until the native core
  // is reconstructed the call completes without callbacks; the promise then
  // reports the honest unavailable state.
  const runJarBtn = el('button', undefined, 'Run jar update check');
  runJarBtn.hidden = true;
  box.appendChild(runJarBtn);
  runJarBtn.addEventListener('click', () => {
    runJarBtn.hidden = true;
    setStatus('Checking for jar updates…');
    let jarDoneFired = false;
    window.launcherApp
      .invokeLaunchAppMethod(
        'checkForJarUpdates',
        '', null, null, null, null, null,
        (data) => {
          try {
            const parsed = typeof data === 'string' ? JSON.parse(data) : data;
            if (parsed && parsed.type === 'updateFound') setStatus('Jar update found');
            else if (parsed && typeof parsed.type === 'string') onJarRawState(parsed.type);
          } catch {
            // non-JSON progress payload; nothing to map
          }
        },
        (result, code) => {
          jarDoneFired = true;
          jarbox.hidden = true;
          phaseRows.forEach(({ fill }) => { fill.style.width = '0%'; });
          if (code === 0) setStatus('Update done.');
          else {
            setStatus('Jar update check finished with code ' + code);
            runJarBtn.hidden = false;
          }
          void result;
        },
      )
      .then(() => {
        if (!jarDoneFired) {
          jarbox.hidden = true;
          setStatus('Jar update check unavailable: native core not reconstructed yet');
          runJarBtn.hidden = false;
        }
      });
  });

  // Boot gate recovered from app/updater.js: ask whether the launcher core
  // loaded; on failure proceed to the main window which displays the error
  // state.
  (async () => {
    try {
      window.launcherApp.ipcBridge.invoke('updater-mounted');
      const loaded = await window.launcherApp.appLoaded();
      if (!loaded) {
        setStatus('launcher core not available, opening main window…');
        await window.launcherApp.ipcBridge.invoke('open-main-window');
      } else {
        setStatus('Checking for updates…');
      }
    } catch (err) {
      setStatus('boot error: ' + err.message);
    }
  })();
})();
