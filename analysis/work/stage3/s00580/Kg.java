package net.badlion.a;
import mc.*;

public class Kg extends Kj {
   private final float aiO;
   private float aok;
   private float aol = -1.0F;

   public Kg() {
      this(0.0F);
   }

   public Kg(float var1) {
      this.aiO = var1;
   }

   @Override
   public float Ky() {
      return this.initialized && this.aok >= 0.0F ? this.aol : this.aok;
   }

   public void bo(float var1) {
      if (var1 > 0.0F) {
         this.aol = var1;
         this.initialized = true;
      }
   }

   @Override
   public void a(zu<?> var1, Kj var2, zu<?> var3, Kj.a var4) {
      this.aok = this.aiO * this.getScaleFactor();
   }

   @Override
   public Kl Kz() {
      return Kl.FLEX;
   }

   @Override
   public String KA() {
      return this.initialized ? "Auto (computed: " + this.Ky() + ")" : "Auto: Not Initialized";
   }

   public Kg KB() {
      Kg var1 = new Kg(this.aiO);
      if (this.initialized) {
         var1.initialized = true;
         var1.aok = this.aok;
      }

      return var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof Kg)) {
         return false;
      } else {
         Kg var2 = (Kg)var1;
         return var2.aiO == this.aiO;
      }
   }
}
