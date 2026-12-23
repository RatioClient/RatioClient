package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing;
import mc.*;

import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.aBS;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.clientcommon.util.ab;

public class a {
   public void da(float var1) {
      String var2 = this.aNU();
      if (var2 != null) {
         UP var3 = db.minecraft.UP();
         UI var4 = var3.Zd();
         aCN var5 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().fishBobTimerTextColor;
         if (db.kG != null && db.kG.a(null) && !db.getInstance().fr().is1_17AndUp()) {
            double var6 = db.minecraft.getRenderManager().acs();
            double var8 = db.minecraft.getRenderManager().act();
            double var10 = db.minecraft.getRenderManager().acu();
            double var12 = var4.Xu() + (var4.lO() - var4.Xu()) * var1;
            double var14 = var4.Xv() + (var4.lP() - var4.Xv()) * var1;
            double var16 = var4.Xw() + (var4.lQ() - var4.Xw()) * var1;
            if (db.getInstance().fr() != aBS.v1_7) {
               var14 += 0.5;
            }

            db.kG.a(var4.WI(), var4.XF().aBu, ab.mp(var2), var12 - var6, var14 - var8 + var4.getHeight(), var16 - var10, var5.brc(), false, var5.brj());
         } else {
            var4.dO(var2);
            var4.B(var5);
            var4.refreshDisplayNameCache();
         }
      }
   }

   public String aNU() {
      c var1 = ais.bhK;
      if (!var1.aOi()) {
         return null;
      } else {
         UP var2 = db.minecraft.UP();
         UI var3 = var2.Zd();
         if (var3 == null) {
            return null;
         } else {
            double var4 = (System.currentTimeMillis() - var1.aOj()) / 1000.0;
            return this.O(var4);
         }
      }
   }

   private String O(double var1) {
      long var3 = (int)Math.round(var1 * 100.0);
      long var5 = var3 % 100L;
      if (var5 == 0L) {
         return var3 / 100L + ".00";
      } else if (var5 % 10L == 0L) {
         return var3 / 100L + "." + var5;
      } else {
         StringBuilder var7 = new StringBuilder(var3 / 100L + ".");
         if (var5 < 10L) {
            var7.append("0").append(var5);
         } else {
            var7.append(var5);
         }

         return var7.toString();
      }
   }
}
