import pefile, re, sys
from capstone import *

p = r'D:\Badlion\Launcher\Badlion Client\native-modules\badlion_electron.dll'
pe = pefile.PE(p)
base = pe.OPTIONAL_HEADER.ImageBase
md = Cs(CS_ARCH_X86, CS_MODE_64)

def get_str(va):
    try:
        data = pe.get_data(va - base, 200)
    except Exception:
        return None
    z = data.find(b'\x00')
    if z > 0:
        try:
            s = data[:z].decode('latin1')
            if all(32 <= ord(c) < 127 or c in '\t\r\n' for c in s):
                return s
        except Exception:
            pass
    return None

def dis(va, n=0x200):
    print(f'=== {va:x} ===')
    data = pe.get_data(va - base, n)
    count = 0
    for i in md.disasm(data, va):
        line = f'{i.address:x}: {i.mnemonic:8s} {i.op_str}'
        m = re.search(r'rip \+ (0x[0-9a-f]+)', i.op_str)
        if m:
            t = i.address + i.size + int(m.group(1), 16)
            s = get_str(t)
            if s and len(s) >= 2:
                line += f'   ; {t:x} {s!r}'
        print(line)
        count += 1
        if i.mnemonic == 'ret' and i.address >= va + 10:
            pass
        if count >= 260:
            break

for arg in sys.argv[1:]:
    dis(int(arg, 16), int(sys.argv[-1], 16) if False else 0x200)
