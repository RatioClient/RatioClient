package net.badlion.clientcommon.util;
import mc.*;

import java.io.File;
import java.util.zip.Adler32;

public class am {
   public static long y(File var0) {
      if (!var0.isDirectory()) {
         return 0L;
      } else {
         Adler32 var1 = new Adler32();
         StringBuilder var2 = new StringBuilder();
         a(var1, var2, var0);
         var1.reset();
         var1.update(var2.toString().getBytes());
         return var1.getValue();
      }
   }

   private static void a(Adler32 var0, StringBuilder var1, File var2) {
      if (var2.exists() && var2.listFiles() != null) {
         for (File var6 : var2.listFiles()) {
            if (var6.isFile()) {
               String var7 = var6.getName() + ':' + var6.lastModified();
               var0.reset();
               var0.update(var7.getBytes());
               var1.append(var0.getValue());
            } else if (var6.isDirectory() && !new File(var6, "pack.mcmeta").exists()) {
               a(var0, var1, var6);
            } else if (var6.isDirectory()) {
               String var8 = var6.getName() + ':' + var6.lastModified();
               var0.reset();
               var0.update(var8.getBytes());
               var1.append(var0.getValue());
            }
         }
      }
   }
}
