import json, os, sys, zipfile, shutil, urllib.parse, struct

MC = r"C:\Users\Zamin\AppData\Roaming\.minecraft"
BL = os.path.join(MC, r"versions\BLClient\PRODUCTION4\1.8.9")
WORK = r"D:\Projects\WingClient\analysis\work\launch"
JAR = os.path.join(WORK, "BLClient-merged.jar")
DEC = r"D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip"
BIN = r"D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9-bin.decrypted.zip"

os.makedirs(WORK, exist_ok=True)

def class_file_end(b):
    if b[:4] != b'\xca\xfe\xba\xbe':
        return len(b)
    off = 8
    cpcount = struct.unpack_from('>H', b, off)[0]; off += 2
    i = 1
    while i < cpcount:
        tag = b[off]; off += 1
        if tag == 1:
            ln = struct.unpack_from('>H', b, off)[0]; off += 2 + ln
        elif tag in (3, 4): off += 4
        elif tag in (5, 6): off += 8; i += 1
        elif tag in (7, 8, 16, 19, 20): off += 2
        elif tag in (9, 10, 11, 12, 17, 18): off += 4
        elif tag == 15: off += 3
        else: return len(b)
        i += 1
    off += 6
    ic = struct.unpack_from('>H', b, off)[0]; off += 2 + 2 * ic
    def skip_attrs(off):
        ac = struct.unpack_from('>H', b, off)[0]; off += 2
        for _ in range(ac):
            ln = struct.unpack_from('>I', b, off + 2)[0]; off += 6 + ln
        return off
    fc = struct.unpack_from('>H', b, off)[0]; off += 2
    for _ in range(fc):
        off += 6; off = skip_attrs(off)
    mc = struct.unpack_from('>H', b, off)[0]; off += 2
    for _ in range(mc):
        off += 6; off = skip_attrs(off)
    off = skip_attrs(off)
    return off

def strip_padding(name, data):
    if not name.endswith('.class'):
        return data
    end = class_file_end(data)
    if 0 < len(data) - end <= 255:
        extra = data[end:]
        # decrypted entries carry PKCS#7-like padding; every trailing byte equals the count
        if len(set(extra)) == 1 and extra[0] == len(extra):
            return data[:end]
    return data

def build_merged():
    orig = zipfile.ZipFile(os.path.join(BL, "BLClient.jar"))
    dec = zipfile.ZipFile(DEC)
    binz = zipfile.ZipFile(BIN)
    dec_names = set(dec.namelist())
    bin_names = set(binz.namelist())
    trimmed = 0
    with zipfile.ZipFile(JAR, "w", zipfile.ZIP_DEFLATED) as out:
        seen = set()
        for info in orig.infolist():
            n = info.filename
            if n in dec_names:
                continue
            data = orig.read(n)
            new = strip_padding(n, data)
            if new is not data and len(new) != len(data):
                trimmed += 1
            out.writestr(info, new)
            seen.add(n)
        for z in (dec, binz):
            for n in z.namelist():
                if n in seen:
                    continue
                data = strip_padding(n, z.read(n))
                if len(data) != z.getinfo(n).file_size:
                    trimmed += 1
                out.writestr(n, data)
                seen.add(n)
    print("merged jar entries:", len(seen), "size:", os.path.getsize(JAR), "padded entries trimmed:", trimmed)

def allowed(lib):
    rules = lib.get("rules")
    if not rules:
        return True
    allow = False
    for r in rules:
        os_spec = r.get("os")
        matches = True
        if os_spec:
            name = os_spec.get("name")
            if name and name != "windows":
                matches = False
        if matches:
            allow = (r.get("action") == "allow")
    return allow

def path_from_url(url):
    if not url:
        return ""
    p = urllib.parse.urlsplit(url).path.lstrip("/")
    if p.startswith("libs/"):
        p = p[len("libs/"):]
    return p

def resolve_artifact(path):
    libroot = os.path.join(MC, "libraries")
    candidates = []
    if path:
        candidates.append(path)
    # disk stores URL encoded '+' literally as %2B
    if path and "+" in path:
        candidates.append(path.replace("+", "%2B"))
    if path and path.startswith("org/apache/logging/log4j/"):
        candidates.append("rg/apache/logging/log4j/" + path[len("org/apache/logging/log4j/"):])
    for c in candidates:
        full = os.path.join(libroot, c.replace("/", os.sep))
        if os.path.exists(full):
            return full
    return None

def resolve_classpath():
    cfg = json.load(open(os.path.join(BL, "BLClient.json"), encoding="utf-8"))
    cp = [JAR]
    optifine = os.path.join(MC, r"libraries\optifine\OptiFine\1.8.9_HD_U_M5\OptiFine-1.8.9_HD_U_M5.jar")
    if os.path.exists(optifine):
        cp.append(optifine)
    missing = []
    natives = []
    for lib in cfg["libraries"]:
        if not allowed(lib):
            continue
        d = lib.get("downloads", {})
        art = d.get("artifact")
        if art:
            p = art.get("path") or path_from_url(art.get("url"))
            full = resolve_artifact(p) if p else None
            if full:
                if full not in cp:
                    cp.append(full)
            else:
                missing.append((lib["name"], p or art.get("url")))
        for k, c in d.get("classifiers", {}).items():
            if k in ("natives-windows", "natives-windows-64"):
                p = c.get("path") or path_from_url(c.get("url"))
                full = resolve_artifact(p) if p else None
                if full:
                    natives.append(full)
                else:
                    missing.append((lib["name"] + ":" + k, p or c.get("url")))
    return cfg, cp, missing, natives

def main():
    build_merged()
    cfg, cp, missing, natives = resolve_classpath()
    print("classpath jars:", len(cp))
    print("natives jars:", len(natives))
    if missing:
        print("MISSING:")
        for n, p in missing:
            print(" ", n, "->", p)
    with open(os.path.join(WORK, "classpath.txt"), "w", encoding="utf-8") as f:
        f.write(";".join(cp))
    print("classpath saved")

if __name__ == "__main__":
    main()
