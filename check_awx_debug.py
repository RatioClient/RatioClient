#!/usr/bin/env python

with open('debug_launch.txt', 'r') as f:
    lines = f.readlines()
for i, line in enumerate(lines):
    if 'awx' in line.lower() or 'FINDLOADED' in line:
        print(f'{i+1}: {line}', end='')