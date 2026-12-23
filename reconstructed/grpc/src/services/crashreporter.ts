// Typed wrappers for crashreporter.CrashService, recovered from
// badlion_electron.dll (recovered/proto/crashreporter.proto).
//
// ClientCrashData carries an opaque `bytes message = 1` payload and returns
// an empty message.

import { Codec, makeCodec } from '../codec';
import { ProtoRegistry } from '../loader';
import { fullMethod, RpcCaller } from '../transport/rpc';

export const CRASHREPORTER_SERVICE = 'crashreporter.CrashService';

export interface CrashMessage {
  message?: Uint8Array | null;
}

export interface Empty {
}

export interface CrashreporterCodecs {
  CrashMessage: Codec<CrashMessage>;
  Empty: Codec<Empty>;
}

export function makeCrashreporterCodecs(registry: ProtoRegistry): CrashreporterCodecs {
  return {
    CrashMessage: makeCodec(registry, 'crashreporter.CrashMessage'),
    Empty: makeCodec(registry, 'crashreporter.Empty'),
  };
}

export interface CrashServiceClient {
  clientCrashData(request: CrashMessage): Promise<Empty>;
}

export function createCrashServiceClient(
  rpc: RpcCaller,
  codecs: CrashreporterCodecs,
): CrashServiceClient {
  return {
    clientCrashData: (request) =>
      rpc.call(
        fullMethod(CRASHREPORTER_SERVICE, 'ClientCrashData'),
        codecs.CrashMessage,
        codecs.Empty,
        request,
      ),
  };
}
