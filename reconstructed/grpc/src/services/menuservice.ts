// Typed wrappers for menuservice.MenuService, recovered from
// badlion_electron.dll (recovered/proto/menuservice.proto).
//
// FetchMenuOptions takes an empty request and returns the menu options as a
// JSON string, as recovered.

import { Codec, makeCodec } from '../codec';
import { ProtoRegistry } from '../loader';
import { fullMethod, RpcCaller } from '../transport/rpc';

export const MENUSERVICE_SERVICE = 'menuservice.MenuService';

export interface FetchMenuOptionsRequest {
}

export interface FetchMenuOptionsResponse {
  json?: string | null;
}

export interface MenuserviceCodecs {
  FetchMenuOptionsRequest: Codec<FetchMenuOptionsRequest>;
  FetchMenuOptionsResponse: Codec<FetchMenuOptionsResponse>;
}

export function makeMenuserviceCodecs(registry: ProtoRegistry): MenuserviceCodecs {
  return {
    FetchMenuOptionsRequest: makeCodec(registry, 'menuservice.FetchMenuOptionsRequest'),
    FetchMenuOptionsResponse: makeCodec(registry, 'menuservice.FetchMenuOptionsResponse'),
  };
}

export interface MenuServiceClient {
  fetchMenuOptions(request: FetchMenuOptionsRequest): Promise<FetchMenuOptionsResponse>;
}

export function createMenuServiceClient(
  rpc: RpcCaller,
  codecs: MenuserviceCodecs,
): MenuServiceClient {
  return {
    fetchMenuOptions: (request) =>
      rpc.call(
        fullMethod(MENUSERVICE_SERVICE, 'FetchMenuOptions'),
        codecs.FetchMenuOptionsRequest,
        codecs.FetchMenuOptionsResponse,
        request,
      ),
  };
}
