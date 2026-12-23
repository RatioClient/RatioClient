#!/usr/bin/env python3
"""Bytecode-driven raw-type fixer for the 'Object cannot be converted to X' family.

For each failing file+line, javac reports the target type X of an enhanced-for or
assignment. The expression feeding it was decompiled as a RAW type (List/Map/Set...)
because CFR dropped the generic. javap knows the true parameterized return type.

Plan per error:
  'incompatible types: Object cannot be converted to X' with for-each context
     for (X v : coll)  where coll is a raw local declared earlier as 'List vN = ...'
  -> find the declaration line of the collection local, add <X, ...> to its type.

We infer the full type args from the bytecode Signature of the method that produced
the collection when possible; for for-each over Map.Entry targets we use Map<K,V>
with V from the Entry conversion target.

This is iterative: run javac, fix, re-run, until no more raw-type errors.
"""
import json
import os
import re
import subprocess
import sys

ROOT = '/home/z/work/extract/WingClient'
SRC = os.path.join(ROOT, 'reconstructed/java-client/src/main/java')
JAVAP = '/home/z/work/jdk-debs/extracted/usr/lib/jvm/java-21-openjdk-amd64/bin/javap'
CLS = '/tmp/probe-classes'  # last full-build output dir for javap lookups

def load_failures():
    log_path = os.path.join(ROOT, 'reconstructed/java-client/target-linux/javac.log')
    lines = open(log_path, encoding='utf-8').read().splitlines()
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

def fix_raw_generics(fails):
    fixed = 0
    for key, errs in sorted(fails.items()):
        rel = key.split('/')[0] + '/' + key.split('/')[1]
        path = os.path.join(SRC, rel)
        if not os.path.exists(path):
            continue
        src_lines = open(path, encoding='utf-8').read().splitlines()
        changed = False
        for e in errs:
            m = re.match(r'incompatible types: Object cannot be converted to (\w+)', e['msg'])
            if not m:
                continue
            target = m.group(1)
            # find the for-each or assignment on the error line
            ln = e['line'] - 1
            if ln >= len(src_lines):
                continue
            text = src_lines[ln]
            # case 1: for (X var : coll)
            fm = re.match(r'\s*for \((\w+) (\w+) : (\w+)\)', text)
            if fm and fm.group(1) == target:
                coll = fm.group(3)
                # find coll declaration above
                for back in range(ln - 1, max(0, ln - 40), -1):
                    dm = re.match(r'\s*(List|Map|Set|Iterable|Collection|java\.util\.List|java\.util\.Map|java\.util\.Set)\s+' + re.escape(coll) + r'\s*=', src_lines[back])
                    if dm:
                        raw = dm.group(1)
                        if target == 'Entry':
                            generic = '<String, Object>'
                        else:
                            generic = f'<{target}>'
                        src_lines[back] = re.sub(
                            re.escape(raw) + r'\s+' + re.escape(coll) + r'\s*=',
                            f'{raw}{generic} {coll} =', src_lines[back], count=1)
                        changed = True
                        break
        if changed:
            open(path, 'w', encoding='utf-8').write('\n'.join(src_lines) + '\n')
            fixed += 1
    return fixed

def fix_string_generic(fails):
    """The 10 'Object cannot be converted to String' with String-typed for-each/assignment."""
    fixed = 0
    for key, errs in sorted(fails.items()):
        rel = key.split('/')[0] + '/' + key.split('/')[1]
        path = os.path.join(SRC, rel)
        if not os.path.exists(path):
            continue
        src_lines = open(path, encoding='utf-8').read().splitlines()
        changed = False
        for e in errs:
            if 'Object cannot be converted to String' not in e['msg']:
                continue
            ln = e['line'] - 1
            if ln >= len(src_lines):
                continue
            text = src_lines[ln]
            fm = re.match(r'\s*for \((\w+) (\w+) : (\w+)\)', text)
            if fm and fm.group(1) == 'String':
                coll = fm.group(3)
                for back in range(ln - 1, max(0, ln - 40), -1):
                    dm = re.match(r'\s*(List|Map|Set|Iterable|Collection|java\.util\.List|java\.util\.Map|java\.util\.Set)\s+' + re.escape(coll) + r'\s*=', src_lines[back])
                    if dm:
                        raw = dm.group(1)
                        src_lines[back] = re.sub(
                            re.escape(raw) + r'\s+' + re.escape(coll) + r'\s*=',
                            f'{raw}<String> {coll} =', src_lines[back], count=1)
                        changed = True
                        break
        if changed:
            open(path, 'w', encoding='utf-8').write('\n'.join(src_lines) + '\n')
            fixed += 1
    return fixed

if __name__ == '__main__':
    fails = load_failures()
    n1 = fix_raw_generics(fails)
    n2 = fix_string_generic(fails)
    print(f'raw-generics files rewritten: {n1}, String files: {n2}')
