// Typed wrappers for the store services recovered from badlion_electron.dll
// (recovered/proto/store.proto): store.Products and store.Ranks.
//
// Products.GetClient takes a plaintext request (uuid plus store ids) and
// returns the product catalog as a JSON string. Ranks.GetClient carries the
// ByteMessage pattern: an opaque `bytes message = 1` payload.

import { Codec, makeCodec } from '../codec';
import { ProtoRegistry } from '../loader';
import { fullMethod, RpcCaller } from '../transport/rpc';

export const STORE_PRODUCTS_SERVICE = 'store.Products';
export const STORE_RANKS_SERVICE = 'store.Ranks';

export interface ProductsGetReq {
  uuid?: string | null;
  store_id?: number[] | null;
}

export interface ProductsGetClientRes {
  json?: string | null;
}

export interface StoreByteMessage {
  message?: Uint8Array | null;
}

export interface StoreCodecs {
  ProductsGetReq: Codec<ProductsGetReq>;
  ProductsGetClientRes: Codec<ProductsGetClientRes>;
  StoreByteMessage: Codec<StoreByteMessage>;
}

export function makeStoreCodecs(registry: ProtoRegistry): StoreCodecs {
  return {
    ProductsGetReq: makeCodec(registry, 'store.ProductsGetReq'),
    ProductsGetClientRes: makeCodec(registry, 'store.ProductsGetClientRes'),
    StoreByteMessage: makeCodec(registry, 'store.StoreByteMessage'),
  };
}

export interface ProductsClient {
  getClient(request: ProductsGetReq): Promise<ProductsGetClientRes>;
}

export interface RanksClient {
  getClient(request: StoreByteMessage): Promise<StoreByteMessage>;
}

export function createProductsClient(rpc: RpcCaller, codecs: StoreCodecs): ProductsClient {
  return {
    getClient: (request) =>
      rpc.call(
        fullMethod(STORE_PRODUCTS_SERVICE, 'GetClient'),
        codecs.ProductsGetReq,
        codecs.ProductsGetClientRes,
        request,
      ),
  };
}

export function createRanksClient(rpc: RpcCaller, codecs: StoreCodecs): RanksClient {
  return {
    getClient: (request) =>
      rpc.call(
        fullMethod(STORE_RANKS_SERVICE, 'GetClient'),
        codecs.StoreByteMessage,
        codecs.StoreByteMessage,
        request,
      ),
  };
}
