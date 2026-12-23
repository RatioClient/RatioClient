#!/usr/bin/env python

with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'r') as f:
    lines = f.readlines()

for i in range(168, 197):
    print(f'{i+1}:{lines[i]}', end='')