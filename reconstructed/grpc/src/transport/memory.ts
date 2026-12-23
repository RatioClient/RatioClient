// In-process Channel implementation for tests.
//
// Handlers are registered per full method path; no network is involved and
// no endpoints are modeled. Useful to exercise the typed codecs and client
// plumbing end to end without the native transport.

import { Channel, ChannelRequest, ChannelResponse } from './channel';

export type InMemoryHandler = (
  request: ChannelRequest,
) => ChannelResponse | Promise<ChannelResponse>;

export class InMemoryChannel implements Channel {
  private handlers: Map<string, InMemoryHandler>;
  private connected = false;

  constructor(handlers: Record<string, InMemoryHandler>) {
    this.handlers = new Map(Object.entries(handlers));
  }

  async connect(): Promise<void> {
    this.connected = true;
  }

  async send(request: ChannelRequest): Promise<ChannelResponse> {
    if (!this.connected) {
      throw new Error('channel is not connected');
    }
    const handler = this.handlers.get(request.path);
    if (!handler) {
      throw new Error(`no in-memory handler registered for ${request.path}`);
    }
    return await handler(request);
  }

  async close(): Promise<void> {
    this.connected = false;
  }
}
