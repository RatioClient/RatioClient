package net.badlion.a;
import mc.*;

@aNJ
public class aOi {
   private final int red;
   private final int green;
   private final int blue;

   public aOi(int var1, int var2, int var3) {
      this.red = var1;
      this.green = var2;
      this.blue = var3;
   }

   public int getRed() {
      return this.red;
   }

   public int getGreen() {
      return this.green;
   }

   public int getBlue() {
      return this.blue;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof aOi)) {
         return false;
      } else {
         aOi var2 = (aOi)var1;
         if (!var2.G(this)) {
            return false;
         } else if (this.getRed() != var2.getRed()) {
            return false;
         } else {
            return this.getGreen() != var2.getGreen() ? false : this.getBlue() == var2.getBlue();
         }
      }
   }

   protected boolean G(Object var1) {
      return var1 instanceof aOi;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + this.getRed();
      var2 = var2 * 59 + this.getGreen();
      return var2 * 59 + this.getBlue();
   }

   @Override
   public String toString() {
      return "ParticleColor(red=" + this.getRed() + ", green=" + this.getGreen() + ", blue=" + this.getBlue() + ")";
   }
}
