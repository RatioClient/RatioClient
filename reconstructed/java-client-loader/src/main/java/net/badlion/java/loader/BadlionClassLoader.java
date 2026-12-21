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
 * from the zip archives, whose entry names are case-sensitive. Case-insensitive
 * lookup fallback uses {@link String#endsWith} to match entries like
 * {@code net/badlion/a/awX.class} against lookup {@code awx.class}.
 */
public class BadlionClassLoader extends ClassLoader implements AutoCloseable {

    private final List<ZipFile> archives = new ArrayList<>();
    private final Map<String, byte[]> classCache = new HashMap<>();
    private final Map<String, String> classEntryNameCache = new HashMap<>();
    private final Map<String, ZipFile> entryToArchive = new HashMap<>();

    void putInClassCache(String name, byte[] b) {
        classCache.put(name, b);
    }

    void preloadFromJar(String jarPath) throws IOException {
        File jarFile = new File(jarPath);
        if (!jarFile.exists()) {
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
                if (entryName.endsWith(".class")) {
                    String className = entryName.replace('/', '.').replace(".class", "");
                    try (FileInputStream fis = new FileInputStream(jarFile)) {
                        byte[] b = new byte[(int) entry.getSize()];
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
                        int len = findClassFileEnd(b);
                        b = Arrays.copyOf(b, len);
                        classCache.put(className, b);
                    } catch (IOException ex) {
                        // ignore
                    }
                }
            }
        }
    }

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
        String entryName = classEntryNameCache.get(name);
        if (b == null) {
            b = findClassBytes(name);
            entryName = classEntryNameCache.get(name);
            if (b == null) {
                if (getParent() != null) {
                    try {
                        return getParent().loadClass(name);
                    } catch (ClassNotFoundException e2) {
                        // Parent doesn't have it either
                    } catch (Throwable t) {
                        // Parent had some other error
                    }
                }
                try {
                    return ClassLoader.getSystemClassLoader().loadClass(name);
                } catch (ClassNotFoundException e3) {
                    // System classloader also doesn't have it
                }
                throw new ClassNotFoundException(name);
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
                    if (len2 < 10) break;
                    byte[] stripped = Arrays.copyOf(b, len2);
                    try {
                        return defineClass(defineName, stripped, 0, stripped.length);
                    } catch (ClassFormatError e2) {
                        continue;
                    } catch (LinkageError e2) {
                        Class<?> existing = findLoadedClass(defineName);
                        if (existing != null) {
                            return existing;
                        }
                        throw e2;
                    }
                }
                throw e;
            } catch (LinkageError e) {
                Class<?> existing = findLoadedClass(defineName);
                if (existing != null) {
                    return existing;
                }
                throw e;
            }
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

    private byte[] findClassBytes(String name) {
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

        // Step 3: Case-insensitive endsWith match on last segment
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
        }

        if (resolvedEntryName != null) {
            classEntryNameCache.put(name, resolvedEntryName);
        }
        return b;
    }

    private int findClassFileEnd(byte[] data) {
        if (data.length < 10) {
            return data.length;
        }
        int magic = ((data[0] & 0xFF) << 24) | ((data[1] & 0xFF) << 16)
                | ((data[2] & 0xFF) << 8) | (data[3] & 0xFF);
        if (magic != 0xCAFEBABE) {
            return data.length;
        }
        int offset = 10;
        int cpCount = ((data[8] & 0xFF) << 8) | (data[9] & 0xFF);
        int i = 1;
        while (i < cpCount) {
            int tag = data[offset] & 0xFF;
            offset++;
            switch (tag) {
                case 1:
                    int utfLen = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
                    offset += 2 + utfLen;
                    break;
                case 7: case 8: case 16:
                    offset += 2;
                    break;
                case 15:
                    offset += 3;
                    break;
                case 3: case 4: case 9: case 10: case 11: case 12: case 17: case 18:
                    offset += 4;
                    break;
                case 5: case 6:
                    offset += 8;
                    i++;
                    break;
                default:
                    return data.length;
            }
            i++;
        }
        offset += 6;
        int ifaceCount = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
        offset += 2 + ifaceCount * 2;
        int fcount = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
        offset += 2;
        for (int f = 0; f < fcount; f++) {
            offset += 6;
            int acount = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
            offset += 2;
            for (int a = 0; a < acount; a++) {
                offset += 2;
                int attrLen = ((data[offset] & 0xFF) << 24)
                        | ((data[offset + 1] & 0xFF) << 16)
                        | ((data[offset + 2] & 0xFF) << 8)
                        | (data[offset + 3] & 0xFF);
                offset += 4 + attrLen;
            }
        }
        int mcount = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
        offset += 2;
        for (int m = 0; m < mcount; m++) {
            offset += 6;
            int acount = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
            offset += 2;
            for (int a = 0; a < acount; a++) {
                offset += 2;
                int attrLen = ((data[offset] & 0xFF) << 24)
                        | ((data[offset + 1] & 0xFF) << 16)
                        | ((data[offset + 2] & 0xFF) << 8)
                        | (data[offset + 3] & 0xFF);
                offset += 4 + attrLen;
            }
        }
        int acount = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
        offset += 2;
        for (int a = 0; a < acount; a++) {
            offset += 2;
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