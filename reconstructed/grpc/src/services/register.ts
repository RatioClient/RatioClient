// Typed wrappers for registering.Register, recovered from launcher.node
// (recovered/proto/register.proto).
//
// Register carries the ByteMessage pattern: an opaque `bytes message = 1`
// payload encrypted at the application layer by the native modules.

import { Codec, makeCodec } from '../codec';
import { ProtoRegistry } from '../loader';
import { fullMethod, RpcCaller } from '../transport/rpc';

export const REGISTER_SERVICE = 'registering.Register';

export interface RegisterRequest {
  message?: Uint8Array | null;
}

export interface RegisterResponse {
  message?: Uint8Array | null;
}

export interface RegisteringCodecs {
  RegisterRequest: Codec<RegisterRequest>;
  RegisterResponse: Codec<RegisterResponse>;
}

export function makeRegisteringCodecs(registry: ProtoRegistry): RegisteringCodecs {
  return {
    RegisterRequest: makeCodec(registry, 'registering.RegisterRequest'),
    RegisterResponse: makeCodec(registry, 'registering.RegisterResponse'),
  };
}

export interface RegisterClient {
  register(request: RegisterRequest): Promise<RegisterResponse>;
}

export function createRegisterClient(rpc: RpcCaller, codecs: RegisteringCodecs): RegisterClient {
  return {
    register: (request) =>
      rpc.call(
        fullMethod(REGISTER_SERVICE, 'Register'),
        codecs.RegisterRequest,
        codecs.RegisterResponse,
        request,
      ),
  };
}
