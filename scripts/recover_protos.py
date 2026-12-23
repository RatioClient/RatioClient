#!/usr/bin/env python3
"""Recover serialized FileDescriptorProto blobs embedded in compiled binaries.

gRPC C++ code generation embeds each service's serialized FileDescriptorProto as a
string literal in the binary. This script scans for candidate starts
(field 1 "name" = <something>.proto), walks the protobuf wire format to find the
message end, validates by re-serialization, and dumps a reconstructed .proto text.
"""
import os
import re
import sys

from google.protobuf import descriptor_pb2

TYPE_NAMES = {
    1: "double", 2: "float", 3: "int64", 4: "uint64", 5: "int32", 6: "fixed64",
    7: "fixed32", 8: "bool", 9: "string", 10: "group", 11: "message", 12: "bytes",
    13: "uint32", 14: "enum", 15: "sfixed32", 16: "sfixed64", 17: "sint32", 18: "sint64",
}
LABELS = {1: "optional", 2: "required", 3: "repeated"}


def read_varint(buf, pos):
    result = 0
    shift = 0
    while True:
        if pos >= len(buf):
            raise IndexError
        b = buf[pos]
        pos += 1
        result |= (b & 0x7F) << shift
        if not (b & 0x80):
            return result, pos
        shift += 7
        if shift > 63:
            raise ValueError("varint too long")


def walk_message(buf, pos, hard_end):
    """Walk wire-format fields; return last cleanly-parsed end offset."""
    last_good = pos
    while pos < hard_end:
        try:
            tag, pos = read_varint(buf, pos)
        except (IndexError, ValueError):
            break
        field_no, wt = tag >> 3, tag & 7
        if field_no == 0 or field_no > 500000 or wt not in (0, 1, 2, 5):
            break
        try:
            if wt == 0:
                _, pos = read_varint(buf, pos)
            elif wt == 1:
                pos += 8
            elif wt == 5:
                pos += 4
            else:
                ln, pos = read_varint(buf, pos)
                if ln > 100_000_000 or pos + ln > len(buf):
                    break
                pos += ln
        except (IndexError, ValueError):
            break
        last_good = pos
    return last_good


def find_candidates(buf):
    """Find offsets where a FileDescriptorProto likely starts."""
    out = []
    for m in re.finditer(rb"\x0a([\x01-\x30])([A-Za-z0-9_./-]{2,60}?\.proto)", buf):
        ln = m.group(1)[0]
        name = m.group(2)
        if ln == len(name) and not name.endswith(b".pb.cc"):
            out.append((m.start(), name.decode()))
    return out


def extract(buf, start):
    """Extract and validate one descriptor starting at `start`."""
    end = walk_message(buf, start, len(buf))
    end = max(end, start + 64)
    end = min(end, start + 200_000)
    floor = start + 8
    best = None
    for cut in range(end, floor, -1):
        try:
            fd = descriptor_pb2.FileDescriptorProto.FromString(bytes(buf[start:cut]))
        except Exception:
            continue
        if not (fd.name.endswith(".proto") and (fd.message_type or fd.service or fd.enum_type)):
            continue
        try:
            if fd.SerializeToString() == bytes(buf[start:cut]):
                best = (cut, fd)
                break
        except Exception:
            continue
    return best


def render_enum(e, indent):
    lines = [f"{indent}enum {e.name} {{"]
    for v in e.value:
        lines.append(f"{indent}  {v.name} = {v.number};")
    lines.append(f"{indent}}}")
    return lines


def render_message(msg, indent):
    lines = [f"{indent}message {msg.name} {{"]
    for nested in msg.nested_type:
        lines += render_message(nested, indent + "  ")
    for e in msg.enum_type:
        lines += render_enum(e, indent + "  ")
    for f in msg.field:
        label = LABELS.get(f.label, "")
        if f.type in (11, 14):
            tname = f.type_name.lstrip(".")
        else:
            tname = TYPE_NAMES.get(f.type, f"type{f.type}")
        lab = f"{label} " if label else ""
        lines.append(f"{indent}  {lab}{tname} {f.name} = {f.number};")
    lines.append(f"{indent}}}")
    return lines


def render_proto(fd, source):
    lines = [
        f"// Recovered from {source} (serialized FileDescriptorProto embedded in the binary).",
        f"// Formatting reconstructed; field names, numbers and types are as recovered.",
        "",
    ]
    if fd.syntax:
        lines.append(f'syntax = "{fd.syntax}";')
        lines.append("")
    if fd.package:
        lines.append(f"package {fd.package};")
        lines.append("")
    for dep in fd.dependency:
        lines.append(f'import "{dep}";')
    if fd.dependency:
        lines.append("")
    for e in fd.enum_type:
        lines += render_enum(e, "")
        lines.append("")
    for msg in fd.message_type:
        lines += render_message(msg, "")
        lines.append("")
    for svc in fd.service:
        lines.append(f"service {svc.name} {{")
        for m in svc.method:
            lines.append(f"  rpc {m.name}({m.input_type.lstrip('.')}) returns ({m.output_type.lstrip('.')});")
        lines.append("}")
        lines.append("")
    return "\n".join(lines).rstrip() + "\n"


def main(binary_path, out_dir):
    buf = open(binary_path, "rb").read()
    seen = set()
    count = 0
    base = os.path.basename(binary_path)
    for start, name in find_candidates(buf):
        if name in seen or name.startswith("google/protobuf/"):
            continue
        hit = extract(buf, start)
        if not hit:
            continue
        cut, fd = hit
        seen.add(name)
        count += 1
        text = render_proto(fd, base)
        dest = os.path.join(out_dir, name)
        os.makedirs(os.path.dirname(dest), exist_ok=True)
        with open(dest, "w") as w:
            w.write(text)
        services = ", ".join(s.name for s in fd.service) or "-"
        msgs = len(fd.message_type)
        print(f"{name}: {cut - start} bytes, {msgs} messages, services: {services}")
    print(f"total recovered: {count} from {base}")


if __name__ == "__main__":
    main(sys.argv[1], sys.argv[2])
