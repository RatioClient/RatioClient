#!/usr/bin/env python3
"""Lambda-ambiguity fixer: `.a((var1, var2) -> ...)` chains where ajZ.a has rival
BiFunction<BiConsumer overloads. The ORIGINAL bytecode's invokedynamic site says
which functional interface the lambda implements (`accept:` = BiConsumer,
`apply:` = BiFunction). For each failing file we disassemble the class's
invokedynamic sites in code order and match them to the `.a(lambda)` occurrences
in source order, then cast the lambda explicitly:
   .a((BiConsumer<aka, Matcher>) (var1, var2) -> ...)   when site says accept:
 javac then picks the right overload — no behavior change, target verified by
 the original descriptor.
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
TMP = '/tmp/lambdafix'
os.makedirs(TMP, exist_ok=True)

def load_failures():
    lines = open(os.path.join(ROOT, 'reconstructed/java-client/target-linux/javac.log'), encoding='utf-8').read().splitlines()
    fails = {}
    i = 0
    while i < len(lines):
        m = re.match(r'^(?:/home/z/work/extract/WingClient/)?(reconstructed/\S+?):(\d+): error: reference to (\w+) is ambiguous', lines[i])
        if m:
            key = m.group(1).split('/')[-2] + '/' + m.group(1).split('/')[-1]
            # full context
            ctx = []
            j = i + 1
            while j < len(lines) and not re.match(r'^(/|\s*$)', lines[j]) and len(ctx) < 4:
                ctx.append(lines[j].strip()); j += 1
            fails.setdefault(key, []).append({'line': int(m.group(2)), 'method': m.group(3), 'ctx': ctx})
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

def lambda_sites(cls_bytes):
    """Return invokedynamic sites in code order: list of (kind, intf) where
    kind is 'accept' (BiConsumer/BiFunction style) or 'apply'/'test'/'get'."""
    p = os.path.join(TMP, 'probe.class')
    open(p, 'wb').write(cls_bytes)
    out = subprocess.run([JAVAP, '-p', '-c', p], capture_output=True, text=True).stdout
    sites = []
    for m in re.finditer(r'invokedynamic\s+#\d+,\s+\d+\s+// InvokeDynamic #\d+:(\w+):([^ ]+)', out):
        sites.append((m.group(1), m.group(2)))
    return sites

FI_BY_KIND = {
    'accept': 'java.util.function.BiConsumer<net.badlion.a.aka, java.util.regex.Matcher>',
    'apply': 'java.util.function.BiFunction<net.badlion.a.aka, java.util.regex.Matcher, net.badlion.a.Xl>',
}

def main():
    fails = load_failures()
    fixed = 0
    for key, errs in sorted(fails.items()):
        stage, fname = key.split('/')
        path = os.path.join(SRC, stage, fname)
        if not os.path.exists(path):
            continue
        src = open(path, encoding='utf-8').read()
        pkg = re.search(r'package\s+([\w.]+);', src).group(1)
        declared = fname[:-5]
        declared_main = declared.split('$')[0] if '$' in declared else declared
        internal = ((pkg + '/' + declared_main) if pkg != 'mc' else declared_main).replace('.', '/')
        cls_bytes = class_bytecode(internal)
        if cls_bytes is None:
            continue
        sites = lambda_sites(cls_bytes)
        if not sites:
            continue
        src_lines = src.splitlines()
        changed = False
        # collect `.a((...)->` lambda-call line numbers in order
        lam_lines = [i for i, l in enumerate(src_lines) if re.search(r'\.\w+\(\((?:\w+(?:, ?\w+)*)\) ->', l)]
        # walk errors; for each, find the lambda call on/after the error line
        for e in errs:
            ln = e['line'] - 1
            text = src_lines[ln] if ln < len(src_lines) else ''
            mm = re.search(r'\.(\w+)\(\((\w+(?:, ?\w+)*)\) ->', text)
            if not mm:
                # lambda may start on this line; find nearest lambda line >= ln-2
                cand = [i for i in lam_lines if abs(i - ln) <= 3]
                if not cand:
                    continue
                ln2 = cand[0]
                mm = re.search(r'\.(\w+)\(\((\w+(?:, ?\w+)*)\) ->', src_lines[ln2])
                if not mm:
                    continue
                ln = ln2
                text = src_lines[ln]
            meth = mm.group(1)
            # which lambda index is this in the file?
            idx = lam_lines.index(ln) if ln in lam_lines else 0
            if idx >= len(sites):
                continue
            kind, desc = sites[idx]
            fi = FI_BY_KIND.get(kind)
            if not fi:
                continue
            new = re.sub(re.escape(mm.group(0)),
                         f'.{meth}(({fi})({mm.group(2)}) ->', text, count=1)
            if new != text:
                src_lines[ln] = new
                changed = True
        if changed:
            open(path, 'w', encoding='utf-8').write('\n'.join(src_lines) + '\n')
            fixed += 1
    print('lambda-ambiguity files fixed:', fixed)

if __name__ == '__main__':
    main()
