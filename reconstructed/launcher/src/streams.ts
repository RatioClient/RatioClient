// Streams transport, reconstructed from app/background.js:177-290.
//
// registerStreamsMessageBroker (192-219) registers the send-streams-request
// ipc handler and pushes ONE streams callback to the native core
// (launchApp.setStreamsCallback, 198-209): every incoming native message is
// emitted on the main-process StreamsEventEmitter AND forwarded verbatim to
// the main window and the chat window as 'receive-streams-message'
// (203-208). The setter resolves a registration code; only 0 (SUCCESS_CODE)
// flips callbackHandlerRegistered, and requests are rejected until it did
// (227-229).
//
// streamsRequest (223-290): sends {service, streamsMessageId, data} through
// launchApp.sendStreamsMessage, resolves when a native message carrying the
// same streamsMessageId arrives (236-253), enforces RESPONSE_TIMEOUT (30s,
// 190) when awaitResponse, resolves {success, messageId} immediately for
// fire-and-forget sends (274-277), and maps failure codes through
// SEND_MESSAGE_ERROR_CODES (180-187) or UNKNOWN_ERROR (284-287).
//
// The native-side sendStreamsMessage/setStreamsCallback implementations live
// in reconstructed/native-core (README "Streams bridge"): the wire contract
// is recovered, the application-layer payload handling stays the documented
// not-reconstructed boundary there.

import { EventEmitter } from 'events';

export const SEND_MESSAGE_ERROR_CODES: Record<string, string> = {
  '-1': 'INVALID_ARGUMENTS',
  '-2': 'NOT_LOGGED_IN',
  '-3': 'RATE_LIMITED',
  '-4': 'INVALID_REQUEST_JSON',
  '-5': 'PROTECTED_FIELDS_USED',
  '-6': 'INTERNAL_ERROR',
};
export const SUCCESS_CODE = 0;
export const RECEIVE_MESSAGE_EVENT_NAME = 'receiveMessage';
export const RESPONSE_TIMEOUT = 30000; // 30 secs

/** StreamsEventEmitter (background.js:179): plain EventEmitter subclass. */
export class StreamsEventEmitter extends EventEmitter {}

export interface StreamsLogger {
  info: (...args: unknown[]) => void;
  error: (...args: unknown[]) => void;
}

export interface StreamsWindow {
  isDestroyed(): boolean;
  webContents?: { send(channel: string, data?: unknown): void };
}

export interface StreamsLaunchApp {
  /** launchApp.sendStreamsMessage (background.js:264). */
  sendStreamsMessage(payload: string): Promise<unknown>;
  /** launchApp.setStreamsCallback (background.js:199). */
  setStreamsCallback(onData: (data: string) => void): Promise<unknown>;
}

export interface RegisterStreamsMessageBrokerDeps {
  launchApp: StreamsLaunchApp | null;
  ipcMain: {
    handle(channel: string, handler: (...args: unknown[]) => unknown): void;
  };
  logger: StreamsLogger;
  mainWindow: StreamsWindow | null;
  chatWindow: StreamsWindow | null;
  /** Opaque id generator; the bundle uses the uuid package. */
  uuid?: () => string;
  /** setTimeout/clearTimeout injection for tests; defaults to the globals. */
  timers?: {
    set(handler: () => void, ms: number): unknown;
    clear(handle: unknown): void;
  };
}

export interface StreamsMessageBroker {
  events: StreamsEventEmitter;
  /** Whether the native callback registration completed with code 0. */
  isCallbackHandlerRegistered(): boolean;
  dispose(): void;
}

/**
 * registerStreamsMessageBroker (background.js:192-219). Returns the broker
 * handle so tests (and the wiring) can inspect registration state; the
 * bundle keeps the flag module-local.
 */
export function registerStreamsMessageBroker(
  deps: RegisterStreamsMessageBrokerDeps,
): StreamsMessageBroker {
  const events = new StreamsEventEmitter();
  let callbackHandlerRegistered = false;
  const timers = deps.timers ?? {
    set: (handler: () => void, ms: number) => setTimeout(handler, ms),
    clear: (handle: unknown) => clearTimeout(handle as ReturnType<typeof setTimeout>),
  };

  deps.ipcMain.handle(
    'send-streams-request',
    (_event: unknown, service: unknown, data: unknown, awaitResponse?: unknown) =>
      streamsRequest({
        launchApp: deps.launchApp,
        logger: deps.logger,
        service,
        data,
        awaitResponse: awaitResponse === undefined ? true : Boolean(awaitResponse),
        events,
        isRegistered: () => callbackHandlerRegistered,
        uuid: deps.uuid,
        timers,
      }),
  );

  if (deps.launchApp) {
    deps.launchApp
      .setStreamsCallback((data: string) => {
        // Emit the event on main thread (201)
        events.emit(RECEIVE_MESSAGE_EVENT_NAME, data);
        // Emit the event on the renderer thread (202-208)
        if (deps.mainWindow && !deps.mainWindow.isDestroyed() && deps.mainWindow.webContents) {
          deps.mainWindow.webContents.send('receive-streams-message', data);
        }
        if (deps.chatWindow && !deps.chatWindow.isDestroyed() && deps.chatWindow.webContents) {
          deps.chatWindow.webContents.send('receive-streams-message', data);
        }
      })
      .then((callbackSetterResponseCode) => {
        if (callbackSetterResponseCode === SUCCESS_CODE) {
          callbackHandlerRegistered = true;
          deps.logger.info('Registered streams message broker.');
        } else {
          deps.logger.error(
            `Could not register streams callback. Received response code ${callbackSetterResponseCode}.`,
          );
        }
      });
  }

  return {
    events,
    isCallbackHandlerRegistered: () => callbackHandlerRegistered,
    dispose: () => events.removeAllListeners(),
  };
}

