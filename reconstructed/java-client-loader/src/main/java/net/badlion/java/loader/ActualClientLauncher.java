package net.badlion.tests;

import net.badlion.java.loader.BadlionClassLoader;
import java.util.ArrayList;
import java.util.List;

public class ActualClientLauncher {
    public static void main(String[] args) throws Exception {
        List<String> archivePaths = new ArrayList<>();
        archivePaths.add("D:\\Projects\\WingClient\\analysis\\out\\client\\BLClient-1.8.9-bin.decrypted.zip");
        archivePaths.add("D:\\Projects\\WingClient\\analysis\\out\\client\\BLClient-1.8.9-decrypted.zip");

        try (BadlionClassLoader cl = new BadlionClassLoader(archivePaths, ClassLoader.getSystemClassLoader())) {
            System.out.println("=== Phase 18 - Full Client Launch ===");
            System.out.println("Classloader: " + cl.getClass().getName());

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

            // Build mock args for Launch.main()
            String[] mockArgs = {
                "--badlionUUID", "00000000-0000-0000-0000-000000000000",
                "--badlionUsername", "test_user",
                "--badlionPath", "C:/",
                "--badlionPort", "0",
                "--badlionQuickLaunch", "singleplayer:."
            };

            // Step 3: Invoke Launch.main()
            System.out.println();
            System.out.println("--- Step 3: Invoke Launch.main() ---");
            System.out.println("  Invoking with Badlion arguments...");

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

                // Fall through to Main.main() if Launch.main() fails
                if ("NoClassDefFoundError".equals(causeSimpleName)
                        || "ClassNotFoundException".equals(causeSimpleName)) {
                    System.out.println("  Attempting fallback to net.minecraft.client.main.Main...");
                    try {
                        cl.loadClass("joptsimple.OptionParser");
                        System.out.println("  joptsimple.OptionParser loaded");
                    } catch (Throwable jt) {
                        System.out.println("  joptsimple pre-load warning: " + jt.getClass().getSimpleName());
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
        }

        System.out.println();
        System.out.println("=== Launch Test Complete ===");
    }
}