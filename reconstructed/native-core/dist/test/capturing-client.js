"use strict";
// Test replica of the skeleton client (reconstructed/launcher/src/native-client.ts).
//
// Extracted from integration.test.ts so the streams/OAuth suite drives the
// same wire shapes. Function arguments become null placeholders at their
// indexes; replies are routed by type; native_callback dispatches through the
// per-callbackId callback map.
Object.defineProperty(exports, "__esModule", { value: true });
exports.CapturingClient = void 0;
const src_1 = require("../src");
class CapturingClient {
    constructor(registry) {
        this.messages = [];
        this.nextCallbackId = 0;
        this.pending = new Map();
        this.host = new src_1.NativeHost(registry, (message) => {
            this.messages.push(message);
            this.route(message);
        });
    }
    get lastCallbackId() {
        return this.nextCallbackId;
    }
    call(name, ...args) {
        return new Promise((resolve, reject) => {
            const callbackId = ++this.nextCallbackId;
            const callbacks = new Map();
            const functionsToSend = [];
            const callArgs = args.map((value, index) => {
                if (typeof value === 'function') {
                    callbacks.set(index, value);
                    functionsToSend.push(index);
                    return null; // placeholder; rebuilt in the host
                }
                return value;
            });
            this.pending.set(callbackId, { resolve, reject, callbacks });
            const request = { functionName: name, args: callArgs, callbackId, functionsToSend };
            this.host.handleMessage(request);
        });
    }
    route(message) {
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
exports.CapturingClient = CapturingClient;
//# sourceMappingURL=capturing-client.js.map