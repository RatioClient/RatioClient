import collections
import json
import os
import re
import zipfile

ROOT = r'D:\Projects\WingClient'
DEC = os.path.join(ROOT, r'analysis\out\decompiled\client-1.8.9')
DAT = os.path.join(DEC, 'dat-src')
BIN = os.path.join(DEC, 'bin-src')
CFR = os.path.join(ROOT, r'analysis\out\cfr-fallback-combined')

z = zipfile.ZipFile(os.path.join(ROOT, r'analysis\out\client\BLClient-1.8.9.decrypted.zip'))
zb = zipfile.ZipFile(os.path.join(ROOT, r'analysis\out\client\BLClient-1.8.9-bin.decrypted.zip'))
all_names = set(n[:-6] for zp in (z, zb) for n in zp.namelist() if n.endswith('.class'))
default_names = {n for n in all_names if '/' not in n}
print('default names', len(default_names))

imp_re = re.compile(r'^\s*import\s+(static\s+)?([\w$]+(?:\.[\w$]+)*)(\s*\.\s*\*)?\s*;', re.M)

files = []
for label, root in (('dat', DAT), ('bin', BIN)):
    m = json.load(open(os.path.join(root, '_manifest.json'), encoding='utf-8'))
    for it in m:
        if it['entry'].endswith('.java'):
            files.append((label, it['entry'], os.path.join(root, it['extracted'])))
for dp, dn, fn in os.walk(CFR):
    for f in fn:
        if f.endswith('.java'):
            files.append(('cfr', os.path.relpath(os.path.join(dp, f), CFR), os.path.join(dp, f)))

counts = collections.Counter()
samples = collections.defaultdict(list)
rewrites = collections.Counter()
for label, entry, path in files:
    try:
        t = open(path, encoding='utf-8', errors='replace').read()
    except OSError:
        continue
    for m in imp_re.finditer(t):
        static, name, star = m.group(1), m.group(2), m.group(3)
        segs = name.split('.')
        first = segs[0]
        if first not in default_names:
            continue
        nested = first + ''.join('$' + s for s in segs[1:])
        is_nested_class = nested in all_names
        # also if name itself is a default class (simple)
        is_default_class = name in default_names
        key = (bool(static), bool(star), is_nested_class, is_default_class, len(segs))
        counts[key] += 1
        if len(samples[key]) < 8:
            samples[key].append((entry, m.group(0).strip()))
        if is_nested_class or is_default_class:
            rewrites[name] += 1
        else:
            pass

print('imports whose first segment is a default-package class name')
for k, c in counts.most_common():
    print('%5d %s' % (c, k))
    for s in samples[k][:4]:
        print('       ', s)
print('\nrewritable imports', len(rewrites))
for n, c in rewrites.most_common(30):
    print(c, n)
