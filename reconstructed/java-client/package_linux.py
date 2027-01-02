#!/usr/bin/env python3
"""Phase 3 packaging: assemble the reconstructed client jar (Linux toolchain).

Run after scripts/build_full.py has produced target-linux/classes.

Inputs (repo-relative):
  reconstructed/java-client/target-linux/classes       javac-21 -source/-target 8 output
  analysis/out/client/BLClient-1.8.9.decrypted.zip     authoritative dat archive
  analysis/out/client/BLClient-1.8.9-bin.decrypted.zip bin archive
  analysis/work/mc-relocated-dat/mc-1.8.9-dat-relocated.jar  relocated MC provider
  analysis/work/launch/BLClient-merged.jar             runtime jar (trim validation)
  analysis/work/javac-trial/stub-classes               compile-time annotation/compat stubs
  work/libs/*.jar (outside the repo)                   51 runtime libraries
  reconstructed/java-client/src/main/resources          staged assets (inner-decrypted dat resources)

Output:
  reconstructed/java-client/target-linux/wing-client-java-4.5.12.jar
  reconstructed/java-client/target-linux/build-report-package.json

Jar policy (BUILD.md, SESSION_2027-01-01_RECONSTRUCTION_S48):
  * The body of the jar is the compiled reconstruction (case-preserving zip
    entries; the 1,659 case-colliding groups survive at zip level).
  * Root-package originals are NOT duplicated into the jar: their runtime
    provider is the relocated MC jar (mc/<Name>), which superset-covers all
    543 root classes of dat+bin. The compile-time relocation world is the
    runtime world for the reconstructed client.
  * Non-root originals missing from compilation (keyword-named classes such
    as `do`/`if`, double-nested `$a$a` members, and a few small helpers)
    keep their archive bytecode at the original name, dat precedence.
    Class bytes copied from the archives are trimmed at the logical class-file
    end: every dat/bin entry carries a 1..16-byte PKCS#7 block-padding tail
    from the encrypted container format (7,227/7,227 dat and 168/168 bin
    entries; tail bytes = pad length repeated). The runtime form is the
    trimmed prefix - verified byte-for-byte against every shared entry of the
    runtime BLClient-merged.jar (7,227/7,227 trim-equal). A standard JVM
    defineClass rejects the padded form (ClassFormatError: extra bytes), so
    the jar ships the trimmed bytes.
  * dat resources ship as the staged plaintext tree (src/main/resources):
    the dat archive's non-class entries are inner-AES-256-CBC ciphertext in
    the container; the original classloader decrypts resources on the fly,
    so the reconstruction decrypts them at package time instead. Every
    staged file is verified byte-equal to the inner-decrypted dat entry
    (42/42), and every dat ciphertext entry is byte-equal to the runtime
    jar (42/42), whose loader performs the same decryption at runtime.
  * No MANIFEST: the original archives carry none (custom classloader).

Link audit: every class's constant pool is parsed; each referenced class must
resolve against the jar, the relocated MC jar, the 51 runtime libraries, the
compile-time stub dir, or the JDK (java/, javax/, sun/, com/sun/, jdk/
prefixes). net/minecraftforge/** references are recorded as expected-external
(lazy: OptiFine ships Forge-compat paths that are never resolved on the
vanilla runtime). Anything else is reported unresolved.
"""
import json
import os
import sys
import zipfile

from Crypto.Cipher import AES

HERE = os.path.dirname(os.path.abspath(__file__))          # reconstructed/java-client
ROOT = os.path.abspath(os.path.join(HERE, '..', '..'))     # repo root
CLASSES = os.path.join(HERE, 'target-linux', 'classes')
TARGET = os.path.join(HERE, 'target-linux')
DAT = os.path.join(ROOT, 'analysis', 'out', 'client', 'BLClient-1.8.9.decrypted.zip')
BIN = os.path.join(ROOT, 'analysis', 'out', 'client', 'BLClient-1.8.9-bin.decrypted.zip')
REL = os.path.join(ROOT, 'analysis', 'work', 'mc-relocated-dat',
                   'mc-1.8.9-dat-relocated.jar')
STUB = os.path.join(ROOT, 'analysis', 'work', 'javac-trial', 'stub-classes')
MERGED = os.path.join(ROOT, 'analysis', 'work', 'launch', 'BLClient-merged.jar')
RES = os.path.join(HERE, 'src', 'main', 'resources')
LIBS = '/home/z/my-project/work/libs'
JAR_OUT = os.path.join(TARGET, 'wing-client-java-4.5.12.jar')
REPORT = os.path.join(TARGET, 'build-report-package.json')
FIXED_DT = (2027, 1, 1, 0, 0, 0)

