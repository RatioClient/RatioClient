package net.badlion.a;
import mc.*;

public class Km extends Kj {
   private float aok = Float.MAX_VALUE;
   private final float aom;

   public Km(float var1) {
      this.aom = var1;
   }

   public float KE() {
      return this.aom;
   }

   public void bo(float var1) {
      this.aok = var1;
      this.initialized = true;
   }

   @Override
   public void a(zu<?> var1, Kj var2, zu<?> var3, Kj.a var4) {
   }

   @Override
   public float Ky() {
      return this.aok;
   }

   @Override
   public Kl Kz() {
      return Kl.SPECIAL;
   }

   @Override
   public String KA() {
      return this.aom + "msl";
   }

   public Km KF() {
      return new Km(this.aom);
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof Km)) {
         return false;
      } else {
         Km var2 = (Km)var1;
         return var2.aom == this.aom;
      }
   }
}
