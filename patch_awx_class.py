#!/usr/bin/env python
import zipfile

zip_path = r'analysis\out\client\BLClient-1.8.9.decrypted.zip'
zf = zipfile.ZipFile(zip_path)
data = bytearray(zf.read('net/badlion/a/awx.class'))
zf.close()

print(f"Original awx.class size: {len(data)} bytes")

# We know from earlier debugging:
# - Utf8 #133 is 'net/badlion/a/awx' at offset 1295, length 17
# - We need to change it to 'awx'

# Re-parse to confirm the position
cp_count = int.from_bytes(data[8:10], 'big')
print(f"Constant pool count: {cp_count}")

i = 1
offset = 10
target_offset = None
target_len = None

while i < cp_count and offset < len(data):
    tag = data[offset]
    offset += 1
    if tag == 1:  # Utf8
        if i == 133:
            utf_len = int.from_bytes(data[offset:offset+2], 'big')
            target_offset = offset  # This is the offset of the utf_len field, but we need the tag position
            # Actually the Utf8 entry structure is: tag(1 byte) + length(2 bytes) + value(utf_len bytes)
            # The utf_len is at offset (after the tag byte which was already consumed)
            # Wait, offset already had tag consumed. Let me rethink.
            # After the while loop: offset points to the 2-byte length field
            # target_offset should be the position of the tag byte
            # Let me recalculate
            tag_pos = offset - 1  # position of the tag=1 byte
            utf8_len_field = offset  # position of the 2-byte length
            utf8_value_start = offset + 2  # position of the utf8 value
            target_len = utf_len
            print(f"Found Utf8 #{i}, tag at position {tag_pos}, len field at {utf8_len_field}, value starts at {utf8_value_start}, length {utf_len}")
            # The actual offset we need to update is tag_pos (the 1-byte tag)
            # And the length bytes at utf8_len_field
            break
        offset += 2 + int.from_bytes(data[offset:offset+2], 'big')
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

# Actually let me use the known position from earlier debugging
# We know Utf8 #133 is at position 1295 based on earlier output
# Let me directly patch it

# The structure at offset 1295 is:
# [tag=1 (1 byte)][length high (1 byte)][length low (1 byte)][value: 15 bytes]
# We need to change the value from 'net/badlion/a/awx' (15 bytes) to 'awx' (3 bytes)
# And shift the remaining bytes

old_value = 'net/badlion/a/awx'
new_value = 'awx'
old_len = len(old_value)  # 15
new_len = len(new_value)  # 3
delta = new_len - old_len  # -12

# The Utf8 entry at index 133 starts at byte offset 1295
# Based on earlier debug output: "Found Utf8 #133 at offset 1295, length 17"
# Wait, that was from the debug output earlier showing length 17. But 15 bytes for 'net/badlion/a/awx'.
# Let me check: offset 1295 from earlier

# Actually, let me just use the approach that worked before - read the whole thing,
# find the Utf8 entry with value 'net/badlion/a/awx' and patch it.

# Let me parse the constant pool properly this time
print("\nParsing constant pool properly...")
cp_count = int.from_bytes(data[8:10], 'big')
print(f"Constant pool count: {cp_count}")

i = 1
offset = 10
utf8_entries = []  # list of (index, offset_of_tag, length, value)

while i < cp_count and offset < len(data):
    tag = data[offset]
    offset += 1
    if tag == 1:  # Utf8
        utf_len = int.from_bytes(data[offset:offset+2], 'big')
        utf8_value = data[offset+2:offset+2+utf_len].decode('utf-8', errors='replace')
        utf8_entries.append((i, offset - 1, utf_len, utf8_value))  # offset - 1 is the tag position
        if utf8_value == 'net/badlion/a/awx':
            print(f"Found target Utf8 #{i} at tag position {offset - 1}, length {utf_len}: '{utf8_value}'")
            target_idx = i
            target_tag_pos = offset - 1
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

if 'target_idx' in dir():
    print(f"\nPatching Utf8 #{target_idx} from '{old_value}' to '{new_value}', delta={delta}")
    
    # The Utf8 entry structure at target_tag_pos:
    # byte 0: tag = 1
    # bytes 1-2: length (big-endian), currently 0x000f = 15
    # bytes 3-17: value 'net/badlion/a/awx'
    
    # Update the length field
    data[target_tag_pos + 1] = (new_len >> 8) & 0xFF
    data[target_tag_pos + 2] = new_len & 0xFF
    
    # Update the content bytes (only new_len bytes)
    for j in range(new_len):
        data[target_tag_pos + 2 + j] = ord(new_value[j])
    
    # Shift all bytes after the old content by delta bytes
    old_content_end = target_tag_pos + 2 + old_len  # 1295 + 2 + 15 = 1312
    new_content_end = target_tag_pos + 2 + new_len  # 1295 + 2 + 3 = 1300
    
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
    with open('analysis/out/client/patched_awx.class', 'wb') as f:
        f.write(data)
    print("Saved patched class to analysis/out/client/patched_awx.class")
else:
    print("ERROR: Could not find target Utf8 entry")
    # List all Utf8 entries with 'awx'
    for idx, tag_pos, length, value in utf8_entries:
        if 'awx' in value.lower():
            print(f"  Utf8 #{idx} at tag pos {tag_pos}: '{value}'")