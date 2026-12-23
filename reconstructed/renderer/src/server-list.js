/**
 * Quick-launch multiplayer server slots and the servers.dat import flow,
 * recovered from the 4.5.12 bundle (app/static/js/main.a563641a.js module
 * 53813, declared at offset 1959659).
 *
 * Recovered constants: 10 server slots (w), 3 singleplayer world slots (k)
 * and a 6e4 ms retry delay (C). Exports Ay (the component) / Io (w).
 *
 * Flow (recovered call order):
 * - load() = recovered G(): QuickLaunchService.getItems({jwt}) —
 *   - payload.err === "User not logged in" with a jwt present:
 *     setTimeout(load, 6e4) retry;
 *   - payload.error -> errorMessage(payload.error);
 *   - payload.success with zero items: when launcherApp is available,
 *     invoke("get-server-list-file", jsonStorage.get("client_mc_path")
 *     || await invokeLaunchAppMethod("getMinecraftDir") || "") and register
 *     the server-list-received / server-list-error handlers; otherwise
 *     seedDefaults() (the recovered X(), getDefaultItems + addItem per
 *     default server, then getItems refresh);
 *   - payload.success with items: update each slot by position
 *     (updateSlot(position, server_ip, server_name, mc_version,
 *     icon_texture || "", default_server)); missing positions log
 *     "Could not find server by position when importing servers. serverItem: ".
 * - handleReceived (server-list-received): the main process parses
 *   servers.dat (NBT) and replies with the nested shape
 *   payload.value.servers.value.value (array of {ip:{value}, name:{value}}).
 *   The first 10 servers go through addItem({jwt:{jwt, microsoft_jwt},
 *   item:{server_ip, server_name, mc_version, position}}); per-add success
 *   surfaces icon errors except "ALREADY_EXISTS", records the item
 *   (imported_server: true), emits the recovered LAUNCHER_QUICK_LAUNCH_ADD
 *   analytics event and, once every add resolved, refreshes the slots with
 *   imported_server: true / default_server: false. Per-add errors show
 *   "There was an error reaching the quick launch service to add servers
 *   from your servers.dat file." and the catch logs "Quick launch error
 *   when importing servers from servers.dat file".
 * - handleError (server-list-error): truthy errors become
 *   `Error while loading in multiplayer servers: ${e}` and fall back to
 *   seedDefaults().
 * - An errorMessage drives the recovered quick-launch-error-modal
 *   (showModal/hideModal effect on the error state); the modal (module
 *   15174) renders the message through the 18755 string table
 *   (`table[code] || code`) and clears it 1e3 ms after close.
 *
 * Round 2 additions (slot item module 40703, declared at offset 1971056;
 * edit modal 86376 @1953545; singleplayer modal 94523 @1982195; error
 * tables 18755; comparator 26463):
 * - launchSlot(position) = the recovered K(): blcVersion guard
 *   (jsonStorage "blcVersion" === 4, the numeric Q.BLC4 of module 10194,
 *   else BLC3_IN_USE), imported multiplayer slots open
 *   quick-launch-add-edit-modal (tooltip "Select Version"), editing slots
 *   open their add-edit modal, non-IDLE status routes to jar-patcher /
 *   launch-message / optifine-installer modals per the 69448 selectors
 *   (injected flags), version list guard (VERSION_DOES_NOT_EXIST),
 *   non-electron shows the "launch-client" modal, then the
 *   setAdditionalArgs chain (13 args), the MINECRAFT_LAUNCHING dispatch,
 *   the 63016 orchestrator call (uuid, mcVersion, () => {}, quickLaunchServer)
 *   with quickLaunchServer = `multiplayer:${serverIP}` or
 *   `singleplayer:${folderName || worldName}`, and the LAUNCHER_LAUNCH_GAME
 *   event. The settings defaults come from 44743 (J = {width: 854,
 *   height: 480}).
 * - removeItem(position): QuickLaunchService.removeItem + slot clear +
 *   LAUNCHER_QUICK_LAUNCH_REMOVE.
 * - saveServerEdits(): the EDIT BUTTON save — updateItemBulk over the
 *   non-empty slots; failed_items build the recovered message (verbatim
 *   quirk: the recovered code concats onto a const string, so the surfaced
 *   message stays empty) and a getItems refresh rebuilds the slots from the
 *   Array(10) init that includes default_server: false.
 * - upsertServerSlot(position, ...): the 86376 modal save — updateItem for
 *   existing slots (Server IP input is disabled there), addItem for new
 *   ones; per-add success logs icon errors through the 18755 icon table and
 *   emits LAUNCHER_QUICK_LAUNCH_ADD.
 * - World slots (k = 3): item shape {world_name, folder_name, mc_version,
 *   icon_texture, position}. saveWorldSlot = the 94523 save (LAUNCHER_QUICK_
 *   LAUNCH_ADD with launch_type "single player" only on first set, then the
 *   map update and the set-single-player-worlds-json persist with
 *   {newData, minecraftPath: await getMinecraftDir || client_mc_path || ""}).
 *   removeWorldSlot = the 40703 minusCircle path (clear + persist + remove
 *   event). worldVersionWarning applies the recovered 26463 comparator
 *   (gn) with the verbatim downgrade template. Statically, 53813
 *   initializes singlePlayerImports to [] and never fills it (2 useEffects,
 *   0 setter calls; levelName occurs only in 94523; zero
 *   get-single-player-* channel hits in the bundle), so the world-discovery
 *   producer is not statically reachable and stays an injected empty list —
 *   nothing is invented to fetch it.
 *
 * gRPC transport: the original renderer calls i.BL.grpc.quicklaunch.
 * QuickLaunchService.{getItems,getDefaultItems,addItem,removeItem,
 * updateItem,updateItemBulk} directly; the reconstruction routes the same
 * service/method/payload triples through the streams surface
 * (bridge.streamsRequest, send-streams-request). The client
 * is injectable so tests drive the controller offline.
 *
 * The React presentation (ui-kit 82998) remains a documented gap; the DOM
 * below mirrors the recovered state transitions with plain nodes.
 */
