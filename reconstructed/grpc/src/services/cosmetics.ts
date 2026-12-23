// Typed wrappers for cosmetics.CosmeticsService, recovered from
// badlion_electron.dll (recovered/proto/cosmetics.proto).
//
// Most RPCs carry the ByteMessage pattern: an opaque `bytes message = 1`
// payload encrypted at the application layer by the native modules.
// HasCosmeticBulk is the exception: plain string requests/responses.

import { Codec, makeCodec } from '../codec';
import { ProtoRegistry } from '../loader';
import { fullMethod, RpcCaller } from '../transport/rpc';

export const COSMETICS_SERVICE = 'cosmetics.CosmeticsService';

export interface CosmeticsByteMessage {
  message?: Uint8Array | null;
}

export interface HasCosmeticBulkRequest {
  requests?: string | null;
}

export interface HasCosmeticBulkResponse {
  responses?: string | null;
}

export interface CosmeticsCodecs {
  CosmeticsByteMessage: Codec<CosmeticsByteMessage>;
  HasCosmeticBulkRequest: Codec<HasCosmeticBulkRequest>;
  HasCosmeticBulkResponse: Codec<HasCosmeticBulkResponse>;
}

export function makeCosmeticsCodecs(registry: ProtoRegistry): CosmeticsCodecs {
  return {
    CosmeticsByteMessage: makeCodec(registry, 'cosmetics.CosmeticsByteMessage'),
    HasCosmeticBulkRequest: makeCodec(registry, 'cosmetics.HasCosmeticBulkRequest'),
    HasCosmeticBulkResponse: makeCodec(registry, 'cosmetics.HasCosmeticBulkResponse'),
  };
}

export interface CosmeticsServiceClient {
  disableCosmeticPlain(request: CosmeticsByteMessage): Promise<CosmeticsByteMessage>;
  enableCosmeticPlain(request: CosmeticsByteMessage): Promise<CosmeticsByteMessage>;
  availableCosmeticsPlain(request: CosmeticsByteMessage): Promise<CosmeticsByteMessage>;
  updateCosmeticDataPlain(request: CosmeticsByteMessage): Promise<CosmeticsByteMessage>;
  hasCosmeticBulk(request: HasCosmeticBulkRequest): Promise<HasCosmeticBulkResponse>;
  playCosmetic(request: CosmeticsByteMessage): Promise<CosmeticsByteMessage>;
  getPendingImageUploads(request: CosmeticsByteMessage): Promise<CosmeticsByteMessage>;
  enableCosmeticBulkPlain(request: CosmeticsByteMessage): Promise<CosmeticsByteMessage>;
  disableCosmeticBulkPlain(request: CosmeticsByteMessage): Promise<CosmeticsByteMessage>;
}

export function createCosmeticsServiceClient(
  rpc: RpcCaller,
  codecs: CosmeticsCodecs,
): CosmeticsServiceClient {
  const service = COSMETICS_SERVICE;
  return {
    disableCosmeticPlain: (request) =>
      rpc.call(fullMethod(service, 'DisableCosmeticPlain'), codecs.CosmeticsByteMessage, codecs.CosmeticsByteMessage, request),
    enableCosmeticPlain: (request) =>
      rpc.call(fullMethod(service, 'EnableCosmeticPlain'), codecs.CosmeticsByteMessage, codecs.CosmeticsByteMessage, request),
    availableCosmeticsPlain: (request) =>
      rpc.call(fullMethod(service, 'AvailableCosmeticsPlain'), codecs.CosmeticsByteMessage, codecs.CosmeticsByteMessage, request),
    updateCosmeticDataPlain: (request) =>
      rpc.call(fullMethod(service, 'UpdateCosmeticDataPlain'), codecs.CosmeticsByteMessage, codecs.CosmeticsByteMessage, request),
    hasCosmeticBulk: (request) =>
      rpc.call(fullMethod(service, 'HasCosmeticBulk'), codecs.HasCosmeticBulkRequest, codecs.HasCosmeticBulkResponse, request),
    playCosmetic: (request) =>
      rpc.call(fullMethod(service, 'PlayCosmetic'), codecs.CosmeticsByteMessage, codecs.CosmeticsByteMessage, request),
    getPendingImageUploads: (request) =>
      rpc.call(fullMethod(service, 'GetPendingImageUploads'), codecs.CosmeticsByteMessage, codecs.CosmeticsByteMessage, request),
    enableCosmeticBulkPlain: (request) =>
      rpc.call(fullMethod(service, 'EnableCosmeticBulkPlain'), codecs.CosmeticsByteMessage, codecs.CosmeticsByteMessage, request),
    disableCosmeticBulkPlain: (request) =>
      rpc.call(fullMethod(service, 'DisableCosmeticBulkPlain'), codecs.CosmeticsByteMessage, codecs.CosmeticsByteMessage, request),
  };
}
