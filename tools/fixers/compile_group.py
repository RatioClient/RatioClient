#!/usr/bin/env python3
"""Compile a set of staged sources TOGETHER (like the real build does) so
sibling classes resolve each other, then report per-file status.

Usage: python3 compile_group.py s00017 s00018 s00019 s00020 ...
Exit 0 if the whole group compiles clean.
"""
import os
import subprocess
import sys

ROOT = '/home/z/work/extract/WingClient'
SRC = os.path.join(ROOT, 'reconstructed/java-client/src/main/java')
ANALYSIS = os.path.join(ROOT, 'analysis')
JAVAC = '/home/z/work/jdk-debs/extracted/usr/lib/jvm/java-21-openjdk-amd64/bin/javac'

cp = [
    os.path.join(ANALYSIS, 'out/client/BLClient-1.8.9.decrypted.zip'),
    os.path.join(ANALYSIS, 'out/client/BLClient-1.8.9-bin.decrypted.zip'),
    os.path.join(ANALYSIS, 'work/mc-relocated/mc-1.8.9-relocated.jar'),
    os.path.join(ANALYSIS, 'work/stage3-extra-classes'),
    os.path.join(ANALYSIS, 'work/javac-trial/stub-classes'),
]
cp = [p for p in cp if os.path.exists(p)]

def main(stages):
    files = []
    for s in stages:
        d = os.path.join(SRC, s)
        if not os.path.isdir(d):
            print(f'{s}: MISSING DIR'); return 1
        for f in os.listdir(d):
            if f.endswith('.java'):
                files.append(os.path.join(d, f))
    outdir = '/tmp/probe-classes'
    os.makedirs(outdir, exist_ok=True)
    cmd = [JAVAC, '-encoding', 'UTF-8', '-nowarn', '-Xmaxerrs', '10000',
           '-proc:none', '-implicit:none', '-d', outdir, '-cp', ':'.join(cp)] + files
    r = subprocess.run(cmd, capture_output=True, text=True, errors='replace')
    out = r.stdout + r.stderr
    errs = [l for l in out.splitlines() if ': error:' in l]
    if r.returncode == 0:
        print(f'GROUP OK ({len(files)} files from {len(stages)} stages)')
        return 0
    print(f'GROUP FAIL ({len(errs)} errors in {len(files)} files)')
    byfile = {}
    for e in errs:
        f = e.split(':')[0]
        byfile.setdefault(f, []).append(e)
    for f, es in sorted(byfile.items()):
        print(f'  {os.path.basename(os.path.dirname(f))}/{os.path.basename(f)}: {len(es)}')
        for e in es[:6]:
            print('    ', e.replace(ROOT + '/', ''))
    return r.returncode

if __name__ == '__main__':
    sys.exit(main(sys.argv[1:]))
