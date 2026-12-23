#!/usr/bin/env python
import zipfile
import struct

zip_path = r'analysis\out\client\BLClient-1.8.9.decrypted.zip'
zf = zipfile.ZipFile(zip_path)

# Find all class entries whose filename is awx or awX
for name in zf.namelist():
    if name.endswith('.class') and ('/awx.class' in name.lower() or '/awX.class' in name.lower()):
        data = zf.read(name)
        magic = struct.unpack('>I', data[0:4])[0]
        if magic != 0xCAFEBABE:
            continue
        cp_count = struct.unpack('>H', data[8:10])[0]
        
        # Parse constant pool to find this_class
        constant_pool = [None] * cp_count
        i = 1
        offset = 10
        while i < cp_count:
            tag = data[offset]
            offset += 1
            if tag == 1:
                utf_len = struct.unpack('>H', data[offset:offset+2])[0]
                offset += 2
                value = data[offset:offset+utf_len].decode('utf-8', errors='replace')
                offset += utf_len
                constant_pool[i] = ('Utf8', value)
            elif tag == 7:
                name_idx = struct.unpack('>H', data[offset:offset+2])[0]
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
        
        # Parse this_class
        offset += 6  # access_flags(2) + this_class(2) - skip access_flags, read this_class
        this_class_idx = struct.unpack('>H', data[offset-2:offset])[0]
        super_class_idx = struct.unpack('>H', data[offset:offset+2])[0]
        
        this_class_name = "unknown"
        if this_class_idx < cp_count and constant_pool[this_class_idx]:
            ci = constant_pool[this_class_idx]
            if ci[0] == 'Class':
                ni = ci[1]
                if ni < cp_count and constant_pool[ni]:
                    ni_val = constant_pool[ni]
                    if ni_val[0] == 'Utf8':
                        this_class_name = ni_val[1]
        
        super_class_name = "unknown"
        if super_class_idx < cp_count and constant_pool[super_class_idx]:
            ci = constant_pool[super_class_idx]
            if ci[0] == 'Class':
                ni = ci[1]
                if ni < cp_count and constant_pool[ni]:
                    ni_val = constant_pool[ni]
                    if ni_val[0] == 'Utf8':
                        super_class_name = ni_val[1]
        
        print(f"Entry: {name}")
        print(f"  Size: {len(data)} bytes")
        print(f"  this_class: {this_class_name}")
        print(f"  super_class: {super_class_name}")
        print()

zf.close()