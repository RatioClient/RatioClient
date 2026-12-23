#!/usr/bin/env python
import zipfile
import struct

zf = zipfile.ZipFile(r'analysis\out\client\BLClient-1.8.9.decrypted.zip')
data = zf.read('net/badlion/a/awX.class')

# Check magic
magic = struct.unpack('>I', data[0:4])[0]
print(f"Magic: 0x{magic:08X}")

# Check minor and major version
minor = struct.unpack('>H', data[4:6])[0]
major = struct.unpack('>H', data[6:8])[0]
print(f"Version: {major}.{minor}")

# Java 8 = 52, Java 7 = 51, Java 6 = 50
print(f"Java 8 = 52, Java 7 = 51, Java 6 = 50")

# Check constant pool count
cp_count = struct.unpack('>H', data[8:10])[0]
print(f"Constant pool count: {cp_count}")

# Find the last byte that's not 0x0f
last_nonzero_0f = len(data) - 1
while last_nonzero_0f >= 0 and data[last_nonzero_0f] == 0x0f:
    last_nonzero_0f -= 1
print(f"Last byte not 0x0f at index: {last_nonzero_0f}")
print(f"Trailing 0x0f bytes: {len(data) - 1 - last_nonzero_0f}")

# Check what comes after the last non-0x0f byte
if last_nonzero_0f + 1 < len(data):
    print(f"Bytes after last non-0x0f: {data[last_nonzero_0f+1:].hex()}")

zf.close()