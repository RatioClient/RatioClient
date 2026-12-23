import os
import glob

candidates = []
for base in [r'C:\Users\\Zamin', os.path.expanduser('~')]:
    for pat in [r'.ssh/id_rsa', r'.ssh/id_ed25519', r'.ssh/known_hosts']:
        for p in glob.glob(base + '/' + pat.replace('/', os.sep)):
            candidates.append(p)
print(candidates)
for p in candidates:
    print(p, os.path.exists(p))
