#!/usr/bin/env python3
"""Fix CFR-visibility artifacts: decompiled `private` members/classes whose
bytecode shows package-private access, using the decrypted archive as ground truth.

Handles the "a has private access in X" family: CFR often decompiles nested
static enums/classes as `private` while the original bytecode declares them
package-private (no modifier). Cross-class references then fail.

Strategy per failing file pair (user=X):
  - collect staged source of X, find nested types declared `private static ...`
  - read bytecode of X$N from dat zip via javap; package-private nested types
    appear as `class ... X$N` with no `public`/`private` prefix
  - rewrite `private static (final )?(enum|class|interface) N` -> drop `private `
"""
import json
import os
import re
import subprocess
import sys
import zipfile

ROOT = '/home/z/work/extract/WingClient'
SRC = os.path.join(ROOT, 'reconstructed/java-client/src/main/java')
DAT = os.path.join(ROOT, 'analysis/out/client/BLClient-1.8.9.decrypted.zip')
BIN = os.path.join(ROOT, 'analysis/out/client/BLClient-1.8.9-bin.decrypted.zip')
JAVAP = '/home/z/work/jdk-debs/extracted/usr/lib/jvm/java-21-openjdk-amd64/bin/javap'
TMP = '/tmp/visfix'
os.makedirs(TMP, exist_ok=True)

def bytecode_nested_visibility(internal):
    """Return {simple_name: 'package' | modifier} for nested classes of internal (e.g. net/badlion/a/Tr)."""
    res = {}
    base = internal.replace('/', '.')
    for zp in (DAT, BIN):
        with zipfile.ZipFile(zp) as z:
            for n in z.namelist():
                if n == internal + '.class':
                    pass
                if n.startswith(internal + '$') and n.endswith('.class'):
                    simple = n[len(internal) + 1:-6]
                    p = os.path.join(TMP, n.replace('/', '_'))
                    open(p, 'wb').write(z.read(n))
                    out = subprocess.run([JAVAP, '-p', p], capture_output=True, text=True).stdout
                    m = re.search(r'\n(public|private|protected)?\s*(final\s+)?(abstract\s+)?(class|interface|enum)\s+' + re.escape(base + '$' + simple), out)
                    if m:
                        res[simple] = m.group(1) or 'package'
                    os.unlink(p)
        if res:
            return res
    return res

def stage_of(declared, package):
    m = json.load(open(os.path.join(SRC, 'stage_manifest.json')))
    internal = (package + '/' + declared) if package != 'mc' else declared
    for e in m:
        if e['internal'] == internal:
            return e['path'].split('\\')[-2]
    return None

def fix_file(src_path, nested_vis):
    txt = open(src_path, encoding='utf-8').read()
    changed = 0
    for name, vis in nested_vis.items():
        if vis != 'package':
            continue
        # private static ... (enum|class|interface) name
        pat = re.compile(r'\bprivate\s+(static\s+)?((?:final\s+)?)(enum|class|interface)\s+' + re.escape(name) + r'\b')
        new, n = pat.subn(lambda mo: (mo.group(1) or '') + mo.group(2) + mo.group(3) + ' ' + name + ' ', txt, count=1)
        if n:
            txt = new
            changed += n
    if changed:
        open(src_path, 'w', encoding='utf-8').write(txt)
    return changed

def main():
    fails = json.load(open('/tmp/failures.json'))
    pat = re.compile(r'(\w+) has private access in (\w+)')
    targets = {}
    for f, msgs in fails.items():
        for m in msgs:
            mm = pat.match(m)
            if mm:
                targets.setdefault(mm.group(2), set()).add(mm.group(1))
    print('host classes with private-access complaints:', len(targets))
    fixed_total = 0
    for host, members in sorted(targets.items()):
        # host staged where? search
        hits = []
        for dp, dn, fn in os.walk(SRC):
            if host + '.java' in fn:
                hits.append(os.path.join(dp, host + '.java'))
        if not hits:
            continue
        src = hits[0]
        stage = os.path.basename(os.path.dirname(src))
        # package from file
        pkg = re.search(r'package\s+([\w.]+);', open(src, encoding='utf-8').read()).group(1)
        internal = (pkg + '/' + host).replace('.', '/')
        vis = bytecode_nested_visibility(internal)
        n = fix_file(src, vis)
        if n:
            fixed_total += n
            print(f'  fixed {stage}/{host}.java: {n} nested type(s) -> package-private, bytecode vis: {vis}')
    print('total rewrites:', fixed_total)

if __name__ == '__main__':
    main()
