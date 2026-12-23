#!/usr/bin/env python3
"""Full reconstruction compile of all staged java-client sources.

Mirrors reconstructed/java-client/build.py but with the CORRECT classpath:
  - mc-relocated-dat jar (Badlion-patched MC classes relocated to mc/) as primary
  - decrypted dat + bin archives (authoritative bytecode, net.badlion + default pkg)
  - external 1.8.9-era libraries (guava, gson, commons, log4j, lwjgl, netty, ...)
  - stub dirs if present

Writes target-linux/javac.log + build-report-linux.json with per-file status,
so progress is measured the same way as the Windows build report.
"""
import json
import os
import re
import subprocess
import sys

ROOT = '/home/z/work/extract/WingClient'
SRC = os.path.join(ROOT, 'reconstructed/java-client/src/main/java')
ANALYSIS = os.path.join(ROOT, 'analysis')
TARGET = os.path.join(ROOT, 'reconstructed/java-client/target-linux')
LIBS = '/home/z/work/libs'
JAVAC = '/home/z/work/jdk-debs/extracted/usr/lib/jvm/java-21-openjdk-amd64/bin/javac'

cp = [
    os.path.join(ANALYSIS, 'work/mc-relocated-dat/mc-1.8.9-dat-relocated.jar'),
    os.path.join(ANALYSIS, 'out/client/BLClient-1.8.9.decrypted.zip'),
    os.path.join(ANALYSIS, 'out/client/BLClient-1.8.9-bin.decrypted.zip'),
    os.path.join(ANALYSIS, 'work/stage3-extra-classes'),
    os.path.join(ANALYSIS, 'work/javac-trial/stub-classes'),
]
for f in sorted(os.listdir(LIBS)) if os.path.isdir(LIBS) else []:
    if f.endswith('.jar'):
        cp.append(os.path.join(LIBS, f))
cp = [p for p in cp if os.path.exists(p)]

java_files = []
for dp, dn, fn in os.walk(SRC):
    for f in fn:
        if f.endswith('.java'):
            java_files.append(os.path.join(dp, f))
print('java sources:', len(java_files))
print('classpath entries:', len(cp))

os.makedirs(TARGET, exist_ok=True)
argfile = os.path.join(TARGET, 'sources.args')
with open(argfile, 'w', encoding='utf-8') as fh:
    for p in java_files:
        fh.write(p + '\n')

cmd = [JAVAC, '-encoding', 'UTF-8', '-source', '8', '-target', '8', '-nowarn',
       '-Xmaxerrs', '1000000', '-proc:none', '-implicit:none', '-d', os.path.join(TARGET, 'classes'),
       '-cp', ':'.join(cp), '@' + argfile]
print('running javac...')
r = subprocess.run(cmd, capture_output=True, text=True, errors='replace')
out = r.stdout + r.stderr
open(os.path.join(TARGET, 'javac.log'), 'w', encoding='utf-8').write(out)
errl = [l for l in out.splitlines() if ': error:' in l]
print('javac exit:', r.returncode, 'error lines:', len(errl))

failed = {}
for l in errl:
    m = re.match(r'^(.+?):\d+: error:', l)
    if m:
        f = m.group(1)
        failed[f] = failed.get(f, 0) + 1
print('files with errors:', len(failed))
print('files clean:', len(java_files) - len(failed))

report = {
    'java_sources': len(java_files),
    'source_files_with_errors': len(failed),
    'source_files_clean': len(java_files) - len(failed),
    'classpath_entries': len(cp),
    'javac_exit': r.returncode,
    'error_lines': len(errl),
    'failed_files': {os.path.relpath(k, SRC): v for k, v in sorted(failed.items())},
}
with open(os.path.join(TARGET, 'build-report-linux.json'), 'w', encoding='utf-8') as fh:
    json.dump(report, fh, indent=2)
print('report:', os.path.join(TARGET, 'build-report-linux.json'))
