import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarOutputStream;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;

/**
 * Rewrites a single class's internal name (this_class) without touching any
 * other reference. Used to expose the relocated dat Config (mc/Config) under
 * its original root name for the recorded Launch reflection probes
 * (checkOptifineLoaded / recordOptifineVersion: Class.forName("Config")
 * .getField("OF_RELEASE")). A plain copy under another entry name is rejected
 * by defineClass ("wrong name"), so the internal name must be rewritten.
 *
 * Usage: RenameClassRoot <jar-in> <internal-from> <root-name> <jar-out>
 */
public class RenameClassRoot {
    public static void main(String[] args) throws Exception {
        JarFile in = new JarFile(args[0]);
        String from = args[1];
        String to = args[2];
        String entry = from + ".class";

        Remapper mapper = new Remapper() {
            @Override
            public String map(String internalName) {
                return from.equals(internalName) ? to : internalName;
            }
        };

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        JarOutputStream jos = new JarOutputStream(bos);
        java.util.Enumeration<JarEntry> en = in.entries();
        int renamed = 0;
        while (en.hasMoreElements()) {
            JarEntry e = en.nextElement();
            if (e.isDirectory()) continue;
            String name = e.getName();
            if (!name.equals(entry)) continue;
            InputStream is = in.getInputStream(e);
            ByteArrayOutputStream data = new ByteArrayOutputStream();
            byte[] buf = new byte[65536];
            int n;
            while ((n = is.read(buf)) >= 0) data.write(buf, 0, n);
            is.close();
            ClassReader cr = new ClassReader(data.toByteArray());
            ClassWriter cw = new ClassWriter(0);
            cr.accept(new ClassRemapper(cw, mapper), 0);
            jos.putNextEntry(new JarEntry(to + ".class"));
            jos.write(cw.toByteArray());
            jos.closeEntry();
            renamed++;
        }
        in.close();
        jos.close();
        FileOutputStream fos = new FileOutputStream(args[3]);
        fos.write(bos.toByteArray());
        fos.close();
        System.out.println("renamed " + renamed + " entry -> " + to + ".class");
    }
}
