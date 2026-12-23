// Preload bridge, reconstructed from the 4.5.12 app/preload.js.
//
// Exposes launcherApp to renderers with the recovered channel whitelists
// (ipc-channels.ts). Only whitelisted channels pass through the bridge;
// the launchApp transport (invokeLaunchAppMethod) calls ipcRenderer
// directly exactly like the shipped preload (preload.js:197).
//
// invokeLaunchAppMethod (preload.js:181-201): trailing function arguments
// are replaced with the '__invokeLaunchAppMethod__callback__' sentinel, an
// invocationHash keys the callbacks in launchAppCallbackHandlers
// (preload.js:168-195), and the main process delivers callback invocations
// back on 'launch-app-invoke-callback-response' as
// (invocationHash, { index, callbackArgs }) (preload.js:172-177).
// The shipped hash is md5(`${Date.now()}.${method}.${JSON.stringify(args)}`);
// this skeleton derives an equally unique token without the md5 dependency
// (no-new-dependencies boundary) — the matching contract (exact string
// equality between invoke and callback delivery) is unchanged.

import { contextBridge, ipcRenderer, shell } from 'electron';
import {
  INVOKE_CHANNELS,
  RECEIVE_CHANNELS,
  PRELOAD_CONFIG_DEFAULTS,
  LAUNCH_APP_CALLBACK_RESPONSE_CHANNEL,
  LAUNCH_APP_CALLBACK_SENTINEL,
} from './ipc-channels';

const invoke = (channel: string, ...args: unknown[]): Promise<unknown> => {
  if (!INVOKE_CHANNELS.includes(channel as (typeof INVOKE_CHANNELS)[number])) {
    return Promise.reject(new Error(`channel not whitelisted: ${channel}`));
  }
  return ipcRenderer.invoke(channel, ...args);
};

const sendSync = (channel: string, ...args: unknown[]): unknown => {
  if (!INVOKE_CHANNELS.includes(channel as (typeof INVOKE_CHANNELS)[number])) {
    return undefined;
  }
  return ipcRenderer.sendSync(channel, ...args);
};

const receive = (
  channel: string,
  callback: (...args: unknown[]) => void,
): ((...args: unknown[]) => void) | false => {
  if (!RECEIVE_CHANNELS.includes(channel as (typeof RECEIVE_CHANNELS)[number])) {
    return false;
  }
  const callbackToUnlisten = (_event: unknown, ...args: unknown[]): void => callback(...args);
  ipcRenderer.on(channel, callbackToUnlisten as (...args: unknown[]) => void);
  return callbackToUnlisten;
};

const removeListener = (channel: string, callback: (...args: unknown[]) => void): void => {
  if (RECEIVE_CHANNELS.includes(channel as (typeof RECEIVE_CHANNELS)[number])) {
    ipcRenderer.removeListener(channel, callback as (...args: unknown[]) => void);
  }
};

const removeListeners = (channel: string): void => {
  if (RECEIVE_CHANNELS.includes(channel as (typeof RECEIVE_CHANNELS)[number])) {
    ipcRenderer.removeAllListeners(channel);
  }
};

// launchApp callback registry (preload.js:168): entries are matched by
// (invocationHash, argIndex) on every callback delivery.
type LaunchCallbackHandler = {
  invocationHash: string;
  argIndex: number;
  callback: (...callbackArgs: unknown[]) => void;
};
const launchAppCallbackHandlers: LaunchCallbackHandler[] = [];

ipcRenderer.on(
  LAUNCH_APP_CALLBACK_RESPONSE_CHANNEL,
  (_event, hash: string, payload: { index: number; callbackArgs: unknown[] }) => {
    const handler = launchAppCallbackHandlers.find(
      ({ invocationHash, argIndex }) => invocationHash === hash && argIndex === payload.index,
    );
    if (handler) {
      handler.callback(...payload.callbackArgs);
    }
  },
);

let invocationSeq = 0;
const isJson = (value: unknown): value is string =>
  typeof value === 'string' &&
  (value.startsWith('{') || value.startsWith('[') || value.startsWith('"'));

