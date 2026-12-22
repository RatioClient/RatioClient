"""Create a local offline-development copy of badlion_electron.dll.

The original DLL performs synchronous gRPC initialization/shutdown from DllMain
(0x1800f75f0 -> 0x1800f1030 -> GRPCClient::Setup -> GetBLCSettings).  gRPC
spawns worker threads during that call; because DllMain runs while Windows holds
the loader lock, those threads cannot complete loader initialization, and
grpc_shutdown waits for them forever.

This patch moves the 0x1800f1030 initialization call from DllMain into the
existing InitThread entry (0x1800f6ef0), which starts immediately after DllMain
returns.  It is a local offline development workaround only; the original
installed DLL is never modified.
"""
import os
import struct
import pefile

SRC = r'D:\Badlion\Launcher\Badlion Client\native-modules\badlion_electron.dll'
OUT = r'D:\Projects\WingClient\analysis\work\launch\native-patch\badlion_electron.dll'

BASE = 0x180000000
RVA_CALL_F1030 = 0xf763d
RVA_INITTHREAD = 0xf6ef0
RVA_INITTHREAD_NEXT = 0xf6ef5
RVA_SINGLETON = 0xf6c80
RVA_INIT = 0xf1030

pe = pefile.PE(SRC)
img = bytearray(open(SRC, 'rb').read())

def rva_to_off(rva):
    return pe.get_offset_from_rva(rva)

# 1) Skip synchronous init call in DllMain: patch 5-byte call with NOPs.
call_off = rva_to_off(RVA_CALL_F1030)
assert img[call_off] == 0xE8, hex(img[call_off])
img[call_off:call_off + 5] = b'\x90' * 5

# 2) Add executable section for trampoline.
new_rva = (pe.sections[-1].VirtualAddress + pe.sections[-1].Misc_VirtualSize + 0xFFF) & ~0xFFF
# align with SizeOfImage
assert new_rva >= pe.OPTIONAL_HEADER.SizeOfImage
# Build trampoline bytes at new_rva.
code_rva = new_rva
tramp = bytearray()
tramp += bytes.fromhex('48 89 5c 24 08')          # mov [rsp+8], rbx
tramp += bytes.fromhex('48 83 ec 28')             # sub rsp, 0x28
# call singleton
insn_rva = code_rva + len(tramp)
rel = (RVA_SINGLETON - (insn_rva + 5))
tramp += b'\xe8' + struct.pack('<i', rel)
tramp += bytes.fromhex('48 89 c1')                # mov rcx, rax
insn_rva = code_rva + len(tramp)
rel = (RVA_INIT - (insn_rva + 5))
tramp += b'\xe8' + struct.pack('<i', rel)
tramp += bytes.fromhex('48 83 c4 28')             # add rsp, 0x28
insn_rva = code_rva + len(tramp)
rel = (RVA_INITTHREAD_NEXT - (insn_rva + 5))
tramp += b'\xe9' + struct.pack('<i', rel)

# 3) Patch InitThread entry with jmp to trampoline.
init_off = rva_to_off(RVA_INITTHREAD)
old = bytes(img[init_off:init_off + 5])
assert old == bytes.fromhex('48 89 5c 24 08'), old.hex()
rel = (code_rva - (RVA_INITTHREAD + 5))
img[init_off:init_off + 5] = b'\xe9' + struct.pack('<i', rel)

# 4) Add section via pefile (captures section table / headers / image size changes).
pe = pefile.PE(data=bytes(img))
# pad trampoline to file alignment
raw = bytes(tramp)
raw_size = (len(raw) + 0x1FF) & ~0x1FF
raw_padded = raw + b'\xcc' * (raw_size - len(raw))
sec = pefile.SectionStructure(pe.__IMAGE_SECTION_HEADER_format__)
sec.Name = b'.wing\0\0\0'
sec.VirtualSize = len(raw)
sec.VirtualAddress = new_rva
sec.SizeOfRawData = raw_size
sec.PointerToRawData = ((len(img) + 0x1FF) & ~0x1FF)
sec.PointerToRelocations = 0
sec.PointerToLinenumbers = 0
sec.NumberOfRelocations = 0
sec.NumberOfLinenumbers = 0
sec.Characteristics = 0x60000020  # CODE | EXECUTE | READ
# Write through pefile internals: append section header and data.
pe.__data__ = bytearray(pe.__data__)
# Pad to raw pointer
if len(pe.__data__) < sec.PointerToRawData:
    pe.__data__.extend(b'\0' * (sec.PointerToRawData - len(pe.__data__)))
pe.__data__.extend(raw_padded)
# Append section header at end of section header area
# pefile stores section headers as array; use add_section on a fresh PE then copy layout is messy.
# Instead manually update PE header fields.
num_sections_off = pe.DOS_HEADER.e_lfanew + 6
old_num = struct.unpack_from('<H', pe.__data__, num_sections_off)[0]
assert old_num == len(pe.sections)
struct.pack_into('<H', pe.__data__, num_sections_off, old_num + 1)
# SizeOfImage optional header offset: e_lfanew + 4 + 20 + 56 (PE32+)
opt_off = pe.DOS_HEADER.e_lfanew + 4 + 20
size_of_image_off = opt_off + 56
new_size = (new_rva + len(raw) + 0xFFF) & ~0xFFF
struct.pack_into('<I', pe.__data__, size_of_image_off, new_size)
# Section header table end = optional header offset + SizeOfOptionalHeader
section_table = opt_off + pe.FILE_HEADER.SizeOfOptionalHeader
hdr_off = section_table + old_num * 40
hdr = struct.pack('<8sIIIIIIHHI',
                  b'.wing\0\0\0', len(raw), new_rva, raw_size, sec.PointerToRawData,
                  0, 0, 0, 0, 0x60000020)
pe.__data__[hdr_off:hdr_off + 40] = hdr

os.makedirs(os.path.dirname(OUT), exist_ok=True)
with open(OUT, 'wb') as f:
    f.write(pe.__data__)
print('patched', OUT, 'trampoline_rva', hex(new_rva), 'tramp', tramp.hex(), 'size', len(pe.__data__))
