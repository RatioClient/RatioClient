#!/usr/bin/env python3
"""Pass 5 raw-generics fixer — remaining straggler shapes:

  1) `List var2 = var1.byn();` — initializer is a method call; get the generic
     return type from the ENCLOSING class's bytecode (javap), then type the decl.
  2) `for (List var5 : var3)` where var3 is already List<List<X>> — read X from
     the var3 declaration's own type args and apply to var5 (source-local fix).
  3) `for (T v : (Map/List)expr)` raw casts feeding for-each -> type the cast.
  4) `var.add(var6.getKey())` / `Integer x = var4.put(...)` on raw Map locals ->
     type decl as Map<Object, X> where X is the Entry key/value target if visible,
     else Map raw->skip (needs bytecode).

Runs against current javac.log. Idempotent.
"""
import os
import re
import subprocess
import zipfile

ROOT = '/home/z/work/extract/WingClient'
SRC = os.path.join(ROOT, 'reconstructed/java-client/src/main/java')
DAT = os.path.join(ROOT, 'analysis/out/client/BLClient-1.8.9.decrypted.zip')
BIN = os.path.join(ROOT, 'analysis/out/client/BLClient-1.8.9-bin.decrypted.zip')
JAVAP = '/home/z/work/jdk-debs/extracted/usr/lib/jvm/java-21-openjdk-amd64/bin/javap'
TMP = '/tmp/p5fix'
os.makedirs(TMP, exist_ok=True)

RAW = r'(?:List|Map|Set|ArrayList|HashMap|HashSet|LinkedList|TreeMap|TreeSet|LinkedHashMap|LinkedHashSet|Deque|Queue|Iterable|Collection|java\.util\.List|java\.util\.Map|java\.util\.Set|java\.util\.ArrayList|java\.util\.HashMap|java\.util\.HashSet|java\.util\.LinkedList|java\.util\.TreeMap|java\.util\.TreeSet|java\.util\.LinkedHashMap|java\.util\.LinkedHashSet|java\.util\.Deque|java\.util\.Queue|java\.util\.Iterable|java\.util\.Collection)'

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

def class_bytecode(internal):
    for zp in (DAT, BIN):
        try:
            with zipfile.ZipFile(zp) as z:
                return z.read(internal + '.class')
        except KeyError:
            continue
    return None

def generic_return(internal, method):
    """javap -v; find `method(...);` decl then the following Signature comment
    'Signature: #N  // (...)Ljava/util/List<Lpkg/Cls;>;' within 800 chars."""
    cls_bytes = class_bytecode(internal)
    if cls_bytes is None:
        return None
    p = os.path.join(TMP, 'probe.class')
    open(p, 'wb').write(cls_bytes)
    outv = subprocess.run([JAVAP, '-p', '-v', p], capture_output=True, text=True).stdout
    pat3 = re.compile(re.escape(method) + r'\([^)]*\);[\s\S]{0,800}?Signature:.*?//\s*(\S+)')
    m3 = pat3.search(outv)
    if not m3:
        return None
    sig = m3.group(1)
    mm = re.match(r'\([^)]*\)Ljava/util/(\w+)<(.+)>;', sig)
    if not mm:
        return None
    container = mm.group(1)
    inner = mm.group(2)
    args = re.findall(r'L([^;]+);', inner)
    dotted = [a.replace('/', '.').replace('$', '.') for a in args]
    return container, dotted

def type_of_dotted(d, this_pkg, imports):
    """Convert dotted bytecode type to a source-visible simple name."""
    if '.' in d:
        outer_pkg, simple = d.rsplit('.', 1)
    else:
        return d
    # nested type net.badlion.a.aHr.b -> aHr.b
    if outer_pkg == this_pkg or outer_pkg.replace('.', '/') in imports:
        return simple
    return d

