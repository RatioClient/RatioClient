#!/usr/bin/env python
import subprocess
import sys
import os

java_exe = r'C:\Progra~1\Java\jdk1.8.0_202\bin\java.exe'
library_path = r'C:\Users\Zamin\AppData\Roaming\.minecraft\versions\BLClient\PRODUCTION4\1.8.9\natives'

classpath = ';'.join([
    r'C:\Temp\classes',
    r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\com\google\code\gson\gson\2.2.4\gson-2.2.4.jar',
    r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\org\apache\logging\log4j\log4j-api\2.17.0\log4j-api-2.17.0.jar',
    r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\org\apache\logging\log4j\log4j-core\2.17.0\log4j-core-2.17.0.jar',
    r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\org\apache\commons\commons-lang3\3.3.2\commons-lang3-3.3.2.jar',
    r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\org\ow2\asm\asm-all\5.0.3\asm-all-5.0.3.jar',
    r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\io\netty\netty-all\4.0.23.Final\netty-all-4.0.23.Final.jar',
    r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\org\lwjgl\lwjgl\lwjgl\2.9.4-nightly-20230316\lwjgl-2.9.4-nightly-20230316.jar',
    r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\org\lwjgl\lwjgl\lwjgl_util\2.9.4-nightly-20150209\lwjgl_util-2.9.4-nightly-20150209.jar',
    r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\net\java\jinput\jinput\2.0.5\jinput-2.0.5.jar',
    r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\com\mojang\authlib\1.5.25\authlib-1.5.25.jar',
    r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\net\sf\jopt-simple\jopt-simple\4.6\jopt-simple-4.6.jar',
])

java_cmd = [java_exe, '-Djava.library.path=' + library_path, '-cp', classpath, 'net.badlion.java.loader.ClientLaunchTest2']

print("Running:", ' '.join(java_cmd), file=sys.stderr)

try:
    p = subprocess.Popen(java_cmd, stdout=subprocess.PIPE, stderr=subprocess.STDOUT)
    try:
        output, _ = p.communicate(timeout=60)
        output_text = output.decode('utf-8', errors='replace')
        print(output_text)
        print(f"\nEXIT CODE: {p.returncode}")
    except subprocess.TimeoutExpired:
        p.terminate()
        output, _ = p.communicate()
        output_text = output.decode('utf-8', errors='replace')
        print(output_text)
        print("\nTIMED OUT after 60 seconds - JVM still running (good sign!)")
except Exception as e:
    print('ERROR:', e)