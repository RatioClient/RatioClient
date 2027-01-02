#!/usr/bin/env python3
"""Produce the compat-library behavior spec for every Wrapper JNI function.

Scans each decompiled JNI function in order; tracks pending string-setter and
XOR-helper calls; decodes the default string materialized at each NewStringUTF
default return. Emits native_spec.json in this directory:
  functions{name: {addr, defaults(path->string), logs, returns_string}}

The input is the Ghidra decompilation export of the recorded Windows
badlion_electron.dll (analysis evidence from the PCRUN reference dump). That
export was lost with the sandbox recycle; this script is kept for provenance
and cannot be rerun without regenerating the export. native_spec.json (the
generated spec this build consumes) is committed and authoritative.
"""
import json
import re

import os
DECOMP = os.environ.get('BLC_DECOMP_EXPORT',
    '/home/z/my-project/pcrun/dump/ghidra/exports/badlion_electron/decomp.c')
src = open(DECOMP, encoding='utf-8', errors='replace').read()

marks = [(m.start(), m.group(1), int(m.group(2), 16))
         for m in re.finditer(r'/\* ==== (\S+) @ ([0-9a-f]+) ==== \*/', src)]
marks.append((len(src), None, None))
funcs = {}
order = []
for i in range(len(marks) - 1):
    start, name, addr = marks[i]
    funcs[name] = (addr, src[start:marks[i + 1][0]])
    order.append(name)


def const_words(text):
    return [int(x, 16) for x in re.findall(r'FUN_1800efe40\((0x[0-9a-f]+)\)', text)]


def decode(words):
    b = b''.join(w.to_bytes(8, 'little') for w in words)
    return b.split(b'\x00')[0].decode('latin1')


XOR = {}
for n in ('FUN_1800f1860', 'FUN_1800f13f0'):
    XOR[n] = const_words(funcs[n][1])

# Setter-shaped helpers with their word sets (assignments == const count,
# and the function is small enough to be a pure constructor).
setters = {}
for name in order:
    if not name.startswith('FUN_'):
        continue
    addr, b = funcs[name]
    if len(b) > 800:
        continue
    assigns = re.findall(r'(?:\*param_1|param_1\[\d\])\s*=', b)
    ws = const_words(b)
    if len(assigns) in (2, 4) and len(ws) == len(assigns):
        setters[name] = ws

NEWSTR = 'FUN_1800fbb20'   # JNIEnv vtable 0x538 = NewStringUTF
JNI_FUNCS = [n for n in order if n.startswith('Java_net_badlion_client_Wrapper_')]

spec = {}
for f in JNI_FUNCS:
    addr, b = funcs[f]
    # Strip the security-cookie warning noise; keep statement order.
    events = []
    pending_setter = None
    pending_xor = None
    defaults = []
    for line in b.splitlines():
        m = re.search(r'((?:thunk_)?FUN_180[0-9a-f]{6})\(', line)
        call = m.group(1).replace('thunk_', '') if m else None
        if call in XOR:
            pending_xor = call
        elif call in setters:
            pending_setter = call
            pending_xor = None
        elif call == NEWSTR:
            if pending_setter:
                sw = setters[pending_setter]
                xw = XOR.get(pending_xor) if pending_xor else None
                if xw and len(xw) == len(sw):
                    defaults.append(decode([sw[i] ^ xw[i] for i in range(len(sw))]))
                else:
                    defaults.append(decode(sw))
            pending_setter = None
            pending_xor = None
        if call:
            events.append(call)
    logs = list(dict.fromkeys(re.findall(r'"(\[[A-Za-z]+\][^"]*)"', b)))
    has_gate = 'Not unlocked' in ' '.join(logs)
    spec[f.replace('Java_net_badlion_client_Wrapper_', '')] = {
        'addr': hex(addr),
        'defaults': defaults,
        'logs': logs,
        'gated': has_gate,
        'newstr_count': len(re.findall(NEWSTR + r'\(', b)),
    }

json.dump(spec, open('/home/z/my-project/scripts/native_spec.json', 'w'), indent=1)

# Print a readable table.
for name in sorted(spec):
    s = spec[name]
    print(f"{name:38s} gate={int(s['gated'])} defaults={[d for d in s['defaults']] or s['defaults']} logs={s['logs'][:4]}")
