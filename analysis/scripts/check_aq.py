import json, os, re

m = json.load(open(r'D:\Projects\WingClient\analysis\work\stage3\stage_manifest.json'))
by = {x['internal']: x for x in m}
for k in ['net/badlion/a/aq', 'net/badlion/a/aq$a', 'net/badlion/a/aq$b']:
    x = by.get(k)
    print(k, '->', x['declared'] if x else None, '|', x['path'] if x else None)

print()
p = by.get('net/badlion/a/PresetSnapshot')
if p:
    print('PresetSnapshot', p['path'])
    print(open(p['path'], encoding='utf-8', errors='replace').read()[:900])
