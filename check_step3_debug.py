#!/usr/bin/env python

with open('launch_step3_debug.txt', 'r') as f:
    lines = f.readlines()
for i, line in enumerate(lines):
    if any(kw in line.lower() for kw in ['debug step3', 'axu', 'launch.main', 'launch test complete', 'loaded', 'pre-loaded', 'error', 'exception', 'exit code', 'threw', 'linkage', 'findloaded', 'debug define', 'classnotdef', 'no class']):
        print(f'{i+1}: {line}', end='')