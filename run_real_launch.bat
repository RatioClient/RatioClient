@echo off
set JAVA_TOOL_OPTIONS=
:: Build the classpath with all required dependencies
set CLASSPATH=D:\Projects\WingClient\reconstructed\java-client-loader\target/classes

:: Add Badlion archives (classloader loads from these)
set CLASSPATH=D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9-decrypted.zip;D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9-bin.decrypted.zip;%CLASSPATH%

:: Add Mojang and third-party dependencies
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.minecraft\versions\1.8.9\1.8.9.jar
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\com\google\code\gson\gson\2.2.4\gson-2.2.4.jar
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.minecraft\guava-17.0.jar
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\org\apache\logging\log4j\log4j-api\2.17.1\log4j-api-2.17.1.jar
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\org\apache\logging\log4j\log4j-core\2.17.1\log4j-core-2.17.1.jar
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.microsoft\commons-lang3-3.3.2.jar
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.microsoft\asm-all-5.0.3.jar
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.microsoft\netty-all-4.0.23.Final.jar
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.microsoft\lwjgl-2.9.4-nightly-20230316.jar
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.microsoft\lwjgl_util-2.9.4-nightly-20150209.jar
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.microsoft\jinput-2.0.5.jar
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.microsoft\authlib-1.5.25.jar
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.microsoft\libraries\net\sf\jopt-simple\jopt-simple\4.6\jopt-simple-4.6.jar

:: Set native library path
set NATIVE_PATH=C:\Users\Zamin\AppData\Roaming\.minecraft\versions\BLClient\PRODUCTION4\1.8.9\natives\amd64

:: Pre-load required classes using the Java Launcher before running main
echo.
echo ===== Badlion Client 4.5.12 Launch =====
echo.

java -cp "%CLASSPATH%" -Djava.library.path="%NATIVE_PATH%" net.badlion.java.loader.ClientRunLauncher --badlionUUID 00000000-0000-0000-0000-000000000000 --badlionUsername test_user --badlionPath C: --badlionPort 0 --badlionQuickLaunch singleplayer:. %*

echo.
echo ===== Launch Complete =====