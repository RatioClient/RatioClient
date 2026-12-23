#!/usr/bin/env python3
"""Pass 3 raw-generics fixer — repairs the two defective shapes passes 1/2 produced
and finishes the remaining families:

  1) `Map<X>` (wrong number of type arguments) — my earlier passes typed Map with
     ONE argument when the iteration target was the VALUE. Correct to Map<Object, X>.
  2) `List<Pair>` decls feeding for-each over Pair fields: use Pair<Object, Object>
     erasure-compatible args? NO — original bytecode knows the exact args; but the
     safest erasure-compatible fix that compiles AND keeps for-each targets working
     is List<Pair> -> keep raw decl and instead type the FOR-EACH var? for (X v : raw)
     is the error itself. Correct: List<Pair<Object, Object>> won't accept
     assignment from List<Pair<String,String>>. The right fix here: give the decl
     the SAME args as its initializer/field: read the field/method signature from
     the same source file.
  3) String-target map values -> Map<Object, String>.

Runs against current javac.log. Idempotent.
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

def fix_map_one_arg(src_lines, ln):
    """Map<X> varN = ... -> Map<Object, X> varN = ..."""
    text = src_lines[ln]
    m = re.match(r'(\s*)Map<([\w.]+)>\s+(\w+)\s*=', text)
    if m:
        src_lines[ln] = f'{m.group(1)}Map<Object, {m.group(2)}> {m.group(3)} ='.replace('= ', '= ', 1) + text[m.end():]
        return True
    return False

def fix_pair_list(src_lines, ln, whole):
    """List<Pair> v = <expr producing List<Pair<A,B>>> — infer A,B from the rhs expression
    by looking at the initializer: field of same class or method call; look up its declared
    generic in the same file; fallback Pair<Object, Object> only when unreachable."""
    text = src_lines[ln]
    m = re.match(r'\s*(?:List|java\.util\.List)(?:<\w+>)?\s*(?:Pair|org\.apache\.commons\.lang3\.tuple\.Pair)\s+(\w+)\s*=\s*(.+);', text)
    if not m:
        m2 = re.match(r'\s*List<Pair>\s+(\w+)\s*=\s*(.+);', text)
        if not m2:
            return False
        m = m2
    var, rhs = m.group(1), m.group(2)
    # rhs shapes: this.field / this.method(...) / method(...)
    fm = re.match(r'this\.(\w+)', rhs)
    if fm:
        name = fm.group(1)
        # field decl in same file?
        for i, line in enumerate(whole):
            dm = re.search(r'List\s*<\s*Pair\s*<\s*([\w.]+)\s*,\s*([\w.]+)\s*>\s*>\s+' + re.escape(name) + r'\s*[;=]', line)
            if dm:
                src_lines[ln] = re.sub(r'List\s*<\s*Pair\s*>\s+' + re.escape(var),
                                       f'List<Pair<{dm.group(1)}, {dm.group(2)}>> {var}', text, count=1)
                return True
            dm = re.search(r'List<Pair<([\w.]+),\s*([\w.]+)>>\s+' + re.escape(name) + r'\s*\(', line)
            if dm:
                src_lines[ln] = re.sub(r'List\s*<\s*Pair\s*>\s+' + re.escape(var),
                                       f'List<Pair<{dm.group(1)}, {dm.group(2)}>> {var}', text, count=1)
                return True
    return False

def fix_value_target(src_lines, ln, target):
    """for (T v : coll.values()) where coll decl still raw — widen to Map<Object, T>."""
    text = src_lines[ln]
    fm = re.match(r'\s*for \(([\w.]+) (\w+) : (\w+)\.(?:values|entrySet)\(\)\)', text)
    if not fm:
        return False
    coll = fm.group(3)
    for back in range(ln - 1, max(0, ln - 300), -1):
        dm = re.match(r'\s*Map\s+' + re.escape(coll) + r'\s*(=|;|\))', src_lines[back])
        if dm:
            src_lines[back] = re.sub(r'Map(\s+' + re.escape(coll) + r')',
                                     f'Map<Object, {target}>\\1', src_lines[back], count=1)
            return True
    return False

def main():
    fails = load_failures()
    fixed = 0
    for key, errs in sorted(fails.items()):
        rel = key.split('/')[0] + '/' + key.split('/')[1]
        path = os.path.join(SRC, rel)
        if not os.path.exists(path):
            continue
        src_lines = open(path, encoding='utf-8').read().splitlines()
        whole = list(src_lines)
        changed = False
        for e in errs:
            ln = e['line'] - 1
            if ln >= len(src_lines):
                continue
            if 'wrong number of type arguments' in e['msg']:
                changed |= fix_map_one_arg(src_lines, ln)
            elif re.match(r'incompatible types: List<Pair<[\w.]+,[\w.]+>> cannot', e['msg']):
                changed |= fix_pair_list(src_lines, ln, whole)
            elif 'Map<Object,String> cannot' in e['msg'] or 'Map<Map' in ' '.join(e['ctx']):
                pass
            else:
                m = re.match(r'incompatible types: Object cannot be converted to ([\w.]+)', e['msg'])
                if m:
                    changed |= fix_value_target(src_lines, ln, m.group(1))
        if changed:
            open(path, 'w', encoding='utf-8').write('\n'.join(src_lines) + '\n')
            fixed += 1
    print('pass3 files rewritten:', fixed)

if __name__ == '__main__':
    main()
