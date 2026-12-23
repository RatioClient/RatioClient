package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class aod extends aiP {
   private static final aCN bDh = new aCN(1727987712);
   private final List<aod.a> bDi = new ArrayList<>();

   @aiG
   public void c(fY var1) {
      float var2 = db.minecraft.UR().ake();

      for (aod.a var4 : this.bDi) {
         var4.cM(var2);
      }
   }

   @aiG
   private void b(ft var1) {
      if (asw.isInTheRift()) {
         ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         if (!var2.riftOrbHelper.isFalse()) {
            if (var1.lq().XT() && var1.lq().Yd() < 0.2 && var1.lq().Yd() > 0.0F) {
               for (aod.a var4 : this.bDi) {
                  if (var4.O(var1.lk(), var1.ll(), var1.lm())) {
                     return;
                  }
               }

               if (var1.lq().Yc() > 0.8 && var1.lq().Ye() > 0.8) {
                  this.bDi.add(new aod.a(var1.lk(), var1.ll(), var1.lm()));
               }
            }
         }
      }
   }

   @aiG
   public void e(fT var1) {
      if (!asw.isInTheRift()) {
         this.bDi.clear();
      } else {
         Iterator var2 = this.bDi.iterator();

         while (var2.hasNext()) {
            if (((aod.a)var2.next()).isDead()) {
               var2.remove();
            }
         }
      }
   }

   private static class a {
      private static final double bDj = 1.3;
      private static final int bDk = 100;
      private final Vector3dc[] bDl = new Vector3dc[100];
      private double x;
      private double y;
      private double z;
      private long bDm;
      private int bDn = 0;
      private int bDo = 0;

      public a(double var1, double var3, double var5) {
         this.x = var1;
         this.y = var3;
         this.z = var5;
         this.O(var1, var3, var5);
      }

      public boolean O(double var1, double var3, double var5) {
         if (Math.pow(this.x - var1, 2.0) + Math.pow(this.y - var3, 2.0) + Math.pow(this.z - var5, 2.0) < 6.960000000000001) {
            this.bDm = System.currentTimeMillis();
            this.bDn = (this.bDn + 1) % 99;
            if (this.bDo < 100) {
               this.bDo++;
            }

            this.bDl[this.bDn] = new Vector3d(var1, var3, var5);
            this.aQW();
            return true;
         } else {
            return false;
         }
      }

      private void aQW() {
         if (this.bDo < 4) {
            Vector3dc var6 = this.bDl[this.bDn];
            this.x = var6.get(0);
            this.y = var6.get(1);
            this.z = var6.get(2);
         } else {
            Vector3dc var1 = this.bDl[(this.bDn - (this.bDo - 1) + 100) % 99];
            Vector3dc var2 = this.bDl[(this.bDn - this.bDo / 3 + 100) % 99];
            Vector3dc var3 = this.bDl[(this.bDn - this.bDo * 2 / 3 + 100) % 99];
            Vector3dc var4 = this.bDl[this.bDn];
            if (!(var1.distanceSquared(var4) < 0.010000000000000002)) {
               Vector3dc var5 = a(var1, var2, var4, var3);
               if (!Double.isNaN(var5.get(0))) {
                  this.x = var5.get(0);
                  this.y = var5.get(1);
                  this.z = var5.get(2);
               }
            }
         }
      }

      private void cM(float var1) {
         if (this.bDo >= 5) {
            net.badlion.clientcommon.util.ci.a(this.x, this.y, this.z, 0.65F, aod.bDh, true, var1);
         }
      }

      public boolean isDead() {
         return System.currentTimeMillis() - this.bDm > 500L;
      }

      private static Vector3dc a(Vector3dc var0, Vector3dc var1, Vector3dc var2, Vector3dc var3) {
         Vector3d var4 = var1.sub(var0, new Vector3d());
         Vector3d var5 = var2.sub(var0, new Vector3d());
         Vector3d var6 = var4.cross(var5, new Vector3d());
         double var7 = var6.dot(var6);
         Vector3d var9 = var5.mul(var4.dot(var4), new Vector3d())
            .sub(var4.mul(var5.dot(var5), new Vector3d()))
            .cross(var6, new Vector3d())
            .div(2.0)
            .div(var7)
            .add(var0);
         Vector3d var10 = var9.sub(var0, new Vector3d());
         double var11 = Math.sqrt((Math.pow(1.3, 2.0) - var10.dot(var10)) / var7);
         double var13 = -var11;
         Vector3d var15 = var6.mul(var11, new Vector3d()).add(var9);
         Vector3d var16 = var6.mul(var13, new Vector3d()).add(var9);
         double var17 = var3.distance(var15);
         double var19 = var3.distance(var16);
         return Math.abs(var17 - 1.3) < Math.abs(var19 - 1.3) ? var15 : var16;
      }
   }
}
