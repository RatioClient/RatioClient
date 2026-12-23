#!/usr/bin/env python
import zipfile

zf = zipfile.ZipFile(r'analysis\out\client\BLClient-1.8.9.decrypted.zip')
data = zf.read('axu.class')
zf.close()

# Parse ALL Utf8 entries
cp_count = int.from_bytes(data[8:10], 'big')
constant_pool = [None] * cp_count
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
        constant_pool[i] = ('Utf8', value)
    elif tag == 7:
        name_idx = int.from_bytes(data[offset:offset+2], 'big')
        offset += 2
        constant_pool[i] = ('Class', name_idx)
    elif tag == 8:
        offset += 2
        constant_pool[i] = ('String', None)
    elif tag == 16:
        offset += 2
        constant_pool[i] = ('MethodType', None)
    elif tag == 15:
        offset += 3
        constant_pool[i] = ('MethodHandle', None)
    elif tag in (3, 4, 9, 10, 11, 12, 17, 18):
        offset += 4
        constant_pool[i] = (tag, None)
    elif tag in (5, 6):
        offset += 8
        constant_pool[i] = (tag, None)
        i += 1
    else:
        break
    i += 1

print("All Utf8 entries in axu.class:")
for idx in range(1, cp_count):
    if constant_pool[idx] and constant_pool[idx][0] == 'Utf8':
        val = constant_pool[idx][1]
        print(f"  #{idx} = Utf8 \"{val}\"")