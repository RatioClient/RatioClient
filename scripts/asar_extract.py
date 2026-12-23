#!/usr/bin/env python3
"""Minimal asar archive extractor (no external dependencies).

asar format: 8-byte size pickle, then a pickle-wrapped JSON header, then file payloads.
"""
import json
import os
import struct
import sys


def main(archive, out_dir):
    f = open(archive, "rb")
    f.seek(4)
    header_size = struct.unpack("<I", f.read(4))[0]
    f.seek(12)
    pickle_len = struct.unpack("<I", f.read(4))[0]
    f.seek(16)
    header = json.loads(f.read(pickle_len))
    data_start = 8 + header_size

    files = {}

    def walk(node, prefix=""):
        if "files" in node:
            for name, child in node["files"].items():
                walk(child, prefix + "/" + name)
        elif "offset" in node:
            files[prefix] = (int(node["offset"]), node["size"], node.get("executable", False))

    walk(header)
    count = len(files)
    print(f"header files: {count}")

    for rel, (off, size, executable) in files.items():
        f.seek(data_start + off)
        dest = os.path.join(out_dir, rel.lstrip("/"))
        os.makedirs(os.path.dirname(dest), exist_ok=True)
        with open(dest, "wb") as w:
            w.write(f.read(size))
        if executable:
            os.chmod(dest, 0o755)
    print(f"extracted {count} files to {out_dir}")


if __name__ == "__main__":
    main(sys.argv[1], sys.argv[2])
