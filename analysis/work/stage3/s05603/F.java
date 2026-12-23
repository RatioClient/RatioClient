package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.Us;
import net.badlion.a.db;

public class F {
   private final double cDE;
   private final double cDF;
   private final double dc;

   public F(double var1, int var3) {
      this.dc = var1;
      int var4 = ig(var3);
      this.cDE = (double)db.minecraft.UH() / var4;
      this.cDF = (double)db.minecraft.UI() / var4;
   }

   public static int ig(int var0) {
      Us var1 = db.minecraft;
      int var2 = var1.UH();
      int var3 = var1.UI();
      int var4 = 1;
      boolean var5 = var1.isUnicode();
      int var6 = var0;
      if (var0 == 0) {
         var6 = 1000;
      }

      while (var4 < var6 && var2 / (var4 + 1) >= 320 && var3 / (var4 + 1) >= 240) {
         var4++;
      }

      if (var5 && var4 % 2 != 0 && var4 != 1) {
         var4--;
      }

      return var4;
   }

   public double bAF() {
      return this.cDF - this.cDF * this.dc;
   }

   public double bAG() {
      return this.cDE - this.cDE * this.dc;
   }
}
