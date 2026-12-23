#!/usr/bin/env python

with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'r') as f:
    lines = f.readlines()

# Find the line numbers we need to change
# Line 114 (0-indexed 113): throw new ClassNotFoundException(name);
# Line 115 (0-indexed 114): }
# Line 116 (0-indexed 115): int rawLen = b.length;
# ...
# Line 164 (0-indexed 163): }  <- closes if (b == null)
# Line 165 (0-indexed 164): return defineClass(name, b, 0, b.length);

# Let's find the exact lines
for i, line in enumerate(lines):
    if 'throw new ClassNotFoundException(name);' in line:
        print(f"Line {i+1}: {line.rstrip()}")
    if 'return defineClass(name, b, 0, b.length);' in line:
        print(f"Line {i+1}: {line.rstrip()}")
    if 'int rawLen = b.length;' in line:
        print(f"Line {i+1}: {line.rstrip()}")