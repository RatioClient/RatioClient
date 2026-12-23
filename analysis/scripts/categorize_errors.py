import re, collections, os

ROOT = r'D:\Projects\WingClient\analysis\work\stage3'
log = open(os.path.join(ROOT, 'javac.log'), encoding='utf-8', errors='replace').read().splitlines()

errs = []
i = 0
while i < len(log):
    m = re.match(r'^(.+?):(\d+): error: (.*)$', log[i])
    if m:
        d = []
        j = i + 1
        while j < len(log) and not re.match(r'^.+?:\d+: (error|warning):', log[j]):
            if log[j].strip().startswith('Note:') or log[j].strip() == '':
                break
            d.append(log[j].strip())
            j += 1
        errs.append((m.group(1), int(m.group(2)), m.group(3), d))
        i = j
    else:
        i += 1

byfile = collections.Counter(e[0] for e in errs)
nstage = sum(1 for _, _, fs in os.walk(ROOT) for f in fs if f.endswith('.java'))
print('total staged java files:', nstage)
print('files with errors:', len(byfile))
print('files clean:', 6283 - len(byfile))

# categorize error messages
cats = collections.Counter()
inherent = collections.Counter()   # decompilation artifacts unlikely fixable in source
fixable = collections.Counter()    # staging/import issues
for f, ln, msg, d in errs:
    if msg == 'cannot find symbol':
        sym = ''
        for x in d:
            if x.startswith('symbol:'):
                sym = x[7:].strip()
        if sym.startswith(('variable this$0', 'variable this$1')):
            inherent['this$N synthetic field'] += 1
        elif sym.startswith('class ') and sym.split()[1] in ('ff',):
            inherent['raw type ff'] += 1
        else:
            cats['cannot_find_symbol:' + sym.split()[0]] += 1
    elif 'cannot be dereferenced' in msg:
        inherent[msg] += 1
    elif 'SwitchMap' in msg:
        inherent['SwitchMap synthetic array'] += 1
    elif 'private access' in msg:
        inherent['private access'] += 1
    elif 'does not override' in msg:
        inherent['method override signature'] += 1
    elif 'is ambiguous' in msg:
        fixable['ambiguous reference (case collision)'] += 1
    elif 'cannot be converted to String' in msg:
        cats['raw Object to String'] += 1
    elif 'constructor' in msg and 'cannot be applied' in msg:
        cats['constructor mismatch'] += 1
    elif 'interface expected here' in msg:
        inherent['malformed declaration'] += 1
    else:
        cats[msg.split(';')[0][:60]] += 1

print('\n=== INHERENT (decompilation artifacts) ===')
for k, c in inherent.most_common():
    print(f'{c:6d}  {k}')
print('\n=== FIXABLE / STAGING ===')
for k, c in fixable.most_common():
    print(f'{c:6d}  {k}')
print('\n=== OTHER ===')
for k, c in cats.most_common(25):
    print(f'{c:6d}  {k}')
