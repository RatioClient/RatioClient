package net.badlion.clientcommon.hooks;
import mc.*;

import net.badlion.a.WD;
import net.badlion.a.abW;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aF;
import org.joml.Matrix4f;

public class d {
   public static boolean aoA = true;
   private static float aoB;
   private static float aoC;
   private static double aoD;
   private static double aoE;
   private static double aoF;
   private static long aoG;
   private static final Matrix4f aoH = new Matrix4f();
   private static int aoI;
   private static int aoJ;
   public static int SERVER_VIEW_DISTANCE = -1;

   public static boolean a(double var0, double var2, double var4, float var6, float var7, boolean var8, boolean var9) {
      if (!db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue()) {
         return false;
      } else {
         abW var10 = db.getInstance().getWrapper().getActiveModProfile().getZoom();
         WD var11 = db.minecraft.getGameSettings().et("of.key.zoom");
         if (var10 == null || !var10.isPressed() && (!var10.asC() || var11 == null || !var11.aia() || !db.minecraft.isKeyDown(var11.getKeyCode()))) {
            long var12 = System.currentTimeMillis();
            if (!aoA) {
               if (var9 && (i(aoD) != i(var0) || i(aoE) != i(var2) || i(aoF) != i(var4))) {
                  aoG = var12;
                  aoB = var7;
                  aoC = var6;
                  aoD = var0;
                  aoE = var2;
                  aoF = var4;
                  return false;
               }

               if (!aF.getMatrix(5889).equals(aoH)) {
                  if (var12 - aoG < 10L) {
                     return true;
                  }

                  aoH.set(aF.getMatrix(5889));
                  aoG = var12;
                  aoB = var7;
                  aoC = var6;
                  aoD = var0;
                  aoE = var2;
                  aoF = var4;
                  aoA = false;
                  return false;
               }

               aoH.set(aF.getMatrix(5889));
               float var14 = Math.abs(var7 - aoB);
               float var15 = Math.abs(var6 - aoC);
               double var16 = Math.abs(aoD - var0);
               double var18 = Math.abs(aoE - var2);
               double var20 = Math.abs(aoF - var4);
               if (var14 < 1.0F && var15 < 1.0F && var16 < 1.0 && var18 < 1.0 && var20 < 1.0) {
                  if (var8) {
                     aoG = var12;
                     aoB = var7;
                     aoC = var6;
                     aoD = var0;
                     aoE = var2;
                     aoF = var4;
                     return false;
                  }

                  return true;
               }
            }

            aoG = var12;
            aoB = var7;
            aoC = var6;
            aoD = var0;
            aoE = var2;
            aoF = var4;
            aoA = false;
            return false;
         } else {
            return false;
         }
      }
   }

   private static int i(double var0) {
      int var2 = (int)var0;
      if (var0 < var2) {
         var2--;
      }

      return var2 < 0 ? -((-var2 - 1) / 16) - 1 : var2 / 16;
   }

   public static boolean an(int var0, int var1) {
      if (var0 == aoI && var1 == aoJ) {
         return true;
      } else {
         aoI = var0;
         aoJ = var1;
         return false;
      }
   }
}
