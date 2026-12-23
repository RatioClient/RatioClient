package net.badlion.clientcommon.util;
import mc.*;

import java.io.File;

public class cE {
   public static String u(String var0, boolean var1) {
      String var2 = var0;
      if (File.separatorChar != '/') {
         var2 = var0.replace(File.separatorChar, '/');
      }

      if (!var2.startsWith("/")) {
         var2 = "/" + var2;
      }

      if (!var2.endsWith("/") && var1) {
         var2 = var2 + "/";
      }

      return var2;
   }
}
