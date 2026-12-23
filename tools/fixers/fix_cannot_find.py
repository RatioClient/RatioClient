#!/usr/bin/env python3
"""Cannot-find-symbol fixer for two bytecode-verifiable shapes:

  1) Missing instance fields: ctor does `this.X = var;` and methods use X, but
     CFR dropped the field declaration. Bytecode shows `final T X;`.
     -> insert `private final T X;` (or package-private per bytecode) after class brace.

  2) `Object varN = cond ? ImmutableMap.of() : map.get(...)` where bytecode's
     local is really a Map (checkcast/Map method calls). CFR typed it Object.
     -> retype the local to Map (raw) since members are called on it.

Only rewrites what the decrypted archive proves.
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
TMP = '/tmp/cnffix'
os.makedirs(TMP, exist_ok=True)

def load_failures():
    lines = open(os.path.join(ROOT, 'reconstructed/java-client/target-linux/javac.log'), encoding='utf-8').read().splitlines()
    fails = {}
    i = 0
    while i < len(lines):
        m = re.match(r'^(?:/home/z/work/extract/WingClient/)?(reconstructed/\S+?):(\d+): error: cannot find symbol', lines[i])
        if m:
            ctx = []
            j = i + 1
            while j < len(lines) and not re.match(r'^(/|\s*$)', lines[j]) and len(ctx) < 7:
                ctx.append(lines[j].strip()); j += 1
            key = m.group(1).split('/')[-2] + '/' + m.group(1).split('/')[-1]
            fails.setdefault(key, []).append({'line': int(m.group(2)), 'ctx': ctx})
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

def bytecode_fields(cls_bytes):
    p = os.path.join(TMP, 'probe.class')
    open(p, 'wb').write(cls_bytes)
    out = subprocess.run([JAVAP, '-p', p], capture_output=True, text=True).stdout
    fields = []
    for m in re.finditer(r'^\s+(?:(public|private|protected|final|static|volatile|transient)\s+)*([\w.$]+)\s+(\w+);', out, re.M):
        mods, ftype, fname = m.group(0).strip(), m.group(2), m.group(3)
        if fname in ('args',):  # skip noise
            continue
        vis = 'private' if 'private' in mods else 'public' if 'public' in mods else 'package'
        fields.append((vis, 'final' in mods, ftype, fname))
    return fields

def dotted_to_source(t):
    t = t.replace('/', '.')
    if '$' in t:
        outer, inner = t.rsplit('$', 1)
        t = outer + '.' + inner
    return t

def fix_missing_fields(path, src, pkg, declared, errs):
    internal = ((pkg + '/' + declared) if pkg != 'mc' else declared).replace('.', '/')
    cls_bytes = class_bytecode(internal)
    if cls_bytes is None:
        return src, False
    fields = bytecode_fields(cls_bytes)
    changed = False
    for vis, is_final, ftype, fname in fields:
        if re.search(r'\b' + re.escape(fname) + r'\s*;', src):
            continue  # declared already
        # is it used in source?
        if not re.search(r'this\.' + re.escape(fname) + r'\b', src):
            continue
        fdecl = f'   {vis}{" final" if is_final else ""} {dotted_to_source(ftype)} {fname};\n'
        # insert after the class opening brace
        cm = re.search(r'\n\s*(?:@\w+\([^)]*\)\s*)?class\s+' + re.escape(declared) + r'\b[^\{]*\{', src)
        if not cm:
            continue
        insert_at = cm.end()
        src = src[:insert_at] + '\n' + fdecl + src[insert_at:]
        changed = True
    return src, changed

def fix_object_local(path, src, errs):
    """Retype `Object varN = ...` to `Map varN = ...` when members like
    containsKey/get/put are invoked on it (bytecode local is a Map)."""
    lines = src.splitlines()
    changed = False
    for e in errs:
        sym = [c for c in e['ctx'] if c.startswith('symbol:')]
        if not sym:
            continue
        mm = re.match(r'symbol:\s+method (\w+)', sym[0])
        if not mm:
            continue
        meth = mm.group(1)
        if meth not in ('containsKey', 'get', 'put', 'add', 'size'):
            continue
        loc = [c for c in e['ctx'] if c.startswith('location:')]
        vm = re.match(r'location: variable (\w+) of type Object', loc[0]) if loc else None
        if not vm:
            continue
        var = vm.group(1)
        # find decl `Object var = ...` before the use
        for back in range(e['line'] - 2, max(0, e['line'] - 60), -1):
            if re.match(r'\s*Object\s+' + re.escape(var) + r'\s*=', lines[back]):
                coll_type = 'Map' if meth in ('containsKey', 'get', 'put') else 'List'
                lines[back] = re.sub(r'\bObject\s+' + re.escape(var) + r'\s*=',
                                     f'{coll_type} {var} =', lines[back], count=1)
                changed = True
                break
    if changed:
        src = '\n'.join(lines) + ('\n' if not src.endswith('\n') else '')
    return src, changed

def main():
    fails = load_failures()
    fixed = 0
    for key in sorted(fails):
        stage, fname = key.split('/')
        path = os.path.join(SRC, stage, fname)
        if not os.path.exists(path):
            continue
        src = open(path, encoding='utf-8').read()
        pkg = re.search(r'package\s+([\w.]+);', src).group(1)
        declared = fname[:-5]
        src, ch1 = fix_object_local(path, src, fails[key])
        src, ch2 = fix_missing_fields(path, src, pkg, declared, fails[key])
        if ch1 or ch2:
            open(path, 'w', encoding='utf-8').write(src)
            fixed += 1
    print('cannot-find-symbol files fixed:', fixed)

if __name__ == '__main__':
    main()
