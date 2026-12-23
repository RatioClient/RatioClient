package net.badlion.java.loader;

import net.badlion.java.loader.BadlionClassLoader;
import java.util.ArrayList;
import java.util.List;

public class ClientRunLauncher {
    public static void main(String[] args) throws Exception {
        List<String> archivePaths = new ArrayList<>();
        archivePaths.add("D:/Projects/WingClient/analysis/out/client/BLClient-1.8.9-decrypted.zip");
        archivePaths.add("D:/Projects/WingClient/analysis/out/client/BLClient-1.8.9-bin.decrypted.zip");

        try (BadlionClassLoader cl = new BadlionClassLoader(archivePaths, ClassLoader.getSystemClassLoader())) {
            System.out.println("=== Client Launch ===");
            System.out.println("Classloader: " + cl.getClass().getName());

            // Step 1: Pre-load required classes before Launch.main()
            System.out.println("--- Pre-loading required classes ---");
            
            // Pre-load LogManager to prevent Launch.<clinit> failure
            System.out.println("  Pre-loading org.apache.logging.log4j.LogManager...");
            try {
                cl.loadClass("org.apache.logging.log4j.LogManager");
                System.out.println("  LogManager loaded successfully");
            } catch (Throwable t) {
                System.out.println("  LogManager pre-load warning: " + t.getClass().getSimpleName() + ": " + t.getMessage());
            }

            // Pre-load joptsimple classes needed by Main.main()
            System.out.println("  Pre-loading joptsimple.OptionParser...");
            try {
                cl.loadClass("joptsimple.OptionParser");
                System.out.println("  joptsimple.OptionParser loaded");
            } catch (Throwable t) {
                System.out.println("  joptsimple pre-load warning: " + t.getClass().getSimpleName());
            }

            // Pre-load awx class
            System.out.println("  Pre-loading net.badlion.a.awX...");
            try {
                cl.loadClass("net.badlion.a.awX");
                System.out.println("  awX class pre-loaded successfully");
            } catch (Throwable t) {
                System.out.println("  awx pre-load warning: " + t.getClass().getSimpleName() + ": " + t.getMessage());
            }

            // Step 2: Load Launch class
            System.out.println();
            System.out.println("--- Step 2: Load Launch class ---");
            Class<?> launchClass;
            try {
                launchClass = cl.loadClass("net.badlion.clientcommon.main.Launch");
                System.out.println("  LOADED: net.badlion.clientcommon.main.Launch");
            } catch (Throwable t) {
                System.out.println("  LOAD-FAIL: net.badlion.clientcommon.main.Launch -> " +
                        t.getClass().getSimpleName() + ": " + t.getMessage());
                return;
            }

            // Step 3: Find main method
            System.out.println();
            System.out.println("--- Step 3: Find main method ---");
            java.lang.reflect.Method launchMainMethod;
            try {
                launchMainMethod = launchClass.getDeclaredMethod("main", String[].class);
                launchMainMethod.setAccessible(true);
                System.out.println("  main(String[]) found and accessible");
            } catch (Throwable t) {
                System.out.println("  MAIN-FAIL: " + t.getClass().getSimpleName() + ": " + t.getMessage());
                return;
            }

            // Step 4: Build args for Launch.main() and Main.main()
            String[] mockArgs = {
                "--badlionUUID", "00000000-0000-0000-0000-000000000000",
                "--badlionUsername", "test_user",
                "--badlionPath", "C:/",
                "--badlionPort", "0",
                "--badlionQuickLaunch", "singleplayer:.",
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

            // Step 5: Invoke Launch.main()
            System.out.println();
            System.out.println("--- Step 4: Invoke Launch.main() ---");
            System.out.println("  Invoking with Badlion and Minecraft arguments...");

            try {
                launchMainMethod.invoke(null, (Object) mockArgs);
                System.out.println("  Launch.main() completed");
                System.out.println();
                System.out.println("=== Client Running ===");
                return;
            } catch (Throwable t) {
                System.out.println("  Caught: " + t.getClass().getSimpleName() + ": " + t.getMessage());
                Throwable cause = t.getCause();
                String causeSimpleName = cause != null ? cause.getClass().getSimpleName() : "null";
                String throwableSimpleName = t.getClass().getSimpleName();
                System.out.println("  Cause: " + causeSimpleName + " (from " + throwableSimpleName + ")");
                System.out.println("  Cause message: " + (cause != null ? cause.getMessage() : "null"));

                // If Launch.main() fails with NoClassDefFoundError, try Main.main() fallback
                if ("NoClassDefFoundError".equals(causeSimpleName)
                        || "ClassNotFoundException".equals(causeSimpleName)) {
                    System.out.println("  Attempting fallback to net.minecraft.client.main.Main...");
                    try {
                        Class<?> mainClass = cl.loadClass("net.minecraft.client.main.Main");
                        System.out.println("  Main class loaded successfully, invoking main()...");
                        java.lang.reflect.Method fallMain = mainClass.getDeclaredMethod("main", String[].class);
                        fallMain.setAccessible(true);
                        fallMain.invoke(null, (Object) mockArgs);
                        System.out.println("  Main.main() completed");
                        System.out.println();
                        System.out.println("=== Client Running ===");
                    } catch (Throwable t2) {
                        System.out.println("  Main.main() fallback failed: " + t2.getClass().getSimpleName() + ": " + t2.getMessage());
                        Throwable t2cause = t2.getCause();
                        if (t2cause != null) {
                            System.out.println("  Main.main() cause: " + t2cause.getClass().getSimpleName() + ": " + t2cause.getMessage());
                        }
                    }
                }
            }
        }

        System.out.println();
        System.out.println("=== Client Launch Complete ===");
    }
}