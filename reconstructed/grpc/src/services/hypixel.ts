// Typed wrappers for hypixel.HypixelService, recovered from
// badlion_electron.dll (recovered/proto/hypixel.proto).
//
// The message field is literally named `bytes` in the recovered definition
// (`optional bytes bytes = 1`); the wrapper keeps the recovered name.

import { Codec, makeCodec } from '../codec';
import { ProtoRegistry } from '../loader';
import { fullMethod, RpcCaller } from '../transport/rpc';

export const HYPIXEL_SERVICE = 'hypixel.HypixelService';

export interface HypixelMessage {
  bytes?: Uint8Array | null;
}

export interface HypixelCodecs {
  HypixelMessage: Codec<HypixelMessage>;
}

export function makeHypixelCodecs(registry: ProtoRegistry): HypixelCodecs {
  return {
    HypixelMessage: makeCodec(registry, 'hypixel.HypixelMessage'),
  };
}

export interface HypixelServiceClient {
  getLevelHeadPlain(request: HypixelMessage): Promise<HypixelMessage>;
  getHypixelData(request: HypixelMessage): Promise<HypixelMessage>;
}

export function createHypixelServiceClient(
  rpc: RpcCaller,
  codecs: HypixelCodecs,
): HypixelServiceClient {
  const service = HYPIXEL_SERVICE;
  return {
    getLevelHeadPlain: (request) =>
      rpc.call(fullMethod(service, 'GetLevelHeadPlain'), codecs.HypixelMessage, codecs.HypixelMessage, request),
    getHypixelData: (request) =>
      rpc.call(fullMethod(service, 'GetHypixelData'), codecs.HypixelMessage, codecs.HypixelMessage, request),
  };
}
