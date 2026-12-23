#!/usr/bin/env python
import zipfile

zip_path = r'analysis\out\client\BLClient-1.8.9.decrypted.zip'
zf = zipfile.ZipFile(zip_path)
data = zf.read('net/badlion/a/awx.class')
zf.close()

cp_count = int.from_bytes(data[8:10], 'big')
print(f"cp_count = {cp_count}")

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
        if 'awx' in value.lower():
            print(f"  #{i} = Utf8 '{value}' (bytes: {data[offset-utf_len:offset].hex()})")
    elif tag == 7:
        offset += 2
    elif tag == 8:
        offset += 2
    elif tag == 16:
        offset += 2
    elif tag == 15:
        offset += 3
    elif tag in (3, 4, 9, 10, 11, 12, 17, 18):
        offset += 4
    elif tag in (5, 6):
        offset += 8
        i += 1
    else:
        break
    i += 1