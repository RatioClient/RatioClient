#!/usr/bin/env python

with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'r') as f:
    content = f.read()

old = '''    private byte[] findClassBytes(String name) {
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
        }

        // Step 2: Case-insensitive full path match
        if (b == null) {
            for (int i = 0; i < archives.size(); i++) {
                ZipFile zf = archives.get(i);
                Enumeration<? extends ZipEntry> entries = zf.entries();
                while (entries.hasMoreElements()) {
                    ZipEntry e = entries.nextElement();
                    String eName = e.getName();
                    if (eName.endsWith(".class") && eName.toLowerCase(Locale.ROOT).equals(entryLower)) {
                        try (InputStream is = zf.getInputStream(e)) {
                            b = readAll(is);
                            System.out.println("DEBUG FINDBYTES: step2 found=" + e.getName() + " bytes=" + (b != null ? b.length : "null"));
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

        // Step 3: Match on last segment. First pass: exact case match.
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

new = '''    private byte[] findClassBytes(String name) {
        String entryPath = name.replace('.', '/') + ".class";
        String entryLower = entryPath.toLowerCase(Locale.ROOT);
        byte[] b = null;
        String resolvedEntryName = null;

        System.out.println("DEBUG FINDBYTES: name=" + name + " entryPath=" + entryPath);

        // Step 1: Exact case-sensitive match on full path (only when name has a package separator,
        // to avoid matching root-level entries like "axu.class" when looking for "net.badlion.a.axu")
        if (name.contains(".")) {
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
            }
        }

        // Step 2: Case-insensitive full path match
        if (b == null) {
            for (int i = 0; i < archives.size(); i++) {
                ZipFile zf = archives.get(i);
                Enumeration<? extends ZipEntry> entries = zf.entries();
                while (entries.hasMoreElements()) {
                    ZipEntry e = entries.nextElement();
                    String eName = e.getName();
                    if (eName.endsWith(".class") && eName.toLowerCase(Locale.ROOT).equals(entryLower)) {
                        try (InputStream is = zf.getInputStream(e)) {
                            b = readAll(is);
                            System.out.println("DEBUG FINDBYTES: step2 found=" + e.getName() + " bytes=" + (b != null ? b.length : "null"));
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

        // Step 3: Match on last segment. First pass: exact case match.
        // Second pass: case-insensitive endsWith match.
        // Collect all matches and prefer the one with the most specific (longest) package path.
        if (b == null && !name.contains(".")) {
            String lastSegment = entryPath.substring(entryPath.lastIndexOf('/') + 1);
            String bestEntryName = null;
            byte[] bestBytes = null;
            int bestDepth = -1;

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
                                byte[] entryBytes = readAll(is);
                                int depth = eName.lastIndexOf('/');
                                if (depth > bestDepth) {
                                    bestDepth = depth;
                                    bestEntryName = eName;
                                    bestBytes = entryBytes;
                                }
                            } catch (IOException ex) {
                                // ignore
                            }
                        }
                    }
                }
            }
            // Second pass: case-insensitive endsWith match
            if (bestBytes == null) {
                for (int i = 0; i < archives.size(); i++) {
                    ZipFile zf = archives.get(i);
                    Enumeration<? extends ZipEntry> entries = zf.entries();
                    while (entries.hasMoreElements()) {
                        ZipEntry e = entries.nextElement();
                        String eName = e.getName();
                        if (eName.endsWith(".class") && eName.toLowerCase(Locale.ROOT).endsWith(entryLower)) {
                            try (InputStream is = zf.getInputStream(e)) {
                                byte[] entryBytes = readAll(is);
                                int depth = eName.lastIndexOf('/');
                                if (depth > bestDepth) {
                                    bestDepth = depth;
                                    bestEntryName = eName;
                                    bestBytes = entryBytes;
                                }
                            } catch (IOException ex) {
                                // ignore
                            }
                        }
                    }
                }
            }
            if (bestBytes != null) {
                b = bestBytes;
                resolvedEntryName = bestEntryName;
                System.out.println("DEBUG FINDBYTES: step3 found=" + bestEntryName + " bytes=" + b.length + " depth=" + bestDepth);
            }
        }'''

if old in content:
    content = content.replace(old, new)
    with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'w') as f:
        f.write(content)
    print('File updated successfully')
else:
    print('Old string not found')
    # Debug: show what's around findClassBytes
    idx = content.find('private byte[] findClassBytes')
    if idx >= 0:
        print(repr(content[idx:idx+800]))