export interface StreamsRequestDeps {
  launchApp: StreamsLaunchApp | null;
  logger: StreamsLogger;
  service: unknown;
  data: unknown;
  awaitResponse?: boolean;
  events: StreamsEventEmitter;
  isRegistered(): boolean;
  uuid?: () => string;
  timers?: {
    set(handler: () => void, ms: number): unknown;
    clear(handle: unknown): void;
  };
}

function defaultUuid(): string {
  // The bundle uses the uuid package (background.js:231); the skeleton uses
  // the Node crypto equivalent — ids are opaque on this surface.
  // eslint-disable-next-line @typescript-eslint/no-var-requires
  const { randomUUID } = require('crypto') as { randomUUID: () => string };
  return randomUUID();
}

/**
 * streamsRequest (background.js:223-290). One request/response cycle over
 * the native streams service, matched by streamsMessageId.
 */
export function streamsRequest(deps: StreamsRequestDeps): Promise<unknown> {
  const timers = deps.timers ?? {
    set: (handler: () => void, ms: number) => setTimeout(handler, ms),
    clear: (handle: unknown) => clearTimeout(handle as ReturnType<typeof setTimeout>),
  };
  return new Promise((resolve, reject) => {
    if (!deps.launchApp) {
      return reject(new Error('Could not send stream request as launchApp was not available.'));
    }
    if (!deps.isRegistered()) {
      return reject(
        new Error('Could not send stream request as the callback handler was not registered.'),
      );
    }
    const awaitResponse = deps.awaitResponse !== false;
    let requestTimeoutTimer: unknown = null;
    const streamsMessageId = (deps.uuid ?? defaultUuid)();
    const responseListener = (data: string) => {
      if (!data) return;
      try {
        const response = JSON.parse(data) as { streamsMessageId?: string } | null;
        if (response?.streamsMessageId === streamsMessageId) {
          if (requestTimeoutTimer) timers.clear(requestTimeoutTimer);
          deps.events.removeListener(RECEIVE_MESSAGE_EVENT_NAME, responseListener);
          resolve(response);
        }
      } catch {
        // Malformed JSON from incoming message, but don't reject (248-252).
        // We don't know if the incoming message is the response to our request.
        deps.logger.error('Streams service received an invalid JSON payload:', data);
      }
    };
    if (awaitResponse) {
      // Get ready to listen for the response (254-257)
      deps.events.addListener(RECEIVE_MESSAGE_EVENT_NAME, responseListener);
    }
    const payload = JSON.stringify({
      service: deps.service,
      streamsMessageId,
      data: deps.data,
    });
    // Send the request (263-264)
    deps.launchApp
      .sendStreamsMessage(payload)
      .then((requestResponseCode) => {
        if (requestResponseCode === SUCCESS_CODE) {
          if (awaitResponse) {
            // Set timeout timer (266-273)
            requestTimeoutTimer = timers.set(() => {
              deps.logger.error(`Streams request with ID ${streamsMessageId} timed out.`);
              deps.events.removeListener(RECEIVE_MESSAGE_EVENT_NAME, responseListener);
              reject(new Error('Stream request timed out.'));
            }, RESPONSE_TIMEOUT);
          } else {
            // Not awaiting a response for this request. Resolve immediately (274-277).
            resolve({ success: true, messageId: streamsMessageId });
          }
        } else {
          // Request failed (279-288)
          if (awaitResponse) {
            deps.events.removeListener(RECEIVE_MESSAGE_EVENT_NAME, responseListener);
          }
          const errMessage =
            String(requestResponseCode) in SEND_MESSAGE_ERROR_CODES
              ? SEND_MESSAGE_ERROR_CODES[String(requestResponseCode)]
              : 'UNKNOWN_ERROR';
          reject(
            new Error(`Could not send streams request: ${errMessage} (${requestResponseCode})`),
          );
        }
      });
  });
}
