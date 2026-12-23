// Typed wrappers for versionservice.MinecraftPatcherService, recovered from
// launcher.node (recovered/proto/versionservice.proto).
//
// This is the launcher<->backend client update protocol: versioned requests
// (int32 version) plus FileHashUpdate integrity data. Most payloads follow
// the ByteMessage pattern: an opaque `bytes message` field encrypted at the
// application layer by the native modules.

import { Codec, makeCodec } from '../codec';
import { ProtoRegistry } from '../loader';
import { fullMethod, RpcCaller } from '../transport/rpc';

export const VERSIONSERVICE_SERVICE = 'versionservice.MinecraftPatcherService';

export interface CheckForUpdateRequest {
  message?: Uint8Array | null;
}

export interface CheckForUpdateResponse {
  message?: Uint8Array | null;
}

export interface FileHashInfoRequest {
  message?: Uint8Array | null;
}

export interface FileHashInfoResponse {
  message?: Uint8Array | null;
}

export interface GetMinecraftClientVersionsRequest {
  version?: number | null;
  message?: Uint8Array | null;
}

export interface UpdateRequest {
  version?: number | null;
  message?: Uint8Array | null;
}

export interface UpdateResponse {
  version?: number | null;
  message?: Uint8Array | null;
}

export interface AnalyticsRequest {
  version?: number | null;
  message?: Uint8Array | null;
}

export interface AnalyticsResponse {
  version?: number | null;
  message?: Uint8Array | null;
}

export interface VersionserviceCodecs {
  CheckForUpdateRequest: Codec<CheckForUpdateRequest>;
  CheckForUpdateResponse: Codec<CheckForUpdateResponse>;
  FileHashInfoRequest: Codec<FileHashInfoRequest>;
  FileHashInfoResponse: Codec<FileHashInfoResponse>;
  GetMinecraftClientVersionsRequest: Codec<GetMinecraftClientVersionsRequest>;
  UpdateRequest: Codec<UpdateRequest>;
  UpdateResponse: Codec<UpdateResponse>;
  AnalyticsRequest: Codec<AnalyticsRequest>;
  AnalyticsResponse: Codec<AnalyticsResponse>;
}

export function makeVersionserviceCodecs(registry: ProtoRegistry): VersionserviceCodecs {
  return {
    CheckForUpdateRequest: makeCodec(registry, 'versionservice.CheckForUpdateRequest'),
    CheckForUpdateResponse: makeCodec(registry, 'versionservice.CheckForUpdateResponse'),
    FileHashInfoRequest: makeCodec(registry, 'versionservice.FileHashInfoRequest'),
    FileHashInfoResponse: makeCodec(registry, 'versionservice.FileHashInfoResponse'),
    GetMinecraftClientVersionsRequest: makeCodec(
      registry,
      'versionservice.GetMinecraftClientVersionsRequest',
    ),
    UpdateRequest: makeCodec(registry, 'versionservice.UpdateRequest'),
    UpdateResponse: makeCodec(registry, 'versionservice.UpdateResponse'),
    AnalyticsRequest: makeCodec(registry, 'versionservice.AnalyticsRequest'),
    AnalyticsResponse: makeCodec(registry, 'versionservice.AnalyticsResponse'),
  };
}

export interface MinecraftPatcherServiceClient {
  checkForUpdate(request: CheckForUpdateRequest): Promise<CheckForUpdateResponse>;
  checkForJarAssetsUpdate(request: CheckForUpdateRequest): Promise<CheckForUpdateResponse>;
  checkForBundleUpdate(request: CheckForUpdateRequest): Promise<CheckForUpdateResponse>;
  checkForBundleUpdateV4(request: CheckForUpdateRequest): Promise<CheckForUpdateResponse>;
  checkForBulkBundleUpdateV4(request: CheckForUpdateRequest): Promise<CheckForUpdateResponse>;
  checkForLauncherUpdate(request: CheckForUpdateRequest): Promise<CheckForUpdateResponse>;
  fileHashUpdate(request: FileHashInfoRequest): Promise<FileHashInfoResponse>;
  getMinecraftClientVersions(
    request: GetMinecraftClientVersionsRequest,
  ): Promise<CheckForUpdateResponse>;
  getUpdates(request: UpdateRequest): Promise<UpdateResponse>;
  analytics(request: AnalyticsRequest): Promise<AnalyticsResponse>;
}

export function createMinecraftPatcherServiceClient(
  rpc: RpcCaller,
  codecs: VersionserviceCodecs,
): MinecraftPatcherServiceClient {
  const service = VERSIONSERVICE_SERVICE;
  return {
    checkForUpdate: (request) =>
      rpc.call(fullMethod(service, 'CheckForUpdate'), codecs.CheckForUpdateRequest, codecs.CheckForUpdateResponse, request),
    checkForJarAssetsUpdate: (request) =>
      rpc.call(fullMethod(service, 'CheckForJarAssetsUpdate'), codecs.CheckForUpdateRequest, codecs.CheckForUpdateResponse, request),
    checkForBundleUpdate: (request) =>
      rpc.call(fullMethod(service, 'CheckForBundleUpdate'), codecs.CheckForUpdateRequest, codecs.CheckForUpdateResponse, request),
    checkForBundleUpdateV4: (request) =>
      rpc.call(fullMethod(service, 'CheckForBundleUpdateV4'), codecs.CheckForUpdateRequest, codecs.CheckForUpdateResponse, request),
    checkForBulkBundleUpdateV4: (request) =>
      rpc.call(fullMethod(service, 'CheckForBulkBundleUpdateV4'), codecs.CheckForUpdateRequest, codecs.CheckForUpdateResponse, request),
    checkForLauncherUpdate: (request) =>
      rpc.call(fullMethod(service, 'CheckForLauncherUpdate'), codecs.CheckForUpdateRequest, codecs.CheckForUpdateResponse, request),
    fileHashUpdate: (request) =>
      rpc.call(fullMethod(service, 'FileHashUpdate'), codecs.FileHashInfoRequest, codecs.FileHashInfoResponse, request),
    getMinecraftClientVersions: (request) =>
      rpc.call(fullMethod(service, 'GetMinecraftClientVersions'), codecs.GetMinecraftClientVersionsRequest, codecs.CheckForUpdateResponse, request),
    getUpdates: (request) =>
      rpc.call(fullMethod(service, 'GetUpdates'), codecs.UpdateRequest, codecs.UpdateResponse, request),
    analytics: (request) =>
      rpc.call(fullMethod(service, 'Analytics'), codecs.AnalyticsRequest, codecs.AnalyticsResponse, request),
  };
}
