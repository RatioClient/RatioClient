#!/usr/bin/env python
import zipfile

zf = zipfile.ZipFile(r'analysis\out\client\BLClient-1.8.9.decrypted.zip')
data = zf.read('net/badlion/a/awx.class')
zf.close()

cp_count = int.from_bytes(data[8:10], 'big')
print(f"cp_count = {cp_count}")

# Parse constant pool
i = 1
offset = 10
while i < cp_count and offset < len(data):
    tag = data[offset]
    offset += 1
    if tag == 1:
        utf_len = int.from_bytes(data[offset:offset+2], 'big')
        offset += 2
        value = data[offset:offset+utf_len].decode('utf-8', errors='replace')
        offset += utf_len
        print(f"  #{i} = Utf8 \"{value}\"")
    elif tag == 7:
        name_idx = int.from_bytes(data[offset:offset+2], 'big')
        offset += 2
        print(f"  #{i} = Class #{name_idx}")
    elif tag == 8:
        offset += 2
        print(f"  #{i} = String")
    elif tag == 16:
        offset += 2
        print(f"  #{i} = MethodType")
    elif tag == 15:
        offset += 3
        print(f"  #{i} = MethodHandle")
    elif tag in (3, 4, 9, 10, 11, 12, 17, 18):
        offset += 4
        print(f"  #{i} = tag {tag}")
    elif tag in (5, 6):
        offset += 8
        print(f"  #{i} = tag {tag} (long/double)")
        i += 1
    else:
        print(f"  #{i} = UNKNOWN tag {tag}, stopping")
        break
    i += 1