import { createBridge } from './bridge.js';
import { LAUNCHER_STATUS, presenceActions } from './broker-events.js';

/**
 * Final mc_version fallback of the servers.dat import
 * (jsonStorage.get("mcVersion") || selector || 56492 j, offset 1964083):
 * module 56492 is `n.d(t,{j:()=>r});const r="1.8.9"`.
 */
export const DEFAULT_MC_VERSION = '1.8.9';

export const SERVER_SLOT_COUNT = 10; // recovered w
export const WORLD_SLOT_COUNT = 3; // recovered k
export const ITEMS_RETRY_MS = 6e4; // recovered C

/** Module 10194 Q enum: numeric BLC versions; the 40703 guard tests Q.BLC4. */
export const BLC_VERSION_BLC4 = 4;
/** Module 44743 J export: default client resolution. */
export const DEFAULT_RESOLUTION = { width: 854, height: 480 };
/** Whitelisted INVOKE channel persisting the world slots (module 94523/40703). */
export const SET_SINGLE_PLAYER_WORLDS_CHANNEL = 'set-single-player-worlds-json';

/**
 * Module 18755 export s: quick-launch error table (the 15174 modal renders
 * table[code] || code). Strings verbatim.
 */
export const QUICK_LAUNCH_ERROR_TABLE = {
  INVALID_JWT: 'Your JWT is invalid, you may need to re log in to fix quick launching',
  BLC3_IN_USE: 'Quick launching is a Badlion Client 4.0 feature, please change your BLC Version in your config.json!',
  INVALID_SERVER_NAME: 'Server name entered is not valid, please try something else',
  INVALID_SERVER_IP: 'Server IP entered is not valid, please try something else',
  INVALID_MC_VERSION: 'Minecraft version entered is not valid, please try another one from the list',
  INVALID_POSITION: 'Position in quick launching system is not valid, please try again',
  ALREADY_EXISTS: 'Quick launch item already exists, cannot create',
  INTERNAL_ERROR: 'An internal error occurred within the Quick Launching Service',
  MISSING_IP: 'Missing Server IP Address in quick launch item',
  MISSING_MC_VERSION: 'Minecraft version missing in quick launch item',
  NOT_EXISTS: 'Cannot delete this quick launch item, it does not exist',
  VERSION_DOES_NOT_EXIST: 'This Minecraft version is not supported anymore. Please change the version by clicking the edit button.',
};

/** Module 18755 export r: icon-error table ("will use placeholder image."). */
export const ICON_ERROR_TABLE = {
  FAILED_ON_COOLDOWN: 'One or more servers has a cooldown active for pinging it\'s ip to get it\'s icon, will use placeholder image.',
  FAILED_TO_PING: 'One or more servers failed to ping to get icon, will use placeholder image.',
  NO_ICON: 'One or more servers failed to ping to get icon, will use placeholder image.',
  PING_TIMEOUT: 'One or more servers failed to load the server icon, will use placeholder image.',
};

/** Module 15174 render rule: i.s[t] || t. */
export const formatQuickLaunchError = (code) => QUICK_LAUNCH_ERROR_TABLE[code] || code;

/**
 * Module 26463 export gn: version comparator. e starting with `${t}-`
 * ranks below t; t starting with `${e}-` ranks above; otherwise a numeric
 * localeCompare with caseFirst "upper".
 */
export const compareVersions = (e, t) =>
  e.startsWith(`${t}-`) ? -1 : t.startsWith(`${e}-`) ? 1 : e.localeCompare(t, undefined, { numeric: true, sensitivity: 'case', caseFirst: 'upper' });

export const SERVER_LIST_STRINGS = {
  userNotLoggedIn: 'User not logged in',
  itemsError:
    'Unknown Error getting quick launch servers from our backend. Our service may be down.',
  addDefaultError: 'Unknown Error adding quick launch default server',
  defaultsError: 'Unknown Error getting Default Quick Launch Servers',
  importAddError:
    'There was an error reaching the quick launch service to add servers from your servers.dat file.',
  checkError:
    'There was an error reaching the quick launch service to check your quick launch servers.',
  importPositionError: 'Could not find server by position when importing servers.',
  itemsPositionError: 'Could not find server by position when importing servers. serverItem: ',
  updatePositionError: 'Could not update quick launch item because that position does not exist in list. serverItem: ',
  serverListErrorPrefix: 'Error while loading in multiplayer servers: ',
  iconServiceError: 'Icon Service Error: ',
  alreadyExists: 'ALREADY_EXISTS',
};

/** Slot-item and modal strings (modules 40703 / 86376 / 94523 / 15174). */
export const QUICK_LAUNCH_ITEM_STRINGS = {
  addServer: 'Add Server',
  addWorld: 'Add World',
  selectVersion: 'Select Version',
  importedVersionAlert:
    'Please select what version you would like to launch this server on. This selection will be saved for future launches. ',
  removeErrorTemplate: 'Unknown Error removing quick launch server: %s',
  updateErrorTemplate: 'Unknown Error updating quick launch server: %s',
  addErrorTemplate: 'Unknown Error adding quick launch server: %s',
  addError: 'Unknown Error adding quick launch server',
  reorderError: 'Unknown Error updating server list after changing order',
  refreshAfterUpdateError:
    'Failed to get your quick launch items from our backend after update, our service could be down.',
  worldDowngradeTemplate:
    '"%s" was last played in version %s; you set the version to %s. Downgrading a world could cause corruption - we cannot guarantee that it will load or work. If you still want to continue to make this quick launch shortcut, please make a backup!',
  quickLaunchError: 'Quick Launch Error',
};

