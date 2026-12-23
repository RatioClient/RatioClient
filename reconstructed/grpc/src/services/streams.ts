// Typed wrappers for streams.StreamService, recovered from launcher.node
// (recovered/proto/streams.proto).
//
// ClientStream carries the ByteMessage pattern: an opaque
// `bytes message = 1` payload encrypted at the application layer by the
// native modules. The launcher surfaces this through sendStreamsMessage.

import { Codec, makeCodec } from '../codec';
import { ProtoRegistry } from '../loader';
import { fullMethod, RpcCaller } from '../transport/rpc';

export const STREAMS_SERVICE = 'streams.StreamService';

export interface StreamsByteMessage {
  message?: Uint8Array | null;
}

export interface StreamsCodecs {
  StreamsByteMessage: Codec<StreamsByteMessage>;
}

export function makeStreamsCodecs(registry: ProtoRegistry): StreamsCodecs {
  return {
    StreamsByteMessage: makeCodec(registry, 'streams.StreamsByteMessage'),
  };
}

export interface StreamServiceClient {
  clientStream(request: StreamsByteMessage): Promise<StreamsByteMessage>;
}

export function createStreamServiceClient(
  rpc: RpcCaller,
  codecs: StreamsCodecs,
): StreamServiceClient {
  return {
    clientStream: (request) =>
      rpc.call(
        fullMethod(STREAMS_SERVICE, 'ClientStream'),
        codecs.StreamsByteMessage,
        codecs.StreamsByteMessage,
        request,
      ),
  };
}
