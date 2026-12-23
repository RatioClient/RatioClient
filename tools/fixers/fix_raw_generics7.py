#!/usr/bin/env python3
"""Pass 7: the remaining raw-generics stragglers — bytecode-generic driven.

Handles the shapes passes 1-6 left:
  A) for (X v : varN) where varN is a raw local declared from `varN = expr` where
     expr is a field access/ternary/cast — get the generic from the FIELD decl in
     the same file if the decl references one.
  B) for (X v : varN.entrySet()/values()/keySet()) where varN decl not found
     because it's declared with a DIFFERENT raw container (e.g. `Map var7x = ...`
     beyond the 300-line window): widen window to whole file.
  C) raw casts feeding for-each: for (X v : (List)expr) -> type the cast.
  D) stream chains: List var = coll.stream().map(...).collect(...) -> List<X>
     from the for-each target if the decl is `List var = ...stream()...`.
  E) computeIfAbsent decls.
  F) ternary initializers: var = cond ? ImmutableList.of() : field -> List<X>.

Strategy: for each error, walk UP THE WHOLE FILE for the coll decl (no window),
and type it from the for-each target when the container's type param is 1-arg;
for Entry targets type as <String, Object> only when the source decl is Map.
"""
import os
import re

ROOT = '/home/z/work/extract/WingClient'
SRC = os.path.join(ROOT, 'reconstructed/java-client/src/main/java')

RAW = r'(?:List|Map|Set|ArrayList|HashMap|HashSet|LinkedList|TreeMap|TreeSet|LinkedHashMap|LinkedHashSet|Deque|Queue|Iterable|Collection)'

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
            t_simple = target.split('.')[-1]
            ln = e['line'] - 1
            if ln >= len(src_lines):
                continue
            text = src_lines[ln]
            # shape F/B: for (X v : coll.op()) or for (X v : coll)
            fm = re.match(r'\s*for \(([\w.]+) (\w+) : ([\w.]+)\s*(\.\((?:values|entrySet|keySet)\(\))?\)?\)', text)
            if not fm:
                fm = re.match(r'\s*for \(([\w.]+) (\w+) : (\w+)\.?(values|entrySet|keySet)?\(\)?\)', text)
            if not fm or fm.group(1).split('.')[-1] != t_simple:
                # shape D/E: decl-line errors (List var = stream...; add)
                dm = re.match(r'\s*' + RAW + r'\s+(\w+)\s*=\s*(.+);', text)
                if dm and ('stream' in text or 'computeIfAbsent' in text or '.collect' in text):
                    coll = dm.group(1)
                    generic = f'<{target}>'
                    new = add_generic(src_lines[ln], coll, generic)
                    if new != src_lines[ln]:
                        src_lines[ln] = new
                        changed = True
                continue
            coll = fm.group(3)
            op = fm.group(4) if fm.lastindex and fm.lastindex >= 4 and fm.group(4) else None
            # whole-file search for the decl of coll (stop at method boundary of earlier decls)
            generic = None
            if target == 'Entry':
                generic = '<String, Object>'
            elif op in ('values',):
                generic = None  # need 2-arg map typing; skip for 1-arg containers
            else:
                generic = f'<{target}>'
            for back in range(ln - 1, -1, -1):
                line = src_lines[back]
                dm = re.match(r'\s*(' + RAW + r')\s+' + re.escape(coll) + r'\s*(=|;|,|\))', line)
                if dm:
                    container = dm.group(1)
                    if op == 'values' or op == 'keySet' or op == 'entrySet':
                        # decl is a Map/Set whose values/keySet we iterate:
                        if target == 'Entry':
                            g = generic
                        elif op == 'keySet':
                            g = f'<{target}, Object>'
                        else:
                            g = f'<Object, {target}>'
                    else:
                        if container in ('Map', 'HashMap', 'TreeMap', 'LinkedHashMap', 'Set', 'HashSet', 'TreeSet', 'LinkedHashSet') and target != 'Entry':
                            g = f'<Object, {target}>' if container.startswith(('Map','Hash','Tree','Linked')) else f'<{target}>'
                        else:
                            g = f'<{target}>'
                    new = add_generic(line, coll, g)
                    if new != line:
                        src_lines[back] = new
                        changed = True
                    break
                # method param or field of coll
                pm = re.search(r'\(\s*' + RAW + r'\s+' + re.escape(coll) + r'\s*[,)]', line)
                if pm:
                    if target == 'Entry':
                        g = '<String, Object>'
                    elif op == 'values':
                        g = f'<Object, {target}>'
                    elif op == 'keySet':
                        g = f'<{target}, Object>'
                    else:
                        g = f'<{target}>'
                    new = re.sub(r'(' + RAW + r')(\s+' + re.escape(coll) + r'\s*[,)])',
                                 lambda mo: mo.group(1) + g + mo.group(2), line, count=1)
                    if new != line:
                        src_lines[back] = new
                        changed = True
                    break
        if changed:
            open(path, 'w', encoding='utf-8').write('\n'.join(src_lines) + '\n')
            fixed += 1
    print('pass7 files rewritten:', fixed)

if __name__ == '__main__':
    main()