export const SERVER_LIST_LOG_MESSAGES = {
  importCatch: 'Quick launch error when importing servers from servers.dat file',
  seedAddCatch: 'Quick launch error adding default servers from backend',
  seedRefreshCatch: 'Quick launch error getting default quick launch items from backend.',
  seedDefaultsCatchTemplate: 'Quick launch default servers from backend. Error: ',
  loadCatch: 'Quick launch error adding servers after update',
};

export const MIXPANEL_QUICK_LAUNCH_ADD = 'LAUNCHER_QUICK_LAUNCH_ADD';
export const MIXPANEL_QUICK_LAUNCH_REMOVE = 'LAUNCHER_QUICK_LAUNCH_REMOVE';
export const MIXPANEL_LAUNCH_GAME = 'LAUNCHER_LAUNCH_GAME';

/** Recovered initial slot shape (Array(w).fill(null).map((e,t)=>({...}))). */
export const createInitialServerSlots = () =>
  Array(SERVER_SLOT_COUNT)
    .fill(null)
    .map((e, t) => ({ server_ip: '', server_name: '', mc_version: '', position: t, icon_texture: '' }));

/**
 * Initial world slot shape (53813 j state: {world_name, folder_name,
 * mc_version, icon_texture, position}); the updateItemBulk refresh rebuilds
 * server slots with an extra default_server: false.
 */
export const createInitialWorldSlots = () =>
  Array(WORLD_SLOT_COUNT)
    .fill(null)
    .map((e, t) => ({ world_name: '', folder_name: '', mc_version: '', icon_texture: '', position: t }));

export const createRefreshServerSlots = () =>
  Array(SERVER_SLOT_COUNT)
    .fill(null)
    .map((e, t) => ({ server_ip: '', server_name: '', mc_version: '', position: t, icon_texture: '', default_server: false }));

/**
 * Default gRPC adapter: the original renderer calls i.BL.grpc.quicklaunch.
 * QuickLaunchService.<method> directly; the reconstruction maps the same
 * service/method/payload triples onto the streams surface
 * (bridge.streamsRequest -> send-streams-request).
 */
export const createStreamsQuicklaunchClient = (bridge) => ({
  getItems: (payload) => bridge.streamsRequest('quicklaunch.QuickLaunchService', 'getItems', payload),
  getDefaultItems: (payload) => bridge.streamsRequest('quicklaunch.QuickLaunchService', 'getDefaultItems', payload),
  addItem: (payload) => bridge.streamsRequest('quicklaunch.QuickLaunchService', 'addItem', payload),
  removeItem: (payload) => bridge.streamsRequest('quicklaunch.QuickLaunchService', 'removeItem', payload),
  updateItem: (payload) => bridge.streamsRequest('quicklaunch.QuickLaunchService', 'updateItem', payload),
  updateItemBulk: (payload) => bridge.streamsRequest('quicklaunch.QuickLaunchService', 'updateItemBulk', payload),
});

/** Recovered i18n %s substitution (the first placeholder per call). */
export const formatPercentS = (template, value) => template.replace('%s', value);

/** Recovered 94523 downgrade template with its three %s in order. */
export const formatWorldDowngradeWarning = (worldName, lastPlayed, selectedVersion) =>
  QUICK_LAUNCH_ITEM_STRINGS.worldDowngradeTemplate
    .replace('%s', worldName)
    .replace('%s', lastPlayed)
    .replace('%s', selectedVersion);

/** Recovered jsonStorage unset coercions of the setAdditionalArgs chain. */
const unsetTrue = (value) => (value === null || value === undefined ? true : value);
const unsetFalse = (value) => (value !== null && value !== undefined ? value : false);
const unsetDefault = (value, fallback) => (value !== null && value !== undefined ? value : fallback);

/**
 * Controller for the recovered 53813 component. quicklaunch is the gRPC
 * client ({getItems, getDefaultItems, addItem, removeItem, updateItem,
 * updateItemBulk}, each taking the payload and resolving {payload});
 * jwt/microsoftJwt mirror the recovered core selectors. scheduleTimer
 * exists for tests (the recovered retry is setTimeout(G, C)).
 *
 * launcher mirrors the recovered 40703 -> 63016 orchestrator call:
 * launcher.launch({uuid, mcVersion, quickLaunchServer}). launcherStatus /
 * statusFlags mirror the 81839 processStatus selector and the 69448 modal
 * selectors (unrecovered values default to IDLE / all false);
 * stopLaunch mirrors the 81839 XW selector (reducer default false).
 */
