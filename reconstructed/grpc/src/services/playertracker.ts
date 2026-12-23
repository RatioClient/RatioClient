// Typed wrappers for playertracker.PlayerTracker, recovered from
// badlion_electron.dll (recovered/proto/playertracker.proto).
//
// Track carries the ByteMessage pattern: an opaque `bytes message = 1`
// payload encrypted at the application layer by the native modules.

import { Codec, makeCodec } from '../codec';
import { ProtoRegistry } from '../loader';
import { fullMethod, RpcCaller } from '../transport/rpc';

export const PLAYERTRACKER_SERVICE = 'playertracker.PlayerTracker';

export interface TrackerByteMessage {
  message?: Uint8Array | null;
}

export interface PlayertrackerCodecs {
  TrackerByteMessage: Codec<TrackerByteMessage>;
}

export function makePlayertrackerCodecs(registry: ProtoRegistry): PlayertrackerCodecs {
  return {
    TrackerByteMessage: makeCodec(registry, 'playertracker.TrackerByteMessage'),
  };
}

export interface PlayerTrackerClient {
  track(request: TrackerByteMessage): Promise<TrackerByteMessage>;
}

export function createPlayerTrackerClient(
  rpc: RpcCaller,
  codecs: PlayertrackerCodecs,
): PlayerTrackerClient {
  return {
    track: (request) =>
      rpc.call(
        fullMethod(PLAYERTRACKER_SERVICE, 'Track'),
        codecs.TrackerByteMessage,
        codecs.TrackerByteMessage,
        request,
      ),
  };
}
