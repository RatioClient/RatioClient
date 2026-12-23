#!/usr/bin/env python3
"""Pass 2 raw-generics fixer. Handles the shapes pass 1 missed:

  A) for (X v : coll.values()/.entrySet()/.keySet())   -> type the raw Map/Set decl
  B) for (X v : coll) where decl is beyond 40 lines     -> widen window to 300 lines
  C) qualified nested targets (g.c, aq.a, asw.a...)     -> List<g.c> needs no import
  D) for (X v : (Map)expr) raw casts                     -> (Map<Object,X>) cast keeps erasure
  E) var.put(k,v)/var.get() on raw locals                -> type the decl

Runs against the CURRENT javac.log (call rebuild first), so each pass converges.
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

RAW_TYPES = r'(?:List|Map|Set|Iterable|Collection|java\.util\.List|java\.util\.Map|java\.util\.Set|java\.util\.Iterable|java\.util\.Collection)'

def type_decl(src_lines, coll, generic, window=300, anchor=None):
    """Add <generic> to the raw declaration of local/field `coll` above anchor."""
    start = max(0, (anchor or len(src_lines)) - window)
    for back in range((anchor or len(src_lines)) - 1, start, -1):
        line = src_lines[back]
        dm = re.match(r'\s*' + RAW_TYPES + r'\s+' + re.escape(coll) + r'\s*(=|;|\))', line)
        if dm:
            src_lines[back] = re.sub(r'(' + RAW_TYPES + r')(\s+' + re.escape(coll) + r')',
                                     lambda mo: mo.group(1) + generic + mo.group(2),
                                     src_lines[back], count=1)
            return True
    return False

def fix_file(path, errs):
    src_lines = open(path, encoding='utf-8').read().splitlines()
    changed = False
    # collect all coll->typearg requests per line
    for e in errs:
        m = re.match(r'incompatible types: Object cannot be converted to ([\w.]+)', e['msg'])
        if not m:
            continue
        target = m.group(1)
        ln = e['line'] - 1
        if ln >= len(src_lines):
            continue
        text = src_lines[ln]
        # shape A: coll.values()/entrySet()/keySet()
        fm = re.match(r'\s*for \(([\w.]+) (\w+) : (\w+)\.(values|entrySet|keySet)\(\)\)', text)
        if fm and fm.group(1) == target:
            coll = fm.group(3)
            if target == 'Entry':
                if type_decl(src_lines, coll, '<String, Object>', anchor=ln):
                    changed = True
            else:
                if type_decl(src_lines, coll, f'<{target}>', anchor=ln):
                    changed = True
            continue
        # shape B/E: for (T v : coll) plain local or qualified target
        fm = re.match(r'\s*for \(([\w.]+) (\w+) : (\w+)\)', text)
        if fm and (fm.group(1) == target or target.startswith(fm.group(1))):
            coll = fm.group(3)
            g = f'<{target}>' if '.' in target or target == target else f'<{target}>'
            if type_decl(src_lines, coll, g, window=300, anchor=ln):
                changed = True
            continue
        # shape D: (Map)expr raw cast feeding for-each
        fm = re.match(r'\s*for \(([\w.]+) (\w+) : \((Map|List|Set)\)([\w.]+)\)', text)
        if fm and fm.group(1) == target:
            raw = fm.group(3)
            if raw == 'Map':
                src_lines[ln] = text.replace(f'({raw})', f'({raw}<Object, Object>)', 1)
            else:
                src_lines[ln] = text.replace(f'({raw})', f'({raw}<{target}>)', 1)
            changed = True
            continue
        # shape C: var.put(k, X-target) or X-target = var.get/put
        pm = re.search(r'(\w+)\.(put|get|putIfAbsent|computeIfAbsent)\(', text)
        if pm:
            coll = pm.group(1)
            if target == 'Entry':
                if type_decl(src_lines, coll, '<String, Object>', anchor=ln):
                    changed = True
            else:
                if type_decl(src_lines, coll, f'<Object, {target}>', anchor=ln):
                    changed = True
            continue
        # for (X v : this.method(...)) — method returns raw type; qualify later if needed
    if changed:
        open(path, 'w', encoding='utf-8').write('\n'.join(src_lines) + '\n')
    return changed

def main():
    fails = load_failures()
    n = 0
    for key, errs in sorted(fails.items()):
        rel = key.split('/')[0] + '/' + key.split('/')[1]
        path = os.path.join(SRC, rel)
        if os.path.exists(path) and fix_file(path, errs):
            n += 1
    print('pass2 files rewritten:', n)

if __name__ == '__main__':
    main()
