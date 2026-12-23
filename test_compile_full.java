import subprocess, tempfile, shutil, os

# Try to compile A.java with the full build classpath
tmp = tempfile.mkdtemp()
src_path = os.path.join(tmp, 'A.java')

# Read and write the source
p = r'D:\Projects\WingClient\reconstructed\java-client\src\main\java\s00017\A.java'
source = open(p, encoding='utf-8', errors='ignore').read()
with open(src_path, 'w', encoding='utf-8') as f:
    f.write(source)

# Build the full classpath from the build system
MC_LIBS = r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries'
MINECRAFT_ROOT = MC_LIBS.rsplit('libraries', 1)[0]

cp_items = [
    os.path.join(MINECRAFT_ROOT, 'versions', '1.8.9', '1.8.9.json'),
    os.path.join(MINECRAFT_ROOT, 'versions', 'BLClient', 'PRODUCTION4', '1.8.9', 'BLClient.json'),
]

import json, os

cp = []
seen = set()

def add(p):
    if p and os.path.exists(p) and p not in seen:
        seen.add(p)
        cp.append(p)

# Load Minecraft 1.8.9 libraries
for ver_file in [
    os.path.join(MINECRAFT_ROOT, 'versions', '1.8.9', '1.8.9.json'),
]:
    if os.path.isfile(ver_file):
        d = json.load(open(ver_file, encoding='utf-8'))
        for l in d.get('libraries', []):
            art = l.get('downloads', {}).get('artifact')
            if art and art.get('path'):
                add(os.path.join(MC_LIBS, *art['path'].split('/')))

# Add BLClient libraries
for ver_file in [
    os.path.join(MINECRAFT_ROOT, 'versions', 'BLClient', 'PRODUCTION4', '1.8.9', 'BLClient.json'),
]:
    if os.path.isfile(ver_file):
        d = json.load(open(ver_file, encoding='utf-8'))
        for l in d.get('libraries', []):
            art = l.get('downloads', {}).get('artifact')
            if art and art.get('path'):
                add(os.path.join(MC_LIBS, *art['path'].split('/')))

# Add third-party libraries
for rel in [
    'com/github/ben-manes/caffeine/caffeine/2.8.8/caffeine-2.8.8.jar',
    'org/joml/joml-jdk8/1.9.25/joml-jdk8-1.9.25.jar',
    'net/jpountz/lz4/lz4-java/1.7.1/lz4-java-1.7.1.jar',
    'org/ow2/asm/asm-all/5.0.3/asm-all-5.0.3.jar',
    'net/minecraft/launchwrapper/1.7/launchwrapper-1.7.jar',
    'net/badlion/odinwrapper/0.1.2/odinwrapper-0.1.2.jar',
]:
    path = os.path.join(MC_LIBS, *rel.split('/'))
    if os.path.exists(path):
        cp.append(path)

# Add decrypted archives
DAT_ZIP = r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip'
BIN_ZIP = r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9-bin.decrypted.zip'
for z in [DAT_ZIP, BIN_ZIP]:
    if os.path.isfile(z):
        cp.append(z)

# Add relocated mc jar
mc_relocated = r'D:\Projects\WingClient\analysis\work\mc-relocated\mc-1.8.9-relocated.jar'
if os.path.isfile(mc_relocated):
    cp.append(mc_relocated)

# Add OptiFine
optifine = r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\optifine\OptiFine\1.8.9_HD_U_M5\OptiFine-1.8.9_HD_U_M5.jar'
if os.path.isfile(optifine):
    cp.append(optifine)

print(f'Classpath entries: {len(cp)}')

# Try to compile
cmd = [r'C:\Program Files\Java\jdk1.8.0_202\bin\javac', '-source', '8', '-target', '8',
       '-cp', ';'.join(cp), src_path]

print(f'Running: javac -source 8 -target 8 -cp <{len(cp)} entries> A.java')
result = subprocess.run(cmd, capture_output=True, text=True, timeout=120)

print(f'Return code: {result.returncode}')
print(f'stdout: {result.stdout}')
print(f'stderr: {result.stderr[:1000]}')

# Clean up
shutil.rmtree(tmp, ignore_errors=True)
