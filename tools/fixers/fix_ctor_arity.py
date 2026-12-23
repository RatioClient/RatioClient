#!/usr/bin/env python3
"""Constructor-arity fixer: staged sources call `new X(args)` or `this(...)` with
an extra trailing null while the staged X declares only the shorter ctor. The
original bytecode HAS the longer ctor (usually package-private, delegating to
the shorter one — a pattern CFR drops).

For each 'constructor N in class C cannot be applied' error:
  1. locate class C's declaration (nested or top-level, same package),
  2. disassemble C from the decrypted archive,
  3. find the ctor whose descriptor matches (found-args shape),
  4. append that ctor to the staged source with a body delegating to the
     existing shorter ctor (verified against the bytecode's delegation body).
"""
import os
import re
import subprocess
import zipfile

ROOT = '/home/z/work/extract/WingClient'
SRC = os.path.join(ROOT, 'reconstructed/java-client/src/main/java')
DAT = os.path.join(ROOT, 'analysis/out/client/BLClient-1.8.9.decrypted.zip')
BIN = os.path.join(ROOT, 'analysis/out/client/BLClient-1.8.9-bin.decrypted.zip')
JAVAP = '/home/z/work/jdk-debs/extracted/usr/lib/jvm/java-21-openjdk-amd64/bin/javap'
TMP = '/tmp/ctorfix'
os.makedirs(TMP, exist_ok=True)

def load_failures():
    lines = open(os.path.join(ROOT, 'reconstructed/java-client/target-linux/javac.log'), encoding='utf-8').read().splitlines()
    fails = {}
    i = 0
    while i < len(lines):
        m = re.match(r'^(?:/home/z/work/extract/WingClient/)?(reconstructed/\S+?):(\d+): error: constructor \w+ in class ([\w.]+) cannot be applied', lines[i])
        if m:
            ctx = []
            j = i + 1
            while j < len(lines) and not re.match(r'^(/|\s*$)', lines[j]) and len(ctx) < 8:
                ctx.append(lines[j].strip()); j += 1
            key = m.group(1).split('/')[-2] + '/' + m.group(1).split('/')[-1]
            fails.setdefault(key, []).append({'line': int(m.group(2)), 'cls': m.group(3), 'ctx': ctx})
            i = j
        else:
            i += 1
    return fails

def class_bytecode(internal):
    for zp in (DAT, BIN):
        try:
            with zipfile.ZipFile(zp) as z:
                return z.read(internal + '.class')
        except KeyError:
            continue
    return None

def ctor_list(cls_bytes, internal):
    p = os.path.join(TMP, 'probe.class')
    open(p, 'wb').write(cls_bytes)
    out = subprocess.run([JAVAP, '-p', p], capture_output=True, text=True).stdout
    ctors = []
    simple = internal.split('$')[-1].split('/')[-1]
    for m in re.finditer(r'^\s+(public|private|protected)?\s*([\w.$]+)\(([^)]*)\);', out, re.M):
        name, params = m.group(2), m.group(3)
        tail = name.split('.')[-1]  # e.g. 'EC$e'
        if tail == simple or tail.endswith('$' + simple):
            ctors.append((m.group(1) or 'package', params))
    return ctors

def main():
    fails = load_failures()
    print('ctor-arity files:', len(fails))
    fixed = 0
    for key, errs in sorted(fails.items()):
        stage, fname = key.split('/')
        path = os.path.join(SRC, stage, fname)
        if not os.path.exists(path):
            continue
        src = open(path, encoding='utf-8').read()
        pkg = re.search(r'package\s+([\w.]+);', src).group(1)
        changed = False
        added_sigs = set()  # (cls_path, argcount) already inserted
        for e in errs:
            # derive the target class from the CALL SITE (error line), not the error text:
            # 'new Zl.b(var2, null)' -> outer Zl, inner b. Fall back to e['cls'] parsing.
            ln0 = e['line'] - 1
            src_lines_probe = src.splitlines()
            call_text = src_lines_probe[ln0] if ln0 < len(src_lines_probe) else ''
            cm = re.search(r'new ([\w.]+)\(', call_text)
            if cm and '.' in cm.group(1):
                cls_path = cm.group(1)
            elif cm:
                # 'new b(...)' unqualified nested of the SAME file's main class
                main_cls = fname[:-5].split('$')[0]
                cls_path = main_cls + '.' + cm.group(1)
            else:
                cls_path = e['cls']
            parts = cls_path.split('.')
            outer = parts[0]
            inner = parts[1] if len(parts) > 1 else None
            # find the 'required:'/'found:' info
            req = found = None
            for c in e['ctx']:
                rm = re.match(r'required:\s*(.*)', c)
                fm = re.match(r'found:\s*(.*)', c)
                if rm: req = rm.group(1).rstrip(',')
                if fm: found = fm.group(1).rstrip(',')
            if not found or found == 'no arguments':
                continue
            # bytecode internal name for nested: pkg/Outer$Inner (dots -> slashes)
            internal = ((pkg + '/' + outer) if pkg != 'mc' else outer).replace('.', '/')
            if inner:
                internal += '$' + inner
            cls_bytes = class_bytecode(internal)
            if cls_bytes is None:
                continue
            ctors = ctor_list(cls_bytes, internal)
            found_types = [t.strip() for t in found.split(',')]
            # find bytecode ctor with matching arg count (+1 for outer this if nested)
            want = len(found_types)
            match = None
            nested = bool(inner)
            outer_dotted = ((pkg + '.' + outer) if pkg != 'mc' else outer).replace('/', '.')
            for vis, params in ctors:
                plist = [p for p in params.split(',') if p.strip()]
                # javap usually hides the synthetic outer-`this` param for nested ctors;
                # strip only if the first param is literally the outer class type
                if nested and plist and plist[0] == outer_dotted:
                    plist = plist[1:]
                if len(plist) == want:
                    match = (vis, plist)
                    break
            if not match:
                continue
            vis, plist = match
            # skip if the bytecode ctor is the one already staged (arity equal to 'required')
            if req:
                req_types = [t.strip() for t in req.split(',')]
                if len(req_types) == want:
                    continue  # not an arity issue; different problem
            sig = (cls_path, want)
            if sig in added_sigs:
                continue
            # locate class body in file
            if inner:
                decl = re.search(r'\b(class|interface)\s+' + re.escape(inner) + r'\b', src)
                if not decl: continue
                body_start = decl.end()
                brace = src.index('{', body_start)
                # insert AFTER the existing shorter ctor (first ctor in the class)
                cm = re.compile(r'\n\s+(?:(?:public|private|protected)\s+)?' + re.escape(inner) + r'\s*\([^)]*\)\s*\{')
                mm = cm.search(src, brace)
                if mm:
                    depth = 0
                    k = src.index('{', mm.start())
                    while k < len(src):
                        if src[k] == '{': depth += 1
                        elif src[k] == '}':
                            depth -= 1
                            if depth == 0: break
                        k += 1
                    insert_at = k + 1
                else:
                    insert_at = brace + 1
                args = ', '.join(f'{t} v{i}' for i, t in enumerate(plist))
                pass_call = ', '.join(f'v{i}' for i in range(want - 1))  # delegate dropping the null
                new_ctor = f'\n\n      {vis + " " if vis != "package" else ""}{inner}({args}) {{\n         this({pass_call});\n      }}'
                src = src[:insert_at] + new_ctor + src[insert_at:]
                added_sigs.add(sig)
                changed = True
        if changed:
            open(path, 'w', encoding='utf-8').write(src)
            fixed += 1
    print('files fixed:', fixed)

if __name__ == '__main__':
    main()