const invokeLaunchAppMethod = (method: string, ...args: unknown[]): Promise<unknown> => {
  // Transform callback arguments into a token (preload.js:182-183).
  const argsParsed = args.map((arg) =>
    typeof arg === 'function' ? LAUNCH_APP_CALLBACK_SENTINEL : arg,
  );
  // Unique per-invocation reference; the shipped preload hashes with md5,
  // this skeleton uses a timestamp+counter token (see header note).
  const invocationHash = `${Date.now()}.${method}.${JSON.stringify(argsParsed)}.${++invocationSeq}`;
  // Look for callback arguments and maintain references (186-195).
  args.forEach((arg, argIndex) => {
    if (typeof arg === 'function') {
      launchAppCallbackHandlers.push({
        invocationHash,
        argIndex,
        callback: arg as (...callbackArgs: unknown[]) => void,
      });
    }
  });
  return ipcRenderer
    .invoke('launch-app-invoke-method', method, invocationHash, ...argsParsed)
    .then((invocationResponse) =>
      isJson(invocationResponse) ? JSON.parse(invocationResponse) : invocationResponse,
    );
};

const appLoaded = async (): Promise<boolean> => Boolean(await ipcRenderer.invoke('get-app-loaded'));
const appLoadError = async (): Promise<unknown> => ipcRenderer.invoke('get-app-load-error');
const appVersion = async (): Promise<unknown> => ipcRenderer.invoke('get-app-version');
const restart = async (): Promise<void> => {
  void ipcRenderer.invoke('restart-application');
};
// shutdown (preload.js:223-231): without a loaded native core the bundle
// quits directly; otherwise the native suicide() runs first.
const shutdown = async (): Promise<void> => {
  if (!(await appLoaded())) {
    void invoke('badlion-shutdown');
    return;
  }
  invokeLaunchAppMethod('suicide', () => {
    void invoke('badlion-shutdown');
  });
};
const setJWT = (jwt: string): Promise<unknown> =>
  new Promise((resolve) => {
    invokeLaunchAppMethod('setJWT', jwt, (success: unknown) => {
      void invoke('backend-auth-state-complete', success);
      resolve(success);
    });
  });

const openExternalLink = (href: string): void => {
  void shell.openExternal(href);
};

// Streams service access (preload.js:265-290). The bundle's surface is
// request(service, data) / send(service, data) / listen(service, callback) /
// unlisten(callback); the reconstructed renderer passes the method name and
// payload separately, so data is the { method, payload } envelope. listen
// filters incoming messages by response.service and delivers response.data.
const streams = {
  request: (service: string, method: string, payload: unknown): Promise<unknown> =>
    invoke('send-streams-request', service, { method, payload }, true),
  send: (service: string, method: string, payload: unknown): Promise<unknown> =>
    invoke('send-streams-request', service, { method, payload }, false),
  listen: (service: string, callback: (data: unknown) => void): ((...args: unknown[]) => void) | false =>
    receive('receive-streams-message', (data: unknown) => {
      if (!data) return;
      try {
        const response = JSON.parse(String(data)) as { service?: string; data?: unknown };
        if (response?.service === service) {
          callback(response?.data);
        }
      } catch (err) {
        console.error('[streams] invalid JSON payload:', err);
      }
    }),
  unlisten: (callback: (...args: unknown[]) => void): void => {
    removeListener('receive-streams-message', callback);
  },
};

contextBridge.exposeInMainWorld('launcherApp', {
  ipcBridge: { invoke, sendSync, receive, removeListener, removeListeners },
  streams,
  appLoaded,
  appLoadError,
  appVersion,
  restart,
  shutdown,
  setJWT,
  openExternalLink,
  invokeLaunchAppMethod,
  logger: {
    info: (...args: unknown[]) => console.log('[info]', ...args),
    warn: (...args: unknown[]) => console.warn('[warn]', ...args),
    error: (...args: unknown[]) => console.error('[error]', ...args),
    debug: (...args: unknown[]) => console.debug('[debug]', ...args),
  },
  process: {
    arch: () => process.arch,
    platform: () => process.platform,
  },
  versions: {
    app: () => process.env.WING_APP_VERSION ?? '',
    chrome: () => process.versions.chrome ?? '',
    electron: () => process.versions.electron ?? '',
    node: () => process.versions.node ?? '',
    system: () => process.platform,
  },
  config: PRELOAD_CONFIG_DEFAULTS,
});
