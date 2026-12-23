#!/usr/bin/env python

with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'r') as f:
    content = f.read()

old = 'private final Map<String, byte[]> classCache = new HashMap<>();'
new = '''private final Map<String, byte[]> classCache = new HashMap<>();
    // Package-private: allows pre-loading classes from external sources (e.g., log4j)
    void putInClassCache(String name, byte[] b) {
        classCache.put(name, b);
    }'''

if old in content:
    content = content.replace(old, new)
    with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'w') as f:
        f.write(content)
    print('File updated successfully')
else:
    print('Old string not found')