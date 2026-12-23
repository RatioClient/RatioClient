import json
import os
import re
import struct
import zipfile

ROOT = r'D:\Projects\WingClient'
DEC = os.path.join(ROOT, r'analysis\out\decompiled\client-1.8.9')
DAT = os.path.join(DEC, 'dat-src')
BIN = os.path.join(DEC, 'bin-src')

for name in ('net/badlion/a/aO', 'net/badlion/a/cy'):
    pkg, base = name.rsplit('/', 1)
    for label, root, man in (('dat', DAT, os.path.join(DAT, '_manifest.json')), ('bin', BIN, os.path.join(BIN, '_manifest.json'))):
        m = json.load(open(man, encoding='utf-8'))
        hits = [it for it in m if it['entry'][:-5] == name]
        if hits:
            it = hits[0]
            p = os.path.join(root, it['extracted'])
            text = open(p, encoding='utf-8', errors='replace').read()
            print('===', label, name, it['extracted'], 'len', len(text))
            for i, l in enumerate(text.splitlines(), 1):
                if re.search(r'\b(ek|cq)\b', l):
                    print('%5d %s' % (i, l))

# Print class refs for the two classes from bytecode
z = zipfile.ZipFile(os.path.join(ROOT, r'analysis\out\client\BLClient-1.8.9.decrypted.zip'))
zb = zipfile.ZipFile(os.path.join(ROOT, r'analysis\out\client\BLClient-1.8.9-bin.decrypted.zip'))


def refs_from_bytes(b):
    if b[:4] != b'\xca\xfe\xba\xbe':
        return set()
    cnt = struct.unpack_from('>H', b, 8)[0]
    i = 1
    o = 10
    cp = [None] * cnt
    utf = {}
    while i < cnt:
        t = b[o]
        o += 1
        if t == 1:
            l = struct.unpack_from('>H', b, o)[0]
            s = b[o + 2:o + 2 + l].decode('utf-8', 'replace')
            cp[i] = (t, s)
            utf[i] = s
            o += 2 + l
        elif t in (7, 8, 16, 19, 20):
            cp[i] = (t, struct.unpack_from('>H', b, o)[0])
            o += 2
        elif t == 15:
            cp[i] = (t, b[o], struct.unpack_from('>H', b, o + 1)[0])
            o += 3
        elif t in (3, 4, 9, 10, 11, 12, 17, 18):
            cp[i] = (t, struct.unpack_from('>I', b, o)[0])
            o += 4
        elif t in (5, 6):
            cp[i] = (t, struct.unpack_from('>Q', b, o)[0])
            o += 8
            i += 1
        else:
            break
        i += 1
    out = set()
    for x in cp:
        if x and x[0] == 7:
            s = utf.get(x[1], '')
            out.add(s)
    return out


for name in ('net/badlion/a/aO', 'net/badlion/a/cy'):
    for zz in (z, zb):
        try:
            b = zz.read(name + '.class')
        except KeyError:
            continue
        refs = refs_from_bytes(b)
        print('=== refs', name)
        for r in sorted(refs):
            if r in ('ek', 'cq', 'net/badlion/a/ek', 'net/badlion/a/cq'):
                print('   ', r)
