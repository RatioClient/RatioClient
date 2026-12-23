#!/usr/bin/env python3
"""Dump PE version-info, signature and header facts for an executable."""
import sys
import pefile

path = sys.argv[1]
p = pefile.PE(path, fast_load=False)

print("== Version info ==")
if hasattr(p, "FileInfo"):
    for fi in p.FileInfo:
        for entry in fi:
            key = entry.Key.decode(errors="replace") if isinstance(entry.Key, bytes) else str(entry.Key)
            if key == "StringFileInfo":
                for st in entry.StringTable:
                    for k, v in st.entries.items():
                        kk = k.decode(errors="replace")
                        vv = v.decode(errors="replace")
                        print(f"{kk} = {vv}")
            elif key == "VarFileInfo":
                for var in entry.Var:
                    print("Var:", var)

print("== Header ==")
print("Machine: 0x%x" % p.FILE_HEADER.Machine)
print("Subsystem: %d" % p.OPTIONAL_HEADER.Subsystem)
ts = p.OPTIONAL_HEADER.Header.TimeDateStamp
import datetime
print("Header timestamp: %s (unix %d)" % (datetime.datetime.utcfromtimestamp(ts), ts))

sec_dir = p.OPTIONAL_HEADER.DATA_DIRECTORY[pefile.DIRECTORY_ENTRY["IMAGE_DIRECTORY_ENTRY_SECURITY"]]
print("Authenticode: size=%d" % sec_dir.Size if sec_dir.VirtualAddress else "Authenticode: none")

print("== Sections ==")
for s in p.sections:
    print(s.Name.decode(errors="replace").rstrip("\x00"), "vsize=%d rawsize=%d entropy=%.2f" % (s.Misc_VirtualSize, s.SizeOfRawData, s.get_entropy()))
