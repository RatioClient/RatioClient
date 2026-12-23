package net.badlion.a;
import mc.*;

public class Ki extends Kj {
   private final float size;

   public Ki(float var1) {
      this.size = var1 * this.getScaleFactor();
   }

   @Override
   public float Ky() {
      return this.size;
   }

   @Override
   public Kl Kz() {
      return Kl.STANDALONE;
   }

   @Override
   public String KA() {
      return (int)this.size + "px Fixed";
   }

   public Ki KD() {
      return new Ki(this.size);
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof Ki)) {
         return false;
      } else {
         Ki var2 = (Ki)var1;
         return var2.size == this.size;
      }
   }
}
