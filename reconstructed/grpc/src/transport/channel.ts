// Transport-agnostic request channel for the recovered gRPC services.
//
// In the original application the network stack lives inside the native
// modules (launcher.node / badlion_electron.dll / badlion_js.dll). Endpoint
// reconnaissance is a separate lane, so this interface only models the
// message boundary: a fully qualified method path, an encoded request
// payload and an encoded response payload. No hosts or endpoints are
// defined here.

export interface ChannelRequest {
  /** gRPC method path in the "/package.Service/Method" form. */
  path: string;
  /** Encoded request message bytes. */
  payload: Uint8Array;
}

export interface ChannelResponse {
  /** Encoded response message bytes. */
  payload: Uint8Array;
}

/**
 * Message transport used by the typed service clients. connect() must be
 * awaited before send(), close() releases the transport. Implementations
 * report failures by rejecting send().
 */
export interface Channel {
  connect(): Promise<void>;
  send(request: ChannelRequest): Promise<ChannelResponse>;
  close(): Promise<void>;
}
