package net.badlion.a;
import mc.*;

public class avL implements net.badlion.clientcommon.mods.render.keystrokes.animations.f {
   private final long duration;
   private long mu;
   private double ciO;
   private boolean qU;

   public avL(double var1) {
      this.duration = (long)(var1 * 1.0E9);
   }

   @Override
   public void bju() {
      this.ciO = this.bjs();
      this.qU = true;
      this.mu = System.nanoTime();
   }

   @Override
   public void bjv() {
      this.ciO = 1.0 + (1.0F - this.bjs());
      this.qU = false;
      this.mu = System.nanoTime();
   }

   @Override
   public float bjs() {
      float var1 = this.bjt();
      if (var1 > 1.0F) {
         var1 = 2.0F - var1;
      }

      return var1;
   }

   @Override
   public float bjt() {
      long var1 = System.nanoTime() - this.mu;
      double var3 = (double)var1 / this.duration;
      var3 *= 2.0;
      var3 += this.ciO;
      if (var3 > 1.0 && this.qU) {
         return 1.0F;
      } else {
         return var3 > 2.0 ? 2.0F : (float)var3;
      }
   }
}
