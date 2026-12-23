#!/usr/bin/env python
import zipfile
import hashlib
import struct

zip_path = r'analysis\out\client\BLClient-1.8.9.decrypted.zip'
zf = zipfile.ZipFile(zip_path)
entry_name = 'net/badlion/a/awX.class'
data = zf.read(entry_name)
zf.close()

# SHA-256 of original bytes
sha = hashlib.sha256(data).hexdigest()
print(f"File: {entry_name}")
print(f"Size: {len(data)} bytes")
print(f"SHA-256: {sha}")
print()

# Parse class file structure
magic = struct.unpack('>I', data[0:4])[0]
minor = struct.unpack('>H', data[4:6])[0]
major = struct.unpack('>H', data[6:8])[0]
cp_count = struct.unpack('>H', data[8:10])[0]

print(f"Magic: 0x{magic:08X}")
print(f"Version: {major}.{minor}")
print(f"Constant pool count: {cp_count}")
print()

# Parse constant pool
constant_pool = [None] * cp_count
i = 1
offset = 10
while i < cp_count:
    tag = data[offset]
    offset += 1
    if tag == 1:  # Utf8
        utf_len = struct.unpack('>H', data[offset:offset+2])[0]
        offset += 2
        value = data[offset:offset+utf_len].decode('utf-8', errors='replace')
        offset += utf_len
        constant_pool[i] = ('Utf8', value)
    elif tag == 7:  # Class
        name_idx = struct.unpack('>H', data[offset:offset+2])[0]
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
        print(f"Unknown tag {tag} at offset {offset-1}")
        break
    i += 1

# Parse access_flags, this_class, super_class
offset += 6  # skip access_flags, this_class(2), super_class(2)
this_class_idx = struct.unpack('>H', data[offset-2:offset])[0]
super_class_idx = struct.unpack('>H', data[offset:offset+2])[0]
offset += 2

print(f"this_class index: {this_class_idx}")
print(f"super_class index: {super_class_idx}")

# Resolve this_class name
if this_class_idx < cp_count and constant_pool[this_class_idx]:
    class_info = constant_pool[this_class_idx]
    if class_info[0] == 'Class':
        name_idx = class_info[1]
        if name_idx < cp_count and constant_pool[name_idx]:
            name_info = constant_pool[name_idx]
            if name_info[0] == 'Utf8':
                print(f"Binary name from constant pool: {name_info[1]}")
                print(f"Expected 'awx': {name_info[1] == 'awx'}")
                print(f"Expected 'net.badlion.a.awX': {name_info[1] == 'net.badlion.a.awX'}")

# Resolve super_class name
if super_class_idx < cp_count and constant_pool[super_class_idx]:
    class_info = constant_pool[super_class_idx]
    if class_info[0] == 'Class':
        name_idx = class_info[1]
        if name_idx < cp_count and constant_pool[name_idx]:
            name_info = constant_pool[name_idx]
            if name_info[0] == 'Utf8':
                print(f"Super class binary name: {name_info[1]}")

print()
print(f"Total bytes: {len(data)}")
print(f"Offset after parsing class structure: {offset}")
print(f"Bytes remaining after structure parse: {len(data) - offset}")
print()

# Find all StackMapTable entries
# Need to parse attributes too to find them
# Let's parse interfaces, fields, methods, class attributes properly
# First, let's count interfaces
iface_count = struct.unpack('>H', data[offset:offset+2])[0]
offset += 2 + iface_count * 2
print(f"Interfaces count: {iface_count}")
offset_after_interfaces = offset

# Parse fields
field_count = struct.unpack('>H', data[offset:offset+2])[0]
offset += 2
print(f"Fields count: {field_count}")
for f in range(field_count):
    offset += 6  # access_flags, name_index, descriptor_index
    attr_count = struct.unpack('>H', data[offset:offset+2])[0]
    offset += 2
    for a in range(attr_count):
        offset += 2  # attribute_name_index
        attr_len = struct.unpack('>I', data[offset:offset+4])[0]
        offset += 4 + attr_len
print(f"Offset after fields: {offset}")

# Parse methods
method_count = struct.unpack('>H', data[offset:offset+2])[0]
offset += 2
print(f"Methods count: {method_count}")
for m in range(method_count):
    offset += 6  # access_flags, name_index, descriptor_index
    attr_count = struct.unpack('>H', data[offset:offset+2])[0]
    offset += 2
    for a in range(attr_count):
        offset += 2  # attribute_name_index
        attr_len = struct.unpack('>I', data[offset:offset+4])[0]
        offset += 4 + attr_len
print(f"Offset after methods: {offset}")

# Parse class attributes
class_attr_count = struct.unpack('>H', data[offset:offset+2])[0]
offset += 2
print(f"Class attributes count: {class_attr_count}")
for a in range(class_attr_count):
    offset += 2  # attribute_name_index
    attr_len = struct.unpack('>I', data[offset:offset+4])[0]
    print(f"  Attribute {a}: name_index offset+0, len={attr_len}")
    offset += 4 + attr_len

print(f"Total offset after parsing: {offset}")
print(f"Remaining bytes: {len(data) - offset}")
if offset < len(data):
    remaining = data[offset:]
    print(f"Remaining bytes hex: {remaining.hex()}")
    print(f"Remaining bytes as text: {remaining!r}")