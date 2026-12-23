// RPC client for the forked native host child process.
//
// Mirrors the recovered behavior of app/background.js: the native module is
// wrapped in a Proxy so every launchApp.<name>(...args) call becomes a child
// message { functionName, args, callbackId, functionsToSend }; function-typed
// arguments are marshalled as callbacks tied to their argument index.

import { ChildProcess, fork } from 'child_process';
import { EventEmitter } from 'events';
import * as path from 'path';

export interface NativeLoadResult {
  status: 'loaded' | 'error';
  error?: string;
}

type CallbackFn = (...args: unknown[]) => void;

interface PendingCall {
  resolve: (value: unknown) => void;
  reject: (reason: unknown) => void;
  callbacks: Map<number, CallbackFn>;
}

export class NativeClient extends EventEmitter {
  private child: ChildProcess | null = null;
  private callbackIds = 0;
  private readonly callbacks = new Map<number, PendingCall>();
  private loadResult: NativeLoadResult | null = null;

  start(): void {
    const entry = path.join(__dirname, 'child-process.js');
    this.child = fork(entry, [], {
      env: {
        ...process.env,
        // Where the launcher core (launcher.node) is expected; may not exist yet.
        WING_NATIVE_MODULE_PATH: process.env.WING_NATIVE_MODULE_PATH ?? '',
      },
      stdio: ['inherit', 'inherit', 'inherit', 'ipc'],
    });

    this.child.on('message', (msg: Record<string, unknown>) => this.onMessage(msg));
    this.child.on('exit', (code) => {
      if (this.loadResult === null) {
        this.loadResult = { status: 'error', error: `child exited with code ${code}` };
        this.emit('load', this.loadResult);
      }
    });
  }

  private onMessage(msg: Record<string, unknown>): void {
    switch (msg.type) {
      case 'node_child_process_load': {
        this.loadResult = {
          status: msg.status as NativeLoadResult['status'],
          error: msg.error as string | undefined,
        };
        this.emit('load', this.loadResult);
        break;
      }
      case 'native_result': {
        const pending = this.callbacks.get(msg.callbackId as number);
        pending?.resolve(msg.result);
        break;
      }
      case 'native_error': {
        const pending = this.callbacks.get(msg.callbackId as number);
        pending?.reject(new Error(String(msg.error)));
        break;
      }
      case 'native_callback': {
        const pending = this.callbacks.get(msg.callbackId as number);
        const cb = pending?.callbacks.get(msg.index as number);
        cb?.(...(msg.args as unknown[]));
        break;
      }
      default:
        break;
    }
  }

  get load(): NativeLoadResult | null {
    return this.loadResult;
  }

  // Proxy-equivalent: any name can be called; missing native functions reject.
  call(name: string, ...args: unknown[]): Promise<unknown> {
    return new Promise((resolve, reject) => {
      const callbackId = ++this.callbackIds;
      const callbacks = new Map<number, CallbackFn>();
      const functionsToSend: number[] = [];
      const callArgs = args.map((value, index) => {
        if (typeof value === 'function') {
          callbacks.set(index, value as CallbackFn);
          functionsToSend.push(index);
          return null; // placeholder; rebuilt in the child
        }
        return value;
      });
      this.callbacks.set(callbackId, { resolve, reject, callbacks });
      this.child?.send({ functionName: name, args: callArgs, callbackId, functionsToSend });
    });
  }

  stop(): void {
    this.child?.kill();
  }
}
