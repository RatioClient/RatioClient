#!/usr/bin/env python3
"""Pass 8 raw-generics fixer — the honest 84-file worklist (full-attribution errors).

Shapes handled (all bytecode-verified like passes 5-7):
  A) `for (X v : rawColl)` — type the raw collection decl from bytecode Signature
     of the method that produced it, or from the enclosing field/getter.
  B) `X v = rawExpr` initializer call — same bytecode-signature typing.
  C) Assignment from raw Map.entrySet()/values()/keySet() iteration — type the
     raw Map decl from the producing method's bytecode signature.
  D) `X x = rawList.get(i)` — type raw List decl from producer.

Strategy: for each failing line, find the raw variable involved, walk up to its
decl, find the producing call, read the producing method's Signature from
bytecode (javap -v), retype the decl.
"""
import os, re, subprocess, zipfile, json

ROOT = '/home/z/work/extract/WingClient'
SRC = os.path.join(ROOT, 'reconstructed/java-client/src/main/java')
DAT = os.path.join(ROOT, 'analysis/out/client/BLClient-1.8.9.decrypted.zip')
BIN = os.path.join(ROOT, 'analysis/out/client/BLClient-1.8.9-bin.decrypted.zip')
MCJAR = os.path.join(ROOT, 'analysis/work/mc-relocated-dat/mc-1.8.9-dat-relocated.jar')
JAVAP = '/home/z/work/jdk/jdk-21.0.13.1+2/bin/javap'
TMP = '/tmp/p8fix'
os.makedirs(TMP, exist_ok=True)

RAW = r'(?:List|Map|Set|ArrayList|HashMap|HashSet|LinkedList|TreeMap|TreeSet|LinkedHashMap|LinkedHashSet|Deque|Queue|Iterable|Collection|Entry)'

_zips = {}
def class_bytecode(internal):
    if internal in _zips:
        return _zips[internal]
    for zp in (DAT, BIN, MCJAR):
        try:
            with zipfile.ZipFile(zp) as z:
                _zips[internal] = z.read(internal + '.class')
                return _zips[internal]
        except KeyError:
            continue
    _zips[internal] = None
    return None

def javap_verbose(internal):
    b = class_bytecode(internal)
    if b is None:
        return None
    p = os.path.join(TMP, 'probe.class')
    open(p, 'wb').write(b)
    return subprocess.run([JAVAP, '-p', '-v', p], capture_output=True, text=True).stdout

def sig_to_source(sig_type):
    """'Ljava/util/List<Lnet/badlion/a/aHr$b;>;' -> ('List', ['aHr.b']) style dotted args."""
    m = re.match(r'L(?:java/util/)?(\w+)<(.+)>;$', sig_type)
    if not m:
        return None
    container = m.group(1)
    inner = m.group(2)
    args = []
    for a in re.findall(r'(L[^;]+;|T\w+;)', inner):
        if a.startswith('L'):
            args.append(a[1:-1].replace('/', '.').replace('$', '.'))
        else:
            args.append(a)
    return container, args

def method_return_sig(internal, method, arghint=None):
    """Find `method(...)` decl in javap -v, return (container, args) of its Signature return."""
    out = javap_verbose(internal)
    if not out:
        return None
    # find the method block
    pat = re.compile(r'^\s+[\w<>.,\[\] ]*?' + re.escape(method) + r'\([^)]*\);', re.M)
    starts = [m.start() for m in pat.finditer(out)]
    for st in starts:
        block = out[st:st + 1200]
        sm = re.search(r'Signature:.*?//\s*\([^)]*\)(\S+)', block)
        if sm:
            r = sig_to_source(sm.group(1))
            if r:
                return r
    return None

def field_sig(internal, field):
    out = javap_verbose(internal)
    if not out:
        return None
    pat = re.compile(r'^\s+[\w.<>\[\], ]+\s' + re.escape(field) + r';', re.M)
    m = pat.search(out)
    if not m:
        return None
    block = out[m.start():m.start() + 600]
    sm = re.search(r'Signature:.*?//\s*(\S+);', block)
    if sm:
        r = sig_to_source(sm.group(1))
        if r:
            return r
    return None

def visible(name, pkg, imports, src):
    """Bytecode dotted name -> source-visible name in this file."""
    if '.' not in name:
        return name
    outer, simple = name.rsplit('.', 1)
    if outer == pkg:
        return simple
    # nested like aHr.b — if outer resolves in this package, use dotted simple form
    root = outer.split('.')
    if '.' in outer and outer.rsplit('.', 1)[0] == pkg:
        pass
    for imp in imports:
        if imp.endswith('.' + outer.replace('/', '.')):
            return simple
    # fq import of the exact name?
    if re.search(r'import\s+' + re.escape(name.replace('$', '.')) + r'\s*;', src):
        return name.replace('$', '.').rsplit('.', 1)[-1]
    # wildcard import covering it
    for imp in imports:
        if imp.endswith('.*') and name.startswith(imp[:-2] + '.'):
            return simple
    # nested: net.badlion.pkg.Class.inner -> simple if Class visible here
    parts = name.split('.')
    if len(parts) >= 2:
        holder = parts[-2]
        if re.search(r'\bclass\s+' + re.escape(holder) + r'\b', src):
            return parts[-1]
    return name.replace('$', '.')

