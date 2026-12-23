#!/usr/bin/env python

with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'r') as f:
    lines = f.readlines()

# Find the start and end of findClassBytes method
start_idx = None
end_idx = None
for i, line in enumerate(lines):
    if 'private byte[] findClassBytes(String name) {' in line:
        start_idx = i
    if start_idx is not None and line.strip() == '}' and i > start_idx:
        # Check if the next non-empty line starts findClassFileEnd
        for j in range(i + 1, min(i + 3, len(lines))):
            if 'private int findClassFileEnd' in lines[j]:
                end_idx = i + 1
                break
        if end_idx is not None:
            break

if start_idx is None or end_idx is None:
    print(f"Could not find method boundaries: start={start_idx}, end={end_idx}")
else:
    print(f"Replacing lines {start_idx+1}-{end_idx}")
    
    new_method = '''    private byte[] findClassBytes(String name) {
        String entryPath = name.replace('.', '/') + ".class";
        String entryLower = entryPath.toLowerCase(Locale.ROOT);
        byte[] b = null;
        String resolvedEntryName = null;

        // Step 1: Exact case-sensitive match on full path (only when name has a package separator,
        // to avoid matching root-level entries like "axu.class" when looking for "net.badlion.a.axu")
        if (name.contains(".")) {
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

        // Step 3: Match on last segment (for simple names without package separator).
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
            }
        }

        if (resolvedEntryName != null) {
            classEntryNameCache.put(name, resolvedEntryName);
        }
        return b;
    }

'''
    lines[start_idx:end_idx] = [new_method]
    with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'w') as f:
        f.writelines(lines)
    print('File updated successfully')