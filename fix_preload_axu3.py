#!/usr/bin/env python

with open('reconstructed/java-client-loader/src/test/java/net/badlion/java/loader/ClientLaunchTest2.java', 'r') as f:
    content = f.read()

old = '''            System.out.println("  Pre-loading awx class (net.badlion.a.awx)...");
            try {
                cl.loadClass("net.badlion.a.awx");
                System.out.println("  awx class pre-loaded successfully");
            } catch (Throwable t) {
                System.out.println("  awx pre-load warning: " + t.getClass().getSimpleName() + ": " + t.getMessage());
            }

            // Build mock args for both Launch.main() and Main.main()'''

new = '''            System.out.println("  Pre-loading awx class (net.badlion.a.awx)...");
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
                java.io.File zipFile = new java.io.File("analysis/out/client/BLClient-1.8.9.decrypted.zip");
                try (java.util.zip.ZipFile zf = new java.util.zip.ZipFile(zipFile)) {
                    java.util.zip.ZipEntry e = zf.getEntry("net/badlion/a/axu.class");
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
                                cl.putInClassCache("axu", bytes, "net/badlion/a/axu.class");
                                System.out.println("  axu class pre-loaded successfully");
                            } else {
                                System.out.println("  axu pre-load warning: incomplete read (" + total + "/" + bytes.length + ")");
                            }
                        }
                    } else {
                        System.out.println("  axu pre-load warning: entry not found");
                    }
                }
            } catch (Throwable t) {
                System.out.println("  axu pre-load warning: " + t.getClass().getSimpleName() + ": " + t.getMessage());
            }

            // Build mock args for both Launch.main() and Main.main()'''

if old in content:
    content = content.replace(old, new)
    with open('reconstructed/java-client-loader/src/test/java/net/badlion/java/loader/ClientLaunchTest2.java', 'w') as f:
        f.write(content)
    print('File updated successfully')
else:
    print('Old string not found')
    # Debug
    idx = content.find('Pre-loading awx class')
    if idx >= 0:
        print(repr(content[idx:idx+300]))