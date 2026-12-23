#!/usr/bin/env python

with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'r') as f:
    content = f.read()

# Add the preloadExternalClasses method after the putInClassCache method
old = '''/** Package-private: allows pre-loading classes from external sources (e.g., log4j) */
    void putInClassCache(String name, byte[] b) {
        classCache.put(name, b);
    }
    private final Map<String, ZipFile> entryToArchive = new HashMap<>();'''

new = '''/** Package-private: allows pre-loading classes from external sources (e.g., log4j) */
    void putInClassCache(String name, byte[] b) {
        classCache.put(name, b);
    }

    /** Package-private: pre-loads all .class entries from the given jar file into the class cache.
     * This is used for external libraries like log4j that are not in the client ZIP archives.
     *
     * @param jarPath path to the jar file to pre-load classes from
     * @throws IOException if an I/O error occurs
     */
    void preloadFromJar(String jarPath) throws IOException {
        File jarFile = new File(jarPath);
        if (!jarFile.exists()) {
            System.out.println("DEBUG preloadFromJar: jar file not found at " + jarPath);
            return;
        }
        try (ZipFile zf = new ZipFile(jarFile)) {
            Enumeration<? extends ZipEntry> entries = zf.entries();
            while (entries.hasMoreElements()) {
                ZipEntry entry = entries.nextElement();
                if (entry.isDirectory()) {
                    continue;
                }
                String entryName = entry.getName();
                // Only load .class files
                if (entryName.endsWith(".class")) {
                    String className = entryName.replace('/', '.').replace(".class", "");
                    try (FileInputStream fis = new FileInputStream(jarFile)) {
                        byte[] b = new byte[(int) entry.getSize()];
                        // Read the class bytes from the zip
                        try (ZipInputStream zis = new ZipInputStream(fis)) {
                            ZipEntry ze;
                            while ((ze = zis.getNextEntry()) != null) {
                                if (ze.getName().equals(entryName)) {
                                    ByteArrayOutputStream baos = new ByteArrayOutputStream();
                                    byte[] buffer = new byte[4096];
                                    int count;
                                    while ((count = zis.read(buffer)) != -1) {
                                        baos.write(buffer, 0, count);
                                    }
                                    b = baos.toByteArray();
                                    break;
                                }
                            }
                        }
                        // Strip trailing padding bytes per JVM class file spec
                        int len = findClassFileEnd(b);
                        b = Arrays.copyOf(b, len);
                        classCache.put(className, b);
                        System.out.println("DEBUG preloadFromJar: pre-loaded " + className + " from " + jarPath + " (" + b.length + " bytes)");
                    } catch (IOException ex) {
                        System.out.println("DEBUG preloadFromJar: failed to load " + entryName + " from " + jarPath + ": " + ex.getMessage());
                    }
                }
            }
        }
    }
    private final Map<String, ZipFile> entryToArchive = new HashMap<>();'''

if old in content:
    content = content.replace(old, new)
    with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'w') as f:
        f.write(content)
    print('File updated successfully')
else:
    print('Old string not found - trying alternative...')
    # Try simpler replacement
    if 'void putInClassCache(String name, byte[] b) {' in content:
        # Just verify the putInClassCache method exists
        print('putInClassCache method exists')
    else:
        print('Could not verify putInClassCache method')