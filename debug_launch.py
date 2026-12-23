#!/usr/bin/env python
import subprocess
import sys

java_exe = r'C:\Progra~1\Java\jdk1.8.0_202\bin\java.exe'
library_path = r'C:\Users\Zamin\AppData\Roaming\.minecraft\versions\BLClient\PRODUCTION4\1.8.9\natives'

classpath = ';'.join([
    r'C:\Temp\classes',
    r'C:\Users\Zamin\AppData\Roaming\.microsoft\gson\gson\2.2.4\gson-2.2.4.jar',
    r'C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\org\apache\logging\log4j\log4j-api\2.17.0\log4j-api-2.17.0.jar',
    r'C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\org\apache\logging\log4j\log4j-core\2.17.0\log4j-core-2.17.0.jar',
    r'C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\org\apache\commons\commons-lang3\3.3.2\commons-lang3-3.3.2.jar',
    r'C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\org\ow2\asm\asm-all\5.0.3\asm-all-5.0.3.jar',
    r'C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\io\netty\netty-all\4.0.23.Final\netty-all-4.0.23.Final.jar',
    r'C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\org\lwjgl\lwjgl\lwjgl\2.9.4-nightly-20230316\lwjgl-2.9.4-nightly-20230316.jar',
    r'C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\org\lwjgl\lwjgl\lwjgl_util\2.9.4-nightly-20150209\lwjgl_util-2.9.4-nightly-20150209.jar',
    r'C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\net\java\jinput\jinput\2.0.5\jinput-2.0.5.jar',
    r'C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\com\mojang\authlib\1.5.25\authlib-1.5.25.jar',
    r'C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\net\sf\jopt-simple\jopt-simple\4.6\jopt-simple-4.6.jar',
])

java_cmd = [java_exe, '-Djava.library.path=' + library_path, '-cp', classpath, 'net.badlion.java.loader.ClientLaunchTest2']

print('Starting Java process...', file=sys.stderr)
p = subprocess.Popen(java_cmd, stdout=subprocess.PIPE, stderr=subprocess.STDOUT)

try:
    output, _ = p.communicate(timeout=30)
    text = output.decode('utf-8', errors='replace')
    # Print only lines containing DEBUG or LogManager or Launch
    for line in text.split('\n'):
        if any(kw in line for kw in ['DEBUG', 'LogManager', 'Launch.main', '=== Launch']):
            print(line, file=sys.stderr)
    
    print('EXIT CODE: ' + str(p.returncode), file=sys.stderr)
    
except subprocess.TimeoutExpired:
    p.terminate()
    output, _ = p.communicate()
    text = output.decode('utf-8', errors='replace')
    for line in text.split('\n'):
        if any(kw in line for kw in ['DEBUG', 'LogManager', 'Launch.main', '=== Launch']):
            print(line, file=sys.stderr)
    print('TIMED OUT', file=sys.stderr)