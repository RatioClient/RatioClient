@echo off
set JAVA_TOOL_OPTIONS=
set CLASSPATH=D:\Projects\WingClient\reconstructed\java-client-loader\target/classes
set NATIVE_PATH=C:\Users\Zamin\AppData\Roaming\.minecraft\versions\BLClient\PRODUCTION4\1.8.9\natives\amd64

:: Add Mojang and Badlion dependencies
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.minecraft\versions\1.8.9\1.8.9.jar
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\net\sf\jopt-simple\jopt-simple\4.6\jopt-simple-4.6.jar
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\org\apache\logging\log4j\log4j-api\2.17.1\log4j-api-2.17.1.jar
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\org\apache\logging\log4j\log4j-core\2.17.1\log4j-core-2.17.1.jar
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.minecraft\commons-lang3-3.3.2.jar
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.minecraft\asm-all-5.0.3.jar
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.minecraft\netty-all-4.0.23.Final.jar
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.minecraft\lwjgl-2.9.4-nightly-20230316.jar
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.minecraft\lwjgl_util-2.9.4-nightly-20150209.jar
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.minecraft\jinput-2.0.5.jar
set CLASSPATH=%CLASSPATH%;C:\Users\Zamin\AppData\Roaming\.minecraft\authlib-1.5.25.jar

echo Launching Badlion Client 4.5.12...
java -cp "%CLASSPATH%" -Djava.library.path="%NATIVE_PATH%" net.badlion.clientcommon.main.Launch --badlionUUID 00000000-0000-0000-0000-000000000000 --badlionUsername test_user --badlionPath C: --badlionPort 0 --badlionQuickLaunch singleplayer:. %*