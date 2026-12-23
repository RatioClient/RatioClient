#!/usr/bin/env python3
"""Compile one or more staged sources (sNNNNN/Name.java) against the full
reconstruction classpath and report pass/fail with parsed javac diagnostics.

Usage: python3 compile_probe.py s00017 s00019 ...

Classpath mirrors build.py's final set but with Linux paths:
  - decrypted BLClient dat + bin archives (authoritative bytecode)
  - mc-1.8.9-relocated.jar (Minecraft relocated as mc.*)
  - stage3-extra-classes, javac-trial/stub-classes if present
"""
import json
import os
import re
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
# note: zip on classpath needs to be referenced as directory-with-classes;
# python zipfile wrote them; javac accepts zip archives directly.

def compile_one(stage_dir):
    srcdir = os.path.join(SRC, stage_dir)
    files = [os.path.join(srcdir, f) for f in os.listdir(srcdir) if f.endswith('.java')]
    if not files:
        print(f'{stage_dir}: NO SOURCES')
        return None
    outdir = '/tmp/probe-classes'
    os.makedirs(outdir, exist_ok=True)
    cmd = [JAVAC, '-encoding', 'UTF-8', '-nowarn', '-Xmaxerrs', '10000',
           '-proc:none', '-implicit:none', '-d', outdir, '-cp', ':'.join(cp)] + files
    r = subprocess.run(cmd, capture_output=True, text=True, errors='replace')
    out = r.stdout + r.stderr
    errs = [l for l in out.splitlines() if ': error:' in l]
    if r.returncode == 0:
        print(f'{stage_dir}: OK ({len(files)} file[s])')
    else:
        print(f'{stage_dir}: FAIL ({len(errs)} errors)')
        for e in errs[:12]:
            print('   ', e)
    return r.returncode

if __name__ == '__main__':
    if len(sys.argv) < 2:
        sys.exit('usage: compile_probe.py sNNNNN ...')
    bad = 0
    for s in sys.argv[1:]:
        rc = compile_one(s)
        if rc:
            bad += 1
    sys.exit(1 if bad else 0)
