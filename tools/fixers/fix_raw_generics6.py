#!/usr/bin/env python3
"""Pass 6: nested raw-type iterations over GENERIC FIELDS.

Shape: for (Map var3 : this.field.values()) { for (Set var5 : var3.values()) ... }
where the field's declared generic in the SAME file carries the full nested args
(e.g. TreeMap<String, Map<Integer, Set<String>>>). Reads the args from the field
declaration in source (no bytecode needed) and types the inner locals level by level.

Also handles: for (X v : coll.values()) where coll is a field with generic value type.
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

def split_generics(args):
    """'String, Map<Integer, Set<String>>' -> ['String', 'Map<Integer, Set<String>>']"""
    out, depth, cur = [], 0, ''
    for ch in args:
        if ch == '<': depth += 1
        if ch == '>': depth -= 1
        if ch == ',' and depth == 0:
            out.append(cur.strip()); cur = ''
        else:
            cur += ch
    if cur.strip(): out.append(cur.strip())
    return out

def find_field_generics(src, field):
    """Balanced-angle scan: find 'MODS Container<...> field' and return (container, inner-args-string)."""
    for m in re.finditer(r'\b(?:private|public|protected|final|static|transient|volatile)\s+([\w.]+)<', src):
        start = m.end() - 1  # position of '<'
        depth = 0
        for k in range(start, min(len(src), start + 500)):
            if src[k] == '<': depth += 1
            elif src[k] == '>':
                depth -= 1
                if depth == 0: break
        else:
            continue
        inner = src[start + 1:k]
        rest = src[k + 1:k + 120]
        rm = re.match(r'\s+' + re.escape(field) + r'\s*[;=]', rest)
        if rm:
            return m.group(1), split_generics(inner)
    return None

def main():
    fails = load_failures()
    fixed = 0
    for key, errs in sorted(fails.items()):
        stage, fname = key.split('/')
        path = os.path.join(SRC, stage, fname)
        if not os.path.exists(path):
            continue
        src = open(path, encoding='utf-8').read()
        src_lines = src.splitlines()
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
            fm = re.match(r'\s*for \(([\w.]+) (\w+) : (\w+)\.(values|entrySet|keySet)\(\)\)', text)
            if not fm:
                continue
            if fm.group(1).split('.')[-1] != t_simple:
                continue
            coll = fm.group(3)
            op = fm.group(4)
            # coll may itself be a raw local iterating over a field: find ITS for-line above
            outer = None
            for back in range(ln - 1, max(0, ln - 60), -1):
                om = re.match(r'\s*for \(([\w.]+) (' + re.escape(coll) + r') : (this\.)?(\w+)\.(values|keySet)\(\)\)', src_lines[back])
                if om:
                    outer = om
                    break
                dm = re.match(r'\s*' + RAW + r'\s+' + re.escape(coll) + r'\s*=', src_lines[back])
                if dm:
                    break
            if not outer:
                # maybe coll declared as raw local from field directly: `Map var3 = this.bpu.get(...)`
                continue
            field = outer.group(4)
            fg = find_field_generics(src, field)
            if not fg:
                continue
            container, args = fg
            # op on the OUTER map: values -> args[1]; keySet -> args[0]
            level_type = args[1] if outer.group(5) == 'values' else args[0]
            # type the outer local (coll) if it's raw
            oline = outer.group(0)
            idx = src_lines.index(oline) if oline in src_lines else None
            # find the actual line index again (search from back)
            for b in range(ln - 1, max(0, ln - 60), -1):
                if src_lines[b].strip().startswith(oline.strip()):
                    idx = b
                    break
            if idx is None:
                continue
            # outer local's declared type token:
            om2 = re.match(r'\s*for \(([\w.]+) (\w+) :', src_lines[idx])
            if om2 and re.match(r'^' + RAW + r'$', om2.group(1)):
                new = re.sub(r'\b' + re.escape(om2.group(1)) + r'(\s+' + re.escape(coll) + r' :)',
                             level_type + r'\1', src_lines[idx], count=1)
                if new != src_lines[idx]:
                    src_lines[idx] = new
                    changed = True
                    # now type the INNER iteration target from level_type's args
            # inner: target X from level_type's value args
            if '<' in level_type:
                ic = re.match(r'([\w.]+)<(.+)>$', level_type)
                if ic:
                    inner_container = ic.group(1)
                    inner_args = split_generics(ic.group(2))
                    want = inner_args[1] if op == 'values' else (inner_args[0] if op == 'keySet' else None)
                    if op == 'entrySet' and len(inner_args) == 2:
                        want = f'Map.Entry<{inner_args[0]}, {inner_args[1]}>'
                    if want:
                        # rewrite the inner for-line: for (X v : coll.values())
                        im = re.match(r'\s*for \(([\w.]+) (\w+) : ' + re.escape(coll) + r'\.(values|entrySet|keySet)\(\)\)', text)
                        if im:
                            new = re.sub(r'\b' + re.escape(im.group(1)) + r'(\s+' + re.escape(im.group(2)) + r' :)',
                                         want.replace('\\', '') + r'\1', text, count=1)
                            if new != text:
                                src_lines[ln] = new
                                changed = True
        if changed:
            open(path, 'w', encoding='utf-8').write('\n'.join(src_lines) + '\n')
            fixed += 1
    print('pass6 files rewritten:', fixed)

if __name__ == '__main__':
    main()
