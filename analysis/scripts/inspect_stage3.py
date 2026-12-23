import collections, json, os, re, zipfile

ROOT = r'D:\Projects\WingClient'
STAGE = os.path.join(ROOT, r'analysis\work\stage3')
DAT = os.path.join(ROOT, r'analysis\out\decompiled\client-1.8.9\dat-src')
BIN = os.path.join(ROOT, r'analysis\out\decompiled\client-1.8.9\bin-src')
CFR = os.path.join(ROOT, r'analysis\out\cfr-fallback-combined')
DEC = os.path.join(ROOT, r'analysis\out\decompiled\client-1.8.9')

# stage files
stage = []
for dp, dn, fn in os.walk(STAGE):
    for f in fn:
        if f.endswith('.java'):
            stage.append(os.path.join(dp, f))
print('stage java files', len(stage))
sources_line = [l.strip() for l in open(os.path.join(STAGE, 'sources.txt'), encoding='utf-8') if l.strip()]
sources_clean = [l.strip() for l in open(os.path.join(STAGE, 'sources_clean.txt'), encoding='utf-8') if l.strip()]
print('sources.txt lines', len(sources_line), 'exist', sum(os.path.isfile(p) for p in sources_line))
print('sources_clean lines', len(sources_clean), 'exist', sum(os.path.isfile(p) for p in sources_clean))
print('files not in sources.txt', [p for p in stage if p not in set(sources_line)][:20])
print('sources missing files', [p for p in sources_line if not os.path.isfile(p)][:20])

# package/class map
def parse_decl(text):
    m = re.search(r'^\s*package\s+([\w.]+)\s*;', text, re.M)
    pkg = m.group(1) if m else ''
    return pkg

pkgs = collections.Counter()
dupkeys = collections.defaultdict(list)
for p in sources_line:
    text = open(p, encoding='utf-8', errors='replace').read()
    pkg = parse_decl(text)
    pkgs[pkg] += 1
    base = os.path.basename(p)[:-5]
    dupkeys[(pkg, base)].append(p)
print('stage packages', len(pkgs))
print('top packages', pkgs.most_common(20))
print('duplicate (pkg,base) in sources.txt', sum(1 for v in dupkeys.values() if len(v) > 1))

# manifest entries from original decompiled sources
def load_manifest(path):
    return json.load(open(os.path.join(path, '_manifest.json'), encoding='utf-8'))

def java_entries(path):
    m = load_manifest(path)
    return [it for it in m if it['entry'].endswith('.java')]

dat_j = java_entries(DAT)
bin_j = java_entries(BIN)
print('dat java manifest', len(dat_j), 'bin java manifest', len(bin_j))
dat_keys = set()
for it in dat_j:
    key = it['entry'][:-5]
    dat_keys.add(key)
bin_keys = set(it['entry'][:-5] for it in bin_j)
print('dat classes', len(dat_keys), 'bin classes', len(bin_keys), 'overlap', len(dat_keys & bin_keys), 'union', len(dat_keys | bin_keys))

# source keys present in stage? compare with source names using package path (not reliable for moved default)
stage_keys = set()
for p in sources_line:
    text = open(p, encoding='utf-8', errors='replace').read()
    m = re.search(r'^\s*package\s+([\w.]+)\s*;', text, re.M)
    base = os.path.basename(p)[:-5]
    pkg = m.group(1) if m else ''
    if pkg == 'mc' and '/' not in base:
        stage_keys.add(base)
    else:
        stage_keys.add(pkg.replace('.', '/') + '/' + base if pkg else base)
print('stage source keys', len(stage_keys))
missing = sorted((dat_keys | bin_keys) - stage_keys)
print('keys missing from stage', len(missing), missing[:60])

# collision files in stage
print('nested rename map exists', os.path.isfile(r'D:\Projects\WingClient\analysis\work\stage3-nested-renames.json'))
if os.path.isfile(r'D:\Projects\WingClient\analysis\work\stage3-nested-renames.json'):
    m = json.load(open(r'D:\Projects\WingClient\analysis\work\stage3-nested-renames.json'))
    print('renames', len(m), [x['binary'] for x in m])

# list skipped CFR candidate dirs
print('CFR dirs', [d for d in os.listdir(CFR)][:40])
for base in ['Ny', 'YI', 'Yn', 'aK', 'dE', 'dn', 'hX', 'yc', 'aq', 'dm']:
    hits = []
    for dp, dn, fn in os.walk(CFR):
        if base + '.java' in fn:
            hits.append(os.path.join(dp, base + '.java'))
    print('CFR', base, len(hits))
    for h in hits[:3]:
        t = open(h, encoding='utf-8', errors='replace').read(300)
        mm = re.search(r'^\s*package\s+([\w.]+)\s*;', t, re.M)
        print('   ', os.path.relpath(h, CFR), 'pkg=', mm.group(1) if mm else None, 'head=', repr(t[:80]))
