// Typed wrappers for auth.Auth, recovered from launcher.node
// (recovered/proto/auth.proto).
//
// Both RPCs carry the ByteMessage pattern: an opaque `bytes message = 1`
// payload encrypted at the application layer by the native modules.

import { Codec, makeCodec } from '../codec';
import { ProtoRegistry } from '../loader';
import { fullMethod, RpcCaller } from '../transport/rpc';

export const AUTH_SERVICE = 'auth.Auth';

export interface AuthByteMessage {
  message?: Uint8Array | null;
}

export interface AuthCodecs {
  AuthByteMessage: Codec<AuthByteMessage>;
}

export function makeAuthCodecs(registry: ProtoRegistry): AuthCodecs {
  return {
    AuthByteMessage: makeCodec(registry, 'auth.AuthByteMessage'),
  };
}

export interface AuthClient {
  verifyEncryptedJWT(request: AuthByteMessage): Promise<AuthByteMessage>;
  getEncryptedPermissions(request: AuthByteMessage): Promise<AuthByteMessage>;
}

export function createAuthClient(rpc: RpcCaller, codecs: AuthCodecs): AuthClient {
  const service = AUTH_SERVICE;
  return {
    verifyEncryptedJWT: (request) =>
      rpc.call(fullMethod(service, 'VerifyEncryptedJWT'), codecs.AuthByteMessage, codecs.AuthByteMessage, request),
    getEncryptedPermissions: (request) =>
      rpc.call(fullMethod(service, 'GetEncryptedPermissions'), codecs.AuthByteMessage, codecs.AuthByteMessage, request),
  };
}
