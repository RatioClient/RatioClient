#!/usr/bin/env python

with open('final_launch.txt', 'r') as f:
    lines = f.readlines()
for i, line in enumerate(lines):
    if 30 <= i+1 <= 75:
        print(f'{i+1}: {line}', end='')