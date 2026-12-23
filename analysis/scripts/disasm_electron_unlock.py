import pefile
from capstone import *

p = r'D:\Badlion\Launcher\Badlion Client\native-modules\badlion_electron.dll'
pe = pefile.PE(p)
base = pe.OPTIONAL_HEADER.ImageBase

def dis(rva, n):
    md = Cs(CS_ARCH_X86, CS_MODE_64)
    md.detail = True
    data = pe.get_data(rva, n)
    for i in md.disasm(data, base + rva):
        print(f'{i.address:x}: {i.mnemonic:8s} {i.op_str}')
        if i.mnemonic == 'ret':
            break

for exp in pe.DIRECTORY_ENTRY_EXPORT.symbols:
    if exp.name and b'Unlock' in exp.name:
        print(exp.name, hex(exp.address), hex(base + exp.address))
        dis(exp.address, 0x1200)
