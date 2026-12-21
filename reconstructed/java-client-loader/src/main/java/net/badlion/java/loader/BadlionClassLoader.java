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

    void putInClassCache(String name, byte[] b, String entryName) {
        classCache.put(name, b);
        classEntryNameCache.put(name, entryName);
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
                // Try parent classloader first (for classes not in ZIPs, e.g., external libs like log4j)
                if (getParent() != null) {
                    try {
                        return getParent().loadClass(name);
                    } catch (ClassNotFoundException e2) {
                        // Parent doesn't have it either; fall through to below
                    } catch (Throwable t) {
                        // Parent had some other error; fall through to below
                    }
                }
                // Last resort: try standard system classloader
                try {
                    return ClassLoader.getSystemClassLoader().loadClass(name);
                } catch (ClassNotFoundException e3) {
                    // System classloader also doesn't have it
                }
                throw new ClassNotFoundException(name);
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
        // Also register under the simple name (last component after last dot)
        // This allows classes like net.badlion.a.awX to be found as "awx"
        int lastDot = name.lastIndexOf('.');
        String simpleName = (lastDot >= 0) ? name.substring(lastDot + 1) : name;
        if (!simpleName.equals(name) && !simpleName.equals(resolvedName)) {
            classCache.put(simpleName, b);
        }
        classEntryNameCache.put(simpleName, entryName);
        // If already loaded under resolved name (e.g., from pre-loading), return it
        if (defineName != name) {
            Class<?> existing = findLoadedClass(defineName);
            System.out.println("DEBUG FINDLOADED: findLoadedClass(" + defineName + ") = " + (existing != null ? existing.getName() : "null"));
            if (existing != null) {
                return existing;
            }
        }
        // Try raw bytes first; some class files have no padding.
        // If raw bytes fail with ClassFormatError, strip trailing bytes incrementally.
        System.out.println("DEBUG DEFINE: defineName=" + defineName + " lookupName=" + name + " entryName=" + entryName + " bytes=" + b.length + " (raw)");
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
            System.out.println("DEBUG LINKAGE: defineClass(" + defineName + ") threw " + e.getClass().getSimpleName() + ": " + e.getMessage());
            System.out.println("DEBUG LINKAGE: cause = " + (e.getCause() != null ? e.getCause().getClass().getSimpleName() + ": " + e.getCause().getMessage() : "null"));
            Class<?> existing = findLoadedClass(defineName);
            if (existing != null) {
                return existing;
            }
            throw e;
        }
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
                    if (!eLastSegment.equals(lastSegment)) {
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
                            System.out.println("DEBUG STEP3: name=" + name + " candidate=" + eName + " depth=" + depth + " matchesName=" + matchesName + " bestDepth=" + bestDepth);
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
        String thisClassName = resolveThisClassName(classData, cpCount);
        return thisClassName != null && (thisClassName.equals(lookupName) || thisClassName.endsWith("." + lookupName));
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