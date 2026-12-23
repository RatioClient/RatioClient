#!/usr/bin/env python3
"""Enum-switch synthetic class fixer: CFR writes '// $VF: synthetic class' holders
with the static initializer but DROPS the 'static final int[] NAME;' field
declarations. The original bytecode (decrypted archive) has them.

For each failing synthetic class:
  - disassemble the class from the dat archive,
  - list its static final int[] fields,
  - insert the declarations right before the static block.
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
TMP = '/tmp/swfix'
os.makedirs(TMP, exist_ok=True)

def load_failures():
    lines = open(os.path.join(ROOT, 'reconstructed/java-client/target-linux/javac.log'), encoding='utf-8').read().splitlines()
    fails = {}
    i = 0
    while i < len(lines):
        m = re.match(r'^(?:/home/z/work/extract/WingClient/)?(reconstructed/\S+?):(\d+): error: cannot find symbol', lines[i])
        if m:
            key = m.group(1).split('/')[-2] + '/' + m.group(1).split('/')[-1]
            fails.setdefault(key, set()).add(int(m.group(2)))
            i += 1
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

def static_int_array_fields(cls_bytes):
    p = os.path.join(TMP, 'probe.class')
    open(p, 'wb').write(cls_bytes)
    out = subprocess.run([JAVAP, '-p', p], capture_output=True, text=True).stdout
    fields = []
    for m in re.finditer(r'^\s+static final int\[\]\s+(\w+);', out, re.M):
        fields.append(m.group(1))
    return fields

def main():
    fails = load_failures()
    fixed = 0
    for key in sorted(fails):
        stage, fname = key.split('/')
        path = os.path.join(SRC, stage, fname)
        if not os.path.exists(path):
            continue
        src = open(path, encoding='utf-8').read()
        if '$VF: synthetic class' not in src:
            continue  # different cannot-find-symbol cause
        pkg = re.search(r'package\s+([\w.]+);', src).group(1)
        declared = fname[:-5]
        internal = ((pkg + '/' + declared) if pkg != 'mc' else declared).replace('.', '/')
        cls_bytes = class_bytecode(internal)
        if cls_bytes is None:
            continue
        fields = static_int_array_fields(cls_bytes)
        if not fields:
            continue
        # which fields are missing from source?
        missing = [f for f in fields if not re.search(r'\bint\[\]\s+' + re.escape(f) + r'\s*;', src)]
        if not missing:
            continue
        decls = '\n'.join(f'   static final int[] {f};' for f in missing)
        # insert before the static block
        sm = re.search(r'\n\s*static\s*\{', src)
        if not sm:
            continue
        src = src[:sm.start()] + '\n' + decls + '\n' + src[sm.start():]
        open(path, 'w', encoding='utf-8').write(src)
        fixed += 1
    print('enum-switch synthetic classes fixed:', fixed)

if __name__ == '__main__':
    main()
