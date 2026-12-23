// Test replica of the skeleton client (reconstructed/launcher/src/native-client.ts).
//
// Extracted from integration.test.ts so the streams/OAuth suite drives the
// same wire shapes. Function arguments become null placeholders at their
// indexes; replies are routed by type; native_callback dispatches through the
// per-callbackId callback map.

import {
  LaunchAppFunction,
  NativeHost,
  NativeReply,
  NativeRpcRequest,
} from '../src';

export type CallbackFn = (...args: unknown[]) => void;

interface PendingCall {
  resolve: (value: unknown) => void;
  reject: (reason: unknown) => void;
  callbacks: Map<number, CallbackFn>;
}

export class CapturingClient {
  readonly messages: NativeReply[] = [];
  private nextCallbackId = 0;
  private readonly pending = new Map<number, PendingCall>();
  readonly host: NativeHost;

  constructor(registry: Map<string, LaunchAppFunction>) {
    this.host = new NativeHost(registry, (message) => {
      this.messages.push(message);
      this.route(message);
    });
  }

  get lastCallbackId(): number {
    return this.nextCallbackId;
  }

  call(name: string, ...args: unknown[]): Promise<unknown> {
    return new Promise((resolve, reject) => {
      const callbackId = ++this.nextCallbackId;
      const callbacks = new Map<number, CallbackFn>();
      const functionsToSend: number[] = [];
      const callArgs = args.map((value, index) => {
        if (typeof value === 'function') {
          callbacks.set(index, value as CallbackFn);
          functionsToSend.push(index);
          return null; // placeholder; rebuilt in the host
        }
        return value;
      });
      this.pending.set(callbackId, { resolve, reject, callbacks });
      const request: NativeRpcRequest = { functionName: name, args: callArgs, callbackId, functionsToSend };
      this.host.handleMessage(request);
    });
  }

  private route(message: NativeReply): void {
    switch (message.type) {
      case 'native_result':
        this.pending.get(message.callbackId)?.resolve(message.result);
        break;
      case 'native_error':
        this.pending.get(message.callbackId)?.reject(new Error(String(message.error)));
        break;
      case 'native_callback': {
        const callback = this.pending.get(message.callbackId)?.callbacks.get(message.index);
        callback?.(...message.args);
        break;
      }
      default:
        break;
    }
  }
}
