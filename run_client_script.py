import subprocess
import sys
import os

java_cmd = [
    r'C:\Progra~1\Java\jdk1.8.0_202\bin\java.exe',
    '-Djava.library.path', r'C:\Users\Zamin\AppData\Roaming\.minecraft\versions\BLClient\PRODUCTION4\1.8.9\natives',
    '-cp',
    r'C:\Temp\classes'
    + ';C:\Users\Zamin\AppData\Roaming\.microsoft\gson\gson\2.2.4\gson-2.2.4.jar'
    + ';C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\org\apache\logging\log4j\log4j-api\2.17.0\log4j-api-2.17.0.jar'
    + ';C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\org\apache\logging\log4j\log4j-core\2.17.0\log4j-core-2.17.0.jar'
    + ';C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\org\apache\commons\commons-lang3\3.3.2\commons-lang3-3.3.2.jar'
    + ';C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\org\ow2\asm\asm-all\5.0.3\asm-all-5.0.3.jar'
    + ';C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\io\netty\netty-all\4.0.23.Final\netty-all-4.0.23.Final.jar'
    + ';C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\org\lwjgl\lwjgl\lwjgl\2.9.4-nightly-20230316\lwjgl-2.9.4-nightly-20230316.jar'
    + ';C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\org\lwjgl\lwjgl\lwjgl_util\2.9.4-nightly-20150209\lwjgl_util-2.9.4-nightly-20150209.jar'
    + ';C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\net\java\jinput\jinput\2.0.5\jinput-2.0.5.jar'
    + ';C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\com\mojang\authlib\1.5.25\authlib-1.5.25.jar'
    + ';C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\net\sf\jopt-simple\jopt-simple\4.6\jopt-simple-4.6.jar',
    'net.badlion.java.loader.ClientLaunchTest2'
]

try:
    p = subprocess.Popen(java_cmd, stdout=subprocess.PIPE, stderr=subprocess.STDOUT)
    # Wait for 30 seconds then terminate
    try:
        output, _ = p.communicate(timeout=30)
        output_text = output.decode('utf-8', errors='replace')
        print("=== OUTPUT ===")
        print(output_text)
        print("=== END OUTPUT ===")
        
        # Check for key indicators
        has_loaded = 'LOADED:' in output_text
        has_main_menu = '=== Launch Test Complete ===' in output_text
        has_awx = 'awx' in output_text
        has_logmanager = 'NoClassDefFoundError: org/apache/logging/log4j/LogManager' in output_text
        
        print(f"\nKey indicators:")
        print(f"  LOADED: {has_loaded}")
        print(f"  MAIN_MENU: {has_main_menu}")
        print(f"  AWX: {has_awx}")
        print(f"  LOGMANAGER_ERROR: {has_logmanager}")
        
    except subprocess.TimeoutExpired:
        p.terminate()
        output, _ = p.communicate()
        output_text = output.decode('utf-8', errors='replace')
        print("=== TIMED OUT ===")
        print(output_text[-2000:])
        print(f"\nKey indicators (timed out):")
        print(f"  LOADED: {'LOADED:' in output_text}")
        print(f"  MAIN_MENU: {'=== Launch Test Complete ===' in output_text}")
        
except Exception as e:
    print(f"ERROR: {e}")
    import traceback
    traceback.print_exc()