def fix_one(key, errs, log):
    stage, fname = key.split('/')
    path = os.path.join(SRC, stage, fname)
    if not os.path.exists(path):
        return 0
    text = open(path, encoding='utf-8').read()
    lines = text.splitlines()
    pkg = re.search(r'package\s+([\w.]+);', text)
    if not pkg:
        return 0
    pkg = pkg.group(1)
    imports = re.findall(r'import\s+([\w.*]+)\s*;', text)
    declared = fname[:-5].split('$')[0]
    internal = (pkg + '/' + declared).replace('.', '/') if pkg != 'mc' else declared
    changed = 0
    for e in errs:
        m = re.match(r'incompatible types: Object cannot be converted to ([\w.$]+)', e['msg'])
        if not m:
            continue
        target = m.group(1)
        ln = e['line'] - 1
        if ln >= len(lines):
            continue
        line = lines[ln]
        # Shape A: for (T v : coll)
        fm = re.match(r'\s*for \(([\w.$]+) (\w+) : ([\w.]+)\)', line)
        if fm:
            coll = fm.group(3).split('.')
            base = coll[-1]
            # find decl of base var above
            for back in range(ln - 1, max(0, ln - 500), -1):
                d = lines[back]
                dm = re.match(r'\s*' + RAW + r'\s+' + re.escape(base) + r'\s*=\s*(.+);', d)
                if dm:
                    rhs = dm.group(1)
                    # producing method call: var.method(...) or field getter
                    pm = re.match(r'([\w.]+)\.(\w+)\(.*\)$', rhs)
                    got = None
                    if pm and pm.group(2) != 'values' and pm.group(2) != 'keySet' and pm.group(2) != 'entrySet':
                        recv = pm.group(1).split('.')
                        holder = recv[0]
                        # find holder's type: decl or field
                        holder_int = internal
                        hm = None
                        for b2 in range(back - 1, max(0, back - 300), -1):
                            hm = re.match(r'\s*([\w.$]+)\s+' + re.escape(holder) + r'\s*[;=]', lines[b2])
                            if hm:
                                break
                        if hm:
                            holder_int = (pkg + '/' + hm.group(1)).replace('.', '/') if pkg != 'mc' else hm.group(1).replace('.', '/')
                        got = method_return_sig(holder_int, pm.group(2))
                    if got:
                        cont, args = got
                        vtype = fm.group(1)
                        t_simple = target.split('.')[-1]
                        if args and args[-1].split('.')[-1] == t_simple or t_simple in args[-1]:
                            newdecl = cont + '<' + ', '.join(visible(a, pkg, imports, text) for a in args) + '>'
                        else:
                            newdecl = cont + '<' + vtype + '>'
                        # for Map values(): iterate values -> only retype if target matches value arg
                        lines[back] = re.sub(r'(' + RAW + r')(\s+' + re.escape(base) + r'\s*=)', newdecl + r'\2', d, count=1)
                        changed += 1
                        log.append(f'{key}: L{back+1} {dm.group(0).strip()[:60]} -> {newdecl}')
                        break
            continue
        # Shape D: X v = rawvar.get(i) / rawvar.method(...)
        am = re.match(r'\s*([\w.$]+) (\w+) = ([\w.]+)\.(\w+)\(', line)
        if am:
            recv = am.group(3)
            meth = am.group(4)
            base = recv.split('.')[0]
            t_simple = target.split('.')[-1]
            for back in range(ln - 1, max(0, ln - 600), -1):
                d = lines[back]
                dm = re.match(r'\s*' + RAW + r'\s+' + re.escape(base) + r'\s*[;=]', d)
                if dm:
                    break
                dm = re.match(r'\s*' + RAW + r'\s+' + re.escape(base) + r'\s*=\s*(.+);', d)
                if dm:
                    rhs = dm.group(1)
                    pm = re.match(r'(?:this\.)?(\w+)\.(\w+)\(.*\)$', rhs)
                    got = None
                    if pm:
                        got = method_return_sig(internal, pm.group(2))
                    elif rhs.startswith('new '):
                        got = None
                    if got:
                        cont, args = got
                        newdecl = cont + '<' + ', '.join(visible(a, pkg, imports, text) for a in args) + '>'
                        lines[back] = re.sub(r'(' + RAW + r')(\s+' + re.escape(base) + r'\s*=)', newdecl + r'\2', d, count=1)
                        changed += 1
                        log.append(f'{key}: L{back+1} retyped via {pm.group(2) if pm else "?"} -> {newdecl}')
                    break
    if changed:
        open(path, 'w', encoding='utf-8').write('\n'.join(lines) + ('\n' if text.endswith('\n') else ''))
    return changed



