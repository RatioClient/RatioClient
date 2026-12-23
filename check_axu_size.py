#!/usr/bin/env python
import zipfile

zf = zipfile.ZipFile(r'analysis\out\client\BLClient-1.8.9.decrypted.zip')
data = zf.read('net/badlion/a/axu.class')
print(f"axu.class size in ZIP: {len(data)} bytes")
zf.close()