#!/usr/bin/env python
import zipfile

zf = zipfile.ZipFile(r'analysis\out\client\BLClient-1.8.9.decrypted.zip')
data = zf.read('net/badlion/a/awX.class')
print(f"Total bytes: {len(data)}")
print(f"Last 32 bytes (hex): {data[-32:].hex()}")
print(f"Last 32 bytes (repr): {data[-32:]!r}")

# Check if last bytes are zeros
last_nonzero = len(data) - 1
while last_nonzero >= 0 and data[last_nonzero] == 0:
    last_nonzero -= 1
print(f"Last non-zero byte at index: {last_nonzero}")
print(f"Trailing zero bytes: {len(data) - 1 - last_nonzero}")
zf.close()