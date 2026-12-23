import json
import os
import re

ROOT = r'D:\Projects\WingClient'
DEC = os.path.join(ROOT, r'analysis\out\decompiled\client-1.8.9')

for label, root in (('dat', os.path.join(DEC, 'dat-src')), ('bin', os.path.join(DEC, 'bin-src')), ('cfr', os.path.join(ROOT, r'analysis\out\cfr-fallback-combined'))):
    manifest = json.load(open(os.path.join(root, '_manifest.json'), encoding='utf-8')) if os.path.isfile(os.path.join(root, '_manifest.json')) else None
    if manifest is None:
        files = []
        for dp, dn, fn in os.walk(root):
            for f in fn:
                if f.endswith('.java'):
                    files.append((os.path.join(dp, f), None))
    else:
        files = []
        for it in manifest:
            if it['entry'].endswith('.java'):
                files.append((os.path.join(root, it['extracted']), it['entry']))
    hits = 0
    nofield = []
    for p, entry in files:
        try:
            t = open(p, encoding='utf-8', errors='replace').read()
        except OSError:
            continue
        if 'this$' not in t:
            continue
        hits += 1
        if re.search(r'(?:private|final|protected|public)?\s*(?:final\s+)?[\w.$<>?]+\s+this\$0\s*;', t):
            continue
        for var in sorted(set(re.findall(r'this\.(this\$\d+)', t))):
            if not re.search(r'\b' + re.escape(var) + r'\s*;', t):
                nofield.append((entry or p, var, t.count('this.' + var)))
    print(label, 'files with this$', hits, 'missing decls', len(nofield))
    for x in nofield[:40]:
        print('   ', x)
