#!/usr/bin/env python
import subprocess

result = subprocess.run(
    [r'C:\Progra~1\Java\jdk1.8.0_202\bin\javap', '-v', '-cp', 
     r'analysis\out\client\BLClient-1.8.9.decrypted.zip', 'net.badlion.a.awX'],
    capture_output=True, text=True
)
lines = result.stdout.split('\n')
for line in lines:
    if any(kw in line.lower() for kw in ['version:', 'sourcefile:', 'innerclass', 'attribute', 'stackmap', 'bootstrap', 'code:', 'exceptions:']):
        print(line)