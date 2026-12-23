import collections
import os
import struct
import sys
import zipfile

DAT = r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip'
BIN = r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9-bin.decrypted.zip'


def parse_cp(b):
    if b[:4] != b'\xca\xfe\xba\xbe':
        return None
    cnt = struct.unpack_from('>H', b, 8)[0]
    i = 1
    o = 10
    cp = [None] * cnt
    while i < cnt:
        t = b[o]
        o += 1
        if t == 1:
            l = struct.unpack_from('>H', b, o)[0]
            cp[i] = (t, b[o + 2:o + 2 + l].decode('utf-8', 'replace'))
            o += 2 + l
        elif t in (7, 8, 16, 19, 20):
            cp[i] = (t, struct.unpack_from('>H', b, o)[0])
            o += 2
        elif t == 15:
            cp[i] = (t, b[o], struct.unpack_from('>H', b, o + 1)[0])
            o += 3
        elif t in (3, 4, 9, 10, 11, 12, 17, 18):
            cp[i] = (t, struct.unpack_from('>I', b, o)[0])
            o += 4
        elif t in (5, 6):
            cp[i] = (t, struct.unpack_from('>Q', b, o)[0])
            o += 8
            i += 1
        else:
            raise ValueError('unknown cp tag %d at %d' % (t, o))
        i += 1
    return cp


def class_refs(b):
    cp = parse_cp(b)
    out = set()
    for x in cp:
        if x and x[0] == 7:
            out.add(cp[x[1]][1])
    return out


def load_classes():
    data = {}
    for path in (DAT, BIN):
        z = zipfile.ZipFile(path)
        for n in z.namelist():
            if n.endswith('.class'):
                data.setdefault(n[:-6], z.read(n))
    return data


if __name__ == '__main__':
    data = load_classes()
    print('total classes', len(data))
    defaults = {n for n in data if '/' not in n}
    bypkg = collections.defaultdict(set)
    for n in data:
        if '/' in n:
            pkg, base = n.rsplit('/', 1)
            bypkg[pkg].add(base)
    print('default classes', len(defaults))
    coll_names = defaults & set().union(*bypkg.values())
    print('default names colliding with some package class', len(coll_names))

    refs_cache = {}
    for n, b in data.items():
        refs_cache[n] = class_refs(b)

    per_class_coll = {}
    both_classes = []
    total_imports = 0
    for name, refs in refs_cache.items():
        if '/' not in name:
            continue
        pkg = name.rsplit('/', 1)[0]
        drefs = {r for r in refs if '/' not in r}
        coll = drefs & bypkg[pkg]
        if coll:
            per_class_coll[name] = coll
            total_imports += len(coll)
            srefs = {r.rsplit('/', 1)[1] for r in refs if '/' in r and r.rsplit('/', 1)[0] == pkg}
            both = coll & srefs
            if both:
                both_classes.append((name, both))
    print('named classes needing explicit import for default refs', len(per_class_coll), 'imports', total_imports)
    print('classes referencing BOTH default and same-package same name', len(both_classes))
    for name, both in both_classes[:25]:
        print('  BOTH', name, sorted(both))
    by_pkg = collections.Counter(n.rsplit('/', 1)[0] for n in per_class_coll)
    print('affected packages', by_pkg.most_common(15))

    # Which named packages reference which default classes in general
    all_def_ref = collections.Counter()
    for name, refs in refs_cache.items():
        for r in refs:
            if '/' not in r:
                all_def_ref[r] += 1
    print('most referenced default classes', all_def_ref.most_common(15))
