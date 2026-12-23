"use strict";
// RPC client for the forked native host child process.
//
// Mirrors the recovered behavior of app/background.js: the native module is
// wrapped in a Proxy so every launchApp.<name>(...args) call becomes a child
// message { functionName, args, callbackId, functionsToSend }; function-typed
// arguments are marshalled as callbacks tied to their argument index.
var __createBinding = (this && this.__createBinding) || (Object.create ? (function(o, m, k, k2) {
    if (k2 === undefined) k2 = k;
    var desc = Object.getOwnPropertyDescriptor(m, k);
    if (!desc || ("get" in desc ? !m.__esModule : desc.writable || desc.configurable)) {
      desc = { enumerable: true, get: function() { return m[k]; } };
    }
    Object.defineProperty(o, k2, desc);
}) : (function(o, m, k, k2) {
    if (k2 === undefined) k2 = k;
    o[k2] = m[k];
}));
var __setModuleDefault = (this && this.__setModuleDefault) || (Object.create ? (function(o, v) {
    Object.defineProperty(o, "default", { enumerable: true, value: v });
}) : function(o, v) {
    o["default"] = v;
});
var __importStar = (this && this.__importStar) || function (mod) {
    if (mod && mod.__esModule) return mod;
    var result = {};
    if (mod != null) for (var k in mod) if (k !== "default" && Object.prototype.hasOwnProperty.call(mod, k)) __createBinding(result, mod, k);
    __setModuleDefault(result, mod);
    return result;
};
Object.defineProperty(exports, "__esModule", { value: true });
exports.NativeClient = void 0;
const child_process_1 = require("child_process");
const events_1 = require("events");
const path = __importStar(require("path"));
class NativeClient extends events_1.EventEmitter {
    constructor() {
        super(...arguments);
        this.child = null;
        this.callbackIds = 0;
        this.callbacks = new Map();
        this.loadResult = null;
    }
    start() {
        const entry = path.join(__dirname, 'child-process.js');
        this.child = (0, child_process_1.fork)(entry, [], {
            env: {
                ...process.env,
                // Where the launcher core (launcher.node) is expected; may not exist yet.
                WING_NATIVE_MODULE_PATH: process.env.WING_NATIVE_MODULE_PATH ?? '',
            },
            stdio: ['inherit', 'inherit', 'inherit', 'ipc'],
        });
        this.child.on('message', (msg) => this.onMessage(msg));
        this.child.on('exit', (code) => {
            if (this.loadResult === null) {
                this.loadResult = { status: 'error', error: `child exited with code ${code}` };
                this.emit('load', this.loadResult);
            }
        });
    }
    onMessage(msg) {
        switch (msg.type) {
            case 'node_child_process_load': {
                this.loadResult = {
                    status: msg.status,
                    error: msg.error,
                };
                this.emit('load', this.loadResult);
                break;
            }
            case 'native_result': {
                const pending = this.callbacks.get(msg.callbackId);
                pending?.resolve(msg.result);
                break;
            }
            case 'native_error': {
                const pending = this.callbacks.get(msg.callbackId);
                pending?.reject(new Error(String(msg.error)));
                break;
            }
            case 'native_callback': {
                const pending = this.callbacks.get(msg.callbackId);
                const cb = pending?.callbacks.get(msg.index);
                cb?.(...msg.args);
                break;
            }
            default:
                break;
        }
    }
    get load() {
        return this.loadResult;
    }
    // Proxy-equivalent: any name can be called; missing native functions reject.
    call(name, ...args) {
        return new Promise((resolve, reject) => {
            const callbackId = ++this.callbackIds;
            const callbacks = new Map();
            const functionsToSend = [];
            const callArgs = args.map((value, index) => {
                if (typeof value === 'function') {
                    callbacks.set(index, value);
                    functionsToSend.push(index);
                    return null; // placeholder; rebuilt in the child
                }
                return value;
            });
            this.callbacks.set(callbackId, { resolve, reject, callbacks });
            this.child?.send({ functionName: name, args: callArgs, callbackId, functionsToSend });
        });
    }
    stop() {
        this.child?.kill();
    }
}
exports.NativeClient = NativeClient;
