package net.badlion.a;
import mc.*;


import java.util.Arrays;
import java.util.List;

public abstract class Up {
   private final boolean aKY;
   // jar marks these final, but subclasses putfield them in their own
   // ctors (legal in bytecode, illegal for javac on final super fields)
   String[] aLc;
   String[] aHe;

   public Up(boolean var1) {
      this.aKY = var1;
   }

   public abstract String[] Tx();

   public boolean UB() {
      return this.aKY;
   }

   public static Up t(net.badlion.clientcommon.util.co<String> var0) {
      return new Uq(true, var0);
   }

   public static Up dF(String var0) {
      List<String> var1 = db.minecraft.UO().l(var0, 170);
      String[] var2 = var1.toArray(new String[0]);
      return new Ur(true, var2);
   }

   public void a(Wr var1, int var2, int var3) {
      net.badlion.clientcommon.util.aF.glPushMatrix();
      net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.0F, 400.0F);
      if (this.aKY) {
         this.b(var1, var2, var3);
      } else {
         this.c(var1, var2, var3);
      }

      net.badlion.clientcommon.util.aF.glPopMatrix();
   }

   private void b(Wr var1, int var2, int var3) {
      String[] var4 = this.Tx();
      if (var4 != null && var4.length != 0) {
         int var5 = 0;

         for (String var9 : var4) {
            int var10 = db.minecraft.UO().cq(var9);
            if (var10 > var5) {
               var5 = var10;
            }
         }

         int var16 = var2 + 12;
         int var17 = var3 - 12;
         int var18 = 5;
         if (var4.length > 1) {
            var18 += 2 + (var4.length - 1) * 10;
         }

         if (var16 + var5 > var1.getWidth()) {
            var16 -= 28 + var5;
         }

         if (var17 + var18 + 6 > var1.getHeight()) {
            var17 = var1.getHeight() - var18 - 6;
         }

         int var19 = -267386864;
         db.iY.h(var16 - 3, var17 - 4, var16 + var5 + 3, var17 - 3, var19, var19);
         db.iY.h(var16 - 3, var17 + var18 + 3, var16 + var5 + 3, var17 + var18 + 4, var19, var19);
         db.iY.h(var16 - 3, var17 - 3, var16 + var5 + 3, var17 + var18 + 3, var19, var19);
         db.iY.h(var16 - 4, var17 - 3, var16 - 3, var17 + var18 + 3, var19, var19);
         db.iY.h(var16 + var5 + 3, var17 - 3, var16 + var5 + 4, var17 + var18 + 3, var19, var19);
         int var20 = 1347420415;
         int var11 = (var20 & 16711422) >> 1 | var20 & 0xFF000000;
         db.iY.h(var16 - 3, var17 - 3 + 1, var16 - 3 + 1, var17 + var18 + 3 - 1, var20, var11);
         db.iY.h(var16 + var5 + 2, var17 - 3 + 1, var16 + var5 + 3, var17 + var18 + 3 - 1, var20, var11);
         db.iY.h(var16 - 3, var17 - 3, var16 + var5 + 3, var17 - 3 + 1, var20, var20);
         db.iY.h(var16 - 3, var17 + var18 + 2, var16 + var5 + 3, var17 + var18 + 3, var11, var11);

         for (String var15 : var4) {
            db.minecraft.UO().c(var15, var16, var17, -1, true);
            var17 += 10;
         }
      }
   }

   private void c(Wr var1, int var2, int var3) {
      String[] var4 = this.Tx();
      if (var4 != null && var4.length != 0) {
         int var5 = var1.getWidth() / 2;
         int var6 = var1.getHeight() / 6 - 5;
         if (var3 <= var6 + 100) {
            var6 += 105;
         }

         if (var4.length > 8) {
            var4 = Arrays.copyOf(var4, 8);
            var4[var4.length - 1] = var4[var4.length - 1] + "...";
         }

         short var7 = 320;
         var5 -= 160;
         db.iY.f(var5, var6, var5 + 320, var6 + 100, -301989888);
         int var8 = var6 + 5;

         for (String var12 : var4) {
            int var13 = var12.endsWith("!") ? -65536 : -1;

            for (String var16 : db.minecraft.UO().l(var12, 319)) {
               db.minecraft.UO().c(var16, var5 + 5, var8, var13, true);
               var8 += 11;
            }
         }
      }
   }
}
