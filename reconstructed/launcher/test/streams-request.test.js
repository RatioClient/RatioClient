// Tests for src/streams.ts — the streams transport reconstructed from
// background.js:177-290. All timers/ids are injected; no real clock.
const { test } = require('node:test');
const assert = require('node:assert/strict');
const {
  registerStreamsMessageBroker,
  streamsRequest,
  StreamsEventEmitter,
  SEND_MESSAGE_ERROR_CODES,
  RESPONSE_TIMEOUT,
  SUCCESS_CODE,
} = require('../dist/streams.js');

function fakeLogger() {
  const calls = { info: [], error: [] };
  return {
    calls,
    info: (...a) => calls.info.push(a),
    error: (...a) => calls.error.push(a),
  };
}

/** Deterministic ids + manual timers so tests never race a real clock. */
function makeClock() {
  let idSeq = 0;
  const pending = new Map();
  return {
    uuid: () => `id-${++idSeq}`,
    timers: {
      set(handler, ms) {
        const handle = { handler, ms, fired: false };
        pending.set(pending.size + 1, handle);
        return handle;
      },
      clear(handle) {
        if (handle) handle.fired = true;
      },
      fireAll() {
        for (const handle of pending.values()) {
          if (!handle.fired) {
            handle.fired = true;
            handle.handler();
          }
        }
      },
    },
  };
}

function makeLaunchApp({ failRegistration = null, sendCodes = [0] } = {}) {
  const calls = { setStreamsCallback: [], sendStreamsMessage: [] };
  let sendIndex = 0;
  let onData = null;
  return {
    calls,
    /** Simulates the native core delivering a stream message. */
    deliver(message) {
      onData(JSON.stringify(message));
    },
    launchApp: {
      setStreamsCallback(cb) {
        calls.setStreamsCallback.push(cb);
        onData = cb;
        return failRegistration === null ? Promise.resolve(0) : Promise.resolve(failRegistration);
      },
      sendStreamsMessage(payload) {
        calls.sendStreamsMessage.push(payload);
        const code = sendCodes[Math.min(sendIndex, sendCodes.length - 1)];
        sendIndex += 1;
        return Promise.resolve(code);
      },
    },
  };
}

test('send-streams-request is registered and the callback setter resolves code 0', async () => {
  // background.js:196 handler registration + 198-218 setStreamsCallback.
  const ipc = { handlers: {}, handle(ch, fn) { this.handlers[ch] = fn; } };
  const logger = fakeLogger();
  const { launchApp } = makeLaunchApp();
  const broker = registerStreamsMessageBroker({
    launchApp,
    ipcMain: ipc,
    logger,
    mainWindow: null,
    chatWindow: null,
  });
  assert.ok(ipc.handlers['send-streams-request'], '196: the ipc proxy is registered');
  await new Promise((resolve) => setImmediate(resolve));
  assert.equal(broker.isCallbackHandlerRegistered(), true, 'code 0 flips the flag (211-212)');
  assert.deepEqual(logger.calls.info, [['Registered streams message broker.']]);
});

test('a failed callback registration blocks every request main-side', async () => {
  // background.js:215-217 error path + 227-229 request guard.
  const ipc = { handlers: {}, handle(ch, fn) { this.handlers[ch] = fn; } };
  const logger = fakeLogger();
  const { launchApp } = makeLaunchApp({ failRegistration: -6 });
  const broker = registerStreamsMessageBroker({
    launchApp,
    ipcMain: ipc,
    logger,
    mainWindow: null,
    chatWindow: null,
  });
  assert.equal(broker.isCallbackHandlerRegistered(), false);
  await new Promise((resolve) => setImmediate(resolve));
  assert.deepEqual(logger.calls.error, [
    ['Could not register streams callback. Received response code -6.'],
  ]);
  return streamsRequest({
    launchApp,
    logger,
    service: 's',
    data: 'd',
    events: broker.events,
    isRegistered: broker.isCallbackHandlerRegistered,
  }).then(
    () => assert.fail('should reject'),
    (err) => {
      assert.equal(
        err.message,
        'Could not send stream request as the callback handler was not registered.',
      );
    },
  );
});

test('a request without the launchApp surface rejects with the recovered error', () => {
  // background.js:224-226.
  const logger = fakeLogger();
  return streamsRequest({
    launchApp: null,
    logger,
    service: 's',
    data: 'd',
    events: new StreamsEventEmitter(),
    isRegistered: () => true,
  }).then(
    () => assert.fail('should reject'),
    (err) => {
      assert.equal(err.message, 'Could not send stream request as launchApp was not available.');
    },
  );
});

test('the request envelope is {service, streamsMessageId, data} and a matching reply resolves it', () => {
  // background.js:258-264 envelope + 236-253 response matching.
  const clock = makeClock();
  const logger = fakeLogger();
  const { launchApp, calls } = makeLaunchApp();
  const events = new StreamsEventEmitter();
  const pending = streamsRequest({
    launchApp,
    logger,
    service: 'microsoftAuth',
    data: { method: 'login', payload: 'P' },
    events,
    isRegistered: () => true,
    uuid: clock.uuid,
    timers: clock.timers,
  });

  return Promise.resolve().then(() => {
    const envelope = JSON.parse(calls.sendStreamsMessage[0]);
    assert.deepEqual(
      { service: envelope.service, data: envelope.data, id: typeof envelope.streamsMessageId },
      { service: 'microsoftAuth', data: { method: 'login', payload: 'P' }, id: 'string' },
    );

    // A response carrying a DIFFERENT id must not resolve (241).
    events.emit('receiveMessage', JSON.stringify({ streamsMessageId: 'other-id', service: 'microsoftAuth', data: 'x' }));
    // Malformed JSON is logged and dropped, never rejected (248-252).
    events.emit('receiveMessage', 'not-json');

    events.emit(
      'receiveMessage',
      JSON.stringify({ streamsMessageId: envelope.streamsMessageId, service: 'microsoftAuth', data: 'resp' }),
    );
    return pending.then((response) => {
      assert.deepEqual(response, {
        streamsMessageId: envelope.streamsMessageId,
        service: 'microsoftAuth',
        data: 'resp',
      });
    });
  });
});

