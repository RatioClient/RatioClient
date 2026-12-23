#!/usr/bin/env python
import zipfile
import struct

zip_path = r'analysis\out\client\BLClient-1.8.9.decrypted.zip'
zf = zipfile.ZipFile(zip_path)

# Parse axu.class
data = zf.read('net/badlion/a/axu.class')
zf.close()

magic = struct.unpack('>I', data[0:4])[0]
minor = struct.unpack('>H', data[4:6])[0]
major = struct.unpack('>H', data[6:8])[0]
cp_count = struct.unpack('>H', data[8:10])[0]

print(f"axu.class: {len(data)} bytes, version {major}.{minor}, cp_count={cp_count}")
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
        print(f"Unknown tag {tag} at offset {offset-1}, stopping CP parse")
        break
    i += 1

# Print all Class and Utf8 entries that reference awx or awX
print("Constant pool entries referencing awx/awX:")
for idx in range(1, cp_count):
    if constant_pool[idx]:
        tag, val = constant_pool[idx]
        if tag == 'Utf8' and ('awx' in val.lower() or 'awX' in val):
            print(f"  #{idx} = Utf8 \"{val}\"")
        elif tag == 'Class':
            if val < cp_count and constant_pool[val]:
                name_val = constant_pool[val]
                if name_val[0] == 'Utf8' and ('awx' in name_val[1].lower() or 'awX' in name_val[1]):
                    print(f"  #{idx} = Class #{val} // \"{name_val[1]}\"")

# Also parse this_class, super_class
offset += 6  # skip access_flags(2), this_class(2), super_class(2)
# Actually we already moved past CP. Let's re-parse from offset 8
offset = 8
cp_count2 = struct.unpack('>H', data[offset:offset+2])[0]
offset += 2
# Skip CP (already parsed above, offset is now past CP)
# access_flags
offset += 2
this_class_idx = struct.unpack('>H', data[offset:offset+2])[0]
offset += 2
super_class_idx = struct.unpack('>H', data[offset:offset+2])[0]
offset += 2

if this_class_idx < cp_count and constant_pool[this_class_idx]:
    ci = constant_pool[this_class_idx]
    if ci[0] == 'Class':
        ni = ci[1]
        if ni < cp_count and constant_pool[ni]:
            print(f"\nthis_class: {constant_pool[ni][1]}")
if super_class_idx < cp_count and constant_pool[super_class_idx]:
    ci = constant_pool[super_class_idx]
    if ci[0] == 'Class':
        ni = ci[1]
        if ni < cp_count and constant_pool[ni]:
            print(f"super_class: {constant_pool[ni][1]}")