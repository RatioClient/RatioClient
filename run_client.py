import subprocess
import sys
import os

java_exe = r'C:\Progra~1\Java\jdk1.8.0_202\bin\java.exe'
library_path = r'C:\Users\Zamin\AppData\Roaming\.minecraft\versions\BLClient\PRODUCTION4\1.8.9\natives'

# Build classpath as list of paths
classpaths = [
    r'C:\Temp\classes',
    r'C:\Users\Zamin\AppData\Roaming\.microsoft\gson\gson\2.2.4\gson-2.2.4.jar',
    r'C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\com\google\guava\guava\17.0\guava-17.0.jar',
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
]

java_cmd = [java_exe, '-Djava.library.path', library_path] + ['-cp'] + classpaths + ['net.badlion.java.loader.ClientLaunchTest2']

try:
    p = subprocess.Popen(java_cmd, stdout=subprocess.PIPE, stderr=subprocess.STDOUT)
    # Wait for 30 seconds
    try:
        output, _ = p.communicate(timeout=30)
        output_text = output.decode('utf-8', errors='replace')
        # Check for key markers
        has_loaded = 'LOADED:' in output_text
        has_main_menu = '=== Launch Test Complete ===' in output_text
        has_awx_error = 'NoClassDefFoundError: awx' in output_text
        has_linkage_error = 'LinkageError' in output_text
        
        print(f"EXIT CODE: {p.returncode}")
        print(f"HAS_LOADED: {has_loaded}")
        print(f"HAS_MAIN_MENU: {has_main_menu}")
        print(f"HAS_AWX_ERROR: {has_awx_error}")
        print(f"HAS_LINKAGE_ERROR: {has_linkage_error}")
        
        # Print relevant sections
        for line in output_text.split('\n'):
            if any(kw in line for kw in ['LOADED:', 'main menu', 'awx', 'LinkageError', 'Launch.main']):
                print(line)
    
    except subprocess.TimeoutExpired:
        p.terminate()
        output, _ = p.communicate()
        output_text = output.decode('utf-8', errors='replace')
        print(f"TIMED OUT - EXIT CODE: {p.returncode}")
        print(output_text[-3000:])
        
except Exception as e:
    print(f"ERROR: {e}")
    sys.exit(1)