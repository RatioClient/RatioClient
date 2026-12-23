#!/usr/bin/env python
import zipfile
import os

# Extract awX.class from the ZIP and check its internal name
zip_path = r'analysis\out\client\BLClient-1.8.9.decrypted.zip'
zf = zipfile.ZipFile(zip_path)
entry = zf.getinfo('net/badlion/a/awX.class')
if entry:
    data = zf.read(entry)
    # Check magic number
    magic = (data[0] << 24) | (data[1] << 16) | (data[2] << 8) | data[3]
    print(f"Magic: 0x{magic:08X} (expected 0xCAFEBABE)")
    
    # Parse to find this_class name
    offset = 10  # skip magic, minor, major
    cp_count = (data[8] << 8) | data[9]
    print(f"Constant pool count: {cp_count}")
    
    # Parse constant pool to find this_class
    # First pass: just scan to find this_class index
    i = 1
    this_class_idx = None
    while i < cp_count:
        tag = data[offset]
        offset += 1
        if tag == 1:  # Utf8
            utf_len = (data[offset] << 8) | data[offset + 1]
            offset += 2 + utf_len
        elif tag == 7:  # Class
            name_idx = (data[offset] << 8) | data[offset + 1]
            offset += 2
            # Store class info for later
        elif tag == 8:  # String
            offset += 2
        elif tag == 16:  # MethodType
            offset += 2
        elif tag == 15:  # MethodHandle
            offset += 3
        elif tag in (3, 4, 9, 10, 11, 12, 17, 18):
            offset += 4
        elif tag in (5, 6):  # Long, Double
            offset += 8
            i += 1
        else:
            break
        i += 1
    
    # Now parse again to find access_flags, this_class
    offset = 10
    cp_count = (data[8] << 8) | data[9]
    
    # Parse constant pool entries, storing them
    constant_pool = [None] * cp_count
    i = 1
    while i < cp_count:
        tag = data[offset]
        offset += 1
        if tag == 1:  # Utf8
            utf_len = (data[offset] << 8) | data[offset + 1]
            offset += 2
            value = data[offset:offset + utf_len].decode('utf-8')
            offset += utf_len
            constant_pool[i] = ('Utf8', value)
        elif tag == 7:  # Class
            name_idx = (data[offset] << 8) | data[offset + 1]
            offset += 2
            constant_pool[i] = ('Class', name_idx)
        elif tag == 8:  # String
            offset += 2
            constant_pool[i] = ('String', None)
        elif tag == 16:  # MethodType
            offset += 2
            constant_pool[i] = ('MethodType', None)
        elif tag == 15:  # MethodHandle
            offset += 3
            constant_pool[i] = ('MethodHandle', None)
        elif tag in (3, 4, 9, 10, 11, 12, 17, 18):
            offset += 4
            constant_pool[i] = (tag, None)
        elif tag in (5, 6):  # Long, Double
            offset += 8
            constant_pool[i] = (tag, None)
            i += 1
        else:
            break
        i += 1
    
    # access_flags(2), this_class(2), super_class(2)
    offset += 6
    this_class_idx = (data[offset] << 8) | data[offset + 1]
    offset += 2
    
    if this_class_idx < len(constant_pool) and constant_pool[this_class_idx]:
        class_info = constant_pool[this_class_idx]
        if class_info[0] == 'Class':
            name_idx = class_info[1]
            if name_idx < len(constant_pool) and constant_pool[name_idx]:
                name_info = constant_pool[name_idx]
                if name_info[0] == 'Utf8':
                    print(f"Internal class name: {name_info[1]}")
                    print(f"Expected: net.badlion.a.awX")
                    print(f"Match: {name_info[1] == 'net.badlion.a.awX'}")
zf.close()