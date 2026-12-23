package net.badlion.clientcommon.type.transformer;
import mc.*;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import net.badlion.a.aBP;
import net.badlion.clientcommon.main.Launch;
import org.apache.commons.io.IOUtils;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;

@aBP
public class AbstractBadlionTransformer {
   protected static Map<String, a> classVisitorMap = new HashMap<>();

   protected byte[] overwriteClass(String var1, byte[] var2) {
      try (JarFile var3 = new JarFile(new File(this.getClass().getProtectionDomain().getCodeSource().getLocation().toURI()))) {
         Enumeration var5 = var3.entries();

         while (var5.hasMoreElements()) {
            JarEntry var6 = (JarEntry)var5.nextElement();
            if (var6.getName().endsWith(".class") && var6.getName().equals(var1 + ".class")) {
               try (InputStream var7 = var3.getInputStream(var6)) {
                  return IOUtils.toByteArray(var7);
               } catch (IOException var39) {
               }
            }
         }

         return var2;
      } catch (URISyntaxException | IOException var42) {
         var42.printStackTrace();
         return var2;
      }
   }

   public static String getClassName(Class var0) {
      return var0.getName().replace(".", "/");
   }

   protected static void registerClassVisitor(a var0) {
      classVisitorMap.put(getClassName(var0.bzK()), var0);
   }

   protected static a newBadlionClassVisitor(Class var0, int var1) {
      return newBadlionClassVisitor(var0, var1, false);
   }

   protected static a newBadlionClassVisitor(Class var0, int var1, boolean var2) {
      return newBadlionClassVisitor(var0, var1, var2, false);
   }

   protected static a newBadlionClassVisitor(Class var0, int var1, boolean var2, boolean var3) {
      ClassWriter var4 = new ClassWriter(var3 ? 2 : 1);
      return new a(var1, var4, var2, var0);
   }

   protected byte[] handleTransform(String var1, byte[] var2) {
      System.out.println("BLC: Transformer class " + var1);
      a var3 = classVisitorMap.get(var1);
      return this.handleClassVisitor(var3.bzH(), var3, var2, var3.bzI());
   }

   private byte[] handleClassVisitor(ClassWriter var1, ClassVisitor var2, byte[] var3) {
      return this.handleClassVisitor(var1, var2, var3, false);
   }

   protected byte[] handleClassVisitor(ClassWriter var1, ClassVisitor var2, byte[] var3, boolean var4) {
      if (!var4 && !Launch.OPTIFINE_LOADED) {
         return var3;
      } else {
         ClassReader var5 = new ClassReader(var3);
         var5.accept(var2, 0);
         return var1.toByteArray();
      }
   }
}
