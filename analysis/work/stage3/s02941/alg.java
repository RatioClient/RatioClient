package net.badlion.a;
import mc.*;

import java.util.List;

public class alg {
   public static void a(double var0, double var2, List<String> var4) {
      int var5 = 0;

      for (String var7 : var4) {
         int var8 = db.minecraft.UO().cq(var7);
         if (var8 > var5) {
            var5 = var8;
         }
      }

      double var16 = var0 + 12.0;
      double var17 = var2 - 12.0;
      int var10 = 8;
      if (var4.size() > 1) {
         var10 = var4.size() * 10;
      }

      u((int)var16, (int)var17, var5, var10);
      double var11 = var17;
      boolean var13 = true;

      for (String var15 : var4) {
         alf.c(var15, var16, var11, 1.0, alf.a.SHADOW);
         if (var13) {
            var11 += 2.0;
            var13 = false;
         }

         var11 += 10.0;
      }
   }

   private static void u(int var0, int var1, int var2, int var3) {
      int var4 = -267386864;
      db.iY.h(var0 - 3, var1 - 4, var0 + var2 + 3, var1 - 3, var4, var4);
      db.iY.h(var0 - 3, var1 + var3 + 3, var0 + var2 + 3, var1 + var3 + 4, var4, var4);
      db.iY.h(var0 - 3, var1 - 3, var0 + var2 + 3, var1 + var3 + 3, var4, var4);
      db.iY.h(var0 - 4, var1 - 3, var0 - 3, var1 + var3 + 3, var4, var4);
      db.iY.h(var0 + var2 + 3, var1 - 3, var0 + var2 + 4, var1 + var3 + 3, var4, var4);
      int var5 = 1347420415;
      int var6 = (var5 & 16711422) >> 1 | var5 & 0xFF000000;
      db.iY.h(var0 - 3, var1 - 3 + 1, var0 - 3 + 1, var1 + var3 + 3 - 1, var5, var6);
      db.iY.h(var0 + var2 + 2, var1 - 3 + 1, var0 + var2 + 3, var1 + var3 + 3 - 1, var5, var6);
      db.iY.h(var0 - 3, var1 - 3, var0 + var2 + 3, var1 - 3 + 1, var5, var5);
      db.iY.h(var0 - 3, var1 + var3 + 2, var0 + var2 + 3, var1 + var3 + 3, var6, var6);
   }
}
