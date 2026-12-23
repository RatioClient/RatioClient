"use strict";
// Streams service surface: sendStreamsMessage / setStreamsCallback / messageBroker.
//
// Wire behavior recovered from reference/asar/app/background.js:177-290
// (registerStreamsMessageBroker + streamsRequest):
//
// - sendStreamsMessage(payload) receives ONE argument: a JSON string
//   `{ service, streamsMessageId, data }`, and RESOLVES (never rejects for
//   expected failure modes) with an integer request response code:
//   0 = accepted (background.js SUCCESS_CODE, line 188), otherwise one of
//   SEND_MESSAGE_ERROR_CODES (lines 180-187). The main process switches on
//   this code (lines 264-289) and rejects its own request promise on nonzero.
// - Responses do NOT come back through the send promise. The main process
//   registers a callback through launchApp.setStreamsCallback (line 199) and
//   the native core invokes it with every incoming stream message (a JSON
//   string carrying the same streamsMessageId); the main process routes it by
//   id and resolves the waiting request (lines 236-253), or forwards it to
//   both windows as 'receive-streams-message' (lines 203-208). The callback
//   setter itself resolves a code that must be 0 for requests to be allowed
//   (lines 210-218, 227-229).
// - messageBroker(onData, onEnd) (line 148) registers the native -> main event
//   broker: TWO callbacks per background.js:148-167 (`(data) => {...}, () => {}`).
//   The first receives a JSON string whose `event` field the main process
//   forwards verbatim to the renderer and to its own fan-out; the second is an
//   end callback with no recovered trigger semantics. Registration resolves 0.
//   The event catalog, serialization shape, and emission surface live in
//   broker.ts; see it for provenance and the pre-registration policy.
//
// The gRPC transport is streams.StreamService/ClientStream with the
// ByteMessage pattern (recovered/proto/streams.proto): an opaque
// `bytes message = 1` payload encrypted at the application layer by the
// native modules. That encryption is NOT reconstructed - the bytes handed to
// the Channel are the payload string's UTF-8 bytes, and responses are read
// back as UTF-8 JSON strings. Tests use the real StreamsByteMessage codecs
// over an InMemoryChannel, so the framing (wrap -> send -> unwrap) is real;
// the byte content inside the frame stands in for the native ciphertext.
Object.defineProperty(exports, "__esModule", { value: true });
exports.createStreamsSurface = exports.STREAMS_CLIENT_STREAM_METHOD = exports.STREAMS_ERROR_CODES = exports.STREAMS_SUCCESS_CODE = void 0;
const wing_grpc_1 = require("wing-grpc");
exports.STREAMS_SUCCESS_CODE = 0;
// background.js:180-187 SEND_MESSAGE_ERROR_CODES.
exports.STREAMS_ERROR_CODES = {
    INVALID_ARGUMENTS: -1,
    NOT_LOGGED_IN: -2,
    RATE_LIMITED: -3,
    INVALID_REQUEST_JSON: -4,
    PROTECTED_FIELDS_USED: -5,
    INTERNAL_ERROR: -6,
};
// Full method path for the recovered ByteMessage RPC (streams.proto:
// streams.StreamService.ClientStream(streams.StreamsByteMessage) returns
// streams.StreamsByteMessage).
exports.STREAMS_CLIENT_STREAM_METHOD = '/streams.StreamService/ClientStream';
// NOT-RECONSTRUCTED (native-side conditions, never emitted by this host):
// - NOT_LOGGED_IN (-2): the native core consults the account login state;
//   no recovered login-state source exists for the JS core.
// - RATE_LIMITED (-3): native rate limiting, no recovered thresholds.
// - PROTECTED_FIELDS_USED (-5): native payload field protection, no
//   recovered field list.
function createStreamsSurface(deps = {}) {
    const channel = deps.channel;
    let senderReady;
    let streamsCallback;
    const getSender = () => {
        if (!senderReady) {
            senderReady = (async () => {
                const registry = deps.protoRegistry ?? (0, wing_grpc_1.loadProtoRegistry)();
                const codecs = wing_grpc_1.streams.makeStreamsCodecs(registry);
                const client = wing_grpc_1.streams.createStreamServiceClient((0, wing_grpc_1.createRpcCaller)(channel), codecs);
                await channel?.connect();
                return {
                    send: async (payloadBytes) => {
                        const response = await client.clientStream({ message: payloadBytes });
                        return response.message;
                    },
                };
            })();
            senderReady.catch(() => {
                // Allow a later call to retry after a failed setup.
                senderReady = undefined;
            });
        }
        return senderReady;
    };
    const deliver = (data) => {
        if (streamsCallback) {
            streamsCallback(data);
        }
    };
    const sendStreamsMessage = (...args) => {
        const payload = args[0];
        if (args.length !== 1 || typeof payload !== 'string' || payload.length === 0) {
            return Promise.resolve(exports.STREAMS_ERROR_CODES.INVALID_ARGUMENTS);
        }
        let parsed;
        try {
            parsed = JSON.parse(payload);
        }
        catch {
            return Promise.resolve(exports.STREAMS_ERROR_CODES.INVALID_REQUEST_JSON);
        }
        if (!parsed ||
            typeof parsed.service !== 'string' ||
            typeof parsed.streamsMessageId !== 'string') {
            return Promise.resolve(exports.STREAMS_ERROR_CODES.INVALID_ARGUMENTS);
        }
        if (!channel) {
            // Configuration error, not a recovered failure mode: the original core
            // always had its C++ transport. Fail loudly (reject) instead of
            // resolving a code, and outside the catch chain below so it cannot be
            // downgraded to INTERNAL_ERROR.
            return Promise.reject(new Error('sendStreamsMessage: no Channel configured (network transport is endpoint recon territory; provide a Channel)'));
        }
        return getSender()
            .then((sender) => sender.send(new TextEncoder().encode(payload)))
            .then((responseBytes) => {
            if (responseBytes && responseBytes.length > 0) {
                deliver(new TextDecoder().decode(responseBytes));
            }
            return exports.STREAMS_SUCCESS_CODE;
        })
            .catch(() => exports.STREAMS_ERROR_CODES.INTERNAL_ERROR);
    };
    const setStreamsCallback = (...args) => {
        if (args.length !== 1 || typeof args[0] !== 'function') {
            return Promise.reject(new Error('setStreamsCallback: expected one callback argument'));
        }
        streamsCallback = args[0];
        // background.js:210-218 treats a resolved 0 as "registered"; any other
        // value logs "Could not register streams callback" and blocks requests.
        return Promise.resolve(exports.STREAMS_SUCCESS_CODE);
    };
    const messageBroker = (...args) => {
        // Two-callback shape per background.js:148-167 (onData, onEnd). The
        // contract - registration, pre-registration buffering, emission - is
        // implemented in broker.ts; this delegation keeps the registry surface
        // in one place.
        if (!deps.broker) {
            return Promise.reject(new Error('messageBroker: no broker emitter configured'));
        }
        return deps.broker.messageBroker(...args);
    };
    return { sendStreamsMessage, setStreamsCallback, messageBroker };
}
exports.createStreamsSurface = createStreamsSurface;
//# sourceMappingURL=streams-bridge.js.map