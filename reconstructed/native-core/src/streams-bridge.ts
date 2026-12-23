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

import {
  streams as streamsService,
  Channel,
  createRpcCaller,
  loadProtoRegistry,
  ProtoRegistry,
} from 'wing-grpc';
import { BrokerEmitter } from './broker';

export const STREAMS_SUCCESS_CODE = 0;

// background.js:180-187 SEND_MESSAGE_ERROR_CODES.
export const STREAMS_ERROR_CODES = {
  INVALID_ARGUMENTS: -1,
  NOT_LOGGED_IN: -2,
  RATE_LIMITED: -3,
  INVALID_REQUEST_JSON: -4,
  PROTECTED_FIELDS_USED: -5,
  INTERNAL_ERROR: -6,
} as const;

// Full method path for the recovered ByteMessage RPC (streams.proto:
// streams.StreamService.ClientStream(streams.StreamsByteMessage) returns
// streams.StreamsByteMessage).
export const STREAMS_CLIENT_STREAM_METHOD = '/streams.StreamService/ClientStream';

export interface StreamsPayload {
  service: unknown;
  streamsMessageId: unknown;
  data: unknown;
}

export type StreamsCallback = (data: string) => void;

export interface StreamsSurfaceDeps {
  /** Transport for streams.StreamService. Endpoint recon is a separate lane. */
  channel?: Channel;
  /** Proto registry; defaults to loadProtoRegistry() over recovered/proto. */
  protoRegistry?: ProtoRegistry;
  /** Broker emitter owning the messageBroker contract (broker.ts). */
  broker?: BrokerEmitter;
}

export interface StreamsSurface {
  sendStreamsMessage: (...args: unknown[]) => Promise<number>;
  setStreamsCallback: (...args: unknown[]) => Promise<number>;
  messageBroker: (...args: unknown[]) => Promise<number>;
}

// NOT-RECONSTRUCTED (native-side conditions, never emitted by this host):
// - NOT_LOGGED_IN (-2): the native core consults the account login state;
//   no recovered login-state source exists for the JS core.
// - RATE_LIMITED (-3): native rate limiting, no recovered thresholds.
// - PROTECTED_FIELDS_USED (-5): native payload field protection, no
//   recovered field list.
export function createStreamsSurface(deps: StreamsSurfaceDeps = {}): StreamsSurface {
  const channel = deps.channel;
  let senderReady: Promise<StreamsSender> | undefined;
  let streamsCallback: StreamsCallback | undefined;

  // One connected ClientStream path per host lifetime; the original core
  // holds its C++ transport open the same way.
  interface StreamsSender {
    send(payloadBytes: Uint8Array): Promise<Uint8Array | null | undefined>;
  }

  const getSender = (): Promise<StreamsSender> => {
    if (!senderReady) {
      senderReady = (async () => {
        const registry = deps.protoRegistry ?? loadProtoRegistry();
        const codecs = streamsService.makeStreamsCodecs(registry);
        const client = streamsService.createStreamServiceClient(
          createRpcCaller(channel as Channel),
          codecs,
        );
        await channel?.connect();
        return {
          send: async (payloadBytes: Uint8Array) => {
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

  const deliver = (data: string): void => {
    if (streamsCallback) {
      streamsCallback(data);
    }
  };

  const sendStreamsMessage = (...args: unknown[]): Promise<number> => {
    const payload = args[0];
    if (args.length !== 1 || typeof payload !== 'string' || payload.length === 0) {
      return Promise.resolve(STREAMS_ERROR_CODES.INVALID_ARGUMENTS);
    }
    let parsed: StreamsPayload;
    try {
      parsed = JSON.parse(payload) as StreamsPayload;
    } catch {
      return Promise.resolve(STREAMS_ERROR_CODES.INVALID_REQUEST_JSON);
    }
    if (
      !parsed ||
      typeof parsed.service !== 'string' ||
      typeof parsed.streamsMessageId !== 'string'
    ) {
      return Promise.resolve(STREAMS_ERROR_CODES.INVALID_ARGUMENTS);
    }
    if (!channel) {
      // Configuration error, not a recovered failure mode: the original core
      // always had its C++ transport. Fail loudly (reject) instead of
      // resolving a code, and outside the catch chain below so it cannot be
      // downgraded to INTERNAL_ERROR.
      return Promise.reject(
        new Error(
          'sendStreamsMessage: no Channel configured (network transport is endpoint recon territory; provide a Channel)',
        ),
      );
    }
    return getSender()
      .then((sender) => sender.send(new TextEncoder().encode(payload)))
      .then((responseBytes) => {
        if (responseBytes && responseBytes.length > 0) {
          deliver(new TextDecoder().decode(responseBytes));
        }
        return STREAMS_SUCCESS_CODE;
      })
      .catch(() => STREAMS_ERROR_CODES.INTERNAL_ERROR);
  };

  const setStreamsCallback = (...args: unknown[]): Promise<number> => {
    if (args.length !== 1 || typeof args[0] !== 'function') {
      return Promise.reject(new Error('setStreamsCallback: expected one callback argument'));
    }
    streamsCallback = args[0] as StreamsCallback;
    // background.js:210-218 treats a resolved 0 as "registered"; any other
    // value logs "Could not register streams callback" and blocks requests.
    return Promise.resolve(STREAMS_SUCCESS_CODE);
  };

  const messageBroker = (...args: unknown[]): Promise<number> => {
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
