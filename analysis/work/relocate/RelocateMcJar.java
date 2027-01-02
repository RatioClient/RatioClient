import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarOutputStream;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;

public class RelocateMcJar {
    static class RelocRemapper extends Remapper {
        @Override
        public String map(String internalName) {
            if (internalName != null && internalName.indexOf('/') < 0) {
                return "mc/" + internalName;
            }
            return internalName;
        }
    }

    static byte[] remap(byte[] data) {
        ClassReader cr = new ClassReader(data);
        ClassWriter cw = new ClassWriter(0);
        ClassRemapper remapper = new ClassRemapper(cw, new RelocRemapper());
        cr.accept(remapper, 0);
        return cw.toByteArray();
    }

    /** remap with verbatim fallback for unparseable entries (keeps jar total) */
    static byte[] remapSafe(byte[] data) {
        try {
            return remap(data);
        } catch (Throwable t) {
            return data;
        }
    }

    static byte[] readAll(InputStream in) throws Exception {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buf = new byte[65536];
        int n;
        while ((n = in.read(buf)) >= 0) {
            out.write(buf, 0, n);
        }
        in.close();
        return out.toByteArray();
    }

    public static void main(String[] args) throws Exception {
        File base = new File(args[0]);
        File overlay = new File(args[1]);
        File outFile = new File(args[2]);

        Map<String, byte[]> classes = new LinkedHashMap<String, byte[]>();

        JarFile baseJar = new JarFile(base);
        Enumeration<JarEntry> en = baseJar.entries();
        while (en.hasMoreElements()) {
            JarEntry e = en.nextElement();
            if (e.isDirectory() || !e.getName().endsWith(".class")) continue;
            String name = e.getName();
            byte[] data = readAll(baseJar.getInputStream(e));
            if (name.indexOf('/') < 0) {
                classes.put("mc/" + name, remapSafe(data));
            } else {
                // Packaged classes can still reference default-pkg classes in
                // their descriptors (e.g. MinecraftServer referencing pk/bew).
                // Remap them too so every internal 'Lxxx;' becomes 'Lmc/xxx;';
                // fall back to the verbatim bytes if a single entry cannot be
                // parsed (corrupt/odd entry) to keep the jar build total.
classes.put(name, remapSafe(data));
            }
        }
        baseJar.close();

        JarFile overlayJar = new JarFile(overlay);
        en = overlayJar.entries();
        while (en.hasMoreElements()) {
            JarEntry e = en.nextElement();
            if (e.isDirectory() || !e.getName().endsWith(".class")) continue;
            String name = e.getName();
            if (name.indexOf('/') >= 0) continue;
            byte[] data = readAll(overlayJar.getInputStream(e));
            classes.put("mc/" + name, remapSafe(data));
        }
        overlayJar.close();

        FileOutputStream fos = new FileOutputStream(outFile);
        JarOutputStream jos = new JarOutputStream(fos);
        for (Map.Entry<String, byte[]> ce : classes.entrySet()) {
            JarEntry je = new JarEntry(ce.getKey());
            jos.putNextEntry(je);
            jos.write(ce.getValue());
            jos.closeEntry();
        }
        jos.close();
        fos.close();
        System.out.println("wrote " + outFile + " classes=" + classes.size());
    }
}
