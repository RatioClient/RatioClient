package net.badlion.a;
import mc.*;

@aBN
@Deprecated
public class gr implements Cloneable {
   private int xBox;
   private int yBox;
   private double xOffset;
   private double yOffset;

   public gr(double var1, double var3) {
      this.xBox = (int)Math.floor(var1);
      this.xOffset = var1 - this.xBox;
      this.yBox = (int)Math.floor(var3);
      this.yOffset = var3 - this.yBox;
   }

   public gr(gr var1) {
      this.xBox = var1.xBox;
      this.yBox = var1.yBox;
      this.xOffset = var1.xOffset;
      this.yOffset = var1.yOffset;
   }

   public gr(int var1, int var2, double var3, double var5) {
      this.xBox = var1;
      this.yBox = var2;
      this.xOffset = var3;
      this.yOffset = var5;
   }

   public double e(double var1) {
      return this.xBox * var1 + var1 * this.xOffset;
   }

   public double f(double var1) {
      return this.yBox * var1 + var1 * this.yOffset;
   }

   public gr mE() {
      return new gr(this);
   }
}
