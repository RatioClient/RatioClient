package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.KJ;
import net.badlion.a.Ky;
import net.badlion.a.aiJ;

public final class bV {
   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static float a(float var0, aiJ var1) {
      if (var1 instanceof bF && ((bF)var1).horizontalAlignment != null) {
         switch (((bF)var1).horizontalAlignment) {
            case LEFT:
            default:
               return var1.mz().getActualXPos(var1.mz().getWidth());
            case CENTER:
               return var1.mz().getActualXPos(var1.mz().getWidth()) + (var1.mz().getWidth() - var0) / 2.0F;
            case RIGHT:
               return var1.mz().getActualXPos(var1.mz().getWidth()) + var1.mz().getWidth() - var0;
         }
      } else {
         return var1.mz().getActualXPos(var0);
      }
   }

   public static float b(float var0, aiJ var1) {
      if (var1 instanceof bF && ((bF)var1).verticalAlignment != null) {
         switch (((bF)var1).verticalAlignment) {
            case TOP:
            default:
               return var1.mz().getActualYPos(var1.mz().getHeight());
            case MIDDLE:
               return var1.mz().getActualYPos(var1.mz().getHeight()) + (var1.mz().getHeight() - var0) / 2.0F;
            case BOTTOM:
               return var1.mz().getActualYPos(var1.mz().getHeight()) + var1.mz().getHeight() - var0;
         }
      } else {
         return var1.mz().getActualYPos(var0);
      }
   }

   public static double a(aiJ var0) {
      if (var0.mz() instanceof net.badlion.a.d) {
         return ((net.badlion.a.d)var0.mz()).getScale();
      } else {
         return var0.aDS() != null && var0.mz() != null ? (double)var0.mz().getWidth() / var0.aDS().getWidth() : 1.0;
      }
   }

   public static double b(aiJ var0) {
      if (var0.mz() instanceof net.badlion.a.d) {
         return ((net.badlion.a.d)var0.mz()).getScale();
      } else {
         return var0.aDS() != null && var0.mz() != null ? (double)var0.mz().getHeight() / var0.aDS().getHeight() : 1.0;
      }
   }

   public static void a(int var0, int var1, aiJ var2) {
      a(var0, var1, true, var2);
   }

   public static void a(float var0, float var1, boolean var2, aiJ var3) {
      boolean var4 = var3.aDS() instanceof net.badlion.a.d;
      boolean var5 = var3.mz() instanceof net.badlion.a.d;
      if (var4 && !var5 && var0 != 0.0F) {
         c(var0, var3);
         var5 = true;
      }

      if (var5) {
         float var6 = ((net.badlion.a.d)var3.mz()).getScale();
         var3.mz().setSize(var0 * var6, var1 * var6);
      }

      net.badlion.clientcommon.util.aF.glPushMatrix(var2);
      if (var3 instanceof bF && ((bF)var3).ccN && !var5) {
         bF var20 = (bF)var3;
         double var11;
         double var23;
         if (var20.ccQ != -1.0F) {
            double var21 = (double)var20.ayg() / var20.ayf();
            double var13 = var20.ccQ / var21;
            var23 = Math.max(0.1, (double)(var20.ccQ / var20.ayg()));
            var11 = Math.max(0.1, var13 / var20.ayf());
         } else {
            double var22 = (double)var20.ayf() / var20.ayg();
            double var24 = var20.ccR / var22;
            double var15 = var20.ccR;
            if (var24 > var20.ccS) {
               double var17 = var20.ccS / var24;
               var24 = var20.ccS;
               var15 *= var17;
            }

            var23 = Math.max(0.1, var24 / var20.ayg());
            var11 = Math.max(0.1, var15 / var20.ayf());
         }

         net.badlion.clientcommon.util.aF.glScaled(var23, var11, 1.0, var2);
         net.badlion.clientcommon.util.aF.glTranslatef((float)(var20.ccO / var23), (float)(var20.ccP / var11), 0.0F, var2);
      } else {
         float var19 = net.badlion.clientcommon.util.cb.bCT();
         net.badlion.clientcommon.util.aF.glScaled(1.0 / var19, 1.0 / var19, 1.0, var2);
         double var7 = a(var3);
         double var9 = b(var3);
         net.badlion.clientcommon.util.aF.glTranslatef(a((float)(var0 * var7), var3), b((float)(var1 * var9), var3), 0.0F, var2);
         net.badlion.clientcommon.util.aF.glScaled(var7, var9, 1.0, var2);
      }
   }

   private static void c(float var0, aiJ var1) {
      net.badlion.a.d var2 = new net.badlion.a.d(var1.mz().getQuadrant(), var1.mz().getXPercentage(), var1.mz().getYPercentage(), var0 / var1.mz().getWidth());
      var2.setIdentifier(var1.getBoxId());
      net.badlion.a.db.getInstance().getActiveModProfile().removeBox(var1.mz());
      net.badlion.a.db.getInstance().getActiveModProfile().unregisterBox(var1.mz());
      var1.g(var2);
      net.badlion.a.db.getInstance().getActiveModProfile().registerBox(var2);
   }

   public static void aDZ() {
      fe(true);
   }

   public static void fe(boolean var0) {
      net.badlion.clientcommon.util.aF.glPopMatrix(var0);
   }

   public static void a(Ky var0, aiJ var1) {
      a(var0, false, var1);
   }

   public static void a(Ky var0, boolean var1, aiJ var2) {
      KJ.apP = var2.Lk();
      var0.clearCache();
      float var3 = var0.getWidth();
      float var4 = var0.getHeight();
      float var5 = Float.NEGATIVE_INFINITY;
      float var6 = Float.NEGATIVE_INFINITY;
      if (net.badlion.a.db.minecraft.US() != null && (net.badlion.a.db.minecraft.US().afU() || var1 && net.badlion.a.db.minecraft.US().afR())) {
         var5 = (float)((net.badlion.a.db.minecraft.kY() - var2.mz().getActualXPos((float)(var3 * a(var2)))) / a(var2));
         var6 = (float)(((float)net.badlion.a.db.minecraft.UI() - net.badlion.a.db.minecraft.kZ() - var2.mz().getActualYPos((float)(var4 * b(var2)))) / b(var2));
      }

      a((int)var3, (int)var4, var2);
      var0.r(0.0F, 0.0F, var5, var6);
      aDZ();
   }

   public static boolean afy() {
      return net.badlion.a.db.minecraft.US() != null && net.badlion.a.db.minecraft.US().afU();
   }

   public static boolean bfG() {
      return !afy();
   }
}