test('a request without a matching reply times out after RESPONSE_TIMEOUT', () => {
  // background.js:266-273.
  const clock = makeClock();
  const logger = fakeLogger();
  const { launchApp } = makeLaunchApp();
  const pending = streamsRequest({
    launchApp,
    logger,
    service: 's',
    data: 'd',
    events: new StreamsEventEmitter(),
    isRegistered: () => true,
    uuid: clock.uuid,
    timers: clock.timers,
  });

  return Promise.resolve().then(() => {
    clock.timers.fireAll();
    return pending.then(
      () => assert.fail('should reject'),
      (err) => {
        assert.equal(err.message, 'Stream request timed out.');
        assert.ok(logger.calls.error[0][0].startsWith('Streams request with ID id-1 timed out.'));
      },
    );
  });
});

test('failure codes map through SEND_MESSAGE_ERROR_CODES or UNKNOWN_ERROR', async () => {
  // background.js:279-288.
  const logger = fakeLogger();
  const cases = [
    [-3, 'RATE_LIMITED'],
    [-2, 'NOT_LOGGED_IN'],
    [-99, 'UNKNOWN_ERROR'],
  ];
  for (const [code, name] of cases) {
    const { launchApp } = makeLaunchApp({ sendCodes: [code] });
    await streamsRequest({
      launchApp,
      logger,
      service: 's',
      data: 'd',
      events: new StreamsEventEmitter(),
      isRegistered: () => true,
      uuid: () => 'fixed',
      timers: makeClock().timers,
    }).then(
      () => assert.fail(`code ${code} must reject`),
      (err) => {
        assert.equal(err.message, `Could not send streams request: ${name} (${code})`);
      },
    );
  }
  assert.deepEqual(SEND_MESSAGE_ERROR_CODES['-1'], 'INVALID_ARGUMENTS');
  assert.equal(SUCCESS_CODE, 0);
  assert.equal(RESPONSE_TIMEOUT, 30000);
});

test('awaitResponse=false resolves immediately with the message id', () => {
  // background.js:274-277.
  const clock = makeClock();
  const logger = fakeLogger();
  const { launchApp, calls } = makeLaunchApp();
  return streamsRequest({
    launchApp,
    logger,
    service: 's',
    data: 'd',
    awaitResponse: false,
    events: new StreamsEventEmitter(),
    isRegistered: () => true,
    uuid: clock.uuid,
    timers: clock.timers,
  }).then((result) => {
    assert.deepEqual(result, { success: true, messageId: 'id-1' });
    assert.equal(calls.sendStreamsMessage.length, 1);
  });
});

test('the streams callback fans the raw message out to both windows and the emitter', () => {
  // background.js:198-209: emit on the main-process emitter, then forward
  // verbatim to mainWindow and chatWindow as receive-streams-message.
  const ipc = { handlers: {}, handle() {} };
  const logger = fakeLogger();
  const sent = [];
  const mainWindow = {
    isDestroyed: () => false,
    webContents: { send: (ch, data) => sent.push(['main', ch, data]) },
  };
  const chatWindow = {
    isDestroyed: () => false,
    webContents: { send: (ch, data) => sent.push(['chat', ch, data]) },
  };
  const { launchApp, deliver } = makeLaunchApp();
  const broker = registerStreamsMessageBroker({
    launchApp,
    ipcMain: ipc,
    logger,
    mainWindow,
    chatWindow,
  });
  const emissions = [];
  broker.events.on('receiveMessage', (data) => emissions.push(data));
  deliver({ streamsMessageId: 'x', service: 's', data: 'd' });

  assert.equal(emissions.length, 1, '201: emitted on the main thread');
  assert.deepEqual(sent, [
    ['main', 'receive-streams-message', '{"streamsMessageId":"x","service":"s","data":"d"}'],
    ['chat', 'receive-streams-message', '{"streamsMessageId":"x","service":"s","data":"d"}'],
  ]);
});

test('destroyed windows are skipped by the streams fan-out', () => {
  // background.js:203-208 guards.
  const ipc = { handlers: {}, handle() {} };
  const logger = fakeLogger();
  const sent = [];
  const mainWindow = { isDestroyed: () => true, webContents: { send: () => sent.push('main') } };
  const chatWindow = { isDestroyed: () => false, webContents: { send: () => sent.push('chat') } };
  const { launchApp, deliver } = makeLaunchApp();
  const broker = registerStreamsMessageBroker({
    launchApp,
    ipcMain: ipc,
    logger,
    mainWindow,
    chatWindow,
  });
  deliver({ streamsMessageId: 'x' });
  assert.deepEqual(sent, ['chat']);
});
