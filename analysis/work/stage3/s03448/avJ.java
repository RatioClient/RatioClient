package net.badlion.a;
import mc.*;

public class avJ implements net.badlion.clientcommon.mods.render.keystrokes.animations.f {
   private final long mu = System.nanoTime();
   private final long duration;

   public avJ(double var1) {
      this.duration = (long)(var1 * 1.0E9);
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
      return XG.v((float)var3, 0.0F, 2.0F);
   }

   @Override
   public void bju() {
   }

   @Override
   public void bjv() {
   }
}