JDK_PREFIXES = ('java/', 'javax/', 'sun/', 'com/sun/', 'jdk/')

# Inner payload crypto (reconnaissance/INVENTORY.md section 6): the dat
# container encrypts every entry with AES-256-CBC (no-padding mode; the
# packer appends PKCS#7 itself). The decrypted archive's class entries were
# inner-decrypted by the original analysis tooling; the resource entries
# were left as ciphertext and are decrypted here.
INNER_KEY = bytes.fromhex('6266A675CAFEC5ED35759D5930DAF6A827F25B8822E7599A0598CD707DCA4AEE')
INNER_IV = bytes.fromhex('9A5342C07B2BF0D190CD6FACB137E065')


def decrypt_dat_resource(data):
    """Inner-decrypt a dat resource entry and strip its PKCS#7 tail."""
    if len(data) % 16 != 0:
        raise ValueError('not block aligned')
    out = AES.new(INNER_KEY, AES.MODE_CBC, INNER_IV).decrypt(data)
    n = out[-1]
    if not (1 <= n <= 16) or out[-n:] != bytes([n]) * n:
        raise ValueError('bad PKCS#7 tail (last=%d)' % n)
    return out[:-n]


def zclasses(path):
    with zipfile.ZipFile(path) as z:
        return {n for n in z.namelist() if n.endswith('.class')}


def logical_class_len(data):
    """Parse a class file, return the logical end offset.

    Every decrypted archive entry carries PKCS#7 container padding beyond
    this offset; the runtime form is the data[:ret] prefix.
    Raises on malformed structure.
    """
    if data[:4] != b'\xca\xfe\xba\xbe':
        raise ValueError('not a class file')
    n = int.from_bytes(data[8:10], 'big')
    pos = 10
    i = 1
    while i < n:
        tag = data[pos]
        pos += 1
        if tag == 1:      # Utf8
            ln = int.from_bytes(data[pos:pos + 2], 'big')
            pos += 2 + ln
        elif tag in (3, 4):
            pos += 4
        elif tag in (5, 6):
            pos += 8
            i += 1
        elif tag in (7, 8, 16, 19, 20):
            pos += 2
        elif tag in (9, 10, 11, 12, 17, 18):
            pos += 4
        elif tag == 15:
            pos += 3
        else:
            raise ValueError('unknown constant-pool tag %d' % tag)
        i += 1
    pos += 6                       # access_flags, this_class, super_class
    pos += 2 * int.from_bytes(data[pos:pos + 2], 'big') + 2   # interfaces
    for _ in range(2):             # fields, then methods
        cnt = int.from_bytes(data[pos:pos + 2], 'big')
        pos += 2
        for _ in range(cnt):
            pos += 6               # access, name, descriptor
            acnt = int.from_bytes(data[pos:pos + 2], 'big')
            pos += 2
            for _ in range(acnt):
                aln = int.from_bytes(data[pos + 2:pos + 6], 'big')
                pos += 6 + aln
    cnt = int.from_bytes(data[pos:pos + 2], 'big')
    pos += 2
    for _ in range(cnt):           # class attributes
        aln = int.from_bytes(data[pos + 2:pos + 6], 'big')
        pos += 6 + aln
    return pos


def class_refs(data):
    """Referenced class names (slashed) from a .class constant pool.
    Returns a set; a singleton {'__PARSE_FAILED__'} marks an unreadable pool."""
    try:
        return _class_refs(data)
    except (IndexError, ValueError):
        return {'__PARSE_FAILED__'}


def _class_refs(data):
    """Referenced class names (slashed) from a .class constant pool."""
    if len(data) < 10 or data[:4] != b'\xca\xfe\xba\xbe':
        return set()
    n = int.from_bytes(data[8:10], 'big')   # constant_pool_count
    cp = [None] * n
    pos = 10                                # pool entries start after the header
    i = 1
    while i < n:
        tag = data[pos]
        pos += 1
        if tag == 1:      # Utf8
            ln = int.from_bytes(data[pos:pos + 2], 'big')
            pos += 2
            cp[i] = data[pos:pos + ln]
            pos += ln
        elif tag in (3, 4):
            pos += 4
        elif tag in (5, 6):
            pos += 8
            i += 1        # 8-byte constants take two slots
        elif tag == 7:    # Class
            cp[i] = int.from_bytes(data[pos:pos + 2], 'big')
            pos += 2
        elif tag == 8:
            pos += 2
        elif tag in (9, 10, 11, 12, 17, 18):
            pos += 4
        elif tag == 15:
            pos += 3
        elif tag in (16, 19, 20):
            pos += 2
        else:
            raise ValueError('unknown constant-pool tag %d at %d' % (tag, pos - 1))
        i += 1
    refs = set()
    for slot in cp:
        if isinstance(slot, int):
            raw = cp[slot]
            if isinstance(raw, bytes):
                name = raw.decode('utf-8', 'replace')
                while name.startswith('['):
                    name = name[1:]
                if name.startswith('L') and name.endswith(';'):
                    name = name[1:-1]
                if name:
                    refs.add(name)
    return refs


