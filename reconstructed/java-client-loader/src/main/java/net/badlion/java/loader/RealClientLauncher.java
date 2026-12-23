package net.badlion.tests;

import net.badlion.java.loader.BadlionClassLoader;

public class RealClientLauncher {
    public static void main(String[] args) {
        // Create classloader that loads from Badlion archives
        BadlionClassLoader cl = new BadlionClassLoader();
        
        try {
            // Load the Launch class from the Badlion archives
            Class<?> launchClass = cl.loadClass("net.badlion.clientcommon.main.Launch");
            
            // Get the main method and invoke it with our arguments
            java.lang.reflect.Method mainMethod = launchClass.getMethod("main", String[].class);
            mainMethod.invoke(null, (Object) args);
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }
}