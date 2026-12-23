#!/usr/bin/env python3
"""Pass 4 raw-generics fixer — remaining shapes:

  1) `ArrayList var1 = new ArrayList()` (raw with empty initializer) feeding
     for (T v : var1)  ->  ArrayList<T> var1 = new ArrayList<>()
  2) `List var1 = method()` where the METHOD is in the same file and returns
     raw List -> type the method's return from its own for-each target usage
     (skip if method is in another class; handled by its own file's errors).
  3) method-parameter collections: `void m(List var3)` + for (T v : var3)
     -> List<T> var3 in the parameter.
  4) for (T v : coll.values()) where coll is a method PARAM `Map coll`
     -> Map<Object,T> in the parameter.
"""
import os
import re

ROOT = '/home/z/work/extract/WingClient'
SRC = os.path.join(ROOT, 'reconstructed/java-client/src/main/java')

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

RAW = r'(?:ArrayList|List|Map|HashMap|Set|HashSet|Iterable|Collection|java\.util\.ArrayList|java\.util\.List|java\.util\.Map|java\.util\.HashMap|java\.util\.Set|java\.util\.HashSet|java\.util\.Iterable|java\.util\.Collection)'

def find_decl_line(src_lines, coll, before, window=400):
    """Return (idx, kind) where kind is 'local' (X coll = ...), 'param' (... X coll ...)),
    or 'field' (X coll;) — searching upward."""
    start = max(0, before - window)
    for back in range(before - 1, start, -1):
        line = src_lines[back]
        if re.match(r'\s*' + RAW + r'\s+' + re.escape(coll) + r'\s*=', line):
            return back, 'local'
        if re.match(r'\s*' + RAW + r'\s+' + re.escape(coll) + r'\s*;', line):
            return back, 'field'
        pm = re.search(r'\(' + r'[^()]*' + RAW + r'\s+' + re.escape(coll) + r'\s*[,)]', line)
        if pm and ('private' in line or 'public' in line or 'protected' in line or re.match(r'\s*\w[\w.<>\[\], ]*\(' , line)):
            return back, 'param'
        pm2 = re.search(r',\s*' + RAW + r'\s+' + re.escape(coll) + r'\s*[,)]', line)
        if pm2:
            return back, 'param'
    return None, None

def add_generic(line, coll, generic):
    return re.sub(r'(' + RAW + r')(\s+' + re.escape(coll) + r'\b)',
                  lambda mo: mo.group(1) + generic + mo.group(2), line, count=1)

def main():
    fails = load_failures()
    fixed = 0
    for key, errs in sorted(fails.items()):
        stage, fname = key.split('/')
        path = os.path.join(SRC, stage, fname)
        if not os.path.exists(path):
            continue
        src_lines = open(path, encoding='utf-8').read().splitlines()
        changed = False
        for e in errs:
            m = re.match(r'incompatible types: Object cannot be converted to ([\w.]+)', e['msg'])
            if not m:
                continue
            target = m.group(1)
            ln = e['line'] - 1
            if ln >= len(src_lines):
                continue
            text = src_lines[ln]
            fm = re.match(r'\s*for \(([\w.]+) (\w+) : (\w+)\)', text)
            if not fm or fm.group(1) != target:
                continue
            coll = fm.group(3)
            idx, kind = find_decl_line(src_lines, coll, ln)
            if idx is None:
                continue
            if target == 'Entry':
                generic = '<String, Object>'
            else:
                generic = f'<{target}>'
            new = add_generic(src_lines[idx], coll, generic)
            if new != src_lines[idx]:
                src_lines[idx] = new
                changed = True
        if changed:
            open(path, 'w', encoding='utf-8').write('\n'.join(src_lines) + '\n')
            fixed += 1
    print('pass4 files rewritten:', fixed)

if __name__ == '__main__':
    main()
