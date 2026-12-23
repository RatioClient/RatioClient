import collections
import os
import re

ROOT = r'D:\Projects\WingClient\analysis\work\stage3'
LINES = open(os.path.join(ROOT, 'javac.log'), encoding='utf-8', errors='replace').read().splitlines()

errs = []
i = 0
while i < len(LINES):
    m = re.match(r'^(.+?):(\d+): error: (.*)$', LINES[i])
    if m:
        f, ln, msg = m.group(1), int(m.group(2)), m.group(3)
        detail = []
        j = i + 1
        while j < len(LINES) and not re.match(r'^.+?:\d+: (error|warning):', LINES[j]):
            if LINES[j].strip().startswith('Note:') or LINES[j].strip() == '':
                break
            detail.append(LINES[j].strip())
            j += 1
        errs.append((f, ln, msg, detail))
        i = j
    else:
        i += 1

print('errors', len(errs), 'files', len(set(e[0] for e in errs)))

sym_kinds = collections.Counter()
var_names = collections.Counter()
method_names = collections.Counter()
class_names = collections.Counter()
var_locs = collections.Counter()
method_locs = collections.Counter()
class_locs = collections.Counter()
jdc = collections.Counter()
jdc_locs = collections.Counter()

for f, ln, msg, detail in errs:
    if msg == 'cannot find symbol':
        sym = ''
        loc = ''
        for d in detail:
            if d.startswith('symbol:'):
                sym = d[len('symbol:'):].strip()
            elif d.startswith('location:'):
                loc = d[len('location:'):].strip()
        m = re.match(r'(class|interface|variable|method)\s+(\S+)', sym)
        if not m:
            sym_kinds['other:' + sym] += 1
            continue
        k, n = m.group(1), m.group(2)
        sym_kinds[k] += 1
        if k == 'variable':
            var_names[n] += 1
            var_locs[loc] += 1
        elif k == 'method':
            method_names[n] += 1
            method_locs[loc] += 1
        else:
            class_names[n] += 1
            class_locs[loc] += 1
    elif 'cannot be dereferenced' in msg:
        jdc[msg] += 1
        jdc_locs[f] += 1

print('\nsymbol kinds', sym_kinds)
print('\ntop missing classes')
for n, c in class_names.most_common(50):
    print('%5d %s' % (c, n))
print('\nmissing class locations')
for n, c in class_locs.most_common(30):
    print('%5d %s' % (c, n))
print('\ntop missing vars')
for n, c in var_names.most_common(40):
    print('%5d %s' % (c, n))
print('\nvar locations')
for n, c in var_locs.most_common(20):
    print('%5d %s' % (c, n))
print('\ntop missing methods')
for n, c in method_names.most_common(40):
    print('%5d %s' % (c, n))
print('\nmethod locations')
for n, c in method_locs.most_common(20):
    print('%5d %s' % (c, n))
print('\ndereference msgs', jdc)

# non cannot-find-symbol message categories properly normalized
mains = collections.Counter()
samples = collections.defaultdict(list)
for f, ln, msg, detail in errs:
    if msg == 'cannot find symbol':
        continue
    norm = re.sub(r"'.*?'", "<x>", msg)
    norm = re.sub(r'\b[a-zA-Z_$][\w$]*(?:\.[\w$]+)+\b', '<Q>', norm)
    m = re.match(r'(incompatible types|.*)', norm)
    mains[norm] += 1
    if len(samples[norm]) < 2:
        samples[norm].append((f, ln, msg, detail[:2]))
print('\nnon-symbol messages')
for n, c in mains.most_common(35):
    print('%5d %s' % (c, n))
    for f, ln, msg, detail in samples[n][:1]:
        print('      e.g.', os.path.relpath(f, ROOT), ln, msg)
