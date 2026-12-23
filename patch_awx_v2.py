#!/usr/bin/env python
import zipfile
import struct
import os

zip_path = r'analysis\out\client\BLClient-1.8.9.decrypted.zip'
class_path = r'analysis\out\client\awx.class'
patched_path = r'analysis\out\client\patched_awx.class'

# Read original
zf = zipfile.ZipFile(zip_path)
original_data = bytearray(zf.read('net/badlion/a/awx.class'))
zf.close()

print(f"Original {class_path} size: {len(original_data)} bytes")

# Parse constant pool to find Utf8 #133 = "net/badlion/a/awx"
cp_count = int.from_bytes(original_data[8:10], 'big')
print(f"Constant pool count: {cp_count}")

# Find Utf8 #133
i = 1
offset = 10
target_tag_pos = None
target_utf8_len = None

while i < cp_count and offset < len(original_data):
    tag = original_data[offset] & 0xFF
    offset += 1
    if tag == 1:  # Utf8
        if i == 133:
            target_utf8_len = int.from_bytes(original_data[offset:offset+2], 'big')
            target_tag_pos = offset - 1  # position of the tag byte
            print(f"Found Utf8 #{i} at tag position {target_tag_pos}, length {target_utf8_len}: 'net/badlion/a/awx'")
            break
        offset += 2 + target_utf8_len if False else 0  # won't reach here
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
    elif tag in (5, 6):  # Long, Double
        offset += 8
        i += 1
    else:
        break
    i += 1

if target_tag_pos is None:
    print("ERROR: Could not find Utf8 #133")
    exit(1)

# The Utf8 entry structure at target_tag_pos:
# byte 0: tag = 1
# bytes 1-2: length (big-endian), value = target_utf8_len bytes
# So the value starts at target_tag_pos + 2
# The old value is "net/badlion/a/awx" = 17 bytes
# The new value should be "awx" = 3 bytes
# delta = 3 - 17 = -14

old_value = 'net/badlion/a/awx'
new_value = 'awx'
old_len = len(old_value)  # 17
new_len = len(new_value)  # 3
delta = new_len - old_len  # -14

print(f"Patching: '{old_value}' ({old_len} bytes) -> '{new_value}' ({new_len} bytes), delta={delta}")

# Create a working copy
data = bytearray(original_data)

# Update the length field (bytes at target_tag_pos+1 and target_tag_pos+2)
data[target_tag_pos + 1] = (new_len >> 8) & 0xFF
data[target_tag_pos + 2] = new_len & 0xFF

# Update the content bytes (from target_tag_pos+2 to target_tag_pos+2+new_len)
for j in range(new_len):
    data[target_tag_pos + 2 + j] = ord(new_value[j])

# Shift all bytes after the old content by delta bytes
old_content_end = target_tag_pos + 2 + old_len  # 1294 + 2 + 17 = 1313
new_content_end = target_tag_pos + 2 + new_len  # 1294 + 2 + 3 = 1299

print(f"old_content_end={old_content_end}, new_content_end={new_content_end}")

# Move bytes after old_content_end by delta bytes
for j in range(old_content_end, len(data)):
    data[new_content_end + (j - old_content_end)] = data[j]

# Truncate to new length
new_total_len = len(data) + delta
data = data[:new_total_len]

print(f"Patched class size: {len(data)} bytes (was {new_total_len - delta})")

# Verify magic number
magic = int.from_bytes(data[0:4], 'big')
print(f"Magic: 0x{magic:08X} (expected 0xCAFEBABE)")

# Verify cp_count is unchanged
new_cp_count = int.from_bytes(data[8:10], 'big')
print(f"Constant pool count: {new_cp_count} (was {cp_count})")

# Save the patched class
os.makedirs(os.path.dirname(patched_path), exist_ok=True)
with open(patched_path, 'wb') as f:
    f.write(data)
print(f"Saved patched class to {patched_path}")