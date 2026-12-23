package net.badlion.a;
import mc.*;

public class Kq extends Kj {
   private final boolean aos;
   private final float aot;
   private float aok;

   public Kq(boolean var1, float var2) {
      this.aos = var1;
      this.aot = var2;
   }

   @Override
   public void a(zu<?> var1, Kj var2, zu<?> var3, Kj.a var4) {
      if (this.aos) {
         var2 = var3.Bg();
      } else {
         var2 = var3.Bh();
      }

      if (var2 != null && var2.isInitialized()) {
         float var5 = var2.Ky();
         this.aok = var5 * this.aot;
         if (this.aok > 0.0F) {
            super.a(var1, var2, var3, var4);
         }
      }
   }

   @Override
   public float Ky() {
      return this.aok;
   }

   @Override
   public Kl Kz() {
      return Kl.PARENT;
   }

   public boolean isHorizontal() {
      return this.aos;
   }

   @Override
   public String KA() {
      return (int)(this.aot * 100.0F) + "% Ratio | Horizontal " + this.aos + " | " + (int)this.aok + "px";
   }

   public Kq KL() {
      Kq var1 = new Kq(this.aos, this.aot);
      if (this.initialized) {
         var1.initialized = true;
         var1.aok = this.aok;
      }

      return var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof Kq)) {
         return false;
      } else {
         Kq var2 = (Kq)var1;
         return var2.aos == this.aos && var2.aot == this.aot;
      }
   }
}
