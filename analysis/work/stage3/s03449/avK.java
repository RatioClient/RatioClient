package net.badlion.a;
import mc.*;

public class avK implements net.badlion.clientcommon.mods.render.keystrokes.animations.f {
   private final long duration;
   private final long mu;

   public avK(double var1) {
      this.duration = (long)(var1 * 1.0E9);
      this.mu = System.nanoTime();
   }

   @Override
   public float bjs() {
      return XG.v((float)((double)(System.nanoTime() - this.mu) / this.duration), 0.0F, 1.0F);
   }

   @Override
   public float bjt() {
      return this.bjs();
   }

   @Override
   public void bju() {
   }

   @Override
   public void bjv() {
   }

   @Override
   public boolean isDone() {
      return this.bjs() == 1.0F;
   }
}
