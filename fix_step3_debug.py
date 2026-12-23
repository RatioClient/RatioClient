#!/usr/bin/env python

with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'r') as f:
    content = f.read()

# Add debug output in step 3 when a better match is found
old = '''                        if (betterMatch) {
                            bestDepth = depth;
                            bestEntryName = eName;
                            bestBytes = entryBytes;
                            bestMatchName = matchesName;
                        }'''

new = '''                        if (betterMatch) {
                            System.out.println("DEBUG STEP3: name=" + name + " candidate=" + eName + " depth=" + depth + " matchesName=" + matchesName + " bestDepth=" + bestDepth);
                            bestDepth = depth;
                            bestEntryName = eName;
                            bestBytes = entryBytes;
                            bestMatchName = matchesName;
                        }'''

if old in content:
    content = content.replace(old, new)
    with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'w') as f:
        f.write(content)
    print('File updated successfully')
else:
    print('Old string not found')