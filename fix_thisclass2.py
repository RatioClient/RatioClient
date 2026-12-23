#!/usr/bin/env python

with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'r') as f:
    content = f.read()

old = '''        return resolveThisClassName(classData, cpCount).equals(lookupName);
    }'''

new = '''        String thisClassName = resolveThisClassName(classData, cpCount);
        return thisClassName != null && (thisClassName.equals(lookupName) || thisClassName.endsWith("." + lookupName));
    }'''

if old in content:
    content = content.replace(old, new)
    with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'w') as f:
        f.write(content)
    print('File updated successfully')
else:
    print('Old string not found')
    idx = content.find('return resolveThisClassName')
    if idx >= 0:
        print(repr(content[idx:idx+100]))