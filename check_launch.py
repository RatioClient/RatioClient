#!/usr/bin/env python

with open('launch_clean2.txt', 'r') as f:
    lines = f.readlines()
for i, line in enumerate(lines):
    if 'Launch.main() completed' in line or 'Launch.main() threw' in line or 'Launch Test Complete' in line or 'EXIT CODE' in line:
        print(f'{i+1}: {line}', end='')