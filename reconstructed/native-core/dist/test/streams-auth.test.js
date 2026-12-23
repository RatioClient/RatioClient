"use strict";
// Streams bridge + Microsoft OAuth driver tests.
//
// Network-free: the streams tests route the REAL StreamsByteMessage codecs
// (loadProtoRegistry over recovered/proto) through an InMemoryChannel, and the
// OAuth tests use injected fakes. No endpoint is contacted.
var __importDefault = (this && this.__importDefault) || function (mod) {
    return (mod && mod.__esModule) ? mod : { "default": mod };
};
Object.defineProperty(exports, "__esModule", { value: true });
const strict_1 = __importDefault(require("node:assert/strict"));
const node_test_1 = require("node:test");
const wing_grpc_1 = require("wing-grpc");
const src_1 = require("../src");
const capturing_client_1 = require("./capturing-client");
const PAYLOAD = JSON.stringify({
    service: 'chat',
    streamsMessageId: 'msg-1',
    data: { text: 'hello' },
});
// Registry wired to an in-memory echo handler over the REAL recovered codecs:
// the incoming frame is decoded with streams.StreamsByteMessage, and the same
// opaque message bytes are echoed back as the response frame.
function registryWithStreamsEcho() {
    const protoRegistry = (0, wing_grpc_1.loadProtoRegistry)();
    const codecs = wing_grpc_1.streams.makeStreamsCodecs(protoRegistry);
    const channel = new wing_grpc_1.InMemoryChannel({
        [src_1.STREAMS_CLIENT_STREAM_METHOD]: (request) => {
            const decoded = codecs.StreamsByteMessage.decode(request.payload);
            return { payload: codecs.StreamsByteMessage.encode({ message: decoded.message }) };
        },
    });
    return (0, src_1.createRegistry)({ streams: { channel, protoRegistry } });
}
(0, node_test_1.test)('the recovered authorize URL matches the bundle literal (background.js:2116-2119)', () => {
    strict_1.default.equal(src_1.MICROSOFT_OAUTH_AUTHORIZE_URL, 'https://login.live.com/oauth20_authorize.srf' +
        '?client_id=00000000402b5328&response_type=code' +
        '&scope=service%3A%3Auser.auth.xboxlive.com%3A%3AMBI_SSL' +
        '&redirect_uri=https%3A%2F%2Flogin.live.com%2Foauth20_desktop.srf');
});
(0, node_test_1.test)('sendStreamsMessage round-trips through the real StreamsByteMessage codecs over an in-memory Channel', async () => {
    const client = new capturing_client_1.CapturingClient(registryWithStreamsEcho());
    const received = [];
    const setCode = await client.call('setStreamsCallback', (data) => received.push(data));
    strict_1.default.equal(setCode, src_1.STREAMS_SUCCESS_CODE);
    const code = await client.call('sendStreamsMessage', PAYLOAD);
    strict_1.default.equal(code, src_1.STREAMS_SUCCESS_CODE);
    // The response is delivered through the registered streams callback with the
    // same streamsMessageId (background.js:236-253 routing contract).
    strict_1.default.equal(received.length, 1);
    const response = JSON.parse(received[0]);
    strict_1.default.equal(response.streamsMessageId, 'msg-1');
    strict_1.default.deepEqual(response.data, { text: 'hello' });
});
(0, node_test_1.test)('sendStreamsMessage resolves the documented error codes instead of rejecting', async () => {
    const client = new capturing_client_1.CapturingClient(registryWithStreamsEcho());
    strict_1.default.equal(await client.call('sendStreamsMessage'), src_1.STREAMS_ERROR_CODES.INVALID_ARGUMENTS);
    strict_1.default.equal(await client.call('sendStreamsMessage', 42), src_1.STREAMS_ERROR_CODES.INVALID_ARGUMENTS);
    strict_1.default.equal(await client.call('sendStreamsMessage', 'not json'), src_1.STREAMS_ERROR_CODES.INVALID_REQUEST_JSON);
    strict_1.default.equal(await client.call('sendStreamsMessage', JSON.stringify({ streamsMessageId: 'x' })), src_1.STREAMS_ERROR_CODES.INVALID_ARGUMENTS);
    strict_1.default.equal(await client.call('sendStreamsMessage', JSON.stringify({ service: 'chat' })), src_1.STREAMS_ERROR_CODES.INVALID_ARGUMENTS);
    // Transport failure inside the Channel -> INTERNAL_ERROR (resolved code,
    // matching the main-process switch at background.js:264-289).
    const failing = new wing_grpc_1.InMemoryChannel({
        [src_1.STREAMS_CLIENT_STREAM_METHOD]: () => {
            throw new Error('socket down');
        },
    });
    const failingClient = new capturing_client_1.CapturingClient((0, src_1.createRegistry)({ streams: { channel: failing } }));
    strict_1.default.equal(await failingClient.call('sendStreamsMessage', PAYLOAD), src_1.STREAMS_ERROR_CODES.INTERNAL_ERROR);
});
(0, node_test_1.test)('sendStreamsMessage without a Channel rejects with the explicit configuration error', async () => {
    const client = new capturing_client_1.CapturingClient((0, src_1.createRegistry)());
    await strict_1.default.rejects(client.call('sendStreamsMessage', PAYLOAD), {
        message: /no Channel configured/,
    });
});
(0, node_test_1.test)('setStreamsCallback replaces the registered callback', async () => {
    const client = new capturing_client_1.CapturingClient(registryWithStreamsEcho());
    const first = [];
    const second = [];
    await client.call('setStreamsCallback', (data) => first.push(data));
    await client.call('sendStreamsMessage', PAYLOAD);
    await client.call('setStreamsCallback', (data) => second.push(data));
    await client.call('sendStreamsMessage', PAYLOAD);
    strict_1.default.equal(first.length, 1);
    strict_1.default.equal(second.length, 1);
});
(0, node_test_1.test)('setStreamsCallback validates its callback argument', async () => {
    const client = new capturing_client_1.CapturingClient((0, src_1.createRegistry)());
    await strict_1.default.rejects(client.call('setStreamsCallback'), {
        message: 'setStreamsCallback: expected one callback argument',
    });
});
(0, node_test_1.test)('messageBroker takes two callbacks (onData, onEnd) per background.js:148-167', async () => {
    const client = new capturing_client_1.CapturingClient((0, src_1.createRegistry)());
    for (const call of [() => client.call('messageBroker'), () => client.call('messageBroker', () => { })]) {
        await strict_1.default.rejects(call, {
            message: 'messageBroker: expected two callback arguments (onData, onEnd) - background.js:148-167',
        });
    }
});
(0, node_test_1.test)('messageBroker registers both callbacks and resolves 0 (no fabricated events)', async () => {
    const client = new capturing_client_1.CapturingClient((0, src_1.createRegistry)());
    const code = await client.call('messageBroker', () => { }, () => { });
    strict_1.default.equal(code, src_1.STREAMS_SUCCESS_CODE);
});
(0, node_test_1.test)('microsoftOAuth forwards the exchanger result to onData and resolves', async () => {
    const client = new capturing_client_1.CapturingClient((0, src_1.createRegistry)({ oauth: { microsoftTokenExchanger: async (code) => `tokens-for:${code}` } }));
    const forwarded = [];
    const result = await client.call('microsoftOAuth', 'auth-code', (data) => forwarded.push(data));
    strict_1.default.equal(result, undefined);
    strict_1.default.deepEqual(forwarded, ['tokens-for:auth-code']);
});
(0, node_test_1.test)('microsoftOAuth without a token exchanger rejects with the documented not-reconstructed error', async () => {
    const client = new capturing_client_1.CapturingClient((0, src_1.createRegistry)());
    await strict_1.default.rejects(client.call('microsoftOAuth', 'auth-code', () => { }), {
        message: 'microsoftOAuth: code exchange not reconstructed (native-side token endpoint not statically recoverable); provide microsoftTokenExchanger',
    });
});
(0, node_test_1.test)('microsoftOAuth validates its arguments', async () => {
    const client = new capturing_client_1.CapturingClient((0, src_1.createRegistry)({ oauth: { microsoftTokenExchanger: async (code) => code } }));
    for (const call of [
        () => client.call('microsoftOAuth'),
        () => client.call('microsoftOAuth', '', () => { }),
        () => client.call('microsoftOAuth', 'code'),
        () => client.call('microsoftOAuth', 'code', 'not-a-function'),
    ]) {
        await strict_1.default.rejects(call, {
            message: 'microsoftOAuth: expected (code: string, onData: function)',
        });
    }
});
(0, node_test_1.test)('cancelMicrosoftOAuth wins over a late exchange result', async () => {
    let release = () => { };
    const gate = new Promise((resolve) => {
        release = resolve;
    });
    const client = new capturing_client_1.CapturingClient((0, src_1.createRegistry)({ oauth: { microsoftTokenExchanger: () => gate } }));
    const received = [];
    const flowPromise = client.call('microsoftOAuth', 'auth-code', (data) => received.push(data));
    // Cancel while the exchange is still in flight, then let it finish late.
    await client.call('cancelMicrosoftOAuth', () => { });
    release('late-tokens');
    strict_1.default.equal(await flowPromise, undefined);
    strict_1.default.deepEqual(received, []);
});
(0, node_test_1.test)('newMicrosoftOAuth rejects with the documented not-reconstructed error by default', async () => {
    const client = new capturing_client_1.CapturingClient((0, src_1.createRegistry)());
    await strict_1.default.rejects(client.call('newMicrosoftOAuth', '{"account":"x"}', () => { }), {
        message: 'newMicrosoftOAuth: native account-link completion not statically recoverable; provide newMicrosoftAccountCompleter',
    });
});
(0, node_test_1.test)('newMicrosoftOAuth forwards the completer result when provided', async () => {
    const client = new capturing_client_1.CapturingClient((0, src_1.createRegistry)({
        oauth: { newMicrosoftAccountCompleter: async (info) => `linked:${info}` },
    }));
    const forwarded = [];
    await client.call('newMicrosoftOAuth', '{"account":"x"}', (data) => forwarded.push(data));
    strict_1.default.deepEqual(forwarded, ['linked:{"account":"x"}']);
});
(0, node_test_1.test)('cancelMicrosoftOAuth validates its callback argument', async () => {
    const client = new capturing_client_1.CapturingClient((0, src_1.createRegistry)());
    await strict_1.default.rejects(client.call('cancelMicrosoftOAuth'), {
        message: 'cancelMicrosoftOAuth: expected one callback argument',
    });
});
(0, node_test_1.test)('getAuthStatus / validateSession remain honest stubs; logout is a round-4 command', async () => {
    const client = new capturing_client_1.CapturingClient((0, src_1.createRegistry)());
    await strict_1.default.rejects(client.call('getAuthStatus', () => { }), {
        message: 'not reconstructed: getAuthStatus',
    });
    await strict_1.default.rejects(client.call('validateSession', 'user', () => { }), {
        message: 'not reconstructed: validateSession',
    });
    // logout moved from honest stub to implemented command in round 4
    // (main.a563641a.js:4672315: zero-argument, fire-and-forget).
    strict_1.default.equal(await client.call('logout'), undefined);
});
(0, node_test_1.test)('async registered functions report native_result only after resolution', async () => {
    const registry = (0, src_1.createRegistry)();
    registry.set('test.async', () => new Promise((resolve) => setTimeout(() => resolve('late'), 10)));
    const client = new capturing_client_1.CapturingClient(registry);
    strict_1.default.equal(await client.call('test.async'), 'late');
    strict_1.default.deepEqual(client.messages[0], { type: 'native_result', callbackId: 1, result: 'late' });
});
//# sourceMappingURL=streams-auth.test.js.map