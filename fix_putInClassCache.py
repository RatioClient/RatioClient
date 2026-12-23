#!/usr/bin/env python

with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'r') as f:
    content = f.read()

old = '''    void putInClassCache(String name, byte[] b) {
        classCache.put(name, b);
    }'''

new = '''    void putInClassCache(String name, byte[] b) {
        classCache.put(name, b);
    }

    void putInClassCache(String name, byte[] b, String entryName) {
        classCache.put(name, b);
        classEntryNameCache.put(name, entryName);
    }'''

if old in content:
    content = content.replace(old, new)
    with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'w') as f:
        f.write(content)
    print('File updated successfully')
else:
    print('Old string not found')