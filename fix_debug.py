#!/usr/bin/env python

with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'r') as f:
    content = f.read()

# Add debug output before findLoadedClass check and before defineClass
old = '''        // If already loaded under resolved name (e.g., from pre-loading), return it
        if (defineName != name) {
            Class<?> existing = findLoadedClass(defineName);
            if (existing != null) {
                return existing;
            }
        }
        // Try raw bytes first; some class files have no padding.'''

new = '''        // If already loaded under resolved name (e.g., from pre-loading), return it
        if (defineName != name) {
            Class<?> existing = findLoadedClass(defineName);
            System.out.println("DEBUG FINDLOADED: findLoadedClass(" + defineName + ") = " + (existing != null ? existing.getName() : "null"));
            if (existing != null) {
                return existing;
            }
        }
        // Try raw bytes first; some class files have no padding.'''

if old in content:
    content = content.replace(old, new)
    with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'w') as f:
        f.write(content)
    print('File updated successfully')
else:
    print('Old string not found')
    # Show context
    idx = content.find('If already loaded under resolved name')
    if idx >= 0:
        print(repr(content[idx:idx+300]))