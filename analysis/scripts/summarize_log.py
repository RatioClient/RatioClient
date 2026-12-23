import collections, os, re, sys

LOG = sys.argv[1] if len(sys.argv) > 1 else r'D:\Projects\WingClient\analysis\work\stage3\javac_clean.log'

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

print('log lines', len(lines), 'parsed errors', len(errs))
main = collections.Counter()
for _, _, msg, _ in errs:
    if msg == 'cannot find symbol':
        d = ' '.join(_detail for _detail in [])
    main[re.sub(r'\b[a-zA-Z_$][\w$]*(?:\.[\w$]+)+\b', '<sym>', msg)] += 1
print('\n== messages (normalized) ==')
for msg, c in main.most_common(30):
    print(c, msg)

print('\n== first 120 errors ==')
for f, ln, msg, detail in errs[:120]:
    print(f'{f}:{ln}: {msg} | {detail[0] if detail else ""}')

print('\n== symbol kinds ==')
kinds = collections.Counter()
for f, ln, msg, detail in errs:
    if msg == 'cannot find symbol':
        for d in detail:
            if d.startswith('symbol:'):
                kinds[d.strip()] += 1
for k, c in kinds.most_common(20):
    print(c, k)

print('\n== files by package with errors ==')
def pkg_of(f):
    try:
        text = open(f, encoding='utf-8', errors='replace').read(600)
    except OSError:
        return '<unreadable>'
    m = re.search(r'^package\s+([\w.]+);', text, re.M)
    return m.group(1) if m else '<default>'
bypkg = collections.Counter(pkg_of(f) for f, _, _, _ in errs)
for p, c in bypkg.most_common(30):
    print(c, p)

print('\n== top error files ==')
byfile = collections.Counter(f for f, _, _, _ in errs)
for f, c in byfile.most_common(30):
    print(c, f)
