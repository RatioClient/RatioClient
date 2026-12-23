// Typed wrappers for clientcommunicatorstream.CommunicatorService, recovered
// from badlion_js.dll (recovered/proto/clientcommunicatorstream.proto).
//
// Both RPCs carry an opaque `bytes command = 1` payload; the command framing
// inside is handled by the native modules.

import { Codec, makeCodec } from '../codec';
import { ProtoRegistry } from '../loader';
import { fullMethod, RpcCaller } from '../transport/rpc';

export const COMMUNICATOR_SERVICE = 'clientcommunicatorstream.CommunicatorService';

export interface CommunicationRequest {
  command?: Uint8Array | null;
}

export interface CommunicationResponse {
  command?: Uint8Array | null;
}

export interface ClientcommunicatorstreamCodecs {
  CommunicationRequest: Codec<CommunicationRequest>;
  CommunicationResponse: Codec<CommunicationResponse>;
}

export function makeClientcommunicatorstreamCodecs(
  registry: ProtoRegistry,
): ClientcommunicatorstreamCodecs {
  return {
    CommunicationRequest: makeCodec(registry, 'clientcommunicatorstream.CommunicationRequest'),
    CommunicationResponse: makeCodec(registry, 'clientcommunicatorstream.CommunicationResponse'),
  };
}

export interface CommunicatorServiceClient {
  communicate(request: CommunicationRequest): Promise<CommunicationResponse>;
  singleCall(request: CommunicationRequest): Promise<CommunicationResponse>;
}

export function createCommunicatorServiceClient(
  rpc: RpcCaller,
  codecs: ClientcommunicatorstreamCodecs,
): CommunicatorServiceClient {
  const service = COMMUNICATOR_SERVICE;
  return {
    communicate: (request) =>
      rpc.call(fullMethod(service, 'Communicate'), codecs.CommunicationRequest, codecs.CommunicationResponse, request),
    singleCall: (request) =>
      rpc.call(fullMethod(service, 'SingleCall'), codecs.CommunicationRequest, codecs.CommunicationResponse, request),
  };
}
