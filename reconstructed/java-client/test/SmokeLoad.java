import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/**
 * Phase 3 verification: load every class of the packaged client jar on a real
 * JVM over the runtime classpath (relocated MC jar + the 51 runtime
 * libraries; NO decrypted archives, NO compile-time stubs).
 *
 * The packaged jar is placed FIRST on the loader search path, so its bytes
 * are the ones defined. Each class is loaded with initialization skipped
 * (no static initializers, no native library loads); the JVM still parses,
 * verifies, and links every class, so malformed bytecode, unresolvable
 * supertypes, and - on JDK 9+ - non-exported sun.* references surface here.
 *
 * Usage:
 *   java test/SmokeLoad.java <packaged-jar> <runtime-cp-entry>...
 *
 * Expected on the Linux JDK 21 toolchain: 7569/7570 load; the only failure,
 * net.badlion.clientcommon.cef.e, is the Java 8 runtime's open access to
 * sun.awt.FwDispatcher, which JDK 9+ encapsulates - with
 * --add-exports java.desktop/sun.awt=ALL-UNNAMED all 7570 load (exit 0).
 */
public class SmokeLoad {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("usage: SmokeLoad <packaged-jar> <runtime-cp-entry>...");
            System.exit(2);
        }
        Path jar = Paths.get(args[0]);
        List<URL> urls = new ArrayList<>();
        urls.add(jar.toUri().toURL());            // packaged jar first
        for (int i = 1; i < args.length; i++) {
            if (!Files.exists(Paths.get(args[i]))) {
                System.err.println("missing classpath entry: " + args[i]);
                System.exit(2);
            }
            urls.add(Paths.get(args[i]).toUri().toURL());
        }
        URLClassLoader loader = new URLClassLoader(urls.toArray(new URL[0]),
                ClassLoader.getPlatformClassLoader());

        int ok = 0, fail = 0, total = 0;
        try (JarFile jf = new JarFile(jar.toFile())) {
            Enumeration<JarEntry> en = jf.entries();
            while (en.hasMoreElements()) {
                JarEntry e = en.nextElement();
                String n = e.getName();
                if (!n.endsWith(".class") || n.endsWith("package-info.class")
                        || n.endsWith("module-info.class")) {
                    continue;
                }
                total++;
                String bin = n.substring(0, n.length() - 6).replace('/', '.');
                try {
                    Class.forName(bin, false, loader);
                    ok++;
                } catch (Throwable t) {
                    fail++;
                    String msg = t.toString();
                    if (t.getCause() != null) msg += " | cause: " + t.getCause();
                    System.out.println("FAIL " + bin + " : " + msg);
                }
            }
        }
        System.out.println("loaded_ok=" + ok + " failed=" + fail + " total=" + total);
        System.exit(fail == 0 ? 0 : 1);
    }
}
