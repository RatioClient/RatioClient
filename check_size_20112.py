#!/usr/bin/env python
import zipfile

zf = zipfile.ZipFile(r'analysis\out\client\BLClient-1.8.9.decrypted.zip')
# Find entries close to 20112 bytes
for info in zf.infolist():
    if info.file_size > 20000 and info.file_size < 21000:
        print(f"{info.filename}: {info.file_size} bytes")
    if info.filename.endswith('axu.class'):
        print(f"axu.class: {info.file_size} bytes")
zf.close()