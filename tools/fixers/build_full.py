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

ROOT = os.path.abspath(os.path.join(os.path.dirname(os.path.abspath(__file__)), '..', '..'))
SRC = os.path.join(ROOT, 'reconstructed/java-client/src/main/java')
ANALYSIS = os.path.join(ROOT, 'analysis')
TARGET = os.path.join(ROOT, 'reconstructed/java-client/target-linux')
LIBS = os.path.join(ROOT, 'third-party/libs')
JAVAC = os.environ.get('JAVAC') or '/home/z/work/jdk/jdk-21.0.13.1+2/bin/javac'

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

# Self-heal: if stub-classes is missing/stale (fresh clone, .gitignore accidents), compile
# stubs-src into it before the main build so the classpath is always complete.
STUBS_SRC = os.path.join(ANALYSIS, 'work/javac-trial/stubs-src')
STUBS_OUT = os.path.join(ANALYSIS, 'work/javac-trial/stub-classes')
if os.path.isdir(STUBS_SRC):
    srcs = []
    for dp, dn, fn in os.walk(STUBS_SRC):
        for f in fn:
            if f.endswith('.java'):
                srcs.append(os.path.join(dp, f))
    newest_src = max((os.path.getmtime(p) for p in srcs), default=0)
    have_all = all(
        os.path.exists(os.path.join(STUBS_OUT, os.path.relpath(p, STUBS_SRC)[:-5] + '.class'))
        for p in srcs)
    if srcs and (not have_all
                 or any(os.path.getmtime(os.path.join(STUBS_OUT, os.path.relpath(p, STUBS_SRC)[:-5] + '.class')) < newest_src for p in srcs if os.path.exists(os.path.join(STUBS_OUT, os.path.relpath(p, STUBS_SRC)[:-5] + '.class')))):
        os.makedirs(STUBS_OUT, exist_ok=True)
        print('compiling %d stub sources -> stub-classes (self-heal)...' % len(srcs))
        stub_cp = [p2 for p2 in cp if 'stub-classes' not in p2]
        rs = subprocess.run([JAVAC, '-nowarn', '-proc:none', '-cp', os.pathsep.join(stub_cp), '-d', STUBS_OUT] + srcs, capture_output=True, text=True)
        if rs.returncode != 0:
            print('STUB COMPILE FAILED:\n' + (rs.stdout + rs.stderr)[:2000])
            sys.exit(1)
        if STUBS_OUT not in cp:
            cp.append(STUBS_OUT)

java_files = []
for dp, dn, fn in os.walk(SRC):
    dn.sort()
    for f in sorted(fn):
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
       '-Xmaxerrs', '1000000', '-XDshouldStopPolicyIfError=NONE',
       '-proc:none', '-implicit:none', '-d', os.path.join(TARGET, 'classes'),
       '-cp', ':'.join(cp), '@' + argfile]
# NOTE: -XDshouldStopPolicyIfError=NONE forces FULL attribution of every source file even when
# errors are found. Without it javac stops attributing at the first errors and every file it
# never reached gets miscounted as 'clean' (the session-5 '6,277/5' was exactly this artifact:
# the honest number for that same tree was 84 failing).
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
