package net.badlion.a;
import mc.*;


import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

final class aMg implements aMo<aMf> {
   public aMf parse(String var1, net.badlion.a.aMb.a var2) throws Exception {
      return this.k(var1, var2);
   }
   public aMf k(String var1, aMb.a var2)  throws Exception {
      String[] var3 = var1.split(":");
      byte var5 = -1;
      String var4;
      if (var3.length == 1) {
         var4 = "minecraft:" + var3[0];
      } else if (var3[1].contains("=")) {
         var4 = "minecraft:" + var3[0];
         var5 = 1;
      } else {
         var4 = var3[0] + ":" + var3[1];
         var5 = 2;
      }

      HashMap var6 = null;
      if (var5 != -1) {
         var6 = new HashMap();

         for (int var7 = var5; var7 < var3.length; var7++) {
            String[] var8 = var3[var7].split("=");
            if (var8.length != 1) {
               String var9 = var8[0];
               String var10 = var8[1];
               HashSet var11 = new HashSet<>(Arrays.asList(var10.split(",")));
               var6.put(var9, var11);
            }
         }
      }

      return new aMf(var4, var6);
   }
}
