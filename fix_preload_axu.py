#!/usr/bin/env python

with open('reconstructed/java-client-loader/src/test/java/net/badlion\java\loader\ClientLaunchTest2.java', 'r') as f:
    content = f.read()

old = '''            // Step 3: Pre-load awx class to ensure it's available for Main.main() fallback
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
            }'''

new = '''            // Step 3: Pre-load awx class to ensure it's available for Main.main() fallback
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
            // Pre-load axu class - net.badlion.a.axu from net/badlion/a/axu.class (not root axu.class)
            // which references awx that doesn't exist at root level
            System.out.println("  Pre-loading axu class (net.badlion.a.axu)...");
            try {
                cl.loadClass("net.badlion.a.axu");
                System.out.println("  axu class pre-loaded successfully");
            } catch (Throwable t) {
                System.out.println("  axu pre-load warning: " + t.getClass().getSimpleName() + ": " + t.getMessage());
            }'''

if old in content:
    content = content.replace(old, new)
    with open('reconstructed/java-client-loader/src/test/java/net/badlion/java/loader/ClientLaunchTest2.java', 'w') as f:
        f.write(content)
    print('File updated successfully')
else:
    print('Old string not found')