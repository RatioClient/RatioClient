"""Launch the reconstructed Badlion 1.8.9 client in local offline development mode.

Assembles the launch classpath, prepares the offline-only Wrapper override and
native patch, starts the local fake gRPC settings endpoint, and runs the real
net.minecraft.client.main.Main entry point on Windows.
"""
import glob
import os
import socket
import subprocess
import sys
import time

ROOT = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
MC = os.environ.get("MC_DIR", r"C:\Users\Zamin\AppData\Roaming\.minecraft")
LAUNCHER = os.environ.get("BLC_LAUNCHER_DIR", r"D:\Badlion\Launcher\Badlion Client")
WORK = os.path.join(ROOT, "analysis", "work", "launch")
BL = os.path.join(MC, r"versions\BLClient\PRODUCTION4\1.8.9")
JAVA_HOME = os.environ.get("JAVA_HOME", r"C:\Program Files\Java\jdk1.8.0_202")
JAVA = os.path.join(JAVA_HOME, "bin", "java.exe")
JAVAC = os.path.join(JAVA_HOME, "bin", "javac.exe")
NATIVES = os.path.join(BL, "natives")
NATIVE_MODULES = os.path.join(LAUNCHER, "native-modules")
OPTIFINE = os.path.join(MC, r"libraries\optifine\OptiFine\1.8.9_HD_U_M5\OptiFine-1.8.9_HD_U_M5.jar")
NODE = os.environ.get("NODE_EXE", r"C:\Program Files\nodejs\node.exe")
MERGED = os.path.join(WORK, "BLClient-merged.jar")
CLASSPATH_FILE = os.path.join(WORK, "classpath.txt")


def ensure_build():
    if not os.path.exists(CLASSPATH_FILE) or not os.path.exists(MERGED):
        subprocess.check_call([sys.executable, os.path.join(ROOT, "analysis", "scripts", "build_launch.py")])


def ensure_offline_patch():
    out = os.path.join(WORK, "offline-patch")
    wrapper = os.path.join(out, "net", "badlion", "client", "Wrapper.class")
    runtime = os.path.join(out, "net", "badlion", "client", "WingOfflineRuntime.class")
    if os.path.exists(wrapper) and os.path.exists(runtime):
        return
    os.makedirs(out, exist_ok=True)
    asm = sorted(glob.glob(os.path.join(MC, r"libraries\org\ow2\asm\asm\*\asm-*.jar")))[-1]
    asm_tree = sorted(glob.glob(os.path.join(MC, r"libraries\org\ow2\asm\asm-tree\*\asm-tree-*.jar")))[-1]
    runtime_src = os.path.join(
        ROOT, "reconstructed", "java-client", "src", "main", "java", "net", "badlion", "client", "WingOfflineRuntime.java"
    )
    subprocess.check_call([JAVAC, "-cp", MERGED, "-d", out, runtime_src])
    patcher_src = os.path.join(ROOT, "analysis", "scripts", "WingOfflinePatcher.java")
    subprocess.check_call([JAVAC, "-cp", asm + ";" + asm_tree, "-d", WORK, patcher_src])
    subprocess.check_call([
        JAVA, "-cp", WORK + ";" + asm + ";" + asm_tree, "WingOfflinePatcher",
        MERGED, "net/badlion/client/Wrapper.class", wrapper,
    ])


def ensure_native_patch():
    dll = os.path.join(WORK, "native-patch", "badlion_electron.dll")
    if not os.path.exists(dll):
        subprocess.check_call([sys.executable, os.path.join(WORK, "patch_native.py")])


def free_port():
    sock = socket.socket()
    sock.bind(("127.0.0.1", 0))
    port = sock.getsockname()[1]
    sock.close()
    return str(port)


ensure_build()
ensure_offline_patch()
ensure_native_patch()

cp = os.path.join(WORK, "offline-patch") + ";" + open(CLASSPATH_FILE, encoding="utf-8").read().strip()
# Badlion's downloaded asset chunks are plain ZIPs whose root contains assets/ and blc/.
# Putting them on the classpath lets DefaultResourcePack and classloader-backed font/texture
# lookups resolve the same assets the original launcher downloaded to assets/blclient/objects.
for p in sorted(glob.glob(os.path.join(MC, r"assets\blclient\objects\data*.jar"))):
    if p not in cp.split(";"):
        cp += ";" + p
