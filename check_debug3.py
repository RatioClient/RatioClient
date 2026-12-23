#!/usr/bin/env python

with open('launch_debug2.txt', 'r') as f:
    lines = f.readlines()
for i, line in enumerate(lines):
    if any(kw in line.lower() for kw in ['awx', 'launch.main', 'launch test complete', 'loaded', 'pre-loaded', 'error', 'exception', 'exit code', 'threw', 'linkage', 'findloaded', 'debug linkage', 'debug define', 'axu', 'aHf']):
        print(f'{i+1}: {line}', end='')