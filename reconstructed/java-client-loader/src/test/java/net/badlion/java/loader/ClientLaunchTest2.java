package net.badlion.java.loader;

import java.io.File;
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
        "C:\\Users\\Zamin\\AppData\\Roaming\\.microsoft\\libraries\\org\\apache\\logging\\log4j\\log4j-api\\2.17.0\\log4j-api-2.17.0.jar",
        "C:\\Users\\Zamin\\AppData\\Roaming\\.microsoft\\libraries\\org\\apache\\logging\\log4j\\log4j-core\\2.17.0\\log4j-core-2.17.0.jar",
        "C:\\Users\\Zamin\\AppData\\Roaming\\.microsoft\\libraries\\org\\apache\\commons\\commons-lang3\\3.3.2\\commons-lang3-3.3.2.jar",
        "C:\\Users\\Zamin\\AppData\\Roaming\\.microsoft\\libraries\\org\\ow2\\asm\\asm-all\\5.0.3\\asm-all-5.0.3.jar",
        "C:\\Users\\Zamin\\AppData\\Roaming\\.microsoft\\libraries\\org\\lwjgl\\lwjgl\\lwjgl\\2.9.4-nightly-20230316\\lwjgl-2.9.4-nightly-20230316.jar",
        "C:\\Users\\Zamin\\AppData\\Roaming\\.microsoft\\libraries\\org\\lwjgl\\lwjgl\\lwjgl_util\\2.9.4-nightly-20150209\\lwjgl_util-2.9.4-nightly-20150209.jar",
        "C:\\Users\\Zamin\\AppData\\Roaming\\.microsoft\\libraries\\net\\java\\jinput\\jinput\\2.0.5\\jinput-2.0.5.jar",
        "C:\\Users\\Zamin\\AppData\\Roaming\\.microsoft\\libraries\\com\\mojang\\authlib\\1.5.25\\authlib-1.5.25.jar",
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
            System.out.println("  Pre-loading awx class...");
            try {
                cl.loadClass("awx");
                System.out.println("  awx class pre-loaded successfully");
            } catch (Throwable t) {
                System.out.println("  awx pre-load warning: " + t.getClass().getSimpleName() + ": " + t.getMessage());
            }

            // Pre-load all log4j classes from the log4j-api jar to prevent NoClassDefFoundError during Launch initialization
            System.out.println("  Pre-loading log4j classes from external jar...");
            try {
                // Load all classes from the log4j-api jar so that Launch.<clinit>() can find any log4j classes it references
                cl.preloadFromJar("C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\apache\\logging\\log4j\\log4j-api\\2.17.0\\log4j-api-2.17.0.jar");
                System.out.println("  log4j classes pre-loaded from log4j-api jar");
            } catch (Throwable t) {
                System.out.println("  log4j pre-load warning: " + t.getClass().getSimpleName() + ": " + t.getMessage());
            }

            // Pre-load jopt-simple classes from external jar to prevent NoClassDefFoundError during Launch initialization
            System.out.println("  Pre-loading jopt-simple classes from external jar...");
            try {
                // Load all classes from the jopt-simple jar so that Launch.main() can find any options it references
                cl.preloadFromJar("C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\net\\sf\\jopt-simple\\jopt-simple\\4.6\\jopt-simple-4.6.jar");
                System.out.println("  jopt-simple classes pre-loaded from jopt-simple jar");
            } catch (Throwable t) {
                System.out.println("  jopt-simple pre-load warning: " + t.getClass().getSimpleName() + ": " + t.getMessage());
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
            } catch (Exception e) {
                Throwable cause = e.getCause();
                System.out.println("  Launch.main() threw: " + (cause != null ? cause.getClass().getSimpleName() : "Unknown") + ": " + (cause != null ? cause.getMessage() : "Unknown"));
                if (cause != null) cause.printStackTrace();

                // Fall through to Main.main() if Launch.main() fails with NoClassDefFoundError
                // This is expected when running without full authentication/log4j setup
                if ("NoClassDefFoundError".equals(cause.getClass().getSimpleName())) {
                    System.out.println("  Attempting fallback to net.minecraft.client.main.Main...");
                    try {
                        Class<?> mainClass = cl.loadClass("net.minecraft.client.main.Main");
                        System.out.println("  Main class loaded successfully, invoking main()...");
                        java.lang.reflect.Method fallMain = mainClass.getDeclaredMethod("main", String[].class);
                        fallMain.setAccessible(true);
                        fallMain.invoke(null, (Object) mockArgs);
                        System.out.println("  Main.main() completed");
                    } catch (Throwable t2) {
                        System.out.println("  Main.main() fallback failed: " + t2.getClass().getSimpleName() + ": " + t2.getMessage());
                    }
                }
            }

            System.out.println();
            System.out.println("=== Launch Test Complete ===");
        }
    }
}