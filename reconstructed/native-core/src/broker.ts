// Broker event surface: messageBroker registration + native -> main/renderer
// event emission.
//
// Registration contract (reference/asar/app/background.js:145-168,
// registerMessageBroker):
//
//   launchApp.messageBroker((data) => { ... }, () => { });
//
// - TWO callback arguments. The first receives every broker message as a JSON
//   string; the second is an end callback whose trigger semantics are not
//   statically recoverable (the bundle only ever passes a no-op). The main
//   process JSON.parses each message; if `obj.event` is set it forwards THE
//   WHOLE STRING verbatim to the renderer (window.webContents.send(obj.event,
//   data)) and to the main-process fan-out (nativeEventHandler.emit(obj.event,
//   data)). Messages that fail to parse or lack `event` are logged and
//   dropped; handler exceptions are caught, never propagated (lines 150-166).
//
// Event catalog (every whitelisted renderer channel and every main-process
// fan-out consumer, accounted for by a full sweep of background.js,
// child-process.js, preload.js, and both renderer bundles; provenance in
// BROKER_EVENT_CATALOG below):
//
// - Native -> main, consumed by nativeEventHandler.on in background.js:
//   copy-image {path}, open-microsoft-prompt, close-microsoft-prompt (the
//   bundle registers exactly these three handlers, background.js:1884-1921).
// - Native -> renderer with no other static delivery path, delivered ONLY by
//   the broker forward: sanity-error, launcher-error, minecraft_start,
//   minecraft_stop, restart_machine. Classification evidence: the renderer
//   subscribes to them (ipcBridge.receive in static/js/main.a563641a.js) and
//   preload.js whitelists them (API_BRIDGE_RECEIVE_WHITELIST_CHANNELS), but
//   background.js and child-process.js contain no send site for them and the
//   bundles contain no echo self-invocation for them - the only path that can
//   deliver these channels to the renderer is the broker forward at
//   background.js:155.
// - check-auth is dual-path: it also has no background.js send site, but the
//   bundle's ONLY echo self-invocation targets it (invoke("echo","check-auth")
//   in main.a563641a.js; generic relay at background.js:1384-1389), so a
//   renderer-internal trigger is statically possible alongside the native
//   broker path. The consumer behavior is identical on both paths.
// - NOT broker events (checked, do not emit): jar-update/patcher progress
//   travels through the invokeLaunchAppMethod callbacks (no jar channel in the
//   preload receive whitelist; the recovered jar modules drive progress from
//   those callbacks); update-available/-not-available/-downloaded,
//   download-progress and error come from electron-updater
//   (background.js:1166-1212 queueUpdaterMessage); settings-update,
//   chat-settings-update, chat-window-set-view are renderer->main->renderer
//   echoes via ipcMain.handle (background.js:2288-2321); auth modal channels
//   (microsoft-oauth-flow-end et al.) are sent directly by the main process
//   (background.js:1969, 1988, 1998); json-storage-get-database/-set-value are
//   renderer->main request paths (background.js:530-546, answered by
//   event.returnValue / handle resolution); set-single-player-json-received is
//   whitelisted (preload.js:105) but statically unused - no sender and no
//   consumer anywhere in the app bundle.
//
// This host wires NO automatic emission sites: the trigger conditions for the
// nine catalog events live inside the native dll (screenshot copy flow, native
// OAuth window prompts, auth-state changes, launch sanity checks, game-process
// start/stop, machine restart) and are not statically recoverable. Flows
// without recovered events stay silent.
// emitBrokerEvent exists so tests - and later, runtime-verified flows - can
// drive the recovered serialization and delivery contract.

export type BrokerEventName =
  | 'copy-image'
  | 'open-microsoft-prompt'
  | 'close-microsoft-prompt'
  | 'check-auth'
  | 'sanity-error'
  | 'launcher-error'
  | 'minecraft_start'
  | 'minecraft_stop'
  | 'restart_machine';

export type BrokerEventDirection = 'main' | 'renderer';

export interface BrokerEventDescriptor {
  event: BrokerEventName;
  /** Which side consumes the event ('main' = nativeEventHandler.on). */
  direction: BrokerEventDirection;
  /** Recovered payload fields, as accessed by the consumer. */
  payload: string;
  /** What the consumer does with the message. */
  consumer: string;
  /** Bundle evidence: file + location. */
  provenance: string;
}

