#!/usr/bin/env python

with open('launch_clean.txt', 'r') as f:
    lines = f.readlines()

for i, line in enumerate(lines):
    if 'awx' in line.lower() or 'launch.main' in line.lower() or 'invocationtarget' in line.lower() or 'noclassdeffound' in line.lower() or 'classformat' in line.lower() or 'launch test complete' in line.lower():
        print(f'{i+1}: {line}', end='')