package net.badlion.a;
import mc.*;

import java.util.HashMap;

public class aqZ extends aiP {
   private static final int[] bQR = new int[]{12, 13, 14, 21, 22, 23, 30, 31, 32};
   private static final HashMap<Integer, Integer> bQS = new ara();
   private final transient int[] bQT = new int[9];

   @aiG
   private void l(fT var1) {
      if (this.aXK()) {
         UZ var2 = (UZ)db.minecraft.UP().Zb();

         for (int var3 = 0; var3 < 9; var3++) {
            int var4 = bQR[var3];
            Vk var5 = var2.cK(var4);
            if (var5 == null || !var5.abu()) {
               return;
            }

            int var6 = var5.la().aaI();
            if (!bQS.containsKey(var6)) {
               return;
            }
         }

         int[] var13 = new int[9];
         int[] var14 = new int[9];
         int var15 = 10000;

         for (int var16 = 0; var16 < 5; var16++) {
            int var7 = 0;

            for (int var8 = 0; var8 < 9; var8++) {
               int var9 = bQR[var8];
               Vk var10 = var2.cK(var9);
               int var11 = var10.la().aaI();
               int var12 = bQS.get(var11);
               if (var12 - var16 > 2) {
                  var13[var8] = (var12 - var16 - 5) % 5;
               } else if (var12 - var16 < -2) {
                  var13[var8] = (var12 - var16 + 5) % 5;
               } else {
                  var13[var8] = var12 - var16;
               }

               var7 += Math.abs(var13[var8]);
            }

            if (var7 < var15) {
               var15 = var7;
               var14 = (int[])var13.clone();
            }
         }

         System.arraycopy(var14, 0, this.bQT, 0, 9);
      }
   }

   @aiG
   private void d(fe var1) {
      if (this.aXK()) {
         UZ var2 = (UZ)db.minecraft.UP().Zb();

         for (int var3 = 0; var3 < 9; var3++) {
            int var4 = bQR[var3];
            int var5 = this.bQT[var3];
            aqX.a(var2.cK(var4), null, var5);
         }
      }
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && this.aXK();
   }

   private boolean aXK() {
      return asA.bbb().filter(var0 -> var0.equals("Change all to same color!")).isPresent();
   }

   public boolean aUK() {
      return this.aXK();
   }
}
