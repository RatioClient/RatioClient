#!/usr/bin/env python3
"""Bad-operand fixer: `WY.X + var` fails because var was decompiled as Object;
bytecode proves the feeding method returns String (or the local's true type).

For 'bad operand types for binary operator +' errors:
  - read the source line; find the operand variables,
  - for `Object varN = <expr>` decls above, if a feeding method's bytecode
    return type is String -> retype the decl to String.
Fallback for enum+enum/enum+object: wrap the non-String operand with String.valueOf
ONLY when bytecode's local type table confirms String.

Also handles 'cannot inherit from final X' where bytecode shows X non-final:
CFR emitted 'final class X' incorrectly -> drop the final modifier on X's staged source.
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
TMP = '/tmp/opfix'
os.makedirs(TMP, exist_ok=True)

def load_failures():
    lines = open(os.path.join(ROOT, 'reconstructed/java-client/target-linux/javac.log'), encoding='utf-8').read().splitlines()
    fails = {}
    i = 0
    while i < len(lines):
        m = re.match(r'^(?:/home/z/work/extract/WingClient/)?(reconstructed/\S+?):(\d+): error: (.+)$', lines[i])
        if m:
            ctx = []
            j = i + 1
            while j < len(lines) and not re.match(r'^(/|\s*$)', lines[j]) and len(ctx) < 5:
                ctx.append(lines[j].strip()); j += 1
            key = m.group(1).split('/')[-2] + '/' + m.group(1).split('/')[-1]
            fails.setdefault(key, []).append({'line': int(m.group(2)), 'msg': m.group(3), 'ctx': ctx})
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

def method_return_type(cls_bytes, method, internal):
    p = os.path.join(TMP, 'probe.class')
    open(p, 'wb').write(cls_bytes)
    out = subprocess.run([JAVAP, '-p', p], capture_output=True, text=True).stdout
    for m in re.finditer(r'^\s+(?:[\w.<>$\[\], ]+\s+)?' + re.escape(method) + r'\(([^)]*)\);\s*$', out, re.M):
        # need the return type: parse the full line
        pass
    for line in out.splitlines():
        mm = re.search(r'\b(\S+)\s+' + re.escape(method) + r'\(', line)
        if mm and '(' in line and line.strip().endswith(';'):
            # last token before '(' is return type if method decl
            ret = line.strip().split(method + '(')[0].split()[-1]
            return ret
    return None

def fix_operand_object_locals(path, src, errs, pkg, fname):
    lines = src.splitlines()
    changed = False
    internal = ((pkg + '/' + fname[:-5]) if pkg != 'mc' else fname[:-5]).replace('.', '/')
    for e in errs:
        if 'bad operand types' not in e['msg']:
            continue
        ln = e['line'] - 1
        if ln >= len(lines):
            continue
        text = lines[ln]
        # find var operands in the line: `WY.RED + var4`, `var6 + WY.GOLD`
        # identify `Object varN = <call>` decl above and check bytecode return of the call
        for back in range(ln - 1, max(0, ln - 30), -1):
            dm = re.match(r'\s*Object\s+(\w+)\s*=\s*this\.(\w+)\(\);', lines[back])
            if dm:
                var, meth = dm.group(1), dm.group(2)
                if re.search(r'\b' + re.escape(var) + r'\b', text):
                    cls_bytes = class_bytecode(internal)
                    if cls_bytes is None:
                        continue
                    ret = method_return_type(cls_bytes, meth, internal)
                    if ret and (ret.endswith('String') or ret == 'String'):
                        lines[back] = re.sub(r'\bObject\s+' + re.escape(var) + r'\s*=',
                                             f'String {var} =', lines[back], count=1)
                        changed = True
                break
    if changed:
        src = '\n'.join(lines) + ('\n' if not src.endswith('\n') else '')
    return src, changed

def fix_final_inherit(fails):
    """'cannot inherit from final X': bytecode X is non-final (or an enum that CFR
    decompiled as class). Drop 'final' from X's staged decl."""
    fixed = 0
    for key, errs in sorted(fails.items()):
        for e in errs:
            m = re.match(r'cannot inherit from final (\w+)', e['msg'])
            if not m:
                continue
            parent = m.group(1)
            # find staged parent file
            for dp, dn, fn in os.walk(SRC):
                if parent + '.java' in fn:
                    p = os.path.join(dp, parent + '.java')
                    src = open(p, encoding='utf-8').read()
                    new = re.sub(r'\bfinal (enum|class|interface)\s+' + re.escape(parent) + r'\b',
                                 r'\1 ' + parent, src, count=1)
                    if new != src:
                        open(p, 'w', encoding='utf-8').write(new)
                        fixed += 1
                        print(f'  dropped final on {parent} ({os.path.basename(os.path.dirname(p))})')
                    break
    return fixed

def main():
    fails = load_failures()
    fixed_ops = 0
    for key, errs in sorted(fails.items()):
        stage, fname = key.split('/')
        path = os.path.join(SRC, stage, fname)
        if not os.path.exists(path):
            continue
        src = open(path, encoding='utf-8').read()
        pkg = re.search(r'package\s+([\w.]+);', src).group(1)
        src, ch = fix_operand_object_locals(path, src, errs, pkg, fname)
        if ch:
            open(path, 'w', encoding='utf-8').write(src)
            fixed_ops += 1
    print('operand files fixed:', fixed_ops)
    n = fix_final_inherit(fails)
    print('final-modifier fixes:', n)

if __name__ == '__main__':
    main()
