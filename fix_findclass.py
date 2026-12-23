#!/usr/bin/env python

with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'r') as f:
    content = f.read()

old = '''                throw new ClassNotFoundException(name);
            }
            int rawLen = b.length;
            int len = findClassFileEnd(b);
            b = Arrays.copyOf(b, len);
            classCache.put(name, b);
            String defineName = name;
            String resolvedName = null;
            if (entryName != null) {
                resolvedName = entryName.replace('/', '.').replace(".class", "");
                classCache.put(resolvedName, b);
                classEntryNameCache.put(resolvedName, entryName);
                if (!resolvedName.equals(name)) {
                    // Class found via case-insensitive matching; define under resolved name
                    // to avoid "wrong name" error from JVM class file verification
                    defineName = resolvedName;
                }
            }
            if (defineName != name) {
                Class<?> existing = findLoadedClass(defineName);
                if (existing != null) {
                    return existing;
                }
            }
            try {
                return defineClass(defineName, b, 0, b.length);
            } catch (ClassFormatError e) {
                int maxStrip = Math.min(b.length / 10, 256);
                for (int strip = 1; strip <= maxStrip; strip++) {
                    int len2 = b.length - strip;
                    if (len2 < 10) break; // class file minimum size
                    byte[] stripped = Arrays.copyOf(b, len2);
                    try {
                        return defineClass(defineName, stripped, 0, stripped.length);
                    } catch (ClassFormatError e2) {
                        // Try next strip size
                        continue;
                    } catch (LinkageError e2) {
                        // Duplicate class definition or wrong name - return already-loaded class
                        Class<?> existing = findLoadedClass(defineName);
                        if (existing != null) {
                            return existing;
                        }
                        throw e2;
                    }
                }
                // All strip attempts failed; re-throw original error
                throw e;
            } catch (LinkageError e) {
                // Raw bytes threw LinkageError (e.g., NoClassDefFoundError wrong name)
                Class<?> existing = findLoadedClass(defineName);
                if (existing != null) {
                    return existing;
                }
                throw e;
            }
        }
        return defineClass(name, b, 0, b.length);
    }'''

new = '''                throw new ClassNotFoundException(name);
            }
        }
        // Strip trailing padding bytes per JVM class file spec.
        int len = findClassFileEnd(b);
        b = Arrays.copyOf(b, len);
        // Store under both original lookup name and resolved name (dual caching)
        classCache.put(name, b);
        String defineName = name;
        String resolvedName = null;
        if (entryName != null) {
            resolvedName = entryName.replace('/', '.').replace(".class", "");
            classCache.put(resolvedName, b);
            classEntryNameCache.put(resolvedName, entryName);
            if (!resolvedName.equals(name)) {
                // Class found via case-insensitive matching; define under resolved name
                // to avoid "wrong name" error from JVM class file verification
                defineName = resolvedName;
            }
        }
        // If already loaded under resolved name (e.g., from pre-loading), return it
        if (defineName != name) {
            Class<?> existing = findLoadedClass(defineName);
            if (existing != null) {
                return existing;
            }
        }
        // Try raw bytes first; some class files have no padding.
        // If raw bytes fail with ClassFormatError, strip trailing bytes incrementally.
        try {
            return defineClass(defineName, b, 0, b.length);
        } catch (ClassFormatError e) {
            // Raw bytes have extra trailing bytes; strip incrementally and retry
            int maxStrip = Math.min(b.length / 10, 256);
            for (int strip = 1; strip <= maxStrip; strip++) {
                int len2 = b.length - strip;
                if (len2 < 10) break; // class file minimum size
                byte[] stripped = Arrays.copyOf(b, len2);
                try {
                    return defineClass(defineName, stripped, 0, stripped.length);
                } catch (ClassFormatError e2) {
                    // Try next strip size
                    continue;
                } catch (LinkageError e2) {
                    // Duplicate class definition or wrong name - return already-loaded class
                    Class<?> existing = findLoadedClass(defineName);
                    if (existing != null) {
                        return existing;
                    }
                    throw e2;
                }
            }
            // All strip attempts failed; re-throw original error
            throw e;
        } catch (LinkageError e) {
            // Raw bytes threw LinkageError (e.g., NoClassDefFoundError wrong name)
            Class<?> existing = findLoadedClass(defineName);
            if (existing != null) {
                return existing;
            }
            throw e;
        }
    }'''

if old in content:
    content = content.replace(old, new)
    with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'w') as f:
        f.write(content)
    print('File updated successfully')
else:
    print('Old string not found')