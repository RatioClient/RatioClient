package net.badlion.a;
import mc.*;

public class Kv implements Kw {
   private final float aox;
   private float aoy = 0.0F;

   public Kv(float var1) {
      this.aox = var1;
   }

   @Override
   public float a(gH<?> var1, float var2, Kj.a var3) {
      zu var4 = var1 instanceof zu ? ((zu)var1).Bd() : null;
      if (var4 == null) {
         this.aoy = this.aox * var2;
      } else {
         float var5 = var3 == Kj.a.WIDTH ? var4.getWidth() : var4.getHeight();
         this.aoy = this.aox * var5;
      }

      return this.aoy;
   }

   @Override
   public String KA() {
      return (int)(this.aox % 100.0F) + "% | " + this.aoy + "px";
   }
}
