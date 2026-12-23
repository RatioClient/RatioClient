package net.badlion.a;
import mc.*;

@aNJ
public class aNL {
   private float red;
   private float green;
   private float blue;
   private float alpha;

   public float bqZ() {
      return this.red;
   }

   public float bra() {
      return this.green;
   }

   public float brb() {
      return this.blue;
   }

   public float getAlpha() {
      return this.alpha;
   }

   public void ek(float var1) {
      this.red = var1;
   }

   public void el(float var1) {
      this.green = var1;
   }

   public void em(float var1) {
      this.blue = var1;
   }

   public void setAlpha(float var1) {
      this.alpha = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof aNL)) {
         return false;
      } else {
         aNL var2 = (aNL)var1;
         if (!var2.G(this)) {
            return false;
         } else if (Float.compare(this.bqZ(), var2.bqZ()) != 0) {
            return false;
         } else if (Float.compare(this.bra(), var2.bra()) != 0) {
            return false;
         } else {
            return Float.compare(this.brb(), var2.brb()) != 0 ? false : Float.compare(this.getAlpha(), var2.getAlpha()) == 0;
         }
      }
   }

   protected boolean G(Object var1) {
      return var1 instanceof aNL;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + Float.floatToIntBits(this.bqZ());
      var2 = var2 * 59 + Float.floatToIntBits(this.bra());
      var2 = var2 * 59 + Float.floatToIntBits(this.brb());
      return var2 * 59 + Float.floatToIntBits(this.getAlpha());
   }

   @Override
   public String toString() {
      return "CosmeticColorData(red=" + this.bqZ() + ", green=" + this.bra() + ", blue=" + this.brb() + ", alpha=" + this.getAlpha() + ")";
   }
}
