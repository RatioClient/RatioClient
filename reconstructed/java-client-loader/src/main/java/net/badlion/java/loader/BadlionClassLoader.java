package net.badlion.java.loader;

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.zip.*;

/**
 * Standalone classloader for the reconstructed Badlion Client 4.5.12 Java client.
 *
 * <p>Loads class bytes from the decrypted {@code BLClient.dat} and {@code
 * BLClient.bin} archives. The original client uses a custom JVMTI classloader
 * ({@code badlion_js.dll}) because the archived class files contain trailing
 * padding bytes after the valid class file boundary that cause the standard JVM
 * {@link ClassLoader} to throw {@link ClassFormatError}. This classloader
 * parses each class file per the JVM Specification to find the exact boundary,
 * strips trailing padding bytes, then calls {@code defineClass}, enabling
 * standard JVM execution without the native agent.
 *
 * <p>Class identity (case-sensitive names) is preserved by reading directly
 * from the zip archives, whose entry names are case-sensitive.
 */
public class BadlionClassLoader extends ClassLoader implements AutoCloseable {

    private final List<ZipFile> archives = new ArrayList<>();
    private final Map<String, byte[]> classCache = new HashMap<>();
    // Package-private: allows pre-loading classes from external sources (e.g., log4j)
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
    private final Map<String, ZipFile> entryToArchive = new HashMap<>();

    /**
     * Create a classloader that loads from the given decrypted archive paths.
     *
     * @param archivePaths paths to decrypted .zip archives (e.g. BLClient-1.8.9.decrypted.zip)
     * @param parent parent classloader (delegates JDK classes to it)
     * @throws IOException if an archive cannot be opened
     */
    public BadlionClassLoader(List<String> archivePaths, ClassLoader parent) throws IOException {
        super(parent);
        for (String path : archivePaths) {
            ZipFile zf = new ZipFile(path);
            archives.add(zf);
            Enumeration<? extends ZipEntry> entries = zf.entries();
            while (entries.hasMoreElements()) {
                ZipEntry e = entries.nextElement();
                entryToArchive.put(e.getName(), zf);
            }
        }
    }

    @Override
    protected Class<?> findClass(String name) throws ClassNotFoundException {
        byte[] b = classCache.get(name);
        if (b == null) {
            b = findClassBytes(name);
            if (b == null) {
                System.out.println(">>>>FALLBACK: b is null, getParent()=" + (getParent() != null ? getParent().getClass().getSimpleName() : "NULL") + " name=" + name);
                // Try parent classloader first (for classes not in ZIPs, e.g., external libs like log4j)
                if (getParent() != null) {
                    System.out.println(">>>>FALLBACK: parent is not null, attempting loadClass");
                    try {
                        System.out.println(">>>>FALLBACK: calling getParent().loadClass(" + name + ")");
                        return getParent().loadClass(name);
                    } catch (ClassNotFoundException e2) {
                        System.out.println(">>>>FALLBACK: parent ClassNotFoundException");
                        // Parent doesn't have it either; fall through to below
                    } catch (Throwable t) {
                        System.out.println(">>>>FALLBACK: parent threw " + t.getClass().getSimpleName());
                        // Parent had some other error; fall through to below
                    }
                } else {
                    System.out.println(">>>>FALLBACK: getParent() is null");
                }
                // Last resort: try standard system classloader
                System.out.println(">>>>FALLBACK: about to try ClassLoader.getSystemClassLoader().loadClass(" + name + ")");
                try {
                    System.out.println(">>>>FALLBACK: calling ClassLoader.getSystemClassLoader().loadClass(" + name + ")");
                    return ClassLoader.getSystemClassLoader().loadClass(name);
                } catch (ClassNotFoundException e3) {
                    System.out.println(">>>>FALLBACK: System ClassNotFoundException");
                    // System classloader also doesn't have it
                }
                System.out.println(">>>>FALLBACK: throwing ClassNotFoundException");
                throw new ClassNotFoundException(name);
            }
            // Strip trailing padding bytes per JVM class file spec.
            int len = findClassFileEnd(b);
            b = Arrays.copyOf(b, len);
            classCache.put(name, b);
        }
        return defineClass(name, b, 0, b.length);
    }

    @Override
    protected URL findResource(String name) {
        ZipFile zf = entryToArchive.get(name);
        if (zf != null) {
            try {
                return new URL("badlion", "jar", -1, "jar:" + name + "!/",
                        new BadlionURLStreamHandler(zf, name));
            } catch (MalformedURLException e) {
                return null;
            }
        }
        return null;
    }

    @Override
    public Enumeration<URL> findResources(String name) throws IOException {
        List<URL> urls = new ArrayList<>();
        for (ZipFile zf : archives) {
            if (zf.getEntry(name) != null) {
                try {
                    urls.add(new URL("badlion", "jar", -1, "jar:" + name + "!/",
                            new BadlionURLStreamHandler(zf, name)));
                } catch (MalformedURLException e) {
                    // ignore
                }
            }
        }
        return Collections.enumeration(urls);
    }

