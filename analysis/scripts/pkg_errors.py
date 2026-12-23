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

def pkg_of(f):
    try:
        t = open(f, encoding='utf-8', errors='replace').read(700)
    except OSError:
        return '<default>'
    m = re.search(r'^\s*package\s+([\w.]+)\s*;', t, re.M)
    return m.group(1) if m else '<default>'

bypkg = collections.Counter()
errfiles = set(e[0] for e in errs)
for f in errfiles:
    bypkg[pkg_of(f)] += 1

# also count total files per package
totalpkg = collections.Counter()
for dp, _, fs in os.walk(ROOT):
    for f in fs:
        if f.endswith('.java'):
            fp = os.path.join(dp, f)
            totalpkg[pkg_of(fp)] += 1

print(f"{'pkg':55} {'err':>6} {'total':>6} {'pct':>6}")
for pkg, c in bypkg.most_common(25):
    print(f"{pkg:55} {c:>6} {totalpkg[pkg]:>6} {c/totalpkg[pkg]*100:>5.1f}%")

print(f"\nTotal error files: {len(errfiles)}")
print(f"Packages with errors: {len(bypkg)} of {len(totalpkg)}")