def main():
    fails = load_failures()
    fixed = 0
    for key, errs in sorted(fails.items()):
        stage, fname = key.split('/')
        path = os.path.join(SRC, stage, fname)
        if not os.path.exists(path):
            continue
        src_lines = open(path, encoding='utf-8').read().splitlines()
        src = '\n'.join(src_lines)
        pkg = re.search(r'package\s+([\w.]+);', src).group(1)
        declared = fname[:-5].split('$')[0]
        internal = ((pkg + '/' + declared) if pkg != 'mc' else declared).replace('.', '/')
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
            if not fm:
                continue
            # javac reports the target as the SIMPLE name; the source may qualify it (aHr.b)
            t_simple = target.split('.')[-1]
            f_simple = fm.group(1).split('.')[-1]
            if f_simple != t_simple:
                continue
            coll = fm.group(3)
            # find decl of coll above
            for back in range(ln - 1, max(0, ln - 400), -1):
                dline = src_lines[back]
                dm = re.match(r'\s*' + RAW + r'\s+' + re.escape(coll) + r'\s*=\s*new\s+\w+\(\);', dline)
                if dm:
                    # empty constructor: type from the for-each target (source's own written form)
                    generic = f'<{fm.group(1)}>'
                    src_lines[back] = re.sub(r'(' + RAW + r')(\s+' + re.escape(coll) + r'\s*=)',
                                             lambda mo: mo.group(1) + generic + mo.group(2), dline, count=1)
                    changed = True
                    break
                dm = re.match(r'\s*' + RAW + r'\s+' + re.escape(coll) + r'\s*=\s*(.+);', dline)
                if dm:
                    rhs = dm.group(1)
                    # shape 2: rhs is another local with known generic args
                    rm = re.match(r'(\w+)(?:\.(\w+)\(\))?$', rhs)
                    if rm and rm.group(2) is None:
                        srcvar = rm.group(1)
                        # find srcvar's own decl
                        for b2 in range(back - 1, max(0, back - 200), -1):
                            d2 = re.search(r'\b(?:List|ArrayList|Set)<([^<>]+)>\s+' + re.escape(srcvar) + r'\b', src_lines[b2])
                            if d2:
                                inner = d2.group(1).strip()
                                src_lines[back] = re.sub(r'(' + RAW + r')(\s+' + re.escape(coll) + r'\s*=)',
                                                         lambda mo: mo.group(1) + f'<{inner}>' + mo.group(2), dline, count=1)
                                changed = True
                                break
                        break
                    # shape 1: rhs is method call var.meth() or this.meth() or x.y.meth()
                    mm2 = re.search(r'(\w+)\.(\w+)\(\)$', rhs)
                    if mm2:
                        recv, meth = mm2.group(1), mm2.group(2)
                        # resolve recv's type from its decl
                        recv_type = None
                        for b2 in range(back - 1, max(0, back - 200), -1):
                            d2 = re.search(r'\b([\w.]+)\s+' + re.escape(recv) + r'\s*[=;)]', src_lines[b2])
                            if d2:
                                recv_type = d2.group(1)
                                break
                        if recv_type:
                            if '.' in recv_type:
                                # nested type 'aHr.b' -> pkg/aHr$b
                                outer_c, inner_c = recv_type.rsplit('.', 1)
                                recv_internal = ((pkg + '/' + outer_c) if '.' not in outer_c else outer_c).replace('.', '/') + '$' + inner_c
                            else:
                                recv_internal = (pkg + '/' + recv_type).replace('.', '/')
                            gr = generic_return(recv_internal, meth)
                            if gr:
                                container, args = gr
                                if container == 'List' and len(args) == 1:
                                    arg = type_of_dotted(args[0], pkg, set())
                                    # prefer the source's own qualification (e.g. aHr.b)
                                    if arg.startswith(pkg + '.'):
                                        arg = arg[len(pkg) + 1:]
                                    generic = f'<{arg}>'
                                    src_lines[back] = re.sub(r'(' + RAW + r')(\s+' + re.escape(coll) + r'\s*=)',
                                                             lambda mo: mo.group(1) + generic + mo.group(2), dline, count=1)
                                    changed = True
                    break
                dm2 = re.match(r'\s*(?:private|public|protected)?\s*' + RAW + r'\s+' + re.escape(coll) + r'\s*;', dline)
                if dm2:
                    break  # field decl — not handled here
                pm = re.search(r'\(' + RAW + r'\s+' + re.escape(coll) + r'\s*[,)]', dline)
                if pm:
                    break  # param — handled by pass4 style; skip here
        if changed:
            open(path, 'w', encoding='utf-8').write('\n'.join(src_lines) + '\n')
            fixed += 1
    print('pass5 files rewritten:', fixed)

if __name__ == '__main__':
    main()
