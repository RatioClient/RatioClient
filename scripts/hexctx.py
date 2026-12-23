#!/usr/bin/env python3
"""Hexdump context around every occurrence of a needle in a binary."""
import sys

buf = open(sys.argv[1], "rb").read()
needle = sys.argv[2].encode()
width = int(sys.argv[3]) if len(sys.argv) > 3 else 80
pos = 0
n = 0
while True:
    idx = buf.find(needle, pos)
    if idx == -1:
        break
    n += 1
    lo = max(0, idx - 24)
    hi = min(len(buf), idx + len(needle) + width)
    chunk = buf[lo:hi]
    hexs = " ".join(f"{b:02x}" for b in chunk)
    asc = "".join(chr(b) if 32 <= b < 127 else "." for b in chunk)
    print(f"== occurrence {n} @ {idx:#x}")
    print(f"  {hexs}")
    print(f"  |{asc}|")
    pos = idx + len(needle)
print(f"total: {n}")
