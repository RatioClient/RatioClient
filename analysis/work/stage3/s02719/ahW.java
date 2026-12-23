package net.badlion.a;
import mc.*;

import org.joml.Vector3f;

public class ahW extends ahU {
   private static final double bgg = 15.0;
   private static final double bgh = 1.5;
   private static final double bgi = 15.0;
   private Vector3f bgj;
   private Vector3f bgk;
   private double bgl = 0.0;
   private long bgm;

   public ahW(ahX var1) {
      super(var1);
   }

   @Override
   protected void aBB() {
      this.bgj = null;
   }

   @Override
   protected void endUpdate() {
      if (this.bgl == 0.0 || System.currentTimeMillis() - this.bgm > 100L) {
         this.bgm = System.currentTimeMillis();
         if (this.bgj != null) {
            this.bgl++;
            if (this.bgl > 15.0) {
               this.bgl = 15.0;
            }
         } else {
            this.bgl -= 15.0;
            if (this.bgl < 0.0) {
               this.bgl = 0.0;
            }
         }
      }

      if (this.bgj == null) {
         if (this.bgl > 0.0) {
            this.f(this.bgk);
         }
      } else {
         this.bgj.normalize(this.bgj);
         this.f(this.bgj);
         this.bgk = this.bgj;
      }
   }

   @Override
   protected void P(float var1, float var2) {
      this.V(var1, var2);
   }

   @Override
   protected void Q(float var1, float var2) {
      this.V(-var1, var2 - 180.0F);
   }

   @Override
   protected void R(float var1, float var2) {
      this.V(0.0F, var2 + 90.0F);
   }

   @Override
   protected void S(float var1, float var2) {
      this.V(0.0F, var2 - 90.0F);
   }

   @Override
   protected void T(float var1, float var2) {
      this.V(-90.0F, 0.0F);
   }

   @Override
   protected void U(float var1, float var2) {
      this.V(90.0F, 0.0F);
   }

   private void V(float var1, float var2) {
      float var3 = (float)(-XG.cos(-var1 * 0.017453292));
      float var4 = (float)XG.sin(-var2 * 0.017453292 - Math.PI);
      float var5 = (float)XG.sin(-var1 * 0.017453292);
      float var6 = (float)XG.cos(-var2 * 0.017453292 - Math.PI);
      Vector3f var7 = new Vector3f(var4 * var3, var5, var6 * var3);
      var7.normalize();
      this.e(var7);
   }

   private void e(Vector3f var1) {
      if (this.bgj == null) {
         this.bgj = var1;
      }

      var1.add(this.bgj, this.bgj);
   }

   private void f(Vector3f var1) {
      if (var1.lengthSquared() != 0.0F) {
         long var2 = System.currentTimeMillis() - this.tL;
         double var4 = Math.min(1.0, var2 / 1000.0);
         double var6 = var4 * this.bgl;
         this.bfX.m(var1.x * var6, var1.y * var6, var1.z * var6);
      }
   }
}
