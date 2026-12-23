// Ambient declaration for express-asset-file-cache-middleware@1.3.0 — the
// package ships plain JavaScript without types. Only the surface the asset
// cache route uses is declared; the test suite exercises the exported
// helpers (makeAssetCachePath, encodeAssetCacheName, touch,
// findLeastRecentlyUsed, evictLeastRecentlyUsed) directly from JS.

declare module 'express-asset-file-cache-middleware' {
  interface FileCacheOptions {
    cacheDir?: string;
    maxSize?: number;
    logger?: { info(message: string): void; error(message: unknown): void };
  }

  function fileCacheMiddleware(
    options?: FileCacheOptions,
  ): (
    req: import('express').Request,
    res: import('express').Response,
    next: import('express').NextFunction,
  ) => Promise<void>;

  export = fileCacheMiddleware;
}