export const BROKER_EVENT_CATALOG: readonly BrokerEventDescriptor[] = [
  {
    event: 'copy-image',
    direction: 'main',
    payload: '{path: string} - screenshot image file path; missing/invalid path logs "received bad image data"',
    consumer: 'JSON.parse, destructure {path}; copies the image to the clipboard, then launchApp.sendScreenshot(true|false, cb)',
    provenance: 'background.js:1884-1908 (nativeEventHandler.on)',
  },
  {
    event: 'open-microsoft-prompt',
    direction: 'main',
    payload: 'none consumed (message body unused)',
    consumer: 'createMicrosoftWindow(false) - creates the Minecraft-login Microsoft window',
    provenance: 'background.js:1910-1913 (nativeEventHandler.on)',
  },
  {
    event: 'close-microsoft-prompt',
    direction: 'main',
    payload: 'none consumed (message body unused)',
    consumer: 'closes the Microsoft window if it exists and is not destroyed',
    provenance: 'background.js:1914-1921 (nativeEventHandler.on)',
  },
  {
    event: 'check-auth',
    direction: 'renderer',
    payload: 'none consumed (handler takes no payload)',
    consumer: 're-polls invokeLaunchAppMethod("getAuthStatus"); on anything but 0/-11 shows the auth modal',
    provenance: 'static/js/main.a563641a.js mc-auth-modal handler (recovered module 13716); preload.js:96 whitelist; no send site in background.js; deliverable via the broker forward and via the echo self-invocation (background.js:1384-1389 relay)',
  },
  {
    event: 'sanity-error',
    direction: 'renderer',
    payload: '{err: number, server?: string} - err -4 reads server (defaults to "Unknown" in the error text)',
    consumer: 'JSON.parse, destructure {err}; surfaces the sanity failure, special-cases err === -4 (server without BAC configured)',
    provenance: 'static/js/main.a563641a.js receive("sanity-error"); preload.js:94 whitelist; no send site in background.js or child-process.js; no renderer echo self-invocation',
  },
  {
    event: 'launcher-error',
    direction: 'renderer',
    payload: '{err: number} - nonzero err opens the launch-error-modal',
    consumer: 'JSON.parse, destructure {err}; err !== 0 shows launch-error-modal',
    provenance: 'static/js/main.a563641a.js receive("launcher-error"); preload.js:95 whitelist; no send site in background.js or child-process.js; no renderer echo self-invocation',
  },
  {
    event: 'minecraft_start',
    direction: 'renderer',
    payload: 'none consumed (handler takes no payload)',
    consumer: 'marks Minecraft as running and swaps launcher state; hides the main window when jsonStorage client_minimize_mc_running is set (two receive registrations in the bundle)',
    provenance: 'static/js/main.a563641a.js receive("minecraft_start") + preload.js:87 whitelist; no send site in background.js or child-process.js; no renderer echo self-invocation',
  },
  {
    event: 'minecraft_stop',
    direction: 'renderer',
    payload: 'none consumed (handler takes no payload)',
    consumer: 'marks Minecraft as stopped; shows the main window (client_minimize_mc_running) or quits the launcher (client_close_mc_quit) per jsonStorage flags',
    provenance: 'static/js/main.a563641a.js receive("minecraft_stop") + preload.js:88 whitelist; no send site in background.js or child-process.js; no renderer echo self-invocation',
  },
  {
    event: 'restart_machine',
    direction: 'renderer',
    payload: 'none consumed (handler takes no payload)',
    consumer: 'shows the restart-machine-modal-update modal; its action invokes invokeLaunchAppMethod("restartMachine", cb)',
    provenance: 'static/js/main.a563641a.js receive("restart_machine") + preload.js:83 whitelist; no send site in background.js or child-process.js; no renderer echo self-invocation',
  },
];

const KNOWN_EVENTS: ReadonlySet<string> = new Set(BROKER_EVENT_CATALOG.map((e) => e.event));

export type BrokerDataCallback = (data: string) => void;

/**
 * Serializes a broker message in the recovered shape: one JSON object whose
 * `event` field selects the channel and whose remaining fields are the
 * payload. The main process forwards the whole string verbatim (background.js:155),
 * so field order inside the object is not observable; `event` first here.
 */
export function serializeBrokerEvent(
  event: BrokerEventName,
  payload: Record<string, unknown> = {},
): string {
  return JSON.stringify({ event, ...payload });
}

export interface BrokerEmitter {
  /** Registry implementation for launchApp.messageBroker. */
  messageBroker: (...args: unknown[]) => Promise<number>;
  /**
   * Emits a catalog event in the recovered JSON shape. Returns true when
   * delivered to the registered callback, false when buffered because no
   * callback is registered yet. Synchronous, like the dll's push into the
   * main-process callback.
   */
  emitBrokerEvent: (event: BrokerEventName, payload?: Record<string, unknown>) => boolean;
  /** True once a callback has been registered. */
  readonly registered: boolean;
}

export function createBrokerEmitter(): BrokerEmitter {
  let onData: BrokerDataCallback | undefined;
  let onEnd: BrokerDataCallback | undefined;
  let buffer: string[] = [];

  const messageBroker = (...args: unknown[]): Promise<number> => {
    if (args.length !== 2 || typeof args[0] !== 'function' || typeof args[1] !== 'function') {
      return Promise.reject(
        new Error('messageBroker: expected two callback arguments (onData, onEnd) - background.js:148-167'),
      );
    }
    onData = args[0] as BrokerDataCallback;
    onEnd = args[1] as BrokerDataCallback;
    // RECONSTRUCTION DECISION, not recovered behavior: the bundle shows no
    // pre-registration emission behavior (the main process registers the
    // broker at startup and only consumes afterwards). Events emitted before
    // registration are buffered and flushed in emission order here.
    const pending = buffer;
    buffer = [];
    for (const data of pending) {
      onData(data);
    }
    return Promise.resolve(0);
  };

  const emitBrokerEvent = (
    event: BrokerEventName,
    payload: Record<string, unknown> = {},
  ): boolean => {
    if (!KNOWN_EVENTS.has(event)) {
      throw new Error(`emitBrokerEvent: unknown broker event: ${event}`);
    }
    const data = serializeBrokerEvent(event, payload);
    if (onData) {
      onData(data);
      return true;
    }
    buffer.push(data);
    return false;
  };

  // onEnd is stored per the recovered two-callback shape; its trigger
  // semantics are not statically recoverable and nothing in the bundle
  // observes it being invoked, so this host never calls it.
  void onEnd;

  return {
    messageBroker,
    emitBrokerEvent,
    get registered(): boolean {
      return onData !== undefined;
    },
  };
}
