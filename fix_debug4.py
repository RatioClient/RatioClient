#!/usr/bin/env python

with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'r') as f:
    content = f.read()

# Add debug output right before defineClass
old = '''        // Try raw bytes first; some class files have no padding.
        // If raw bytes fail with ClassFormatError, strip trailing bytes incrementally.
        System.out.println("DEBUG DEFINE: defineName=" + defineName + " lookupName=" + name + " bytes=" + b.length + " (raw)");
        try {
            return defineClass(defineName, b, 0, b.length);'''

new = '''        // Try raw bytes first; some class files have no padding.
        // If raw bytes fail with ClassFormatError, strip trailing bytes incrementally.
        System.out.println("DEBUG DEFINE: defineName=" + defineName + " lookupName=" + name + " entryName=" + entryName + " bytes=" + b.length + " (raw)");
        try {
            return defineClass(defineName, b, 0, b.length);'''

if old in content:
    content = content.replace(old, new)
    with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'w') as f:
        f.write(content)
    print('File updated successfully')
else:
    print('Old string not found')
    idx = content.find('DEBUG DEFINE: defineName=')
    if idx >= 0:
        print(repr(content[idx:idx+200]))