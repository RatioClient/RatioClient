package net.badlion.a;
import mc.*;

@aNJ
public class aNR {
   public static final aNR DEFAULT = new aNR();
   private float sneakOffset = 1.5F;
   private float sneakZOffset = -1.0F;
   private float armorOffset = 0.5F;
   private float xOffset = 0.0F;
   private float yOffset = 0.0F;
   private float zOffset = 0.0F;
   private float flapBase = -40.0F;
   private boolean wingTranslate = true;

   public void eq(float var1) {
      this.sneakOffset = var1;
   }

   public void er(float var1) {
      this.sneakZOffset = var1;
   }

   public void es(float var1) {
      this.armorOffset = var1;
   }

   public void et(float var1) {
      this.xOffset = var1;
   }

   public void eu(float var1) {
      this.yOffset = var1;
   }

   public void ev(float var1) {
      this.zOffset = var1;
   }

   public void ew(float var1) {
      this.flapBase = var1;
   }

   public void hV(boolean var1) {
      this.wingTranslate = var1;
   }

   public float bIf() {
      return this.sneakOffset;
   }

   public float bIg() {
      return this.sneakZOffset;
   }

   public float bIh() {
      return this.armorOffset;
   }

   public float bIi() {
      return this.xOffset;
   }

   public float bIj() {
      return this.yOffset;
   }

   public float bIk() {
      return this.zOffset;
   }

   public float bIl() {
      return this.flapBase;
   }

   public boolean bIm() {
      return this.wingTranslate;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof aNR)) {
         return false;
      } else {
         aNR var2 = (aNR)var1;
         if (!var2.G(this)) {
            return false;
         } else if (Float.compare(this.bIf(), var2.bIf()) != 0) {
            return false;
         } else if (Float.compare(this.bIg(), var2.bIg()) != 0) {
            return false;
         } else if (Float.compare(this.bIh(), var2.bIh()) != 0) {
            return false;
         } else if (Float.compare(this.bIi(), var2.bIi()) != 0) {
            return false;
         } else if (Float.compare(this.bIj(), var2.bIj()) != 0) {
            return false;
         } else if (Float.compare(this.bIk(), var2.bIk()) != 0) {
            return false;
         } else {
            return Float.compare(this.bIl(), var2.bIl()) != 0 ? false : this.bIm() == var2.bIm();
         }
      }
   }

   protected boolean G(Object var1) {
      return var1 instanceof aNR;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + Float.floatToIntBits(this.bIf());
      var2 = var2 * 59 + Float.floatToIntBits(this.bIg());
      var2 = var2 * 59 + Float.floatToIntBits(this.bIh());
      var2 = var2 * 59 + Float.floatToIntBits(this.bIi());
      var2 = var2 * 59 + Float.floatToIntBits(this.bIj());
      var2 = var2 * 59 + Float.floatToIntBits(this.bIk());
      var2 = var2 * 59 + Float.floatToIntBits(this.bIl());
      return var2 * 59 + (this.bIm() ? 79 : 97);
   }

   @Override
   public String toString() {
      return "CosmeticWingData(sneakOffset="
         + this.bIf()
         + ", sneakZOffset="
         + this.bIg()
         + ", armorOffset="
         + this.bIh()
         + ", xOffset="
         + this.bIi()
         + ", yOffset="
         + this.bIj()
         + ", zOffset="
         + this.bIk()
         + ", flapBase="
         + this.bIl()
         + ", wingTranslate="
         + this.bIm()
         + ")";
   }
}
