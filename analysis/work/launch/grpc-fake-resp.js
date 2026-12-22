const http2 = require('http2');
const fs = require('fs');
const LOG = process.env.FAKE_LOG || 'D:/Projects/WingClient/analysis/work/launch/grpc-fake.log';
const RESP = process.env.FAKE_JSON || '{}';
function log(...a) { fs.appendFileSync(LOG, a.map(x => typeof x === 'string' ? x : JSON.stringify(x)).join(' ') + '\n'); }
function protoBytes(field, buf) {
  const parts = [];
  parts.push(Buffer.from([(field << 3) | 2]));
  let len = buf.length;
  // varint
  const v = [];
  while (len > 0x7f) { v.push((len & 0x7f) | 0x80); len >>>= 7; }
  v.push(len);
  parts.push(Buffer.from(v));
  parts.push(buf);
  return Buffer.concat(parts);
}
function grpcFrame(msg) {
  const hdr = Buffer.alloc(5);
  hdr.writeUInt32BE(msg.length, 1);
  return Buffer.concat([hdr, msg]);
}
log('=== start', new Date().toISOString(), 'RESP', RESP.slice(0, 120));
const server = http2.createServer();
server.on('session', (session) => {
  log('session', session.socket.remoteAddress + ':' + session.socket.remotePort);
  session.on('error', (e) => log('session error', String(e)));
});
server.on('stream', (stream, headers) => {
  const path = headers[':path'];
  log('STREAM', path);
  const chunks = [];
  stream.on('data', (c) => { chunks.push(c); });
  stream.on('end', () => {
    const data = Buffer.concat(chunks);
    log('REQ', data.toString('hex'));
    const msg = protoBytes(1, Buffer.from(RESP, 'utf8'));
    const frame = grpcFrame(msg);
    log('RESP_HEX', frame.toString('hex'));
    stream.respond({ ':status': 200, 'content-type': 'application/grpc', 'grpc-encoding': 'identity' }, { waitForTrailers: true });
    stream.on('wantTrailers', () => {
      try { stream.sendTrailers({ 'grpc-status': '0', 'grpc-message': '' }); } catch (e) { log('trailers err', String(e)); }
    });
    stream.on('close', () => log('STREAM_CLOSE', path, 'rst', stream.rstCode));
    stream.end(frame);
  });
  stream.on('error', (e) => log('stream error', String(e)));
});
server.on('error', (e) => log('server error', String(e)));
server.listen(Number(process.env.FAKE_PORT || 50051), '127.0.0.1', () => log('listening'));
