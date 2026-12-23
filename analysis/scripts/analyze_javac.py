import collections
import os
import re
import sys

LOG = sys.argv[1] if len(sys.argv) > 1 else r'D:\Projects\WingClient\analysis\work\stage3\javac.log'
ROOT = r'D:\Projects\WingClient\analysis\work\stage3'

lines = open(LOG, encoding='utf-8', errors='replace').read().splitlines()
errs = []
i = 0
while i < len(lines):
    m = re.match(r'^(.+?):(\d+): error: (.*)$', lines[i])
    if m:
        f, ln, msg = m.group(1), int(m.group(2)), m.group(3)
        detail = []
        j = i + 1
        while j < len(lines) and not re.match(r'^.+?:\d+: (error|warning):', lines[j]):
            if lines[j].strip().startswith('Note:') or lines[j].strip() == '':
                break
            detail.append(lines[j].strip())
            j += 1
        errs.append((f, ln, msg, detail))
        i = j
    else:
        i += 1

print('parsed errors', len(errs), 'files', len(set(e[0] for e in errs)))

def pkg_of(f):
    try:
        text = open(f, encoding='utf-8', errors='replace').read(1000)
    except OSError:
        return '<unreadable>'
    m = re.search(r'^\s*package\s+([\w.]+)\s*;', text, re.M)
    return m.group(1) if m else '<default>'

# categorize by compile phase / message
cats = collections.Counter()
cat_samples = collections.defaultdict(list)
for f, ln, msg, detail in errs:
    if msg == 'cannot find symbol':
        sym = ''
        kind = ''
        loc = ''
        for d in detail:
            if d.startswith('symbol:'):
                sym = d[len('symbol:'):].strip()
            elif d.startswith('location:'):
                loc = d[len('location:'):].strip()
        m = re.match(r'(class|interface|variable|method)\s+(\S+)', sym)
        sk = m.group(1) if m else '?'
        sn = m.group(2) if m else sym
        cat = 'cannot find symbol: %s' % sk
        if sk == 'class':
            if sn.startswith('netty') or sn.startswith('io'):
                cat += ' (netty)'
        catd = (cat, sn)
    else:
        base = msg.split(';')[0]
        base = re.sub(r'\b[a-zA-Z_$][\w$]*(?:\.[\w$]+)+\b', '<qualified>', base)
        base = re.sub(r'\b[a-z][A-Za-z0-9_$]*\b', '<var>', base)
        cat = base
        catd = (cat, '')
    cats[catd[0]] += 1
    if len(cat_samples[catd[0]]) < 4:
        cat_samples[catd[0]].append((f, ln, msg, detail[:4]))

print('\n== categories ==')
for cat, c in cats.most_common(45):
    print('%6d %s' % (c, cat))

print('\n== samples ==')
for cat, c in cats.most_common(35):
    print('\n### %s (%d)' % (cat, c))
    for f, ln, msg, detail in cat_samples[cat][:3]:
        print('  %s:%d: %s' % (os.path.relpath(f, ROOT) if f.startswith(ROOT) else f, ln, msg))
        for d in detail:
            print('     ', d)

print('\n== top files ==')
byfile = collections.Counter(e[0] for e in errs)
for f, c in byfile.most_common(25):
    print('%5d %s [%s]' % (c, os.path.relpath(f, ROOT) if f.startswith(ROOT) else f, pkg_of(f)))

print('\n== error count by package ==')
bypkg = collections.Counter(pkg_of(e[0]) for e in errs)
for p, c in bypkg.most_common(25):
    print('%6d %s' % (c, p))

print('\n== unresolved symbols by kind ==')
symkind = collections.Counter()
symname = collections.Counter()
for f, ln, msg, detail in errs:
    if msg != 'cannot find symbol':
        continue
    sym = loc = ''
    for d in detail:
        if d.startswith('symbol:'):
            sym = d[len('symbol:'):].strip()
        elif d.startswith('location:'):
            loc = d[len('location:'):].strip()
    m = re.match(r'(class|interface|variable|method)\s+(\S+)', sym)
    if m:
        symkind[m.group(1)] += 1
        if m.group(1) in ('class', 'interface'):
            symname[m.group(2)] += 1
for k, c in symkind.most_common():
    print(c, k)
print('\n== top missing class names ==')
for n, c in symname.most_common(50):
    print('%5d %s' % (c, n))
