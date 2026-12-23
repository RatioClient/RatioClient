#!/usr/bin/env python
import struct

with open(r'analysis\out\client\patched_awx.class', 'rb') as f:
    data = f.read()

print(f'Patched class size: {len(data)} bytes')
print(f'Magic: 0x{int.from_bytes(data[0:4], "big"):08X} (expected 0xCAFEBABE)')

cp_count = int.from_bytes(data[8:10], 'big')
print(f'Constant pool count: {cp_count}')

# Parse constant pool
offset = 10
cp_count_val = cp_count
i = 1
utf8_vals = []

while i < cp_count_val and offset < len(data):
    tag = data[offset] & 0xFF
    offset += 1
    if tag == 1:  # Utf8
        utf_len = ((data[offset] & 0xFF) << 8) | (data[offset+1] & 0xFF)
        utf8_vals.append(data[offset+2:offset+2+utf_len].decode('utf-8', errors='replace'))
        offset += 2 + utf_len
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

# Search for 'awx' in Utf8 values
print('Utf8 entries with "awx":')
for idx, val in enumerate(utf8_vals):
    if 'awx' in val.lower():
        print(f'  Utf8 #{idx}: "{val}"')

# Check this_class
# After parsing, this_class should reference 'awx' instead of 'net/badlion/a/awx'
print(f'\nLooking at this_class reference...')
# The this_class is read from the class file structure after access_flags
# We know from earlier that index 133 had 'net/badlion/a/awx', now it should be 'awx'
if len(utf8_vals) > 133:
    print(f'Utf8 #133: "{utf8_vals[133]}"')