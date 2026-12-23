// Native core host: child-side RPC dispatch.
//
// Message-for-message compatible with the reconstruction skeleton
// (reconstructed/launcher/src/child-process.ts + src/native-client.ts). The
// dispatch order mirrors the original app/child-process.js: rebuild callback
// shims at the functionsToSend indexes, invoke the registered function, report
// the return value as native_result, and forward callback invocations to the
// main process as native_callback. A thrown error (registered stub or unknown
// function) becomes native_error with the error message; the skeleton client
// rejects its promise with new Error(String(msg.error)).

import {
  NativeReply,
  NativeRpcRequest,
  NodeChildProcessLoadMessage,
  ReplySender,
} from './protocol';
import { augmentRegistryWithNativeModule, createRegistry, LaunchAppFunction } from './registry';

export class NativeHost {
  constructor(
    private readonly registry: Map<string, LaunchAppFunction>,
    private readonly send: ReplySender,
  ) {}

  handleMessage(request: NativeRpcRequest): void {
    const { functionName, args, callbackId, functionsToSend } = request;
    try {
      const func = this.registry.get(functionName);
      if (typeof func !== 'function') {
        throw new Error(`native function not available: ${functionName}`);
      }
      const callArgs = args.map((value, index) => {
        if (functionsToSend.includes(index)) {
          // Callback arguments are marshalled back to the main process.
          return (...callbackArgs: unknown[]) => {
            this.send({ type: 'native_callback', callbackId, index, args: callbackArgs });
          };
        }
        return value;
      });
      const result = func(...callArgs);
      if (isThenable(result)) {
        // background.js resolves launchApp promises from the child's return
        // value (lines 210, 264: launchApp.<name>(...).then(code => ...)); the
        // original child therefore reported the return value only after the
        // async native work completed. A rejection becomes native_error, which
        // the skeleton client turns into a rejected promise.
        Promise.resolve(result).then(
          (value) => {
            this.send({ type: 'native_result', callbackId, result: value });
          },
          (error: unknown) => {
            this.send({
              type: 'native_error',
              callbackId,
              error: error instanceof Error ? error.message : String(error),
            });
          },
        );
      } else {
        this.send({ type: 'native_result', callbackId, result });
      }
    } catch (error) {
      this.send({
        type: 'native_error',
        callbackId,
        error: error instanceof Error ? error.message : String(error),
      });
    }
  }
}

// Keeps the child's event loop alive exactly like the original
// app/child-process.js ("Make it alive forever"): late callback deliveries
// (e.g. the jar-update walk) must not be cut short by an idle exit.
const KEEP_ALIVE_INTERVAL_MS = 2 ** 30;

function isThenable(value: unknown): value is PromiseLike<unknown> {
  return (
    typeof value === 'object' &&
    value !== null &&
    typeof (value as { then?: unknown }).then === 'function'
  );
}

interface LoadableNativeModule {
  module?: Record<string, unknown>;
  error?: Error;
}

// Loads the native module the skeleton documents through WING_NATIVE_MODULE_PATH
// (reconstructed/launcher/src/native-client.ts: "Where the launcher core
// (launcher.node) is expected; may not exist yet").
export function loadNativeModule(modulePath: string | undefined): LoadableNativeModule {
  if (!modulePath) {
    return {};
  }
  try {
    // eslint-disable-next-line @typescript-eslint/no-var-requires
    const loaded = require(modulePath) as Record<string, unknown>;
    return { module: loaded };
  } catch (error) {
    return { error: error instanceof Error ? error : new Error(String(error)) };
  }
}

// Child entry. Emits { type: 'node_child_process_load', status: 'loaded' }
// unconditionally: unlike the original child-process.js, a JS host always
// loads and must not take the load-error exit path. When WING_NATIVE_MODULE_PATH
// is set and loadable, its functions override the JS implementations per name;
// when set but unloadable, the JS core continues (reported on stderr).
export function runChildHost(): void {
  const registry = createRegistry();
  const nativeModulePath = process.env.WING_NATIVE_MODULE_PATH;
  const { module: nativeModule, error } = loadNativeModule(nativeModulePath);
  if (nativeModule) {
    augmentRegistryWithNativeModule(registry, nativeModule);
  } else if (error) {
    console.error(
      `wing-native-core: WING_NATIVE_MODULE_PATH "${nativeModulePath}" could not be loaded (${error.message}); continuing with the JS core`,
    );
  }

  const send = (message: NativeReply): void => {
    process.send?.(message);
  };
  const loadMessage: NodeChildProcessLoadMessage = { type: 'node_child_process_load', status: 'loaded' };
  send(loadMessage);

  const host = new NativeHost(registry, send);
  process.on('message', (message: unknown) => {
    host.handleMessage(message as NativeRpcRequest);
  });
  setInterval(() => {}, KEEP_ALIVE_INTERVAL_MS);
}
