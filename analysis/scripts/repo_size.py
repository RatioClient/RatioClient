import os
import subprocess

repo = r'D:\\Projects\\WingClient'
r = subprocess.run(['git', 'ls-files', '-z'], capture_output=True, text=True, cwd=repo)
files = r.stdout.split('\0')
files = [f for f in files if f]
total = 0
big = []
for f in files:
    p = os.path.join(repo, f)
    try:
        sz = os.path.getsize(p)
    except Exception:
        continue
    total += sz
    if sz > 1000000:
        big.append((sz, f))
print('files', len(files))
print('total bytes', total)
print('big files (top 30):')
for sz, f in sorted(big, reverse=True)[:30]:
    print(sz, f)
