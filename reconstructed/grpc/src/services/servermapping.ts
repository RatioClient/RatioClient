// Typed wrappers for servermapping.ServerMappingService, recovered from
// launcher.node (recovered/proto/servermapping.proto).
//
// Unlike most recovered services, GetServerInfo carries plaintext fields:
// a per-IP lookup returning server_id, server_name and server_icon_url.

import { Codec, makeCodec } from '../codec';
import { ProtoRegistry } from '../loader';
import { fullMethod, RpcCaller } from '../transport/rpc';

export const SERVERMAPPING_SERVICE = 'servermapping.ServerMappingService';

export interface GetServerInfoRequest {
  ip?: string | null;
}

export interface GetServerInfoResponse {
  server_id?: string | null;
  server_name?: string | null;
  server_icon_url?: string | null;
}

export interface ServermappingCodecs {
  GetServerInfoRequest: Codec<GetServerInfoRequest>;
  GetServerInfoResponse: Codec<GetServerInfoResponse>;
}

export function makeServermappingCodecs(registry: ProtoRegistry): ServermappingCodecs {
  return {
    GetServerInfoRequest: makeCodec(registry, 'servermapping.GetServerInfoRequest'),
    GetServerInfoResponse: makeCodec(registry, 'servermapping.GetServerInfoResponse'),
  };
}

export interface ServerMappingServiceClient {
  getServerInfo(request: GetServerInfoRequest): Promise<GetServerInfoResponse>;
}

export function createServerMappingServiceClient(
  rpc: RpcCaller,
  codecs: ServermappingCodecs,
): ServerMappingServiceClient {
  return {
    getServerInfo: (request) =>
      rpc.call(
        fullMethod(SERVERMAPPING_SERVICE, 'GetServerInfo'),
        codecs.GetServerInfoRequest,
        codecs.GetServerInfoResponse,
        request,
      ),
  };
}
