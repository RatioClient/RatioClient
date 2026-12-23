// Typed wrappers for gberrytest.GberryTestService, recovered from
// launcher.node (recovered/proto/gberrytest.proto).
//
// The recovered service takes and returns empty messages; it is a backend
// liveness test endpoint.

import { Codec, makeCodec } from '../codec';
import { ProtoRegistry } from '../loader';
import { fullMethod, RpcCaller } from '../transport/rpc';

export const GBERRY_SERVICE = 'gberrytest.GberryTestService';

export interface GberryTestMessage {
}

export interface GberrytestCodecs {
  GberryTestMessage: Codec<GberryTestMessage>;
}

export function makeGberrytestCodecs(registry: ProtoRegistry): GberrytestCodecs {
  return {
    GberryTestMessage: makeCodec(registry, 'gberrytest.GberryTestMessage'),
  };
}

export interface GberryTestServiceClient {
  gberryTest(request: GberryTestMessage): Promise<GberryTestMessage>;
}

export function createGberryTestServiceClient(
  rpc: RpcCaller,
  codecs: GberrytestCodecs,
): GberryTestServiceClient {
  return {
    gberryTest: (request) =>
      rpc.call(
        fullMethod(GBERRY_SERVICE, 'GberryTest'),
        codecs.GberryTestMessage,
        codecs.GberryTestMessage,
        request,
      ),
  };
}
