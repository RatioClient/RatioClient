#!/usr/bin/env python

with open('launch_axu_preload3.txt', 'r') as f:
    lines = f.readlines()
for i, line in enumerate(lines):
    if any(kw in line.lower() for kw in ['awx', 'launch.main', 'launch test complete', 'loaded', 'pre-loaded', 'error', 'exception', 'exit code', 'threw', 'linkage', 'findloaded', 'debug define', 'axu', 'aHf', 'classnotdef', 'findbytes', 'step1', 'step2', 'step3', 'eu', 'thisclass', 'no class', 'pre-load warning', 'root axu', 'DEBUG STEP3']):
        print(f'{i+1}: {line}', end='')