export const createServerListController = ({
  bridge,
  quicklaunch,
  storage,
  jwt = '',
  microsoftJwt = '',
  selectedMcVersion = '',
  defaultMcVersion = DEFAULT_MC_VERSION,
  logger = { error: () => {}, silly: () => {} },
  onMixpanel = () => {},
  onModal = () => {},
  launcher = null,
  launcherStatus = () => LAUNCHER_STATUS.IDLE,
  statusFlags = () => ({ jarPatcher: false, launchMessage: false, optifineInstaller: false }),
  stopLaunch = false,
  dispatch = () => {},
  defaultWorldIcon = '',
  scheduleTimer = (fn, ms) => setTimeout(fn, ms),
}) => {
  let slots = createInitialServerSlots();
  let worldSlots = createInitialWorldSlots();
  let singlePlayerImports = [];
  let loading = true;
  let errorMessage = '';
  const listeners = new Set();
  const emit = () => listeners.forEach((listener) => listener(getState()));
  const getState = () => ({ slots, worldSlots, singlePlayerImports, loading, errorMessage });

  const setLoading = (value) => {
    loading = value;
    emit();
  };

  const setError = (message) => {
    errorMessage = message;
    emit();
  };

  // Recovered Y(position, ip, name, version, texture, default_server,
  // imported_server): with a truthy texture the map writes icon_texture,
  // otherwise the slot keeps its existing texture; both branches write
  // default_server: a || !1 and imported_server: i || !1.
  const updateSlot = (position, serverIp, serverName, mcVersion, iconTexture, defaultServer, importedServer) => {
    slots = slots.map((slot) =>
      slot.position === position
        ? iconTexture
          ? { ...slot, server_name: serverName, server_ip: serverIp, mc_version: mcVersion, icon_texture: iconTexture, default_server: defaultServer || false, imported_server: importedServer || false }
          : { ...slot, server_name: serverName, server_ip: serverIp, mc_version: mcVersion, default_server: defaultServer || false, imported_server: importedServer || false }
        : slot,
    );
    emit();
  };

  const mcVersionForImport = () => storage.get('mcVersion') || selectedMcVersion || defaultMcVersion;

  const buildMixpanelEvent = (mcVersion, serverIp, standard) =>
    JSON.stringify({
      domain: 'Launcher',
      timestamp_web_event: Date.now(),
      Screen_Width: typeof window !== 'undefined' ? window.innerWidth : 0,
      Screen_Height: typeof window !== 'undefined' ? window.innerHeight : 0,
      launch_type: 'server',
      $mcVersion: mcVersion,
      $server_type: standard ? 'standard' : 'custom',
      $serverIP: serverIp,
    });

  // Recovered X(): seed default servers when the account has none yet.
  const seedDefaults = () => {
    if (loading) setLoading(false);
    return quicklaunch
      .getDefaultItems({ jwt: jwt || microsoftJwt })
      .then((result) => {
        if (result.payload && result.payload.error) {
          setError(result.payload.error);
          return;
        }
        if (result.payload && result.payload.success) {
          if (result.payload.items) {
            let added = 0;
            result.payload.items.forEach((item, position) => {
              quicklaunch
                .addItem({ jwt: { jwt, microsoft_jwt: microsoftJwt }, item: { server_ip: item.server_ip, server_name: item.server_name, mc_version: item.mc_version, position } })
                .then((addResult) => {
                  if (addResult.payload && addResult.payload.error) {
                    setError(addResult.payload.error);
                  } else if (addResult.payload && addResult.payload.success) {
                    if (addResult.payload.icon_error && logger) {
                      logger.error(SERVER_LIST_STRINGS.iconServiceError, addResult.payload.icon_error);
                    }
                    onMixpanel(
                      MIXPANEL_QUICK_LAUNCH_ADD,
                      buildMixpanelEvent(item.mc_version, item.server_ip, Boolean(item.default_server)),
                    );
                    added += 1;
                    if (added === result.payload.items.length) {
                      quicklaunch
                        .getItems({ jwt: jwt || microsoftJwt })
                        .then((refreshed) => {
                          if (refreshed.payload && refreshed.payload.error) {
                            setError(refreshed.payload.error);
                          } else if (refreshed.payload && refreshed.payload.success) {
                            const snapshot = slots;
                            setLoading(false);
                            refreshed.payload.items.forEach((entry) => {
                              const at = snapshot.findIndex((slot) => slot.position === entry.position);
                              if (at !== -1) {
                                updateSlot(entry.position, entry.server_ip, entry.server_name, entry.mc_version, entry.icon_texture || '', true);
                              } else {
                                logger.error(SERVER_LIST_STRINGS.updatePositionError, entry);
                              }
                            });
                          } else {
                            setError(SERVER_LIST_STRINGS.itemsError);
                          }
                        })
                        .catch(() => logger.error(SERVER_LIST_LOG_MESSAGES.seedRefreshCatch));
                    }
                  } else {
                    setError(SERVER_LIST_STRINGS.addDefaultError);
                  }
                })
                .catch(() => logger.error(SERVER_LIST_LOG_MESSAGES.seedAddCatch));
            });
          }
        } else {
          setError(SERVER_LIST_STRINGS.defaultsError);
        }
      })
      .catch((error) => logger.error(`${SERVER_LIST_LOG_MESSAGES.seedDefaultsCatchTemplate}${error}`));
  };

  // server-list-received handler: the nested NBT unwrap
  // o.value.servers.value.value, first 10 servers added by position.
  const handleReceived = (raw) => {
    const payload = typeof raw === 'string' ? JSON.parse(raw) : raw;
    const servers = payload && payload.value && payload.value.servers && payload.value.servers.value && payload.value.servers.value.value;
    if (!servers) {
      seedDefaults();
      return;
    }
    setLoading(false);
    const imported = [];
    let done = 0;
    servers.slice(0, SERVER_SLOT_COUNT).forEach((server, position) => {
      quicklaunch
        .addItem({
          jwt: { jwt, microsoft_jwt: microsoftJwt },
          item: { server_ip: server.ip.value, server_name: server.name.value, mc_version: mcVersionForImport(), position },
        })
        .then((addResult) => {
          if (addResult.payload && addResult.payload.error) {
            setError(addResult.payload.error);
            return;
          }
          if (addResult.payload && addResult.payload.success) {
            if (addResult.payload.icon_error && addResult.payload.icon_error !== SERVER_LIST_STRINGS.alreadyExists) {
              setError(addResult.payload.icon_error);
            }
            imported.push({
              server_ip: server.ip.value,
              server_name: server.name.value,
              mc_version: mcVersionForImport(),
              icon_texture: addResult.payload.icon_texture || '',
              position,
              imported_server: true,
            });
            onMixpanel(
              MIXPANEL_QUICK_LAUNCH_ADD,
              buildMixpanelEvent(mcVersionForImport(), server.ip.value, Boolean(addResult.payload.default_server)),
            );
            done += 1;
            if (done === imported.length) {
              imported.forEach((entry) => {
                const at = slots.findIndex((slot) => slot.position === entry.position);
                if (at !== -1) {
                  updateSlot(entry.position, entry.server_ip, entry.server_name, entry.mc_version, entry.icon_texture || '', false, true);
                } else {
                  setError(SERVER_LIST_STRINGS.importPositionError);
                }
              });
            }
          } else {
            setError(SERVER_LIST_STRINGS.importAddError);
          }
        })
        .catch(() => logger.error(SERVER_LIST_LOG_MESSAGES.importCatch));
    });
  };

  const handleError = (message) => {
    if (message) {
      setError(`${SERVER_LIST_STRINGS.serverListErrorPrefix}${message}`);
      seedDefaults();
    }
  };

  // servers.dat import: get-server-list-file + the two receives (the
  // recovered W.current/q.current registrations). Returns the unsubs.
  const importFromServersDat = () => {
    const mcPath = storage.get('client_mc_path');
    return Promise.resolve(
      mcPath || bridge.invokeLaunchAppMethod('getMinecraftDir') || '',
    ).then((path) => {
      bridge.invoke('get-server-list-file', path || '');
      const unsubReceived = bridge.receive('server-list-received', (payload) => handleReceived(payload));
      const unsubError = bridge.receive('server-list-error', (message) => handleError(message));
      return () => {
        unsubReceived();
        unsubError();
      };
    });
  };

  // Recovered G(): getItems with the unbounded "User not logged in" retry
  // (setTimeout(G, C), 6e4 ms — the bundle has no retry cap).
  const load = () => {
    return quicklaunch
      .getItems({ jwt: jwt || microsoftJwt })
      .then((result) => {
        if (result.payload && result.payload.err === SERVER_LIST_STRINGS.userNotLoggedIn && (jwt || microsoftJwt)) {
          scheduleTimer(() => load(), ITEMS_RETRY_MS);
          return;
        }
        if (result.payload && result.payload.error) {
          setError(result.payload.error);
          return;
        }
        if (result.payload && result.payload.success) {
          const items = result.payload.items;
          if (items && items.length === 0) {
            if (bridge.available()) {
              importFromServersDat();
            } else {
              seedDefaults();
            }
            return;
          }
          items.forEach((entry) => {
            const at = slots.findIndex((slot) => slot.position === entry.position);
            if (at !== -1) {
              updateSlot(entry.position, entry.server_ip, entry.server_name, entry.mc_version, entry.icon_texture || '', entry.default_server);
            } else {
              logger.error(SERVER_LIST_STRINGS.itemsPositionError, entry);
            }
          });
          setLoading(false);
        } else {
          setError(SERVER_LIST_STRINGS.checkError);
          logger.error('QuickLaunchService.getItems gave success false without an error message (could be no uuid)');
        }
      })
      .catch(() => logger.error(SERVER_LIST_LOG_MESSAGES.loadCatch));
  };

  // Recovered K(): slot reorder on drop (multiplayer tab only, distinct
  // positions); the swap writes the two positions back into the array.
  const swapSlots = (sourcePosition, targetPosition) => {
    if (sourcePosition === targetPosition) return;
    const next = [...slots];
    const from = next.findIndex((slot) => slot.position === sourcePosition);
    const to = next.findIndex((slot) => slot.position === targetPosition);
    if (from === -1 || to === -1) return;
    const moved = next[from].position;
    next[from].position = next[to].position;
    next[to].position = moved;
    slots = next;
    emit();
  };

  // --- Slot item flows (module 40703) and modals (86376/94523/15174) ---

  const mixpanelScreen = () => ({
    domain: 'Launcher',
    timestamp_web_event: Date.now(),
    Screen_Width: typeof window !== 'undefined' ? window.innerWidth : 0,
    Screen_Height: typeof window !== 'undefined' ? window.innerHeight : 0,
  });

  // Recovered K(): the slot click. Gates run in bundle order: blcVersion,
  // imported-server edit modal, editing modal, status routing, version
  // list, electron guard, then the setAdditionalArgs chain + the 63016
  // orchestrator call + LAUNCHER_LAUNCH_GAME.
  const launchSlot = (position, { versions = [], uuid = '', isEditing = false, family = 'server' } = {}) => {
    const list = family === 'world' ? worldSlots : slots;
    const slot = list[position];
    if (!slot) return;
    const isSinglePlayer = family === 'world';
    if (storage.get('blcVersion') !== BLC_VERSION_BLC4) {
      setError('BLC3_IN_USE');
      return;
    }
    if (!isSinglePlayer && slot.imported_server) {
      onModal('quick-launch-add-edit-modal');
      return;
    }
    if (isEditing) {
      onModal(isSinglePlayer ? 'quick-launch-single-player-add-edit-modal' : 'quick-launch-add-edit-modal');
      return;
    }
    if (launcherStatus() !== LAUNCHER_STATUS.IDLE) {
      const flags = statusFlags();
      if (flags.jarPatcher) onModal('jar-patcher');
      else if (flags.launchMessage) onModal('launch-message');
      else if (flags.optifineInstaller) onModal('optifine-installer');
      return;
    }
    if (versions.length > 0 && undefined === versions.find((entry) => entry.version === slot.mc_version)) {
      setError('VERSION_DOES_NOT_EXIST');
      return;
    }
    if (!bridge.available()) {
      onModal('launch-client');
      return;
    }
    if (stopLaunch) dispatch(presenceActions.launchCancelled(false));
    dispatch(presenceActions.launching());
    const memory = storage.get('client_memory');
    bridge.invokeLaunchAppMethod(
      'setAdditionalArgs',
      memory ? `-Xmx${memory}M` : '',
      unsetDefault(storage.get('client_resolution_width'), DEFAULT_RESOLUTION.width),
      unsetDefault(storage.get('client_resolution_height'), DEFAULT_RESOLUTION.height),
      unsetTrue(storage.get('client_show_servers')),
      unsetFalse(storage.get('client_debug_mode')),
      unsetTrue(storage.get('client_offline_mode')),
      unsetDefault(storage.get('client_blc_log_retention'), 'forever'),
      unsetDefault(storage.get('client_mc_log_retention'), 'forever'),
      unsetFalse(storage.get('client_backup_java')),
      unsetTrue(storage.get('client_show_blc_in_discord')),
      unsetTrue(storage.get('client_enable_garbage_collector')),
      1024 * unsetDefault(storage.get('client_background_download_speed'), 100),
    );
    const quickLaunchServer = isSinglePlayer
      ? `singleplayer:${slot.folder_name || slot.world_name}`
      : `multiplayer:${slot.server_ip}`;
    if (launcher) launcher.launch({ uuid, mcVersion: slot.mc_version, quickLaunchServer });
    onMixpanel(
      MIXPANEL_LAUNCH_GAME,
      JSON.stringify({
        ...mixpanelScreen(),
        launch_type: isSinglePlayer ? 'single player' : 'server',
        $mcVersion: slot.mc_version,
        serverIP: slot.server_ip || '',
      }),
    );
  };

  // Recovered minusCircle handler: removeItem + slot clear + REMOVE event.
  const removeItem = (position) => {
    const slot = slots[position];
    if (!slot) return Promise.resolve();
    return quicklaunch
      .removeItem({
        jwt: { jwt, microsoft_jwt: microsoftJwt },
        item: { server_ip: slot.server_ip, server_name: slot.server_name, mc_version: slot.mc_version, position },
      })
      .then((result) => {
        if (result.payload && result.payload.error) {
          setError(result.payload.error);
        } else if (result.payload && result.payload.success) {
          slots = slots.map((entry) =>
            entry.position === position
              ? { ...entry, server_name: '', server_ip: '', mc_version: '', icon_texture: '', default_server: false }
              : entry,
          );
          emit();
          onMixpanel(
            MIXPANEL_QUICK_LAUNCH_REMOVE,
            JSON.stringify({
              ...mixpanelScreen(),
              launch_type: 'server',
              $mcVersion: slot.mc_version,
              $server_type: slot.default_server ? 'standard' : 'custom',
              serverIP: slot.server_ip,
            }),
          );
        } else {
          setError(formatPercentS(QUICK_LAUNCH_ITEM_STRINGS.removeErrorTemplate, slot.server_name));
        }
      })
      .catch(() => setError(formatPercentS(QUICK_LAUNCH_ITEM_STRINGS.removeErrorTemplate, slot.server_name)));
  };

  // Recovered EDIT BUTTON save (multiplayer): updateItemBulk over the
  // non-empty slots; failed_items refresh rebuilds from the init that
  // includes default_server: false.
  const saveServerEdits = () => {
    const items = slots.filter((entry) => entry.server_ip !== '');
    return quicklaunch
      .updateItemBulk({ jwt: { jwt, microsoft_jwt: microsoftJwt }, items })
      .then((result) => {
        if (result.payload && result.payload.error) {
          setError(result.payload.error);
          return;
        }
        if (result.payload && result.payload.failed_items) {
          // Verbatim quirk: the recovered code concats onto a const string,
          // so the surfaced message stays empty.
          let message = '';
          result.payload.failed_items.forEach((failed) => {
            message.concat(`Error for server ip: ${failed.server_ip} [${failed.error}]\n`);
          });
          setError(message);
          quicklaunch
            .getItems({ jwt: jwt || microsoftJwt })
            .then((refreshed) => {
              if (refreshed.payload && refreshed.payload.error) {
                setError(refreshed.payload.error);
              } else if (refreshed.payload && refreshed.payload.success) {
                const rebuilt = createRefreshServerSlots();
                refreshed.payload.items.forEach((entry) => {
                  const at = rebuilt.findIndex((slot) => slot.position === entry.position);
                  if (at !== -1) {
                    rebuilt[at] = {
                      ...rebuilt[at],
                      server_name: entry.server_name,
                      server_ip: entry.server_ip,
                      mc_version: entry.mc_version,
                      icon_texture: entry.icon_texture || '',
                    };
                  } else {
                    logger.error(SERVER_LIST_LOG_MESSAGES.loadCatch);
                  }
                });
                slots = rebuilt;
                emit();
              } else {
                setError(QUICK_LAUNCH_ITEM_STRINGS.refreshAfterUpdateError);
              }
            })
            .catch((error) => logger.error(SERVER_LIST_LOG_MESSAGES.loadCatch, error));
          return;
        }
        if (!(result.payload && result.payload.success)) {
          setError(QUICK_LAUNCH_ITEM_STRINGS.reorderError);
        }
      })
      .catch(() => setError(QUICK_LAUNCH_ITEM_STRINGS.reorderError));
  };

  // set-single-player-worlds-json persist (40703/94523): the minecraftPath
  // falls back to the awaited getMinecraftDir, then client_mc_path, then ''.
  const persistWorldSlots = (list) => {
    if (!bridge.available()) return Promise.resolve();
    return Promise.resolve(storage.get('client_mc_path'))
      .then((stored) => bridge.invokeLaunchAppMethod('getMinecraftDir') || stored || '')
      .then((minecraftPath) => bridge.invoke(SET_SINGLE_PLAYER_WORLDS_CHANNEL, { newData: list, minecraftPath: minecraftPath || '' }));
  };

  // Recovered EDIT BUTTON save (singleplayer): persist the world list.
  const saveWorldEdits = () => persistWorldSlots(worldSlots);

  // Recovered 86376 modal save: updateItem for existing slots, addItem for
  // new ones; both clear imported_server on the slot map write (j helper).
  const upsertServerSlot = (position, { serverName, serverIp, mcVersion, iconTexture } = {}) => {
    const existing = slots[position];
    const isUpdate = Boolean(existing && existing.server_name && existing.server_ip);
    const item = { server_ip: serverIp, server_name: serverName, mc_version: mcVersion || DEFAULT_MC_VERSION, position };
    const call = isUpdate ? 'updateItem' : 'addItem';
    return quicklaunch[call]({ jwt: { jwt, microsoft_jwt: microsoftJwt }, item }).then((result) => {
      if (result.payload && result.payload.error) {
        setError(result.payload.error);
        return;
      }
      if (result.payload && result.payload.success) {
        if (result.payload.icon_error && ICON_ERROR_TABLE[result.payload.icon_error]) {
          logger.error(SERVER_LIST_STRINGS.iconServiceError, ICON_ERROR_TABLE[result.payload.icon_error]);
        }
        const at = slots.findIndex((entry) => entry.position === position);
        if (at !== -1) {
          slots = slots.map((entry) =>
            entry.position === position
              ? iconTexture
                ? { ...entry, server_name: serverName, server_ip: serverIp, mc_version: mcVersion || DEFAULT_MC_VERSION, icon_texture: iconTexture || '', imported_server: false }
                : { ...entry, server_name: serverName, server_ip: serverIp, mc_version: mcVersion || DEFAULT_MC_VERSION, imported_server: false }
              : entry,
          );
          emit();
          if (!isUpdate) {
            onMixpanel(
              MIXPANEL_QUICK_LAUNCH_ADD,
              JSON.stringify({
                ...mixpanelScreen(),
                launch_type: 'server',
                $mcVersion: mcVersion,
                $server_type: result.payload.default_server ? 'standard' : 'custom',
                $serverIP: serverIp,
              }),
            );
          }
        } else if (isUpdate) {
          setError(formatPercentS(QUICK_LAUNCH_ITEM_STRINGS.updateErrorTemplate, serverIp));
        } else {
          setError(formatPercentS(QUICK_LAUNCH_ITEM_STRINGS.addErrorTemplate, serverName));
        }
      } else if (isUpdate) {
        setError(formatPercentS(QUICK_LAUNCH_ITEM_STRINGS.updateErrorTemplate, serverIp));
      } else {
        setError(QUICK_LAUNCH_ITEM_STRINGS.addError);
      }
    });
  };

  // Recovered 94523 save: first-set ADD event, map update, then the
  // set-single-player-worlds-json persist.
  const saveWorldSlot = (position, { worldName, folderName, mcVersion, iconTexture } = {}) => {
    const slot = worldSlots[position];
    if (!slot) return Promise.resolve();
    const firstSet = !slot.world_name;
    const next = worldSlots.map((entry) =>
      entry.position === position
        ? { ...entry, world_name: worldName, folder_name: folderName, mc_version: mcVersion || DEFAULT_MC_VERSION, icon_texture: iconTexture || defaultWorldIcon }
        : entry,
    );
    if (firstSet) {
      onMixpanel(
        MIXPANEL_QUICK_LAUNCH_ADD,
        JSON.stringify({
          ...mixpanelScreen(),
          launch_type: 'single player',
          $mcVersion: mcVersion,
          $worldName: worldName,
        }),
      );
    }
    const persisted = persistWorldSlots(next);
    worldSlots = next;
    emit();
    return persisted;
  };

  // Recovered 40703 world minusCircle: clear + persist + REMOVE event.
  const removeWorldSlot = (position) => {
    const slot = worldSlots[position];
    if (!slot) return Promise.resolve();
    const next = worldSlots.map((entry) =>
      entry.position === position ? { ...entry, world_name: '', folder_name: '', mc_version: '', icon_texture: '' } : entry,
    );
    const persisted = persistWorldSlots(next);
    worldSlots = next;
    emit();
    onMixpanel(
      MIXPANEL_QUICK_LAUNCH_REMOVE,
      JSON.stringify({
        ...mixpanelScreen(),
        launch_type: 'single player',
        $mcVersion: slot.mc_version,
        $worldName: slot.world_name,
      }),
    );
    return persisted;
  };

  // Recovered 94523 downgrade warning: the 26463 comparator ranks the
  // selected version below the world's last-played version.
  const getWorldVersionWarning = (position, selectedVersion) => {
    const slot = worldSlots[position];
    if (!slot || !slot.world_name || !selectedVersion) return '';
    const lastPlayed = (singlePlayerImports.find((entry) => entry.levelName === slot.world_name) || {}).levelVersion;
    if (!lastPlayed) return '';
    return compareVersions(selectedVersion, lastPlayed) === -1
      ? formatWorldDowngradeWarning(slot.world_name, lastPlayed, selectedVersion)
      : '';
  };

  // Statically, 53813 leaves singlePlayerImports empty (no setter call in
  // the module); this setter exists for the producer once recovered.
  const setSinglePlayerImports = (list) => {
    singlePlayerImports = list;
    emit();
  };

  return {
    load,
    handleReceived,
    handleError,
    seedDefaults,
    swapSlots,
    launchSlot,
    removeItem,
    saveServerEdits,
    saveWorldEdits,
    upsertServerSlot,
    saveWorldSlot,
    removeWorldSlot,
    getWorldVersionWarning,
    setSinglePlayerImports,
    subscribe: (listener) => {
      listeners.add(listener);
      listener(getState());
      return () => listeners.delete(listener);
    },
    getState,
  };
};

