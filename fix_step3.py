#!/usr/bin/env python

with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'r') as f:
    content = f.read()

old = '''        // Step 3: Case-insensitive endsWith match on last segment
        if (b == null && !name.contains(".")) {
            for (int i = 0; i < archives.size(); i++) {
                ZipFile zf = archives.get(i);
                Enumeration<? extends ZipEntry> entries = zf.entries();
                while (entries.hasMoreElements()) {
                    ZipEntry e = entries.nextElement();
                    String eName = e.getName();
                    if (eName.endsWith(".class") && eName.toLowerCase(Locale.ROOT).endsWith(entryLower)) {
                        try (InputStream is = zf.getInputStream(e)) {
                            b = readAll(is);
                            resolvedEntryName = eName;
                            break;
                        } catch (IOException ex) {
                            // ignore
                        }
                    }
                }
                if (b != null) break;
            }
        }'''

new = '''        // Step 3: Match on last segment. First pass: exact case match.
        // Second pass: case-insensitive endsWith match.
        if (b == null && !name.contains(".")) {
            String lastSegment = entryPath.substring(entryPath.lastIndexOf('/') + 1);
            // First pass: exact case match on last segment
            for (int i = 0; i < archives.size(); i++) {
                ZipFile zf = archives.get(i);
                Enumeration<? extends ZipEntry> entries = zf.entries();
                while (entries.hasMoreElements()) {
                    ZipEntry e = entries.nextElement();
                    String eName = e.getName();
                    if (eName.endsWith(".class")) {
                        String eLastSegment = eName.substring(eName.lastIndexOf('/') + 1);
                        if (eLastSegment.equals(lastSegment)) {
                            try (InputStream is = zf.getInputStream(e)) {
                                b = readAll(is);
                                resolvedEntryName = eName;
                                break;
                            } catch (IOException ex) {
                                // ignore
                            }
                        }
                    }
                }
                if (b != null) break;
            }
            // Second pass: case-insensitive endsWith match
            if (b == null) {
                for (int i = 0; i < archives.size(); i++) {
                    ZipFile zf = archives.get(i);
                    Enumeration<? extends ZipEntry> entries = zf.entries();
                    while (entries.hasMoreElements()) {
                        ZipEntry e = entries.nextElement();
                        String eName = e.getName();
                        if (eName.endsWith(".class") && eName.toLowerCase(Locale.ROOT).endsWith(entryLower)) {
                            try (InputStream is = zf.getInputStream(e)) {
                                b = readAll(is);
                                resolvedEntryName = eName;
                                break;
                            } catch (IOException ex) {
                                // ignore
                            }
                        }
                    }
                    if (b != null) break;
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
    # Debug
    idx = content.find('Step 3: Case-insensitive endsWith match')
    if idx >= 0:
        print(repr(content[idx:idx+500]))