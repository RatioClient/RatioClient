package net.badlion.java.loader;

import java.util.ArrayList;
import java.util.List;

/** Phase 18 - Full Client Launch Test. */

/**
 * Main mod file - Phase 18 launch test.
 * Attempts to actually launch the Badlion Client 4.5.12 through the
 * standalone classloader with native libraries on the path.
 */
public class ClientLaunchTest2 {

    private static final String DAT = "analysis/out/client/BLClient-1.8.9.decrypted.zip";
    private static final String BIN = "analysis/out/client/BLClient-1.8.9-bin.decrypted.zip";
    private static final String NATIVES_DIR = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\versions\\BLClient\\PRODUCTION4\\1.8.9\\natives";

    private static final String[] DEPS = {
        "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\com\\google\\code\\gson\\gson\\2.2.4\\gson-2.2.4.jar",
        "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\com\\google\\guava\\guava\\17.0\\guava-17.0.jar",
        "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\apache\\logging\\log4j\\log4j-api\\2.17.0\\log4j-api-2.17.0.jar",
        "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\apache\\logging\\log4j\\log4j-core\\2.17.0\\log4j-core-2.17.0.jar",
        "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\apache\\commons\\commons-lang3\\3.3.2\\commons-lang3-3.3.2.jar",
        "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\ow2\\asm\\asm-all\\5.0.3\\asm-all-5.0.3.jar",
        "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\lwjgl\\lwjgl\\lwjgl\\2.9.4-nightly-20230316\\lwjgl-2.9.4-nightly-20230316.jar",
        "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\lwjgl\\lwjgl\\lwjgl_util\\2.9.4-nightly-20150209\\lwjgl_util-2.9.4-nightly-20150209.jar",
        "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\net\\java\\jinput\\jinput\\2.0.5\\jinput-2.0.5.jar",
        "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\net\\java\\jopt\\jopt-simple\\4.6\\jopt-simple-4.6.jar",
    };