def main():
    for p, label in ((CLASSES, 'compiled classes dir'),
                     (DAT, 'dat zip'), (BIN, 'bin zip'), (REL, 'relocated jar')):
        if not os.path.exists(p):
            print('FATAL missing', label, p)
            sys.exit(1)

    # ---- sets ----
    compiled = {}
    for dp, dn, fn in os.walk(CLASSES):
        for f in fn:
            if f.endswith('.class'):
                full = os.path.join(dp, f)
                compiled[os.path.relpath(full, CLASSES).replace(os.sep, '/')] = full
    dat_cls = zclasses(DAT)
    bin_cls = zclasses(BIN)
    orig = dat_cls | bin_cls
    rel_cls = zclasses(REL)
    rel_root = {n[3:] for n in rel_cls if n.startswith('mc/')}
    stub_cls = set()
    for dp, dn, fn in os.walk(STUB):
        for f in fn:
            if f.endswith('.class'):
                stub_cls.add(os.path.relpath(os.path.join(dp, f), STUB).replace(os.sep, '/'))
    libs_cls = set()
    if os.path.isdir(LIBS):
        for f in sorted(os.listdir(LIBS)):
            if f.endswith('.jar'):
                try:
                    libs_cls |= zclasses(os.path.join(LIBS, f))
                except zipfile.BadZipFile:
                    pass

    comp_set = set(compiled)
    covered_direct = orig & comp_set
    root_orig = {c for c in orig if '/' not in c}
    root_via_mc = {c for c in root_orig if ('mc/' + c) in comp_set}
    root_direct = root_orig & comp_set
    root_via_rel = {c for c in root_orig if c in rel_root}
    root_unaccounted = root_orig - root_via_mc - root_direct - root_via_rel
    fallback = sorted((orig - comp_set) - root_orig)
    # root originals staged at their own root name (le, lx) instead of under mc/
    root_native = root_direct
    # root originals staged under the relocated mc/ name only
    root_reloc_only = root_via_mc - root_direct
    # root originals with no source at all; runtime provider is the relocated jar
    root_rel_only = root_orig - root_direct - root_via_mc

    print('compiled classes        :', len(compiled))
    print('original dat+bin classes:', len(orig))
    print('  covered compiled (same name) :', len(covered_direct))
    print('  root originals               :', len(root_orig))
    print('    staged at root (native)    :', len(root_native), sorted(root_native))
    print('    staged at mc/              :', len(root_reloc_only))
    print('    provided by relocated jar  :', len(root_rel_only), sorted(root_rel_only))
    print('    unaccounted                :', len(root_unaccounted), sorted(root_unaccounted))
    print('  bytecode fallback (non-root) :', len(fallback))
    if root_unaccounted or root_orig != (root_native | root_reloc_only | root_rel_only):
        print('FATAL: root originals with no provider')
        sys.exit(1)

    # census arithmetic: every original class must be accounted for exactly once
    census = {
        'original_classes': len(orig),
        'covered_compiled_same_name': len(covered_direct - root_orig),
        'covered_compiled_root_native': len(root_native),
        'covered_compiled_relocated': len(root_reloc_only),
        'covered_relocated_jar_only': len(root_rel_only),
        'covered_bytecode_fallback': len(fallback),
    }
    census_total = sum(v for k, v in census.items() if k != 'original_classes')
    print('census total            :', census_total, '==', len(orig))
    if census_total != len(orig):
        print('FATAL: census mismatch')
        sys.exit(1)

    # ---- assemble ----
    # Class bytes copied from the archives are trimmed at the logical class
    # end (PKCS#7 container padding removal) and, when the runtime merged jar
    # carries the same name, validated byte-for-byte against it.
    trim_stats = {'trimmed': 0, 'pad_bytes': 0, 'runtime_equal': 0,
                  'absent_from_runtime_jar': []}
    mz_names = zclasses(MERGED) if os.path.exists(MERGED) else set()
    mzf = zipfile.ZipFile(MERGED) if os.path.exists(MERGED) else None

    # ---- bin OptiFine-integrated variant swap ----
    # The runtime world the compiled client talks to is the patched (merged)
    # world: OptiFine-integrated vanilla variants win for every class the bin
    # archive carries (avh of*-fields, bfd.isMultiTexture, ...). The compiled
    # mc/<Name> classes whose source was staged from the dat archive carry the
    # vanilla variants and shadow the relocated jar's bin-derivative entries,
    # breaking binary compatibility at runtime (NoSuchMethodError
    # mc.bfd.isMultiTexture, reproduced in the first natives run). For those
    # names the packaged jar ships the relocated (bin-derived, mc-renamed)
    # bytes instead of the compiled class.
    bin_mc_names = {}
    with zipfile.ZipFile(BIN) as zb:
        for n in zb.namelist():
            if n.endswith('.class') and '/' not in n:
                arc = 'mc/' + n
                if arc in compiled:
                    bin_mc_names[arc] = n
    swap_stats = {'bin_variant_swapped': sorted(bin_mc_names)}
    relzf = zipfile.ZipFile(REL)

    def trimmed_class_bytes(src_zip, name):
        with zipfile.ZipFile(src_zip) as iz:
            data = iz.read(name)
        ll = logical_class_len(data)
        pad = len(data) - ll
        if not (1 <= pad <= 16) or data[ll:] != bytes([pad]) * pad:
            print('FATAL: %s in %s does not carry PKCS#7 padding (pad=%d)'
                  % (name, os.path.basename(src_zip), pad))
            sys.exit(1)
        trim_stats['trimmed'] += 1
        trim_stats['pad_bytes'] += pad
        if name in mz_names and mzf is not None:
            if mzf.read(name) != data[:ll]:
                print('FATAL: trimmed %s differs from runtime jar entry' % name)
                sys.exit(1)
            trim_stats['runtime_equal'] += 1
        else:
            trim_stats['absent_from_runtime_jar'].append(name)
        return data[:ll]

    entries = {}          # arcname -> (kind, payload)
    for arc, full in compiled.items():
        if arc in bin_mc_names:
            # OptiFine-integrated variant wins: relocated bin-derived bytes
            # (the relocated jar stores the bin root class at mc/<Name>)
            entries[arc] = ('relbytes', (REL, arc))
        else:
            entries[arc] = ('file', full)
    for arc in fallback:
        src = DAT if arc in dat_cls else BIN
        entries[arc] = ('bytes', trimmed_class_bytes(src, arc))
    with zipfile.ZipFile(DAT) as z:
        dat_res = [n for n in z.namelist() if not n.endswith('.class')]
    for n in dat_res:
        staged = os.path.join(RES, n)
        if not os.path.exists(staged):
            print('FATAL: dat resource has no staged plaintext:', n)
            sys.exit(1)
        entries[n] = ('file', staged)

    if mzf is not None:
        mzf.close()
    if os.path.exists(JAR_OUT):
        os.remove(JAR_OUT)
    written = 0
    with zipfile.ZipFile(JAR_OUT, 'w', zipfile.ZIP_DEFLATED) as z:
        for arc in sorted(entries):
            kind, payload = entries[arc]
            if kind == 'file':
                with open(payload, 'rb') as fh:
                    z.writestr(zipfile.ZipInfo(arc, FIXED_DT), fh.read())
            elif kind == 'bytes':
                z.writestr(zipfile.ZipInfo(arc, FIXED_DT), payload)
            else:
                zp, name = payload
                with zipfile.ZipFile(zp) as iz:
                    z.writestr(zipfile.ZipInfo(arc, FIXED_DT), iz.read(name))
            written += 1
    size = os.path.getsize(JAR_OUT)
    print('jar written:', JAR_OUT, written, 'entries,', size, 'bytes')

    # ---- resource checks ----
    # 1. staged plaintext == inner-decrypted dat entry (the runtime form)
    # 2. dat ciphertext entry == runtime jar entry (loader decrypts at runtime)
    res_equal, res_diff = 0, []
    dat_rt_equal = 0
    with zipfile.ZipFile(DAT) as zd, zipfile.ZipFile(MERGED) as zm:
        for n in dat_res:
            try:
                dec = decrypt_dat_resource(zd.read(n))
            except Exception as e:
                print('FATAL: cannot decrypt dat resource %s: %s' % (n, e))
                sys.exit(1)
            staged = open(os.path.join(RES, n), 'rb').read()
            if staged == dec:
                res_equal += 1
            else:
                res_diff.append(n)
            if n in zm.namelist() and zm.read(n) == zd.read(n):
                dat_rt_equal += 1
    print('resources: staged plaintext equal to decrypted dat:', res_equal,
          'differing:', len(res_diff))
    print('resources: dat ciphertext byte-equal to runtime jar:', dat_rt_equal,
          '/', len(dat_res))

    # ---- link audit ----
    def bare(names):
        return {n[:-6] for n in names if n.endswith('.class')}

    expected = bare(set(entries)) | bare(rel_cls) | bare(libs_cls) | bare(stub_cls)
    unresolved = {}
    forge_lazy = 0
    audited = 0
    parse_failed = []
    for arc in sorted(entries):
        if not arc.endswith('.class'):
            continue
        kind, payload = entries[arc]
        if kind == 'file':
            data = open(payload, 'rb').read()
        elif kind == 'bytes':
            data = payload
        else:
            zp, name = payload
            with zipfile.ZipFile(zp) as iz:
                data = iz.read(name)
        audited += 1
        refs = class_refs(data)
        if '__PARSE_FAILED__' in refs:
            parse_failed.append(arc)
            continue
        for ref in refs:
            if len(ref) == 1 and ref in 'BCDFIJSZV':
                continue  # primitive type descriptor (int.class etc.)
            if ref in expected or ref.startswith(JDK_PREFIXES):
                continue
            if ref.startswith('net/minecraftforge/'):
                forge_lazy += 1
                continue
            unresolved.setdefault(arc, set()).add(ref)
    print('link audit: classes audited:', audited,
          'forge-lazy refs:', forge_lazy,
          'classes with unresolved refs:', len(unresolved),
          'parse-failed pools:', len(parse_failed))
    for arc in parse_failed[:12]:
        print('  PARSE-FAILED:', arc)
    for arc in sorted(unresolved)[:12]:
        print('  ', arc, '->', sorted(unresolved[arc])[:6])

    # ---- verify written jar ----
    with zipfile.ZipFile(JAR_OUT) as z:
        jar_names = set(z.namelist())
        jar_cls = {n for n in jar_names if n.endswith('.class')}
    missing_orig = sorted(c for c in orig
                          if c not in jar_cls and ('mc/' + c) not in rel_cls)
    case_pairs = 0
    seen_l = {}
    for c in jar_cls:
        low = c.lower()
        if low in seen_l and seen_l[low] != c:
            case_pairs += 1
        seen_l.setdefault(low, c)
    print('jar classes:', len(jar_cls), ' original classes missing from jar+rel:',
          len(missing_orig), ' case-collision pairs in jar:', case_pairs)

    # new-class census (compiled classes not in original)
    new = comp_set - orig
    new_buckets = {}
    for c in new:
        if c.startswith('mc/'):
            b = 'mc_relocated_reconstruction' if c[3:] in rel_root else 'mc_new_helper'
        elif '/' not in c:
            b = 'default_package_bridge_stub'
        else:
            b = c.rsplit('/', 1)[0]
        new_buckets[b] = new_buckets.get(b, 0) + 1

    report = {
        'jar': os.path.basename(JAR_OUT),
        'jar_entries': len(jar_names),
        'jar_classes': len(jar_cls),
        'jar_resources': len(jar_names) - len(jar_cls),
        'jar_bytes': size,
        'compiled_classes': len(compiled),
        'bytecode_fallback_classes': len(fallback),
        'bytecode_fallback_list': fallback,
        'original_census': census,
        'new_classes_not_in_original': len(new),
        'new_class_buckets': dict(sorted(new_buckets.items(), key=lambda kv: (-kv[1], kv[0]))),
        'link_audit': {
            'classes_audited': audited,
            'parse_failed_pools': parse_failed,
            'unresolved_classes': len(unresolved),
            'unresolved': {k: sorted(v) for k, v in sorted(unresolved.items())},
            'expected_external_forge_refs': forge_lazy,
        },
        'pkcs7_trim': trim_stats,
        'bin_optifine_variant_swap': {
            'swapped_count': len(swap_stats['bin_variant_swapped']),
            'swapped': swap_stats['bin_variant_swapped'],
        },
        'resources': {
            'dat_entries': len(dat_res),
            'staged_equal_decrypted_dat': res_equal,
            'staged_differing': res_diff,
            'dat_runtime_jar_equal_ciphertext': dat_rt_equal,
            'archive_only_added': len([n for n in dat_res
                                       if not os.path.exists(os.path.join(RES, n))]),
        },
        'missing_original_after_all_providers': missing_orig,
    }
    with open(REPORT, 'w', encoding='utf-8') as fh:
        json.dump(report, fh, indent=2)
    print('report:', REPORT)


if __name__ == '__main__':
    main()