    /**
     * Read class bytes from the archives. Later archives (dat) override
     * earlier ones (bin), matching the original client's insert-if-absent map.
     */
    private byte[] findClassBytes(String name) {
        String entry = name.replace('.', '/') + ".class";
        byte[] b = null;
        for (int i = 0; i < archives.size(); i++) {
            ZipEntry e = archives.get(i).getEntry(entry);
            if (e != null) {
                try (InputStream is = archives.get(i).getInputStream(e)) {
                    b = readAll(is);
                } catch (IOException ex) {
                    // ignore, try next archive
                }
            }
        }
        return b;
    }

    /**
     * Parse the JVM class file format to find the exact end of the valid
     * class file, stripping any trailing padding bytes that the standard JVM
     * rejects with {@link ClassFormatError}.
     *
     * @return the index just past the last byte of the valid class file
     */
    private int findClassFileEnd(byte[] data) {
        if (data.length < 10) {
            return data.length;
        }
        // Verify magic number
        int magic = ((data[0] & 0xFF) << 24) | ((data[1] & 0xFF) << 16)
                | ((data[2] & 0xFF) << 8) | (data[3] & 0xFF);
        if (magic != 0xCAFEBABE) {
            return data.length;
        }

        int offset = 10; // skip magic, minor, major
        int cpCount = ((data[8] & 0xFF) << 8) | (data[9] & 0xFF);

        // Parse constant pool (entries 1..cpCount-1)
        int i = 1;
        while (i < cpCount) {
            int tag = data[offset] & 0xFF;
            offset++;
            switch (tag) {
                case 1: // Utf8
                    int utfLen = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
                    offset += 2 + utfLen;
                    break;
                case 7: // Class
                case 8: // String
                case 16: // MethodType
                    offset += 2;
                    break;
                case 15: // MethodHandle
                    offset += 3;
                    break;
                case 3: case 4: case 9: case 10: case 11: case 12: case 17: case 18:
                    offset += 4;
                    break;
                case 5: case 6: // Long, Double - takes 2 cp slots
                    offset += 8;
                    i++; // skip extra index
                    break;
                default:
                    // Unknown tag - stop parsing
                    return data.length;
            }
            i++;
        }

        // access_flags(2), this_class(2), super_class(2)
        offset += 6;

        // interfaces
        int ifaceCount = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
        offset += 2 + ifaceCount * 2;

        // fields
        int fcount = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
        offset += 2;
        for (int f = 0; f < fcount; f++) {
            offset += 6; // access_flags, name_index, descriptor_index
            int acount = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
            offset += 2;
            for (int a = 0; a < acount; a++) {
                offset += 2; // attribute_name_index
                int attrLen = ((data[offset] & 0xFF) << 24)
                        | ((data[offset + 1] & 0xFF) << 16)
                        | ((data[offset + 2] & 0xFF) << 8)
                        | (data[offset + 3] & 0xFF);
                offset += 4 + attrLen;
            }
        }

        // methods
        int mcount = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
        offset += 2;
        for (int m = 0; m < mcount; m++) {
            offset += 6; // access_flags, name_index, descriptor_index
            int acount = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
            offset += 2;
            for (int a = 0; a < acount; a++) {
                offset += 2; // attribute_name_index
                int attrLen = ((data[offset] & 0xFF) << 24)
                        | ((data[offset + 1] & 0xFF) << 16)
                        | ((data[offset + 2] & 0xFF) << 8)
                        | (data[offset + 3] & 0xFF);
                offset += 4 + attrLen;
            }
        }

        // class attributes
        int acount = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
        offset += 2;
        for (int a = 0; a < acount; a++) {
            offset += 2; // attribute_name_index
            int attrLen = ((data[offset] & 0xFF) << 24)
                    | ((data[offset + 1] & 0xFF) << 16)
                    | ((data[offset + 2] & 0xFF) << 8)
                    | (data[offset + 3] & 0xFF);
            offset += 4 + attrLen;
        }

        return offset;
    }

    private static byte[] readAll(InputStream is) throws IOException {
        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        byte[] data = new byte[8192];
        int n;
        while ((n = is.read(data)) != -1) {
            buf.write(data, 0, n);
        }
        return buf.toByteArray();
    }

    @Override
    public void close() throws IOException {
        for (ZipFile zf : archives) {
            zf.close();
        }
    }

    /**
     * URLStreamHandler that reads from a ZipFile entry.
     */
    private static class BadlionURLStreamHandler extends URLStreamHandler {
        private final ZipFile zipFile;
        private final String entryName;

        BadlionURLStreamHandler(ZipFile zipFile, String entryName) {
            this.zipFile = zipFile;
            this.entryName = entryName;
        }

        @Override
        protected URLConnection openConnection(URL u) throws IOException {
            return new BadlionURLConn(u, zipFile, entryName);
        }
    }

    private static class BadlionURLConn extends URLConnection {
        private final ZipFile zipFile;
        private final String entryName;

        BadlionURLConn(URL u, ZipFile zipFile, String entryName) {
            super(u);
            this.zipFile = zipFile;
            this.entryName = entryName;
        }

        @Override
        public void connect() throws IOException {
            // no-op
        }

        @Override
        public InputStream getInputStream() throws IOException {
            ZipEntry e = zipFile.getEntry(entryName);
            if (e == null) {
                throw new FileNotFoundException(entryName);
            }
            return zipFile.getInputStream(e);
        }
    }
}