    public static void main(String[] args) throws Exception {
        List<String> archivePaths = new ArrayList<>();
        archivePaths.add(BIN);
        archivePaths.add(DAT);

        try (BadlionClassLoader cl = new BadlionClassLoader(archivePaths, ClassLoader.getSystemClassLoader())) {
            System.out.println("=== Phase 18 - Full Client Launch Test ===");
            System.out.println("Classloader: " + cl.getClass().getName());
            System.out.println();

            // Step 1: Load Launch class
            System.out.println("--- Step 1: Load Launch class ---");
            Class<?> launchClass;
            try {
                launchClass = cl.loadClass("net.badlion.clientcommon.main.Launch");
                System.out.println("  LOADED: net.badlion.clientcommon.main.Launch");
            } catch (Throwable t) {
                System.out.println("  LOAD-FAIL: net.badlion.clientcommon.main.Launch -> " +
                        t.getClass().getSimpleName() + ": " + t.getMessage());
                return;
            }

            // Step 2: Find main method
            System.out.println();
            System.out.println("--- Step 2: Find main method ---");
            java.lang.reflect.Method launchMainMethod;
            try {
                launchMainMethod = launchClass.getDeclaredMethod("main", String[].class);
                launchMainMethod.setAccessible(true);
                System.out.println("  main(String[]) found and accessible");
            } catch (Throwable t) {
                System.out.println("  MAIN-FAIL: " + t.getClass().getSimpleName() + ": " + t.getMessage());
                return;
            }

            // Step 3: Pre-load awx class to ensure it's available for Main.main() fallback
            System.out.println();
            System.out.println("--- Step 3: Pre-load supporting classes ---");
            System.out.println("  Pre-loading awX class (net.badlion.a.awX)...");
            try {
                cl.loadClass("net.badlion.a.awX");
                System.out.println("  awX class pre-loaded successfully");
            } catch (Throwable t) {
                System.out.println("  awX pre-load warning: " + t.getClass().getSimpleName() + ": " + t.getMessage());
            }
            System.out.println("  Pre-loading awx class (net.badlion.a.awx)...");
            try {
                cl.loadClass("net.badlion.a.awx");
                System.out.println("  awx class pre-loaded successfully");
            } catch (Throwable t) {
                System.out.println("  awx pre-load warning: " + t.getClass().getSimpleName() + ": " + t.getMessage());
            }
            // Pre-load root axu.class which defines axu (unqualified) - many classes reference Laxu;
            System.out.println("  Pre-loading axu class (root axu.class)...");
            try {
                java.io.File zipFile = new java.io.File("analysis/out/client/BLClient-1.8.9.decrypted.zip");
                try (java.util.zip.ZipFile zf = new java.util.zip.ZipFile(zipFile)) {
                    java.util.zip.ZipEntry e = zf.getEntry("axu.class");
                    if (e != null) {
                        try (java.io.InputStream is = zf.getInputStream(e)) {
                            byte[] bytes = new byte[(int) e.getSize()];
                            int total = 0;
                            while (total < bytes.length) {
                                int read = is.read(bytes, total, bytes.length - total);
                                if (read < 0) break;
                                total += read;
                            }
                            if (total == bytes.length) {
                                cl.putInClassCache("axu", bytes, "axu.class");
                                System.out.println("  root axu class pre-loaded successfully");
                            } else {
                                System.out.println("  root axu pre-load warning: incomplete read (" + total + "/" + bytes.length + ")");
                            }
                        }
                    } else {
                        System.out.println("  root axu pre-load warning: entry not found");
                    }
                }
            } catch (Throwable t) {
                System.out.println("  root axu pre-load warning: " + t.getClass().getSimpleName() + ": " + t.getMessage());
            }

            // Build mock args for both Launch.main() and Main.main()
            String[] mockArgs = {
                "--username", "test_user",
                "--version", "1.8.9",
                "--gameDir", "C:/Users/Zamin/AppData/Roaming/.minecraft",
                "--assetsDir", "C:/Users/Zamin/AppData/Roaming/.minecraft/assets",
                "--assetIndex", "1.8",
                "--uuid", "00000000-0000-0000-0000-000000000000",
                "--accessToken", "dummy_token",
                "--userType", "mojang",
                "--versionType", "release"
            };

            // Step 4: Invoke Launch.main()
            System.out.println();
            System.out.println("--- Step 4: Invoke Launch.main() ---");
            System.out.println("  Invoking with dummy auth arguments...");

            try {
                launchMainMethod.invoke(null, (Object) mockArgs);
                System.out.println("  Launch.main() completed");
                System.out.println();
                System.out.println("=== Launch Test Complete ===");
                return;
            } catch (Throwable t) {
                System.out.println("  Caught: " + t.getClass().getSimpleName() + ": " + t.getMessage());
                Throwable cause = t.getCause();
                String causeSimpleName = cause != null ? cause.getClass().getSimpleName() : "null";
                String throwableSimpleName = t.getClass().getSimpleName();
                System.out.println("  Cause: " + causeSimpleName + " (from " + throwableSimpleName + ")");
                System.out.println("  Cause message: " + (cause != null ? cause.getMessage() : "null"));
                if (cause != null) cause.printStackTrace();

                // Fall through to Main.main() if Launch.main() fails with NoClassDefFoundError
                // or ClassNotFoundException (which wraps it during class initialization)
                if ("NoClassDefFoundError".equals(causeSimpleName)
                        || "ClassNotFoundException".equals(causeSimpleName)) {
                    System.out.println("  Attempting fallback to net.minecraft.client.main.Main...");
                    // Pre-load joptsimple classes needed by Main.main()
                    System.out.println("  Pre-loading joptsimple classes...");
                    try {
                        cl.loadClass("joptsimple.OptionParser");
                        System.out.println("  joptsimple.OptionParser loaded");
                    } catch (Throwable jt) {
                        System.out.println("  joptsimple pre-load warning: " + jt.getClass().getSimpleName());
                    }
                    // PRE-LOAD awx class using findClass to ensure it's registered under simple name
                    System.out.println("  Pre-loading awx class via findClass()...");
                    try {
                        Class<?> axClass = cl.loadClass("net.badlion.a.awx");
                        System.out.println("  awx class loaded: " + axClass.getName());
                        // Also try loading by simple name
                        Class<?> axSimple = cl.loadClass("awx");
                        System.out.println("  awx simple name loaded: " + axSimple.getName());
                    } catch (Throwable pt) {
                        System.out.println("  awx pre-load warning: " + pt.getClass().getSimpleName() + ": " + pt.getMessage());
                    }
                    try {
                        Class<?> mainClass = cl.loadClass("net.minecraft.client.main.Main");
                        System.out.println("  Main class loaded successfully, invoking main()...");
                        java.lang.reflect.Method fallMain = mainClass.getDeclaredMethod("main", String[].class);
                        fallMain.setAccessible(true);
                        fallMain.invoke(null, (Object) mockArgs);
                        System.out.println("  Main.main() completed");
                    } catch (Throwable t2) {
                        System.out.println("  Main.main() fallback failed: " + t2.getClass().getSimpleName() + ": " + t2.getMessage());
                        Throwable t2cause = t2.getCause();
                        if (t2cause != null) {
                            System.out.println("  Main.main() cause: " + t2cause.getClass().getSimpleName() + ": " + t2cause.getMessage());
                            t2cause.printStackTrace();
                        }
                    }
                }
            }

            System.out.println();
            System.out.println("=== Launch Test Complete ===");
        }
    }
}