package net.badlion.a;
import mc.*;

@aNJ
public class aNN {
   public static final aNN DEFAULT = new aNN();
   private int iconWidth = 5;

   public int getIconWidth() {
      return this.iconWidth;
   }

   public void js(int var1) {
      this.iconWidth = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof aNN)) {
         return false;
      } else {
         aNN var2 = (aNN)var1;
         return !var2.G(this) ? false : this.getIconWidth() == var2.getIconWidth();
      }
   }

   protected boolean G(Object var1) {
      return var1 instanceof aNN;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      byte var2 = 1;
      return var2 * 59 + this.getIconWidth();
   }

   @Override
   public String toString() {
      return "CosmeticIconData(iconWidth=" + this.getIconWidth() + ")";
   }
}
