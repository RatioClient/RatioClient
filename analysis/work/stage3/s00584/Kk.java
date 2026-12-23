package net.badlion.a;
import mc.*;

public class Kk extends Kj {
   private float aok;

   @Override
   public void a(zu<?> var1, Kj var2, zu<?> var3, Kj.a var4) {
      this.aok = var3.getHeight();
      super.a(var1, var2, var3, var4);
   }

   @Override
   public float Ky() {
      return this.aok;
   }

   @Override
   public Kl Kz() {
      return Kl.CHILDREN;
   }

   @Override
   public String KA() {
      return "Based on Height | " + this.aok + "px";
   }

   @Override
   public Kj KC() {
      Kk var1 = new Kk();
      if (this.initialized) {
         var1.initialized = true;
         var1.aok = this.aok;
      }

      return var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 instanceof Kk) {
         Kk var2 = (Kk)var1;
         return var2.aok == this.aok;
      } else {
         return false;
      }
   }
}
