#!/usr/bin/env python
import zipfile

zf = zipfile.ZipFile(r'analysis\out\client\BLClient-1.8.9.decrypted.zip')

# Search all class files for references to "axu"
for info in zf.infolist():
    if not info.filename.endswith('.class'):
        continue
    data = zf.read(info.filename)
    # Quick scan for "axu" string
    if b'axu' in data:
        # Parse this_class
        magic = int.from_bytes(data[0:4], 'big')
        if magic != 0xCAFEBABE:
            continue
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
        
        # this_class
        offset += 2
        this_class_idx = int.from_bytes(data[offset:offset+2], 'big')
        this_class_name = "unknown"
        if this_class_idx < cp_count and constant_pool[this_class_idx]:
            ci = constant_pool[this_class_idx]
            if ci[0] == 'Class':
                ni = ci[1]
                if ni < cp_count and constant_pool[ni]:
                    ni_val = constant_pool[ni]
                    if ni_val[0] == 'Utf8':
                        this_class_name = ni_val[1]
        
        # Check if axu appears in any Utf8 entry (field type, method return type, etc.)
        for idx in range(1, cp_count):
            if constant_pool[idx] and constant_pool[idx][0] == 'Utf8':
                val = constant_pool[idx][1]
                if 'axu' in val.lower() and val != 'axu':
                    print(f"{info.filename} ({info.file_size} bytes) -> this_class={this_class_name}, cp[{idx}]=\"{val}\"")
                    break
zf.close()