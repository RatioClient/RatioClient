package net.badlion.a;
import mc.*;

public abstract class Kz implements Ky {
   protected Ky apg;

   public Kz() {
   }

   public Kz(Ky var1) {
      this.apg = var1;
   }

   @Override
   public void clearCache() {
      if (this.apg != null) {
         this.apg.clearCache();
      }
   }

   @Override
   public float getWidth() {
      return this.apg == null ? 0.0F : this.apg.getWidth();
   }

   @Override
   public float getHeight() {
      return this.apg == null ? 0.0F : this.apg.getHeight();
   }

   @Override
   public void r(float var1, float var2, float var3, float var4) {
      if (this.apg != null) {
         this.apg.r(var1, var2, var3, var4);
      }
   }
}
