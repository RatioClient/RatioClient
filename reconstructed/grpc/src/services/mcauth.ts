// Typed wrappers for mcauth.MinecraftAuth, recovered from launcher.node
// (recovered/proto/mcauth.proto).
//
// Both RPCs carry the ByteMessage pattern: an opaque `bytes message = 1`
// payload encrypted at the application layer by the native modules.

import { Codec, makeCodec } from '../codec';
import { ProtoRegistry } from '../loader';
import { fullMethod, RpcCaller } from '../transport/rpc';

export const MCAUTH_SERVICE = 'mcauth.MinecraftAuth';

export interface AuthRequest {
  message?: Uint8Array | null;
}

export interface AuthResponse {
  message?: Uint8Array | null;
}

export interface McauthCodecs {
  AuthRequest: Codec<AuthRequest>;
  AuthResponse: Codec<AuthResponse>;
}

export function makeMcauthCodecs(registry: ProtoRegistry): McauthCodecs {
  return {
    AuthRequest: makeCodec(registry, 'mcauth.AuthRequest'),
    AuthResponse: makeCodec(registry, 'mcauth.AuthResponse'),
  };
}

export interface MinecraftAuthClient {
  start(request: AuthRequest): Promise<AuthResponse>;
  auth(request: AuthRequest): Promise<AuthResponse>;
}

export function createMinecraftAuthClient(
  rpc: RpcCaller,
  codecs: McauthCodecs,
): MinecraftAuthClient {
  const service = MCAUTH_SERVICE;
  return {
    start: (request) =>
      rpc.call(fullMethod(service, 'Start'), codecs.AuthRequest, codecs.AuthResponse, request),
    auth: (request) =>
      rpc.call(fullMethod(service, 'Auth'), codecs.AuthRequest, codecs.AuthResponse, request),
  };
}
