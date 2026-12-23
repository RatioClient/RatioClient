package net.badlion.clientcommon.util;
import mc.*;

public class aQ {
   public static String a(String var0, float var1, cu<String> var2) {
      float var3 = 0.0F;
      boolean var4 = false;
      float var5 = var2.f("...");
      int var6 = 0;
      int var7 = 0;

      while (true) {
         if (var7 >= var0.length()) {
            var4 = false;
            break;
         }

         char var8 = var0.charAt(var7);
         if (var8 == 167) {
            var7 += 2;
         } else {
            float var9 = var3 + var2.f(Character.toString(var8));
            if (!var4 && var9 + var5 > var1) {
               var6 = var7;
               var4 = true;
            }

            if (var4 && var9 > var1) {
               var7 = var6;
               break;
            }

            var3 = var9;
            var7++;
         }
      }

      return var4 ? var0.substring(0, var7) + "..." : null;
   }
}
