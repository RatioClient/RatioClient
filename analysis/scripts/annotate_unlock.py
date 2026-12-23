import pefile, re
from capstone import *

p = r'D:\Badlion\Launcher\Badlion Client\native-modules\badlion_electron.dll'
pe = pefile.PE(p)
base = pe.OPTIONAL_HEADER.ImageBase

def get_str(va):
    rva = va - base
    try:
        data = pe.get_data(rva, 200)
    except Exception:
        return None
    # c-string
    z = data.find(b'\x00')
    if z > 0 and all(32 <= b < 127 or b in (9,10,13) for b in data[:z]):
        return data[:z].decode('latin1')
    return data[:32].hex()

rva = 0xfe710
md = Cs(CS_ARCH_X86, CS_MODE_64)
data = pe.get_data(rva, 0x460)
for i in md.disasm(data, base + rva):
    if 'rip +' in i.op_str or 'rip -' in i.op_str:
        m = re.search(r'rip \+ (0x[0-9a-f]+)', i.op_str)
        if m:
            target = i.address + i.size + int(m.group(1), 16)
            s = get_str(target)
            if s and len(s) >= 2 and all(32 <= ord(c) < 127 or c in '\t\r\n' for c in s[:len(s)]):
                print(f'{i.address:x}: {i.mnemonic} {i.op_str} -> {target:x} {s!r}')
        else:
            print(f'{i.address:x}: {i.mnemonic} {i.op_str}')
    if i.mnemonic == 'ret' and i.address > base + rva + 40:
        break
