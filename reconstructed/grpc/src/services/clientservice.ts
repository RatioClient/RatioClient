// Typed wrappers for clientservice.ClientService, recovered from
// launcher.node (recovered/proto/clientservice.proto).
//
// Byte-message RPCs carry an opaque `bytes message = 1` payload encrypted at
// the application layer by the native modules. ClientPlayerStat returns an
// empty message.

import { Codec, makeCodec } from '../codec';
import { ProtoRegistry } from '../loader';
import { fullMethod, RpcCaller } from '../transport/rpc';

export const CLIENTSERVICE_SERVICE = 'clientservice.ClientService';

export interface ClientPlayerStatus {
  message?: Uint8Array | null;
}

export interface Empty {
}

export interface ClientServiceByteMessage {
  message?: Uint8Array | null;
}

export interface ClientserviceCodecs {
  ClientPlayerStatus: Codec<ClientPlayerStatus>;
  Empty: Codec<Empty>;
  ClientServiceByteMessage: Codec<ClientServiceByteMessage>;
}

export function makeClientserviceCodecs(registry: ProtoRegistry): ClientserviceCodecs {
  return {
    ClientPlayerStatus: makeCodec(registry, 'clientservice.ClientPlayerStatus'),
    Empty: makeCodec(registry, 'clientservice.Empty'),
    ClientServiceByteMessage: makeCodec(registry, 'clientservice.ClientServiceByteMessage'),
  };
}

export interface ClientServiceClient {
  clientPlayerStat(request: ClientPlayerStatus): Promise<Empty>;
  getPermsForUser(request: ClientServiceByteMessage): Promise<ClientServiceByteMessage>;
  getBacServerList(request: ClientServiceByteMessage): Promise<ClientServiceByteMessage>;
  verifyEncrypted(request: ClientServiceByteMessage): Promise<ClientServiceByteMessage>;
}

export function createClientServiceClient(
  rpc: RpcCaller,
  codecs: ClientserviceCodecs,
): ClientServiceClient {
  const service = CLIENTSERVICE_SERVICE;
  return {
    clientPlayerStat: (request) =>
      rpc.call(fullMethod(service, 'ClientPlayerStat'), codecs.ClientPlayerStatus, codecs.Empty, request),
    getPermsForUser: (request) =>
      rpc.call(fullMethod(service, 'GetPermsForUser'), codecs.ClientServiceByteMessage, codecs.ClientServiceByteMessage, request),
    getBacServerList: (request) =>
      rpc.call(fullMethod(service, 'GetBacServerList'), codecs.ClientServiceByteMessage, codecs.ClientServiceByteMessage, request),
    verifyEncrypted: (request) =>
      rpc.call(fullMethod(service, 'VerifyEncrypted'), codecs.ClientServiceByteMessage, codecs.ClientServiceByteMessage, request),
  };
}
