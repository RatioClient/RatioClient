package net.badlion.a;
import mc.*;

public abstract class Kx<T extends Kx<T>> implements Ky {
   private Ky apf;

   public Kx() {
      this.apf = null;
   }

   public Kx(Ky var1) {
      this.apf = var1;
   }

   public T a(Ky var1) {
      if (var1 == null) {
         throw new NullPointerException("Component cant be null!");
      } else {
         this.apf = var1;
         return (T)this;
      }
   }

   @Override
   public float getWidth() {
      return this.apf == null ? 0.0F : this.apf.getWidth();
   }

   @Override
   public float getHeight() {
      return this.apf == null ? 0.0F : this.apf.getHeight();
   }

   @Override
   public void r(float var1, float var2, float var3, float var4) {
      if (this.apf != null) {
         this.apf.r(var1, var2, var3, var4);
      }
   }

   @Override
   public void clearCache() {
      if (this.apf != null) {
         this.apf.clearCache();
      }
   }
}
