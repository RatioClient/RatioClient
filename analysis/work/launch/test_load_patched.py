import os, subprocess, time, sys

LOG = r'D:\Projects\WingClient\analysis\work\launch\grpc-fake.log'
if os.path.exists(LOG):
    os.remove(LOG)
env = os.environ.copy()
env['BLC_PORT'] = '50051'
env['FAKE_LOG'] = LOG
env['ROOTS_PEM_FILE'] = r'D:\Badlion\Launcher\Badlion Client\resources\roots.pem'
env['roots_pem_file'] = env['ROOTS_PEM_FILE']
if len(sys.argv) > 1:
    env['FAKE_JSON'] = sys.argv[1]
node = subprocess.Popen([r'C:\Program Files\nodejs\node.exe', r'D:\Projects\WingClient\analysis\work\launch\grpc-fake-resp.js'], env=env, stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)
time.sleep(0.7)
libpath = r'D:\Projects\WingClient\analysis\work\launch\native-patch;C:\Users\Zamin\AppData\Roaming\.minecraft\versions\BLClient\PRODUCTION4\1.8.9\natives;C:\Users\Zamin\AppData\Roaming\.minecraft\versions\BLClient\PRODUCTION4\1.8.9\natives\amd64;D:\Badlion\Launcher\Badlion Client\native-modules;D:\Badlion\Launcher\Badlion Client'
d = r'C:\Users\Zamin\AppData\Local\Temp\opencode\dlltest'
cmd = [r'C:\Program Files\Java\jdk1.8.0_202\bin\java.exe', f'-Djava.library.path={libpath}', '-cp', d, 'LoadTest']
t0 = time.time()
p = subprocess.Popen(cmd, env=env, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
try:
    out, err = p.communicate(timeout=20)
    print('EXITED', p.returncode, round(time.time()-t0,2))
    print('OUT:', out.decode(errors='replace'))
    print('ERR:', err.decode(errors='replace')[:6000])
except subprocess.TimeoutExpired:
    print('TIMEOUT', round(time.time()-t0,2))
    p.kill()
    out, err = p.communicate()
    print('OUT:', out.decode(errors='replace'))
    print('ERR:', err.decode(errors='replace')[:6000])
node.terminate()
try:
    node.wait(2)
except Exception:
    pass
print('FAKE LOG:\n' + open(LOG, encoding='utf-8', errors='ignore').read())
