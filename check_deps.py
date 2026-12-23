import zipfile, os

lib = 'C:/Users/Zamin/AppData/Roaming/.minecraft/libraries'
deps = [
    'com/google/code/gson/gson/2.2.4/gson-2.2.4.jar',
    'com/google/guava/guava/17.0/guava-17.0.jar',
    'org/apache/logging/log4j/log4j-api/2.17.0/log4j-api-2.17.0.jar',
    'org/apache/logging/log4j/log4j-core/2.17.0/log4j-core-2.17.0.jar',
    'org/apache/commons/commons-lang3/3.3.2/commons-lang3-3.3.2.jar',
    'org/ow2/asm/asm-all/5.0.3/asm-all-5.0.3.jar',
    'io/netty/netty-all/4.0.23.Final/netty-all-4.0.23.Final.jar',
    'org/lwjgl/lwjgl/lwjgl/2.9.4-nightly-20230316/lwjgl-2.9.4-nightly-20230316.jar',
    'org/lwjgl/lwjgl/lwjgl_util/2.9.4-nightly-20150209/lwjgl_util-2.9.4-nightly-20150209.jar',
    'net/java/jinput/jinput/2.0.5/jinput-2.0.5.jar',
    'com/mojang/authlib/1.5.25/authlib-1.5.25.jar',
]

for d in deps:
    p = os.path.join(lib, d)
    if os.path.exists(p):
        print('FOUND: ' + d)
    else:
        print('MISSING: ' + d)
