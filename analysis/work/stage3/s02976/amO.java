package net.badlion.a;
import mc.*;

import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class amO extends aiP {
   private final Set<amN> byU = Sets.newConcurrentHashSet();
   private List<amP> byV = new ArrayList<>();
   private List<amP> byW = new ArrayList<>();

   @aiK(
      aDT = 20
   )
   private void aNk() {
      this.byV = this.byW;
      this.byW = new ArrayList<>();
      this.byU.clear();
      this.aj(this.byV);
   }

   public void a(amP var1) {
      this.byW.add(var1);
   }

   public void db(float var1) {
      ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (asw.isOnSkyblock() && var2.healingCircleOverlay.isTrue()) {
         for (amN var4 : this.byU) {
            int var5 = var2.healingCircleOverlayColor.brc();
            if (var2.healingCircleOverlayColor.bqU() == aCN.a.CHROMA) {
               var5 = net.badlion.clientcommon.util.W.getChromaColor(var2.healingCircleOverlayColor.brd(), 0, 0);
            }

            net.badlion.clientcommon.util.W.bindHexColorRGBA(var5);
            net.badlion.clientcommon.util.ci.a(var4.getX(), 0.0, var4.getY(), (float)var4.aOu(), 255.0F, var1);
            net.badlion.clientcommon.util.W.aeq();
         }
      }
   }

   private void aj(List<amP> var1) {
      int var2 = 0;

      while (var1.size() >= 20) {
         amO.b var3 = this.ak(var1);

         for (int var4 = 0; var4 < 19; var4++) {
            amO.b var5 = this.ak(var1);
            if (var5 != null && (var3 == null || var3.byX < var5.byX)) {
               var3 = var5;
            }
         }

         if (var3 == null) {
            var2++;
         } else {
            var2 = 0;
            amO.a var7 = var3.byY;

            for (int var6 : var3.byZ) {
               net.badlion.clientcommon.util.be.d(var1, var6);
            }

            this.byU.add(new amN(var7.x, var7.y, var7.r));
         }

         if (var2 >= 50) {
            return;
         }
      }
   }

   private amO.b ak(List<amP> var1) {
      amP var2 = (amP)var1.get((int)(var1.size() * Math.random()));
      amP var3 = (amP)var1.get((int)(var1.size() * Math.random()));
      amP var4 = (amP)var1.get((int)(var1.size() * Math.random()));
      if (var2 != var3 && var2 != var4 && var3 != var4) {
         amO.a var5 = amO.a.a(var2.aOv(), var3.aOv(), var4.aOv());
         if (var5 != null && !Double.isNaN(var5.r) && !(var5.r > 50.0) && !(var5.r < 3.0)) {
            ArrayList var6 = new ArrayList();
            int var7 = 0;
            double var8 = 0.0;

            for (amP var11 : var1) {
               double var12 = var5.a(var11.aOv());
               double var14 = Math.abs(var12 - var5.r);
               if (var14 < 1.0) {
                  var6.add(var7);
                  var8 += 1.0 - var14;
               }

               var7++;
            }

            if (var6.size() >= 20) {
               Collections.reverse(var6);
               return new amO.b(var8, var5, var6);
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static class a {
      public double x;
      public double y;
      public double r;

      public a(double var1, double var3, double var5) {
         this.x = var1;
         this.y = var3;
         this.r = var5;
      }

      public static amO.a a(java.awt.geom.Point2D.Double var0, java.awt.geom.Point2D.Double var1, java.awt.geom.Point2D.Double var2) {
         double var3 = var0.getX();
         double var5 = var0.getY();
         double var7 = var1.getX();
         double var9 = var1.getY();
         double var11 = var2.getX();
         double var13 = var2.getY();
         double var15 = var3 - var7;
         double var17 = var5 - var9;
         double var19 = var3 - var11;
         double var21 = var5 - var13;
         double var23 = (var15 * (var3 + var7) + var17 * (var5 + var9)) / 2.0;
         double var25 = (var19 * (var3 + var11) + var21 * (var5 + var13)) / 2.0;
         double var27 = var15 * var21 - var17 * var19;
         if (var27 == 0.0) {
            return null;
         } else {
            double var29 = (var21 * var23 - var17 * var25) / var27;
            double var31 = (var15 * var25 - var19 * var23) / var27;
            double var33 = Math.sqrt(Math.pow(var3 - var29, 2.0) + Math.pow(var5 - var31, 2.0));
            return new amO.a(var29, var31, var33);
         }
      }

      public double a(java.awt.geom.Point2D.Double var1) {
         return var1.distance(this.x, this.y);
      }
   }

   private static class b {
      public double byX;
      public amO.a byY;
      public ArrayList<Integer> byZ;

      public b(double var1, amO.a var3, ArrayList<Integer> var4) {
         this.byX = var1;
         this.byY = var3;
         this.byZ = var4;
      }
   }
}
