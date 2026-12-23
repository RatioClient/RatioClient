#!/usr/bin/env python

with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'r') as f:
    content = f.read()

# Replace findClassBytes with version that checks this_class
start_marker = '    private byte[] findClassBytes(String name) {'
end_marker = '    private int findClassFileEnd(byte[] data) {'

start_idx = content.find(start_marker)
end_idx = content.find(end_marker)

if start_idx < 0 or end_idx < 0:
    print(f"Could not find markers: start={start_idx}, end={end_idx}")
else:
    new_method = '''    private byte[] findClassBytes(String name) {
        String entryPath = name.replace('.', '/') + ".class";
        String entryLower = entryPath.toLowerCase(Locale.ROOT);
        byte[] b = null;
        String resolvedEntryName = null;

        // Step 1: Exact case-sensitive match on full path (only when name has a package separator)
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

        // Step 2: Case-insensitive full path match (only when name has a package separator)
        if (b == null && name.contains(".")) {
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
        // Collect all matching entries and prefer the one whose this_class matches the lookup name.
        // Among remaining matches, prefer the deepest package path.
        if (b == null && !name.contains(".")) {
            String lastSegment = entryPath.substring(entryPath.lastIndexOf('/') + 1);
            String bestEntryName = null;
            byte[] bestBytes = null;
            int bestDepth = -1;
            boolean bestMatchName = false;

            for (int i = 0; i < archives.size(); i++) {
                ZipFile zf = archives.get(i);
                Enumeration<? extends ZipEntry> entries = zf.entries();
                while (entries.hasMoreElements()) {
                    ZipEntry e = entries.nextElement();
                    String eName = e.getName();
                    if (!eName.endsWith(".class")) {
                        continue;
                    }
                    String eLastSegment = eName.substring(eName.lastIndexOf('/') + 1);
                    if (!eLastSegment.equalsIgnoreCase(lastSegment)) {
                        continue;
                    }
                    try (InputStream is = zf.getInputStream(e)) {
                        byte[] entryBytes = readAll(is);
                        int depth = eName.lastIndexOf('/');

                        // Check if this class's this_class matches the lookup name
                        boolean matchesName = checkThisClassMatches(entryBytes, name);
                        boolean betterMatch = false;

                        if (matchesName && !bestMatchName) {
                            // This entry matches the lookup name, previous best didn't
                            betterMatch = true;
                        } else if (matchesName == bestMatchName && depth > bestDepth) {
                            // Same match status, deeper path wins
                            betterMatch = true;
                        }

                        if (betterMatch) {
                            bestDepth = depth;
                            bestEntryName = eName;
                            bestBytes = entryBytes;
                            bestMatchName = matchesName;
                        }
                    } catch (IOException ex) {
                        // ignore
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

    /**
     * Check if the class file's this_class constant pool entry matches the given name.
     * Parses just enough of the class file to read the this_class index and resolve
     * the corresponding Utf8 constant.
     */
    private boolean checkThisClassMatches(byte[] classData, String lookupName) {
        if (classData.length < 10) {
            return false;
        }
        int magic = ((classData[0] & 0xFF) << 24) | ((classData[1] & 0xFF) << 16)
                | ((classData[2] & 0xFF) << 8) | (classData[3] & 0xFF);
        if (magic != 0xCAFEBABE) {
            return false;
        }
        int cpCount = ((classData[8] & 0xFF) << 8) | (classData[9] & 0xFF);
        if (cpCount < 1) {
            return false;
        }

        // Parse constant pool to find this_class and resolve its name
        int offset = 10;
        int i = 1;
        int thisClassIndex = -1;
        while (i < cpCount && offset < classData.length) {
            int tag = classData[offset] & 0xFF;
            offset++;
            switch (tag) {
                case 1: // Utf8
                    int utfLen = ((classData[offset] & 0xFF) << 8) | (classData[offset + 1] & 0xFF);
                    offset += 2 + utfLen;
                    break;
                case 7: // Class
                    if (i == 1) {
                        // First Class entry is typically this_class... not reliable, parse properly below
                    }
                    offset += 2;
                    break;
                case 8: // String
                    offset += 2;
                    break;
                case 16: // MethodType
                    offset += 2;
                    break;
                case 15: // MethodHandle
                    offset += 3;
                    break;
                case 3: case 4: case 9: case 10: case 11: case 12: case 17: case 18:
                    offset += 4;
                    break;
                case 5: case 6: // Long, Double
                    offset += 8;
                    i++;
                    break;
                default:
                    return false;
            }
            i++;
        }

        // After parsing constant pool, read access_flags, this_class, super_class
        offset += 2; // skip access_flags
        if (offset + 4 > classData.length) {
            return false;
        }
        thisClassIndex = ((classData[offset] & 0xFF) << 8) | (classData[offset + 1] & 0xFF);

        // Now we need to find the Utf8 for thisClassIndex. Re-parse to store Utf8 values.
        // Simpler approach: re-parse from beginning storing all Utf8 values.
        return resolveThisClassName(classData, cpCount).equals(lookupName);
    }

    private String resolveThisClassName(byte[] classData, int cpCount) {
        // Parse constant pool, storing Utf8 values and Class references
        String[] utf8Pool = new String[cpCount];
        int[] classPool = new int[cpCount];

        int offset = 10;
        int i = 1;
        while (i < cpCount && offset < classData.length) {
            int tag = classData[offset] & 0xFF;
            offset++;
            switch (tag) {
                case 1: // Utf8
                    int utfLen = ((classData[offset] & 0xFF) << 8) | (classData[offset + 1] & 0xFF);
                    offset += 2;
                    if (offset + utfLen <= classData.length) {
                        utf8Pool[i] = new String(classData, offset, utfLen, java.nio.charset.StandardCharsets.UTF_8);
                    }
                    offset += utfLen;
                    break;
                case 7: // Class
                    int nameIdx = ((classData[offset] & 0xFF) << 8) | (classData[offset + 1] & 0xFF);
                    offset += 2;
                    classPool[i] = nameIdx;
                    break;
                case 8: // String
                    offset += 2;
                    break;
                case 16: // MethodType
                    offset += 2;
                    break;
                case 15: // MethodHandle
                    offset += 3;
                    break;
                case 3: case 4: case 9: case 10: case 11: case 12: case 17: case 18:
                    offset += 4;
                    break;
                case 5: case 6: // Long, Double
                    offset += 8;
                    i++;
                    break;
                default:
                    return null;
            }
            i++;
        }

        // Read access_flags (2 bytes), then this_class (2 bytes)
        offset += 2;
        if (offset + 2 > classData.length) {
            return null;
        }
        int thisClassIndex = ((classData[offset] & 0xFF) << 8) | (classData[offset + 1] & 0xFF);

        if (thisClassIndex < cpCount && classPool[thisClassIndex] != 0) {
            int utf8Index = classPool[thisClassIndex];
            if (utf8Index < cpCount && utf8Pool[utf8Index] != null) {
                return utf8Pool[utf8Index];
            }
        }
        return null;
    }

'''
    content = content[:start_idx] + new_method + content[end_idx:]
    with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'w') as f:
        f.write(content)
    print('File updated successfully')