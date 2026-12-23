package net.badlion.a;
import mc.*;

import java.util.Locale;

public class asE {
   public static boolean bXo = false;

   public static void b(float var0, float var1, Vg var2) {
      a(var0, var1, 16.0F, 16.0F, var2, (asF)null, null);
   }

   public static void a(float var0, float var1, float var2, float var3, Vg var4, String var5, Ji var6) {
      asF var7 = asF.COMMON;

      try {
         var7 = asF.valueOf(var5.toUpperCase(Locale.ROOT));
      } catch (Exception var9) {
      }

      a(var0, var1, var2, var3, var4, var7, var6);
   }

   public static void a(float var0, float var1, float var2, float var3, Vg var4, asF var5, Ji var6) {
      if (var4 != null) {
         ais var7 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (asw.isOnSkyblock() && var7.isEnabled() && var7.itemRarityShowcase.booleanValue()) {
            int var8 = Integer.MAX_VALUE;
            if (var5 == null) {
               asF var9 = asF.fromItem(var4);
               if (var9 != null) {
                  var8 = var9.getColorCode().getColor();
               }
            } else {
               var8 = var5.getColorCode().getColor();
            }

            if (var8 != Integer.MAX_VALUE) {
               db.iW.adW();
               if (var7.itemRarityShowcaseRounded.booleanValue()) {
                  gI.b(var0, var1, var2, var3, var2 / 2.0F, new aCN(var8 | 1342177280));
               } else if (var6 != null && var6.IA()) {
                  gI.c(
                     var0,
                     var1,
                     var2,
                     var3,
                     var6.IC() ? var6.IG() : 0.0F,
                     var6.IE() ? var6.II() : 0.0F,
                     var6.ID() ? var6.IH() : 0.0F,
                     var6.IF() ? var6.IJ() : 0.0F,
                     new aCN(var8 | 1342177280)
                  );
               } else {
                  gI.c(var0, var1, var2, var3, 0.0F, 0.0F, 0.0F, 0.0F, new aCN(var8 | 1342177280));
               }

               net.badlion.clientcommon.util.W.bindHexColorRGBA(-1);
               db.iW.adV();
               if (bXo) {
                  db.iW.aex();
               }
            }
         }
      }
   }

   public static boolean ak(Vg var0) {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var0 != null && asw.isOnSkyblock() && var1.isEnabled() && var1.itemRarityShowcase.booleanValue();
   }
}
