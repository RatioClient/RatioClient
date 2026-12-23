package net.badlion.clientcommon.util;
import mc.*;

import java.util.HashMap;
import java.util.Map;

public class cy {
   private static final Map<String, Map<String, Boolean>> cJy = new HashMap<>();

   public static boolean ag(String var0, String var1) {
      Object var2 = cJy.get(var1);
      if (var2 == null) {
         cJy.put(var1, (Map<String, Boolean>)(var2 = new HashMap()));
      }

      Boolean var3 = (Boolean)var2.get(var0);
      if (var3 == null) {
         var3 = ah(var0, var1);
         var2.put(var0, var3);
      }

      return var3;
   }

   private static boolean ah(String var0, String var1) {
      try {
         String[] var2 = var0.split("\\.");
         String[] var3 = var1.split("\\.");

         for (int var4 = 0; var4 < var2.length; var4++) {
            if (var4 >= var3.length) {
               return false;
            }

            int var5 = Integer.parseInt(var2[var4]);
            int var6 = Integer.parseInt(var3[var4]);
            if (var6 > var5) {
               return true;
            }
         }

         return var3.length > var2.length;
      } catch (NumberFormatException var7) {
         return false;
      }
   }
}
