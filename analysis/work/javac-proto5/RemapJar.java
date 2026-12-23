import java.io.*;
import java.util.*;
import java.util.jar.*;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;

public class RemapJar {
  static class R extends Remapper {
    public String map(String n) {
      if (n == null) return null;
      if (n.indexOf('/') < 0) return "mc/" + n;
      return n;
    }
  }
  public static void main(String[] a) throws Exception {
    LinkedHashMap<String,byte[]> m = new LinkedHashMap<String,byte[]>();
    for (int i=0;i<a.length-1;i++) {
      JarFile jf = new JarFile(a[i]);
      Enumeration<JarEntry> en = jf.entries();
      while (en.hasMoreElements()) {
        JarEntry e = en.nextElement();
        if (e.isDirectory() || !e.getName().endsWith(".class")) continue;
        byte[] b = readAll(jf.getInputStream(e));
        ClassReader cr = new ClassReader(b);
        ClassWriter cw = new ClassWriter(0);
        cr.accept(new ClassRemapper(cw, new R()), 0);
        String outName = e.getName();
        if (outName.indexOf('/') < 0) outName = "mc/" + outName;
        m.put(outName, cw.toByteArray());
      }
      jf.close();
    }
    FileOutputStream fos = new FileOutputStream(a[a.length-1]);
    JarOutputStream jos = new JarOutputStream(fos);
    for (Map.Entry<String,byte[]> e : m.entrySet()) {
      jos.putNextEntry(new JarEntry(e.getKey()));
      jos.write(e.getValue()); jos.closeEntry();
    }
    jos.close(); fos.close();
    System.out.println("remapped "+m.size()+" -> "+a[a.length-1]);
  }
  static byte[] readAll(InputStream in) throws Exception {
    ByteArrayOutputStream o = new ByteArrayOutputStream(); byte[] buf = new byte[65536]; int n;
    while ((n=in.read(buf))>=0) o.write(buf,0,n); in.close(); return o.toByteArray();
  }
}
