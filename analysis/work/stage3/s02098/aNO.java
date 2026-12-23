package net.badlion.a;
import mc.*;

@aNJ
public class aNO {
   public static final aNO DEFAULT = new aNO();
   private boolean smooth = false;
   private boolean animated = false;
   private float arrowFireOffset = 0.0F;
   private float arrowOffset = 0.0F;
   private float arrowScale = 1.0F;
   private boolean beam = false;
   private aNL beamColor = new aNL();

   public boolean bHU() {
      return this.smooth;
   }

   public boolean bqT() {
      return this.animated;
   }

   public float bHV() {
      return this.arrowFireOffset;
   }

   public float bHW() {
      return this.arrowOffset;
   }

   public float bHX() {
      return this.arrowScale;
   }

   public boolean bHY() {
      return this.beam;
   }

   public aNL bHZ() {
      return this.beamColor;
   }

   public void hQ(boolean var1) {
      this.smooth = var1;
   }

   public void setAnimated(boolean var1) {
      this.animated = var1;
   }

   public void en(float var1) {
      this.arrowFireOffset = var1;
   }

   public void eo(float var1) {
      this.arrowOffset = var1;
   }

   public void ep(float var1) {
      this.arrowScale = var1;
   }

   public void hR(boolean var1) {
      this.beam = var1;
   }

   public void b(aNL var1) {
      this.beamColor = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof aNO)) {
         return false;
      } else {
         aNO var2 = (aNO)var1;
         if (!var2.G(this)) {
            return false;
         } else if (this.bHU() != var2.bHU()) {
            return false;
         } else if (this.bqT() != var2.bqT()) {
            return false;
         } else if (Float.compare(this.bHV(), var2.bHV()) != 0) {
            return false;
         } else if (Float.compare(this.bHW(), var2.bHW()) != 0) {
            return false;
         } else if (Float.compare(this.bHX(), var2.bHX()) != 0) {
            return false;
         } else if (this.bHY() != var2.bHY()) {
            return false;
         } else {
            aNL var3 = this.bHZ();
            aNL var4 = var2.bHZ();
            return var3 == null ? var4 == null : var3.equals(var4);
         }
      }
   }

   protected boolean G(Object var1) {
      return var1 instanceof aNO;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + (this.bHU() ? 79 : 97);
      var2 = var2 * 59 + (this.bqT() ? 79 : 97);
      var2 = var2 * 59 + Float.floatToIntBits(this.bHV());
      var2 = var2 * 59 + Float.floatToIntBits(this.bHW());
      var2 = var2 * 59 + Float.floatToIntBits(this.bHX());
      var2 = var2 * 59 + (this.bHY() ? 79 : 97);
      aNL var3 = this.bHZ();
      return var2 * 59 + (var3 == null ? 43 : var3.hashCode());
   }

   @Override
   public String toString() {
      return "CosmeticItemData(smooth="
         + this.bHU()
         + ", animated="
         + this.bqT()
         + ", arrowFireOffset="
         + this.bHV()
         + ", arrowOffset="
         + this.bHW()
         + ", arrowScale="
         + this.bHX()
         + ", beam="
         + this.bHY()
         + ", beamColor="
         + this.bHZ()
         + ")";
   }
}