def fix_casts_and_entries(key, errs, log):
    """Shape E (raw casts in for-each) + Shape F (raw Entry loops) + Shape G (raw add(getKey()))."""
    stage, fname = key.split('/')
    path = os.path.join(SRC, stage, fname)
    if not os.path.exists(path):
        return 0
    text = open(path, encoding='utf-8').read()
    lines = text.splitlines()
    pkg_m = re.search(r'package\s+([\w.]+);', text)
    if not pkg_m:
        return 0
    pkg = pkg_m.group(1)
    changed = 0
    for e in errs:
        m = re.match(r'incompatible types: Object cannot be converted to ([\w.$]+)', e['msg'])
        if not m:
            continue
        target = m.group(1)
        ln = e['line'] - 1
        if ln >= len(lines):
            continue
        line = lines[ln]
        # E: for (T v : (List)expr)  /  for (T v : ((Map)expr).keySet())
        em = re.match(r'(\s*for \()([\w.$]+) (\w+) : \((List|Map|Set|Iterable|Collection)\)(.*)', line)
        if em:
            vtype = em.group(2)
            t_simple = target.split('.')[-1]
            if vtype.split('.')[-1] == t_simple or t_simple in vtype:
                if em.group(4) == 'Map':
                    # iterating map directly: for (T v : (Map)...) -> cast to Map<?,T>? original likely keySet
                    newexpr = '((java.util.Map<?, ' + vtype + '>)' + em.group(5).split('keySet')[0] + ').keySet()' if 'keySet' in em.group(5) else '(java.util.Collection<' + vtype + '>)' + em.group(5)
                    lines[ln] = em.group(1) + vtype + ' ' + em.group(3) + ' : ' + newexpr
                else:
                    lines[ln] = em.group(1) + vtype + ' ' + em.group(3) + ' : (java.util.List<' + vtype + '>)' + em.group(5)
                changed += 1
                log.append(f'{key}: L{e["line"]} cast typed -> List<{vtype}>')
                continue
        # F: for (Entry varN : raw.entrySet()) — look at body for getKey/getValue targets
        em2 = re.match(r'(\s*for \(Entry )(\w+) : ([\w.]+)\.entrySet\(\)\)', line)
        if em2:
            var = em2.group(2)
            # scan body until matching close brace at this indent
            body_keys, body_vals = set(), set()
            indent = len(line) - len(line.lstrip())
            for j in range(ln + 1, min(len(lines), ln + 60)):
                l2 = lines[j]
                if l2.strip() and (len(l2) - len(l2.lstrip())) <= indent and l2.strip().startswith('}'):
                    break
                for km in re.finditer(r'\(\(?[\w.]*\)?' + re.escape(var) + r'\.getKey\(\)\)', l2):
                    pass
                for tm in re.finditer(r'\(([\w.$\[]]+)\)' + re.escape(var) + r'\.(getKey|getValue)\(\)', l2):
                    if tm.group(2) == 'getKey':
                        body_keys.add(tm.group(1))
                    else:
                        body_vals.add(tm.group(1))
                for tm in re.finditer(r'([\w.$\[]]+) \w+ = ' + re.escape(var) + r'\.(getKey|getValue)\(\)', l2):
                    if tm.group(2) == 'getKey':
                        body_keys.add(tm.group(1))
                    else:
                        body_vals.add(tm.group(1))
                for tm in re.finditer(re.escape(var) + r'\.(getKey|getValue)\(\)', l2):
                    pass
            kt = sorted(body_keys)[0] if len(body_keys) == 1 else '?'
            vt = sorted(body_vals)[0] if len(body_vals) == 1 else (target.split('.')[-1] if target.split('.')[-1] != 'Entry' else '?')
            if kt != '?' or vt != '?':
                lines[ln] = em2.group(1) + '<' + (kt if kt != '?' else '?') + ', ' + (vt if vt != '?' else '?') + '> ' + em2.group(2) + ' : ' + em2.group(3) + '.entrySet())'
                changed += 1
                log.append(f'{key}: L{e["line"]} Entry typed <{kt},{vt}>')
                continue
    if changed:
        open(path, 'w', encoding='utf-8').write('\n'.join(lines) + ('\n' if text.endswith('\n') else ''))
    return changed

def main():
    fails = json.load(open('/tmp/failures84.json'))
    log = []
    total = 0
    for key, errs in sorted(fails.items()):
        total += fix_one(key, errs, log)
        total += fix_casts_and_entries(key, errs, log)
    print(f'pass-8: {total} decls retyped across the worklist')
    for l in log[:40]:
        print('  ', l)
    json.dump(log, open('/tmp/p8fix/changes.json', 'w'), indent=1)

if __name__ == '__main__':
    main()
