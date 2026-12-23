const http2 = require('http2');
const fs = require('fs');
const LOG = 'D:/Projects/WingClient/analysis/work/launch/grpc-fake.log';
function log(...a) { fs.appendFileSync(LOG, a.map(x => typeof x === 'string' ? x : JSON.stringify(x)).join(' ') + '\n'); }
log('=== start', new Date().toISOString());
const server = http2.createServer();
server.on('session', (session) => {
  log('session', session.socket.remoteAddress + ':' + session.socket.remotePort);
  session.on('error', (e) => log('session error', String(e)));
});
server.on('stream', (stream, headers) => {
  const path = headers[':path'];
  log('STREAM', path, 'headers', headers);
  const chunks = [];
  stream.on('data', (c) => { chunks.push(c); log('DATA', c.length, c.toString('hex')); });
  stream.on('end', () => {
    log('END', path);
    const empty = Buffer.from([0, 0, 0, 0, 0]);
    stream.respond({ ':status': 200, 'content-type': 'application/grpc', 'grpc-encoding': 'identity' }, { waitForTrailers: true });
    stream.on('wantTrailers', () => {
      log('WANT_TRAILERS', path);
      try { stream.sendTrailers({ 'grpc-status': '0', 'grpc-message': '' }); log('SENT_TRAILERS'); } catch (e) { log('trailers err', String(e)); }
    });
    stream.on('close', () => log('STREAM_CLOSE', path, 'rst', stream.rstCode));
    stream.end(empty);
    log('RESPONDED', path);
  });
  stream.on('error', (e) => log('stream error', String(e)));
});
server.on('error', (e) => log('server error', String(e)));
server.listen(50051, '127.0.0.1', () => log('listening 50051'));
