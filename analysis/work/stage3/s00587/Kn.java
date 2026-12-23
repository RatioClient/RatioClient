package net.badlion.a;
import mc.*;

public class Kn extends Kj {
   private final Kj aon;
   private final Kj aoo;
   private float aop = 0.0F;

   public Kn(Kj var1, Kj var2) {
      this.aon = var1;
      this.aoo = var2;
   }

   @Override
   public void a(zu<?> var1, Kj var2, zu<?> var3, Kj.a var4) {
      if (!this.aon.isInitialized()) {
         this.aon.a(var1, var2, var3, var4);
      }

      if (!this.aoo.isInitialized()) {
         this.aoo.a(var1, var2, var3, var4);
      }
   }

   @Override
   public boolean isInitialized() {
      return this.initialized && this.aon.isInitialized() && this.aoo.isInitialized();
   }

   @Override
   public void invalidate() {
      super.invalidate();
      this.aon.invalidate();
      this.aoo.invalidate();
   }

   @Override
   public float Ky() {
      return this.aop;
   }

   @Override
   public Kl Kz() {
      return Kl.CHILDREN;
   }

   @Override
   public String KA() {
      return (int)this.aop + "px computed, min: " + this.aon.KA() + " max: " + this.aoo.KA();
   }

   public void bp(float var1) {
      this.aop = var1;
      this.initialized = true;
   }

   public Kj KG() {
      return this.aon;
   }

   public Kj KH() {
      return this.aoo;
   }

   public Kn KI() {
      Kn var1 = new Kn(this.aon.KC(), this.aoo.KC());
      if (this.initialized) {
         var1.initialized = true;
         var1.aop = this.aop;
      }

      return var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof Kn)) {
         return false;
      } else {
         Kn var2 = (Kn)var1;
         return var2.aon.equals(this.aon) && var2.aoo.equals(this.aoo);
      }
   }
}
