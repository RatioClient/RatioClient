// Typed wrappers for modprofileservice.ModProfilesService, recovered from
// badlion_electron.dll (recovered/proto/modprofiles.proto).
//
// All RPCs carry the ByteMessage pattern: an opaque `bytes message = 1`
// payload encrypted at the application layer by the native modules.

import { Codec, makeCodec } from '../codec';
import { ProtoRegistry } from '../loader';
import { fullMethod, RpcCaller } from '../transport/rpc';

export const MODPROFILES_SERVICE = 'modprofileservice.ModProfilesService';

export interface ModProfileRequest {
  message?: Uint8Array | null;
}

export interface ModProfileResponse {
  message?: Uint8Array | null;
}

export interface ModprofilesCodecs {
  ModProfileRequest: Codec<ModProfileRequest>;
  ModProfileResponse: Codec<ModProfileResponse>;
}

export function makeModprofilesCodecs(registry: ProtoRegistry): ModprofilesCodecs {
  return {
    ModProfileRequest: makeCodec(registry, 'modprofileservice.ModProfileRequest'),
    ModProfileResponse: makeCodec(registry, 'modprofileservice.ModProfileResponse'),
  };
}

export interface ModProfilesServiceClient {
  createOrUpdateModProfile(request: ModProfileRequest): Promise<ModProfileResponse>;
  getModProfiles(request: ModProfileRequest): Promise<ModProfileResponse>;
  browseModProfiles(request: ModProfileRequest): Promise<ModProfileResponse>;
  trackModProfileDownload(request: ModProfileRequest): Promise<ModProfileResponse>;
}

export function createModProfilesServiceClient(
  rpc: RpcCaller,
  codecs: ModprofilesCodecs,
): ModProfilesServiceClient {
  const service = MODPROFILES_SERVICE;
  return {
    createOrUpdateModProfile: (request) =>
      rpc.call(fullMethod(service, 'CreateOrUpdateModProfile'), codecs.ModProfileRequest, codecs.ModProfileResponse, request),
    getModProfiles: (request) =>
      rpc.call(fullMethod(service, 'GetModProfiles'), codecs.ModProfileRequest, codecs.ModProfileResponse, request),
    browseModProfiles: (request) =>
      rpc.call(fullMethod(service, 'BrowseModProfiles'), codecs.ModProfileRequest, codecs.ModProfileResponse, request),
    trackModProfileDownload: (request) =>
      rpc.call(fullMethod(service, 'TrackModProfileDownload'), codecs.ModProfileRequest, codecs.ModProfileResponse, request),
  };
}
