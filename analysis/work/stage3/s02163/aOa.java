package net.badlion.a;
import mc.*;

@aNJ
public class aOa {
   public static final aOa DEFAULT = new aOa();
   private float scale = 1.0F;
   private float offsetX = 0.0F;
   private float offsetY = 0.0F;
   private float offsetZ = 0.0F;

   public float getScale() {
      return this.scale;
   }

   public float bpo() {
      return this.offsetX;
   }

   public float bpp() {
      return this.offsetY;
   }

   public float bpq() {
      return this.offsetZ;
   }

   public void setScale(float var1) {
      this.scale = var1;
   }

   public void dN(float var1) {
      this.offsetX = var1;
   }

   public void dO(float var1) {
      this.offsetY = var1;
   }

   public void dP(float var1) {
      this.offsetZ = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof aOa)) {
         return false;
      } else {
         aOa var2 = (aOa)var1;
         if (!var2.G(this)) {
            return false;
         } else if (Float.compare(this.getScale(), var2.getScale()) != 0) {
            return false;
         } else if (Float.compare(this.bpo(), var2.bpo()) != 0) {
            return false;
         } else {
            return Float.compare(this.bpp(), var2.bpp()) != 0 ? false : Float.compare(this.bpq(), var2.bpq()) == 0;
         }
      }
   }

   protected boolean G(Object var1) {
      return var1 instanceof aOa;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + Float.floatToIntBits(this.getScale());
      var2 = var2 * 59 + Float.floatToIntBits(this.bpo());
      var2 = var2 * 59 + Float.floatToIntBits(this.bpp());
      return var2 * 59 + Float.floatToIntBits(this.bpq());
   }

   @Override
   public String toString() {
      return "CosmeticSizingData(scale=" + this.getScale() + ", offsetX=" + this.bpo() + ", offsetY=" + this.bpp() + ", offsetZ=" + this.bpq() + ")";
   }
}
