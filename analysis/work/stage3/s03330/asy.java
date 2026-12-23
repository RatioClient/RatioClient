package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.joml.Vector3dc;

public class asy {
   private static final int bWZ = 4;
   private static final Map<UUID, Vector3dc> bXa = new HashMap<>();

   public static boolean c(Va var0) {
      if (!(var0 instanceof UZ)) {
         return false;
      } else {
         int var1 = ((UZ)var0).ZR() - 5;
         Vg var2 = var0.cJ(var1);
         if (!var2.isEmpty()) {
            if (var2.kC().aar() && var2.aaG() && WY.getTextWithoutFormattingCodes(var2.getDisplayName()).equals("Sell Item")) {
               return true;
            }

            for (String var5 : var2.dB(false)) {
               if (WY.getTextWithoutFormattingCodes(var5).equals("Click to buyback!")) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   public static boolean Y(UI var0) {
      for (Vector3dc var2 : bXa.values()) {
         if (c(var0, var2.x(), var2.y(), var2.z()) <= 4.0) {
            return true;
         }
      }

      return false;
   }

   public static double c(UI var0, double var1, double var3, double var5) {
      double var7 = var0.lO() - var1;
      double var9 = var0.lP() - var3;
      double var11 = var0.lQ() - var5;
      return var7 * var7 + var9 * var9 + var11 * var11;
   }

   public static boolean Z(UI var0) {
      return var0.Wz() && !var0.lb() ? var0.WI().version() == 2 && var0.Xs() == 20.0F && !var0.Xt() : false;
   }

   public static boolean aa(UI var0) {
      if (var0.Wz() && !var0.lb()) {
         VF var1 = db.minecraft.UY();
         if (var1 == null) {
            return false;
         } else {
            UUID var2 = var0.WI();
            return var2.version() == 4 && var1.o(var2) != null;
         }
      } else {
         return false;
      }
   }

   public static boolean ab(UI var0) {
      return var0.Wz() && !var0.lb() ? var0.WI().version() == 2 : false;
   }

   public static Map<UUID, Vector3dc> baS() {
      return bXa;
   }
}
