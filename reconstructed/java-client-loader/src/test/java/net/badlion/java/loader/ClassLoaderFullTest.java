package net.badlion.java.loader;

import java.io.*;
import java.util.*;
import java.util.Map.Entry;
import java.util.zip.*;

/**
 * Phase 17 - Complete classloader verification.
 * 
 * Tests ALL 7,247 classes from the decrypted BLClient.dat/.bin archives
 * through the standalone classloader. Categorizes failures by type:
 * - ClassFormatError: Invalid bytecode structure
 * - NoClassDefFoundError: Missing dependency
 * - NoSuchMethodError: Missing method
 * - NoSuchFieldError: Missing field
 * - UnsatisfiedLinkError: Missing native library
 * - ExceptionInInitializerError: Static init failure
 * - Other: Any other error
 */
public class ClassLoaderFullTest {

    private static final String DAT = "analysis/out/client/BLClient-1.8.9.decrypted.zip";
    private static final String BIN = "analysis/out/client/BLClient-1.8.9-bin.decrypted.zip";
    private static final String LOG4J_API = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\apache\\logging\\log4j\\log4j-api\\2.17.0\\log4j-api-2.17.0.jar";
    private static final String LOG4J_CORE = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\apache\\logging\\log4j\\log4j-core\\2.17.0\\log4j-core-2.17.0.jar";
    private static final String COMMONS_LANG3 = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\apache\\commons\\commons-lang3\\3.3.2\\commons-lang3-3.3.2.jar";
    private static final String GUAVA = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\com\\google\\guava\\guava\\17.0\\guava-17.0.jar";

    static int loaded = 0;
    static int failed = 0;
    static Map<String, List<String>> failuresByType = new TreeMap<>();
    static List<String> allClassNames = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        List<String> archivePaths = new ArrayList<>();
        archivePaths.add(BIN);
        archivePaths.add(DAT);
        archivePaths.add(LOG4J_API);
        archivePaths.add(LOG4J_CORE);
        archivePaths.add(COMMONS_LANG3);
        archivePaths.add(GUAVA);

        try (BadlionClassLoader cl = new BadlionClassLoader(archivePaths, ClassLoader.getSystemClassLoader())) {
            System.out.println("=== Phase 17 - Complete Classloader Verification ===");
            System.out.println("Classloader: " + cl.getClass().getName());
            System.out.println("Archives: DAT=" + DAT + ", BIN=" + BIN);
            System.out.println();

            // Collect all class names from archives
            collectClassNames(DAT);
            collectClassNames(BIN);
            // Deduplicate - dat wins collisions
            Set<String> unique = new LinkedHashSet<>(allClassNames);
            allClassNames = new ArrayList<>(unique);

            System.out.println("Total unique classes in archives: " + allClassNames.size());
            System.out.println();

            // Test loading each class
            for (String className : allClassNames) {
                try {
                    Class<?> c = cl.loadClass(className);
                    loaded++;
                } catch (Throwable t) {
                    failed++;
                    String type = t.getClass().getSimpleName();
                    failuresByType.computeIfAbsent(type, k -> new ArrayList<>()).add(className + ": " + t.getMessage());
                }
            }

            // Print results
            System.out.println("=== Results ===");
            System.out.println("Classes loaded: " + loaded + "/" + allClassNames.size());
            System.out.println("Classes failed: " + failed + "/" + allClassNames.size());
            System.out.println();

            System.out.println("=== Failures by type ===");
            List<Map.Entry<String, List<String>>> sorted = new ArrayList<>(failuresByType.entrySet());
            sorted.sort((a, b) -> Integer.compare(b.getValue().size(), a.getValue().size()));
            for (Map.Entry<String, List<String>> entry : sorted) {
                System.out.println("  " + entry.getKey() + ": " + entry.getValue().size());
                entry.getValue().stream().limit(5).forEach(f -> System.out.println("    " + f));
                if (entry.getValue().size() > 5) {
                    System.out.println("    ... and " + (entry.getValue().size() - 5) + " more");
                }
            }
        }
    }

    private static void collectClassNames(String archivePath) throws IOException {
        try (ZipFile zf = new ZipFile(archivePath)) {
            Enumeration<? extends ZipEntry> entries = zf.entries();
            while (entries.hasMoreElements()) {
                ZipEntry e = entries.nextElement();
                String name = e.getName();
                if (name.endsWith(".class") && !name.endsWith("/") && !name.startsWith("META-INF/")) {
                    allClassNames.add(name.replace('/', '.').replace(".class", ""));
                }
            }
        }
    }
}
