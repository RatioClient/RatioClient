#!/usr/bin/env python3
"""List PE export table entries for a DLL."""
import sys
import pefile

for path in sys.argv[1:]:
    p = pefile.PE(path)
    print(f"== {path}")
    if hasattr(p, "DIRECTORY_ENTRY_EXPORT"):
        for exp in p.DIRECTORY_ENTRY_EXPORT.symbols:
            name = exp.name.decode() if exp.name else f"#{exp.ordinal}"
            print(f"  {name}")
    else:
        print("  (no exports)")