# log4j 2.17 XmlLayout requires Jackson core/databind/annotations
for pat in (
    r"libraries\com\fasterxml\jackson\core\jackson-core\*\jackson-core-*.jar",
    r"libraries\com\fasterxml\jackson\core\jackson-databind\*\jackson-databind-*.jar",
    r"libraries\com\fasterxml\jackson\core\jackson-annotations\*\jackson-annotations-*.jar",
):
    for p in sorted(glob.glob(os.path.join(MC, pat))):
        if p not in cp.split(";"):
            cp += ";" + p
            break

NATIVE_PATCH = os.path.join(WORK, "native-patch")
libpath = ";".join([NATIVE_PATCH, NATIVES, os.path.join(NATIVES, "amd64"), NATIVE_MODULES, LAUNCHER])

logfile = os.path.join(WORK, "client-run.log")
errfile = os.path.join(WORK, "client-run.err.log")
out = open(logfile, "wb")
err = open(errfile, "wb")

TOKEN = os.environ.get("BLC_TOKEN", "null")
PORT = os.environ.get("BLC_PORT") or free_port()
UUID = os.environ.get("BLC_UUID", "00000000-0000-3000-8000-000000000000")
USERNAME = os.environ.get("BLC_USERNAME", "Dev")

args = [
    JAVA,
    "-Xmx2048M",
    "-Dwing.offline=true",
    "-Djava.library.path=" + libpath,
    "-Dlog4j.configurationFile=" + os.path.join(WORK, "log4j2.properties"),
    "-cp", cp,
    "net.minecraft.client.main.Main",
    "--badlionToken", TOKEN,
    "--badlionPort", PORT,
    "--badlionPath", LAUNCHER,
    "--badlionuuid", UUID,
    "--badlionusername", USERNAME,
    "--username", "Dev",
    "--version", "1.8.9",
    "--gameDir", MC,
    "--assetsDir", os.path.join(MC, "assets"),
    "--assetIndex", "1.8",
    "--uuid", "00000000000030008000000000000000",
    "--accessToken", "0",
    "--userProperties", "{}",
    "--userType", "legacy",
    "--width", "1280",
    "--height", "720",
]

env = os.environ.copy()
env["BLC_JAR_PATH"] = os.path.join(BL, "BLClient.jar")
env["OPTIFINE_JAR_PATH"] = OPTIFINE
env["DOT_MINECRAFT"] = MC + "\\"
env["BLC_USE_INTERNAL_DEV_PROXY"] = "false"
env["roots_pem_file"] = os.path.join(LAUNCHER, "resources", "roots.pem")
env["ROOTS_PEM_FILE"] = env["roots_pem_file"]
env["BLC_PORT"] = PORT
env["FAKE_LOG"] = os.path.join(WORK, "grpc-fake.log")
env["FAKE_JSON"] = os.environ.get("FAKE_JSON", "{}")
env["FAKE_PORT"] = PORT
try:
    os.remove(env["FAKE_LOG"])
except OSError:
    pass

node = subprocess.Popen(
    [NODE, os.path.join(WORK, "grpc-fake-resp.js")],
    env=env, stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL,
)
time.sleep(0.7)

p = subprocess.Popen(args, cwd=MC, env=env, stdout=out, stderr=err, stdin=subprocess.DEVNULL)
with open(os.path.join(WORK, "client.pid"), "w") as f:
    f.write(str(p.pid))
print("PID", p.pid, "PORT", PORT, flush=True)
try:
    rc = p.wait()
    print("exit", rc, flush=True)
except KeyboardInterrupt:
    p.terminate()
    try:
        rc = p.wait(timeout=5)
    except subprocess.TimeoutExpired:
        p.kill()
        rc = p.wait()
    print("interrupted", rc, flush=True)
finally:
    if node.poll() is None:
        node.terminate()
        try:
            node.wait(timeout=2)
        except subprocess.TimeoutExpired:
            node.kill()
    out.close()
    err.close()
