#!/usr/bin/env python
import subprocess
import sys
import os

java_exe = r'C:\Progra~1\Java\jdk1.8.0_202\bin\java.exe'
library_path = r'C:\Users\Zamin\AppData\Roaming\.minecraft\versions\BLClient\PRODUCTION4\1.8.9\natives'

classpath_entries = [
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
]

classpath = ';'.join(classpath_entries)

java_cmd = [java_exe, '-Djava.library.path=' + library_path, '-cp', classpath, 'net.badlion.java.loader.ClientLaunchTest2']

print("Running:", ' '.join(java_cmd), file=sys.stderr)

try:
    p = subprocess.Popen(java_cmd, stdout=subprocess.PIPE, stderr=subprocess.STDOUT)
    try:
        output, _ = p.communicate(timeout=30)
        output_text = output.decode('utf-8', errors='replace')
        # Print last 3000 chars
        print(output_text[-3000:])
        
        loaded = 'LOADED:' in output_text
        main_menu = '=== Launch Test Complete ===' in output_text
        awx = 'awx' in output_text
        logmanager = 'NoClassDefFoundError: org/apache/logging/log4j/LogManager' in output_text
        
        print()
        print('Key indicators:')
        print('  LOADED:', loaded)
        print('  MAIN_MENU:', main_menu)
        print('  AWX:', awx)
        print('  LOGMANAGER_ERROR:', logmanager)
        
    except subprocess.TimeoutExpired:
        p.terminate()
        output, _ = p.communicate()
        output_text = output.decode('utf-8', errors='replace')
        print('TIMED OUT')
        print(output_text[-2000:])
        print()
        print('Key indicators (timed out):')
        print('  LOADED:', 'LOADED:' in output_text)
        print('  MAIN_MENU:', '=== Launch Test Complete ===' in output_text)
        
except Exception as e:
    print('ERROR:', e)
    import traceback
    traceback.print_exc()