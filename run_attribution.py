#!/usr/bin/env python3
"""Run the attribution script and print summary."""
import subprocess, sys
result = subprocess.run(
    [sys.executable, r'D:\Projects\WingClient\analysis\scripts\attribute_sources.py'],
    capture_output=True, text=True, cwd=r'D:\Projects\WingClient'
)
print('STDOUT:')
print(result.stdout[:5000])
if result.stderr:
    print('STDERR:')
    print(result.stderr[:1000])
# Check output files
import os
for f in ['attribution.json', 'statistics.json']:
    path = os.path.join(r'D:\Projects\WingClient\analysis\out\attribution', f)
    if os.path.isfile(path):
        print(f'\n--- {f} ---')
        d = open(path, encoding='utf-8').read()[:2000]
        print(d)
