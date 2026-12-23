#!/usr/bin/env python3
"""Ambiguous-reference fixer: 'this.a(null)' / 'var.a(null)' calls where obfuscated
overload names collide after decompilation.

Resolution authority = original bytecode: the failing call site's enclosing class
exists in the decrypted dat archive; we disassemble it, find the corresponding
invoke* of method `a` (or the reported name) with a null (aconst_null) argument,
read the exact parameter type from the descriptor, and rewrite the call with an
explicit cast: a((ExactType)null).

For 'a("str", null)' shapes with Integer/Double rivals we likewise resolve the
descriptor's second parameter.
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
TMP = '/tmp/ambfix'
os.makedirs(TMP, exist_ok=True)

def load_failures():
    lines = open(os.path.join(ROOT, 'reconstructed/java-client/target-linux/javac.log'), encoding='utf-8').read().splitlines()
    fails = {}
    i = 0
    while i < len(lines):
        m = re.match(r'^(?:/home/z/work/extract/WingClient/)?(reconstructed/\S+?):(\d+): error: reference to (\w+) is ambiguous', lines[i])
        if m:
            key = m.group(1).split('/')[-2] + '/' + m.group(1).split('/')[-1]
            fails.setdefault(key, []).append({'line': int(m.group(2)), 'method': m.group(3)})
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

def resolve_null_call(cls_bytes, method_name, cls_simple):
    """Find invokes of `method_name` fed by aconst_null and return the parameter type
    (dotted) from the descriptor — the FIRST such call in code order."""
    p = os.path.join(TMP, 'probe.class')
    open(p, 'wb').write(cls_bytes)
    out = subprocess.run([JAVAP, '-p', '-c', p], capture_output=True, text=True).stdout
    # pattern: aconst_null ... invoke(kind) #N // Method name:(Lpkg/Cls;)V
    pat = re.compile(
        r'aconst_null\s*\n\s*\d+: invoke(?:special|virtual|interface)\s+#\d+\s+// Method '
        + re.escape(method_name) + r':\(([^)]*)\)', re.M)
    m = pat.search(out)
    if not m:
        # also match pattern: aload X \n aconst_null \n invoke
        pat2 = re.compile(
            r'aconst_null\s*\n\s*\d+: invoke(?:special|virtual|interface)\s+#\d+\s+// Method '
            + re.escape(method_name) + r':\(([^)]*)\)', re.M)
        m = pat2.search(out)
    if not m:
        return None
    desc = m.group(1)
    # params list — take the one matching the null position; javap gives full list.
    # For single-param (Lx/y;) return dotted; for multi-param return list.
    params = re.findall(r'L([^;]+);', desc)
    dotted = [t.replace('/', '.') for t in params]
    return dotted

def type_to_source(dotted):
    """net.badlion.a.Mx$b -> Mx.b (nested uses $, source uses .); drop own package
    when same-package (net.badlion.a) since files import mc.* but siblings resolve."""
    if '$' in dotted:
        outer, inner = dotted.rsplit('$', 1)
        simple = outer.split('.')[-1] + '.' + inner
    else:
        simple = dotted.split('.')[-1]
    return simple

def main():
    fails = load_failures()
    print('ambiguous files:', len(fails))
    fixed = 0
    for key, errs in sorted(fails.items()):
        stage, fname = key.split('/')
        path = os.path.join(SRC, stage, fname)
        if not os.path.exists(path):
            continue
        # class internal name: package from file + declared name (strip $inner from fname)
        pkg = re.search(r'package\s+([\w.]+);', open(path, encoding='utf-8').read()).group(1)
        declared = fname[:-5]
        if '$' in declared:
            declared_main = declared.split('$')[0]
        else:
            declared_main = declared
        internal = ((pkg + '/' + declared_main) if pkg != 'mc' else declared_main).replace('.', '/')
        cls_bytes = class_bytecode(internal)
        if cls_bytes is None:
            continue
        src_lines = open(path, encoding='utf-8').read().splitlines()
        changed = False
        for e in errs:
            ln = e['line'] - 1
            if ln >= len(src_lines):
                continue
            text = src_lines[ln]
            meth = e['method']
            dotted = resolve_null_call(cls_bytes, meth, declared_main)
            if not dotted:
                continue
            # single null arg case: call shape `NAME(null)` or `expr.NAME(null)`
            if re.search(r'\b' + re.escape(meth) + r'\(null\)', text):
                tgt = type_to_source(dotted[0]) if len(dotted) == 1 else None
                if len(dotted) > 1:
                    # find which param is null: assume literal null count == 1 and its index
                    tgt = type_to_source(dotted[-1])  # heuristic: null is trailing
                    if len(re.findall(r'\bnull\b', text)) != 1:
                        continue
                if tgt:
                    new = re.sub(r'\b' + re.escape(meth) + r'\(null\)',
                                 f'{meth}(({tgt})null)', text, count=1)
                    if new != text:
                        src_lines[ln] = new
                        changed = True
        if changed:
            open(path, 'w', encoding='utf-8').write('\n'.join(src_lines) + '\n')
            fixed += 1
    print('files fixed:', fixed)

if __name__ == '__main__':
    main()
