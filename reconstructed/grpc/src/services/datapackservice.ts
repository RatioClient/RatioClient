// Typed wrappers for datapackservice.DataPackService, recovered from
// badlion_electron.dll (recovered/proto/datapackservice.proto).
//
// Both RPCs carry the ByteMessage pattern: an opaque `bytes message = 1`
// payload encrypted at the application layer by the native modules.

import { Codec, makeCodec } from '../codec';
import { ProtoRegistry } from '../loader';
import { fullMethod, RpcCaller } from '../transport/rpc';

export const DATAPACKS_SERVICE = 'datapackservice.DataPackService';

export interface DataPackByteMessage {
  message?: Uint8Array | null;
}

export interface DatapackserviceCodecs {
  DataPackByteMessage: Codec<DataPackByteMessage>;
}

export function makeDatapackserviceCodecs(registry: ProtoRegistry): DatapackserviceCodecs {
  return {
    DataPackByteMessage: makeCodec(registry, 'datapackservice.DataPackByteMessage'),
  };
}

export interface DataPackServiceClient {
  searchDataPacks(request: DataPackByteMessage): Promise<DataPackByteMessage>;
  incrementPackStat(request: DataPackByteMessage): Promise<DataPackByteMessage>;
}

export function createDataPackServiceClient(
  rpc: RpcCaller,
  codecs: DatapackserviceCodecs,
): DataPackServiceClient {
  const service = DATAPACKS_SERVICE;
  return {
    searchDataPacks: (request) =>
      rpc.call(fullMethod(service, 'SearchDataPacks'), codecs.DataPackByteMessage, codecs.DataPackByteMessage, request),
    incrementPackStat: (request) =>
      rpc.call(fullMethod(service, 'IncrementPackStat'), codecs.DataPackByteMessage, codecs.DataPackByteMessage, request),
  };
}
