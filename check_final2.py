#!/usr/bin/env python

with open('final_launch.txt', 'r') as f:
    lines = f.readlines()
for i, line in enumerate(lines):
    if any(kw in line.lower() for kw in ['loaded', 'launch.main', 'launch test complete', 'exit code', 'awx class', 'pre-loaded', 'threw', 'error', 'exception']):
        print(f'{i+1}: {line}', end='')