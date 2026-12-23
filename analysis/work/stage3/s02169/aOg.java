package net.badlion.a;
import mc.*;

import org.joml.Vector3f;

@aNJ
public class aOg {
   public static aOg DEFAULT = new aOg();
   private double armScale = 0.125;
   private double backScale = 0.125;
   private aOf firstPerson = new aOf();
   private aOf thirdPerson = new aOf(new Vector3f(-1.0F, -1.0F, -0.95F));
   private float rotationDegreesOffset = 10.0F;
   private float translationDegreesOffset = -0.05F;
   private boolean inverted = false;
   private boolean flush = false;

   public double bIK() {
      return this.armScale;
   }

   public double bIL() {
      return this.backScale;
   }

   public aOf bIM() {
      return this.firstPerson;
   }

   public aOf bIN() {
      return this.thirdPerson;
   }

   public float bIO() {
      return this.rotationDegreesOffset;
   }

   public float bIP() {
      return this.translationDegreesOffset;
   }

   public boolean bIQ() {
      return this.inverted;
   }

   public boolean bIR() {
      return this.flush;
   }

   public void aA(double var1) {
      this.armScale = var1;
   }

   public void aB(double var1) {
      this.backScale = var1;
   }

   public void a(aOf var1) {
      this.firstPerson = var1;
   }

   public void b(aOf var1) {
      this.thirdPerson = var1;
   }

   public void ey(float var1) {
      this.rotationDegreesOffset = var1;
   }

   public void ez(float var1) {
      this.translationDegreesOffset = var1;
   }

   public void setInverted(boolean var1) {
      this.inverted = var1;
   }

   public void ic(boolean var1) {
      this.flush = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof aOg)) {
         return false;
      } else {
         aOg var2 = (aOg)var1;
         if (!var2.G(this)) {
            return false;
         } else if (Double.compare(this.bIK(), var2.bIK()) != 0) {
            return false;
         } else if (Double.compare(this.bIL(), var2.bIL()) != 0) {
            return false;
         } else if (Float.compare(this.bIO(), var2.bIO()) != 0) {
            return false;
         } else if (Float.compare(this.bIP(), var2.bIP()) != 0) {
            return false;
         } else if (this.bIQ() != var2.bIQ()) {
            return false;
         } else if (this.bIR() != var2.bIR()) {
            return false;
         } else {
            aOf var3 = this.bIM();
            aOf var4 = var2.bIM();
            if (var3 == null ? var4 == null : var3.equals(var4)) {
               aOf var5 = this.bIN();
               aOf var6 = var2.bIN();
               return var5 == null ? var6 == null : var5.equals(var6);
            } else {
               return false;
            }
         }
      }
   }

   protected boolean G(Object var1) {
      return var1 instanceof aOg;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      long var3 = Double.doubleToLongBits(this.bIK());
      var2 = var2 * 59 + (int)(var3 >>> 32 ^ var3);
      long var5 = Double.doubleToLongBits(this.bIL());
      var2 = var2 * 59 + (int)(var5 >>> 32 ^ var5);
      var2 = var2 * 59 + Float.floatToIntBits(this.bIO());
      var2 = var2 * 59 + Float.floatToIntBits(this.bIP());
      var2 = var2 * 59 + (this.bIQ() ? 79 : 97);
      var2 = var2 * 59 + (this.bIR() ? 79 : 97);
      aOf var7 = this.bIM();
      var2 = var2 * 59 + (var7 == null ? 43 : var7.hashCode());
      aOf var8 = this.bIN();
      return var2 * 59 + (var8 == null ? 43 : var8.hashCode());
   }

   @Override
   public String toString() {
      return "ShieldModelData(armScale="
         + this.bIK()
         + ", backScale="
         + this.bIL()
         + ", firstPerson="
         + this.bIM()
         + ", thirdPerson="
         + this.bIN()
         + ", rotationDegreesOffset="
         + this.bIO()
         + ", translationDegreesOffset="
         + this.bIP()
         + ", inverted="
         + this.bIQ()
         + ", flush="
         + this.bIR()
         + ")";
   }
}
