// Typed wrappers for resourcepacks.ResourcePacksService, recovered from
// badlion_electron.dll (recovered/proto/resourcepacks.proto).
//
// ResourcePacks carries the ByteMessage pattern: an opaque
// `bytes message = 1` payload encrypted at the application layer.

import { Codec, makeCodec } from '../codec';
import { ProtoRegistry } from '../loader';
import { fullMethod, RpcCaller } from '../transport/rpc';

export const RESOURCEPACKS_SERVICE = 'resourcepacks.ResourcePacksService';

export interface ResourcePackRequest {
  message?: Uint8Array | null;
}

export interface ResourcePackResponse {
  message?: Uint8Array | null;
}

export interface ResourcepacksCodecs {
  ResourcePackRequest: Codec<ResourcePackRequest>;
  ResourcePackResponse: Codec<ResourcePackResponse>;
}

export function makeResourcepacksCodecs(registry: ProtoRegistry): ResourcepacksCodecs {
  return {
    ResourcePackRequest: makeCodec(registry, 'resourcepacks.ResourcePackRequest'),
    ResourcePackResponse: makeCodec(registry, 'resourcepacks.ResourcePackResponse'),
  };
}

export interface ResourcePacksServiceClient {
  resourcePacks(request: ResourcePackRequest): Promise<ResourcePackResponse>;
}

export function createResourcePacksServiceClient(
  rpc: RpcCaller,
  codecs: ResourcepacksCodecs,
): ResourcePacksServiceClient {
  return {
    resourcePacks: (request) =>
      rpc.call(
        fullMethod(RESOURCEPACKS_SERVICE, 'ResourcePacks'),
        codecs.ResourcePackRequest,
        codecs.ResourcePackResponse,
        request,
      ),
  };
}
