package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.UI;
import net.badlion.a.dF;
import net.badlion.a.db;

public final class aq {
   public static double aj(UI var0) {
      dF var1 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
      if (var0.Wz()) {
         return var1.getPlayerRenderDistanceMultiplier().doubleValue();
      } else if (var0.WC()) {
         return var1.getHostileRenderDistanceMultiplier().doubleValue();
      } else {
         return var0.WA() ? var1.getPassiveRenderDistanceMultiplier().doubleValue() : var1.getMiscRenderDistanceMultiplier().doubleValue();
      }
   }

   public static float ad(float var0, float var1) {
      float var2 = var0 - var1;
      if (var2 < -180.0F) {
         var1 -= 360.0F * Math.abs(Math.round(var2 / 360.0F));
      }

      var2 = var0 - var1;
      if (var2 >= 180.0F) {
         var1 += 360.0F * Math.abs(Math.round(var2 / 360.0F));
      }

      return var1;
   }
}
