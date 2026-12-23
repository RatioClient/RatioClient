package net.badlion.java.loader;

import java.util.*;
import java.io.*;

/**
 * Phase 18 - Full Client Initialization Test.
 *
 * Attempts to load and initialize the Badlion Client main classes through
 * the standalone classloader, simulating the actual client startup flow.
 */
public class ClientLaunchTest {

    private static final String DAT = "analysis/out/client/BLClient-1.8.9.decrypted.zip";
    private static final String BIN = "analysis/out/client/BLClient-1.8.9-bin.decrypted.zip";
    private static final String LOG4J_API = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\apache\\logging\\log4j\\log4j-api\\2.17.0\\log4j-api-2.17.0.jar";
    private static final String LOG4J_CORE = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\apache\\logging\\log4j\\log4j-core\\2.17.0\\log4j-core-2.17.0.jar";
    private static final String COMMONS_LANG3 = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\apache\\commons\\commons-lang3\\3.3.2\\commons-lang3-3.3.2.jar";
    private static final String GUAVA = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\com\\google\\guava\\guava\\17.0\\guava-17.0.jar";
    private static final String ASM = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\ow2\\asm\\asm-all\\5.0.3\\asm-all-5.0.3.jar";
    private static final String NETTY = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\io\\netty\\netty-all\\4.0.23.Final\\netty-all-4.0.23.Final.jar";
    private static final String LWJGL = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\lwjgl\\lwjgl\\lwjgl\\2.9.4-nightly-20230316\\lwjgl-2.9.4-nightly-20230316.jar";
    private static final String LWJGL_UTIL = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\lwjgl\\lwjgl\\lwjgl_util\\2.9.4-nightly-20150209\\lwjgl_util-2.9.4-nightly-20150209.jar";
    private static final String JINPUT = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\net\\java\\jinput\\jinput\\2.0.5\\jinput-2.0.5.jar";
    private static final String AUTHLIB = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\com\\mojang\\authlib\\1.5.25\\authlib-1.5.25.jar";

    public static void main(String[] args) throws Exception {
        List<String> archivePaths = new ArrayList<>();
        archivePaths.add(BIN);
        archivePaths.add(DAT);
        archivePaths.add(LOG4J_API);
        archivePaths.add(LOG4J_CORE);
        archivePaths.add(COMMONS_LANG3);
        archivePaths.add(GUAVA);
        archivePaths.add(ASM);
        archivePaths.add(NETTY);
        archivePaths.add(LWJGL);
        archivePaths.add(LWJGL_UTIL);
        archivePaths.add(JINPUT);
        archivePaths.add(AUTHLIB);

        try (BadlionClassLoader cl = new BadlionClassLoader(archivePaths, ClassLoader.getSystemClassLoader())) {
            System.out.println("=== Phase 18 - Java Client Initialization Test ===");
            System.out.println("Classloader: " + cl.getClass().getName());
            System.out.println();

            // Test 1: Load key client classes
            System.out.println("--- Test 1: Load key client classes ---");
            String[] classes = {
                "net.badlion.clientcommon.main.Launch",
                "net.badlion.client.Wrapper",
                "net.badlion.a.db",
                "net.badlion.a.aBP",
                "net.badlion.clientcommon.event.Event",
                "net.badlion.clientcommon.hooks.EncryptionHooks",
                "net.badlion.a.ek",
                "com.mlomb.freetypejni.Bitmap",
                "net.badlion.clientcommon.type.cosmetics.response.SelectCosmeticsResponse",
            };

            int loaded = 0;
            for (String className : classes) {
                try {
                    Class<?> c = cl.loadClass(className);
                    System.out.println("  LOADED: " + className);
                    loaded++;
                } catch (Throwable t) {
                    System.out.println("  LOAD-FAIL: " + className + " -> " +
                        t.getClass().getSimpleName() + ": " + t.getMessage());
                }
            }

            // Test 2: Initialize key classes
            System.out.println();
            System.out.println("--- Test 2: Static Initialization ---");
            int initialized = 0;
            for (String className : classes) {
                try {
                    Class.forName(className, true, cl);
                    System.out.println("  INIT:   " + className);
                    initialized++;
                } catch (Throwable t) {
                    System.out.println("    INIT-FAIL: " + className + " -> " +
                        t.getClass().getSimpleName() + ": " + t.getMessage());
                }
            }

            // Test 3: Try to launch Launch.main()
            System.out.println();
            System.out.println("--- Test 3: Launch client bootstrap ---");
            try {
                Class<?> launchClass = cl.loadClass("net.badlion.clientcommon.main.Launch");
                java.lang.reflect.Method mainMethod = launchClass.getDeclaredMethod("main", String[].class);
                mainMethod.setAccessible(true);
                System.out.println("  Launch.main() found, attempting invocation...");
                // Don't actually call main() - it requires authentication arguments
                // Just verify the method is accessible
                System.out.println("  Launch.main() is accessible (would require auth args to run)");
            } catch (Throwable t) {
                System.out.println("  LAUNCH-FAIL: " + t.getClass().getSimpleName() + ": " + t.getMessage());
            }

            System.out.println();
            System.out.println("=== Integration Test Summary ===");
            System.out.println("Classes loaded: " + loaded + "/" + classes.length);
            System.out.println("Classes initialized: " + initialized + "/" + classes.length);
        }
    }
}
