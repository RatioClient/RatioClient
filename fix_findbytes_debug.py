#!/usr/bin/env python

with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'r') as f:
    content = f.read()

# Add debug output to findClassBytes
old = '''    private byte[] findClassBytes(String name) {
        String entryPath = name.replace('.', '/') + ".class";
        String entryLower = entryPath.toLowerCase(Locale.ROOT);
        byte[] b = null;
        String resolvedEntryName = null;

        // Step 1: Exact case-sensitive match on full path
        for (int i = 0; i < archives.size(); i++) {
            ZipEntry e = archives.get(i).getEntry(entryPath);
            if (e != null) {
                try (InputStream is = archives.get(i).getInputStream(e)) {
                    b = readAll(is);
                    resolvedEntryName = entryPath;
                    break;
                } catch (IOException ex) {
                    // ignore
                }
            }
        }'''

new = '''    private byte[] findClassBytes(String name) {
        String entryPath = name.replace('.', '/') + ".class";
        String entryLower = entryPath.toLowerCase(Locale.ROOT);
        byte[] b = null;
        String resolvedEntryName = null;

        System.out.println("DEBUG FINDBYTES: name=" + name + " entryPath=" + entryPath);

        // Step 1: Exact case-sensitive match on full path
        for (int i = 0; i < archives.size(); i++) {
            ZipEntry e = archives.get(i).getEntry(entryPath);
            if (e != null) {
                try (InputStream is = archives.get(i).getInputStream(e)) {
                    b = readAll(is);
                    System.out.println("DEBUG FINDBYTES: step1 found=" + e.getName() + " bytes=" + (b != null ? b.length : "null"));
                    resolvedEntryName = entryPath;
                    break;
                } catch (IOException ex) {
                    // ignore
                }
            }
        }'''

if old in content:
    content = content.replace(old, new)
    with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'w') as f:
        f.write(content)
    print('File updated successfully')
else:
    print('Old string not found')
    # Show context
    idx = content.find('private byte[] findClassBytes')
    if idx >= 0:
        print(repr(content[idx:idx+500]))