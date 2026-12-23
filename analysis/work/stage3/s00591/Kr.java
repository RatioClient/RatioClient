package net.badlion.a;
import mc.*;

public class Kr extends Kj {
   private final boolean aou;
   private final float aoq;

   public Kr(boolean var1) {
      this(var1, 1.0F);
   }

   public Kr(boolean var1, float var2) {
      this.aou = var1;
      this.aoq = var2;
   }

   @Override
   public float Ky() {
      return (this.aou ? db.minecraft.UH() : db.minecraft.UI()) * this.aoq;
   }

   @Override
   public Kl Kz() {
      return Kl.STANDALONE;
   }

   @Override
   public String KA() {
      return "Screen Length " + (this.aou ? "X " : "Y ") + this.aoq * 100.0F + "%";
   }

   public Kr KM() {
      return new Kr(this.aou, this.aoq);
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof Kr)) {
         return false;
      } else {
         Kr var2 = (Kr)var1;
         return var2.aou == this.aou && var2.aoq == this.aoq;
      }
   }
}
