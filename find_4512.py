import os, re

# Search specifically for 4.5.12
pattern = re.compile(r'4\.5\.12')

for dp, dn, fn in os.walk(r'D:\Projects\WingClient'):
    for f in fn:
        path = os.path.join(dp, f)
        try:
            if f.endswith('.java') or f.endswith('.class'):
                t = open(path, encoding='utf-8', errors='ignore').read(200)
            else:
                continue
            if pattern.search(t):
                print(path)
        except:
            pass
