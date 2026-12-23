package net.badlion.a;
import mc.*;

import java.math.BigInteger;

public class amL {
   public void bs(int var1, int var2) {
      String var3 = this.fD(true);
      if (var3 != null) {
         float var4 = db.minecraft.UO().cq(var3);
         db.minecraft.UO().c(var3, var1 - var4 / 2.0F, var2, -1, true);
      }
   }

   public void aOt() {
      String var1 = this.fD(false);
      if (var1 != null) {
         Wq var2 = db.minecraft.US().afQ();
         Xl[] var3 = var2.afH();
         var3[0] = net.badlion.clientcommon.util.ab.mp(var1);
         var2.a(var3);
      }
   }

   private String fD(boolean var1) {
      ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      if (!var2.calcInSigns.isFalse() && asw.isOnSkyblock() && db.minecraft.US() != null) {
         Wq var3 = db.minecraft.US().afQ();
         if (var3 == null) {
            return null;
         } else {
            Xl[] var4 = var3.afH();
            if (var4.length >= 2 && var4[1].ajp().startsWith("^^^^^^^^^^^")) {
               String var5 = var4[0].ajp();
               double var6 = asm.jX(var5);
               if (!Double.isNaN(var6) && !Double.isInfinite(var6)) {
                  String var8 = BigInteger.valueOf((long)var6).toString();
                  if (var8.length() > 30 || var8.equals(var5)) {
                     return null;
                  } else {
                     return var1 ? var5 + " = " + var8 : var8;
                  }
               } else {
                  return null;
               }
            } else {
               return null;
            }
         }
      } else {
         return null;
      }
   }
}
