package net.badlion.a;
import mc.*;

final class apb {
   private static final double bES = 2.5;
   private double x = Double.NaN;
   private double y = Double.NaN;
   private double z = Double.NaN;
   private double byE = Double.NaN;
   private double byF = Double.NaN;
   private double byG = Double.NaN;

   public apb() {
   }

   public boolean i(double var1, double var3, double var5, double var7) {
      double var9 = 0.0;
      var9 = Math.max(var9, Math.abs(this.x - this.byE));
      var9 = Math.max(var9, Math.abs(this.y - this.byF));
      var9 = Math.max(var9, Math.abs(this.z - this.byG));
      var9 += var7;
      var9 *= 2.5;
      return this.x - var9 <= var1 && var1 <= this.x + var9 && this.y - var9 <= var3 && var3 <= this.y + var9 && this.z - var9 <= var5 && var5 <= this.z + var9;
   }

   public void S(double var1, double var3, double var5) {
      this.byE = this.x;
      this.byF = this.y;
      this.byG = this.z;
      this.x = var1;
      this.y = var3;
      this.z = var5;
   }
}
