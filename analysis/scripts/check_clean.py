import re, os

log = open(r'reconstructed/java-client/target/javac.log', encoding='utf-8', errors='replace').read().splitlines()
errs = set()
i = 0
while i < len(log):
    m = re.match(r'^(.+?):\d+: error:', log[i])
    if m:
        errs.add(m.group(1))
        j = i + 1
        while j < len(log) and not re.match(r'^.+?:\d+: (error|warning):', log[j]):
            if log[j].strip().startswith('Note:') or log[j].strip() == '':
                break
            j += 1
        i = j
    else:
        i += 1

print('error files', len(errs))
allf = []
for dp, dn, fn in os.walk(r'reconstructed/java-client/src/main/java'):
    for f in fn:
        if f.endswith('.java'):
            allf.append(os.path.join(dp, f))
clean = [f for f in allf if f not in errs]
print('clean files', len(clean))
print(clean[:3])
