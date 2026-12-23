package net.badlion.a;
import mc.*;

public class Kp extends Kj {
   private final float aor;
   private float aok;

   public Kp(float var1) {
      this.aor = var1;
   }

   @Override
   public float Ky() {
      return this.aok;
   }

   @Override
   public void a(zu<?> var1, Kj var2, zu<?> var3, Kj.a var4) {
      this.aok = this.aor * this.getScaleFactor();
      super.a(var1, var2, var3, var4);
   }

   @Override
   public Kl Kz() {
      return Kl.STANDALONE;
   }

   @Override
   public String KA() {
      return (int)this.aor + "px";
   }

   public Kp KK() {
      Kp var1 = new Kp(this.aor);
      if (this.initialized) {
         var1.initialized = true;
         var1.aok = this.aok;
      }

      return var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof Kp)) {
         return false;
      } else {
         Kp var2 = (Kp)var1;
         return var2.aor == this.aor;
      }
   }
}