/**
 * Plain-DOM rendering of the quick-launch slot grid, the world grid and the
 * quick-launch-error-modal. Drag reorder mirrors the recovered K handler
 * (dataTransfer sourcePosition -> position swap); slot clicks route to the
 * recovered launch gates and the minus-circle button routes to the
 * recovered remove flows. The add/edit modals stay controller-level (the
 * DarkModal family is part of the unrecovered React presentation).
 */
export const mountServerListSection = (root, controller, { versions = [], uuid = '', launchOptions = {} } = {}) => {
  const container = document.createElement('div');
  container.className = 'quick-launch-container';

  const buildGrid = (count, className) => {
    const nodes = [];
    for (let position = 0; position < count; position += 1) {
      const slot = document.createElement('div');
      slot.className = className;
      slot.dataset.position = String(position);
      slot.draggable = true;
      slot.addEventListener('dragstart', (event) => event.dataTransfer.setData('sourcePosition', slot.dataset.position));
      slot.addEventListener('dragover', (event) => event.preventDefault());
      slot.addEventListener('drop', (event) => {
        const source = Number(event.dataTransfer.getData('sourcePosition'));
        const target = Number(slot.dataset.position);
        controller.swapSlots(source, target);
      });
      const label = document.createElement('span');
      label.className = 'quick-launch-slot-label';
      const remove = document.createElement('button');
      remove.className = 'btn modal-close';
      remove.setAttribute('aria-label', `Remove slot ${position}`);
      remove.addEventListener('click', (event) => {
        event.stopPropagation();
        if (className === 'quick-launch-world-slot') controller.removeWorldSlot(position);
        else controller.removeItem(position);
      });
      slot.append(label, remove);
      nodes.push(slot);
    }
    return nodes;
  };

  const slots = buildGrid(SERVER_SLOT_COUNT, 'quick-launch-slot');
  const worldSlots = buildGrid(WORLD_SLOT_COUNT, 'quick-launch-world-slot');
  const worldHeader = document.createElement('h3');
  worldHeader.textContent = 'Singleplayer';

  const renderSlot = (node, entry) => {
    const text = entry.server_name
      ? `${entry.server_name} (${entry.server_ip || entry.mc_version})${entry.imported_server ? ' [imported]' : ''}`
      : entry.world_name
        ? `${entry.world_name}${entry.folder_name ? ` [${entry.folder_name}]` : ''}`
        : `Slot ${entry.position}`;
    node.querySelector('.quick-launch-slot-label').textContent = text;
    node.classList.toggle('filled', Boolean(entry.server_name || entry.world_name));
    node.onclick = () => {
      if (node.className === 'quick-launch-world-slot') {
        controller.launchSlot(entry.position, { ...launchOptions, versions, uuid, family: 'world' });
      } else {
        controller.launchSlot(entry.position, { ...launchOptions, versions, uuid, family: 'server' });
      }
    };
  };

  const render = ({ slots: current, worldSlots: currentWorlds }) => {
    current.forEach((entry, index) => renderSlot(slots[index], entry));
    currentWorlds.forEach((entry, index) => renderSlot(worldSlots[index], entry));
    container.replaceChildren(...slots);
    worldGrid.replaceChildren(worldHeader, ...worldSlots);
  };

  const worldGrid = document.createElement('div');
  worldGrid.className = 'quick-launch-world-grid';

  const errorModal = document.createElement('div');
  errorModal.className = 'modal-overlay hidden';
  errorModal.id = 'quickLaunchErrorModal';
  const panel = document.createElement('div');
  panel.className = 'modal-panel';
  const errorTitle = document.createElement('h2');
  errorTitle.textContent = QUICK_LAUNCH_ITEM_STRINGS.quickLaunchError;
  const errorLine = document.createElement('p');
  errorLine.className = 'modal-alert';
  panel.append(errorTitle, errorLine);
  errorModal.appendChild(panel);
  root.appendChild(errorModal);

  const renderError = ({ errorMessage: message }) => {
    // The 15174 modal renders the message through the 18755 table
    // (table[code] || code) and clears it 1e3 ms after close.
    errorLine.textContent = message ? formatQuickLaunchError(message) : '';
    errorModal.classList.toggle('hidden', !message);
  };

  const unsubscribe = controller.subscribe((state) => {
    render(state);
    renderError(state);
  });
  root.appendChild(container);
  return { unsubscribe, errorModal, render };
};

/**
 * Wire the recovered mount effect into the app window: the controller loads
 * when a jwt is available ((t || n) && (G(), E(!1)) in 53813) and cleans up
 * its server-list receives on unsubscribe. The reconstruction supplies the
 * jwt through the options; the auth store carrying the real values is not
 * reconstructed yet, so load() runs once with the supplied options.
 */
export const connectServerList = (root, { bridge = createBridge(), quicklaunch, storage, jwt, microsoftJwt, onMixpanel, onModal, launcher, launcherStatus, statusFlags, dispatch, uuid, versions } = {}) => {
  if (!bridge.available()) return () => {};
  if (!storage) throw new Error('connectServerList requires the jsonStorage client');
  const controller = createServerListController({
    bridge,
    quicklaunch: quicklaunch || createStreamsQuicklaunchClient(bridge),
    storage,
    jwt,
    microsoftJwt,
    onMixpanel,
    onModal,
    launcher,
    launcherStatus,
    statusFlags,
    dispatch,
  });
  const view = mountServerListSection(root, controller, { versions, uuid });
  if (jwt || microsoftJwt) controller.load();
  return () => {
    view.unsubscribe();
  };
};
