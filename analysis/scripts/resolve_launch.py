import json, os, zipfile, sys

MC = r"C:\Users\Zamin\AppData\Roaming\.minecraft"
BL = os.path.join(MC, r"versions\BLClient\PRODUCTION4\1.8.9")
with open(os.path.join(BL, "BLClient.json"), "r", encoding="utf-8") as f:
    cfg = json.load(f)

print("mainClass:", cfg.get("mainClass"))
print("minecraftArguments:", cfg.get("minecraftArguments"))
print("assetIndex:", cfg["assetIndex"]["id"], cfg["assetIndex"]["url"])
print("assets:", cfg.get("assets"))
print()

libroot = os.path.join(MC, "libraries")

def allowed(lib):
    rules = lib.get("rules")
    if not rules:
        return True
    # Mojang rule evaluation: start disallowed, later matching rules override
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

def artifact_path(lib):
    art = lib.get("downloads", {}).get("artifact", {})
    if art.get("path"):
        return art["path"]
    name = lib["name"]
    parts = name.split(":")
    if len(parts) >= 4:
        g, a, v, c = parts[0], parts[1], parts[2], parts[3]
        return f"{g.replace('.', '/')}/{a}/{v}/{a}-{v}-{c}.jar"
    if len(parts) == 3:
        g, a, v = parts
        return f"{g.replace('.', '/')}/{a}/{v}/{a}-{v}.jar"
    return None

missing = []
present = []
natives = []
for lib in cfg["libraries"]:
    if not allowed(lib):
        continue
    p = artifact_path(lib)
    if p:
        full = os.path.join(libroot, p.replace("/", os.sep))
        if os.path.exists(full):
            present.append(full)
        else:
            missing.append((lib["name"], p))
    # natives classifiers
    d = lib.get("downloads", {})
    for key, cls in d.get("classifiers", {}).items():
        if key in ("natives-windows", "natives-windows-64", "natives-windows-32"):
            np = cls.get("path")
            if np:
                full = os.path.join(libroot, np.replace("/", os.sep))
                natives.append((key, full, os.path.exists(full)))

print(f"Present library artifacts: {len(present)}")
print(f"Missing library artifacts: {len(missing)}")
for n, p in missing:
    print("  MISSING", n, "->", p)
print()
print("Windows natives jars:")
for k, full, ok in natives:
    print("  ", "OK " if ok else "MISS", k, full)
print()

for jar in [os.path.join(BL, "BLClient.jar"),
            os.path.join(BL, "BLClient.bin"),
            os.path.join(BL, "BLClient.dat")]:
    print("=== archive/container:", os.path.basename(jar), os.path.getsize(jar))
    if zipfile.is_zipfile(jar):
        with zipfile.ZipFile(jar) as z:
            names = z.namelist()
            print("  zip entries:", len(names))
            for want in ("META-INF/MANIFEST.MF", "net/minecraft/client/main/Main.class",
                         "net/badlion/clientcommon/main/Launch.class"):
                print("  ", want, "present=", want in names)
            if "META-INF/MANIFEST.MF" in names:
                print("  --- manifest ---")
                print(z.read("META-INF/MANIFEST.MF").decode("utf-8", "replace"))
            bad = [n for n in names if n.startswith("net/badlion/")]
            mc = [n for n in names if n.startswith("net/minecraft/")]
            print("  net/badlion entries:", len(bad), " net/minecraft entries:", len(mc))
    else:
        with open(jar, "rb") as fh:
            head = fh.read(32)
        print("  not a zip; head:", head.hex())
