// Binding between typed codecs and a Channel.

import { Codec } from '../codec';
import { Channel } from './channel';

export interface RpcCaller {
  call<Req, Res>(
    path: string,
    requestCodec: Codec<Req>,
    responseCodec: Codec<Res>,
    request: Req,
  ): Promise<Res>;
}

/** Binds typed codecs to a Channel. */
export function createRpcCaller(channel: Channel): RpcCaller {
  return {
    async call<Req, Res>(
      path: string,
      requestCodec: Codec<Req>,
      responseCodec: Codec<Res>,
      request: Req,
    ): Promise<Res> {
      const response = await channel.send({
        path,
        payload: requestCodec.encode(request),
      });
      return responseCodec.decode(response.payload);
    },
  };
}

/** Builds the "/package.Service/Method" path for a recovered RPC. */
export function fullMethod(service: string, method: string): string {
  return `/${service}/${method}`;
}
