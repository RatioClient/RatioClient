package net.badlion.a;
import mc.*;

public class Uw {
   public final double minX;
   public final double minY;
   public final double minZ;
   public final double maxX;
   public final double maxY;
   public final double maxZ;

   public Uw(Xk var1) {
      this.minX = var1.getX();
      this.minY = var1.getY();
      this.minZ = var1.getZ();
      this.maxX = var1.getX() + 1.0;
      this.maxY = var1.getY() + 1.0;
      this.maxZ = var1.getZ() + 1.0;
   }

   public Uw(double var1, double var3, double var5, double var7, double var9, double var11) {
      this.minX = Math.min(var1, var7);
      this.minY = Math.min(var3, var9);
      this.minZ = Math.min(var5, var11);
      this.maxX = Math.max(var1, var7);
      this.maxY = Math.max(var3, var9);
      this.maxZ = Math.max(var5, var11);
   }

   public Uw(double var1, double var3, double var5, double var7, double var9, double var11, boolean var13) {
      this.minX = var1;
      this.minY = var3;
      this.minZ = var5;
      this.maxX = var7;
      this.maxY = var9;
      this.maxZ = var11;
   }

   public Uw t(double var1, double var3, double var5) {
      double var7 = this.minX;
      double var9 = this.minY;
      double var11 = this.minZ;
      double var13 = this.maxX;
      double var15 = this.maxY;
      double var17 = this.maxZ;
      if (var1 < 0.0) {
         var7 += var1;
      } else if (var1 > 0.0) {
         var13 += var1;
      }

      if (var3 < 0.0) {
         var9 += var3;
      } else if (var3 > 0.0) {
         var15 += var3;
      }

      if (var5 < 0.0) {
         var11 += var5;
      } else if (var5 > 0.0) {
         var17 += var5;
      }

      return new Uw(var7, var9, var11, var13, var15, var17);
   }

   public Uw u(double var1, double var3, double var5) {
      double var7 = this.minX - var1;
      double var9 = this.minY - var3;
      double var11 = this.minZ - var5;
      double var13 = this.maxX + var1;
      double var15 = this.maxY + var3;
      double var17 = this.maxZ + var5;
      return new Uw(var7, var9, var11, var13, var15, var17);
   }

   public Uw a(Uw var1) {
      double var2 = Math.min(this.minX, var1.minX);
      double var4 = Math.min(this.minY, var1.minY);
      double var6 = Math.min(this.minZ, var1.minZ);
      double var8 = Math.max(this.maxX, var1.maxX);
      double var10 = Math.max(this.maxY, var1.maxY);
      double var12 = Math.max(this.maxZ, var1.maxZ);
      return new Uw(var2, var4, var6, var8, var10, var12);
   }

   public Uw v(double var1, double var3, double var5) {
      return new Uw(this.minX + var1, this.minY + var3, this.minZ + var5, this.maxX + var1, this.maxY + var3, this.maxZ + var5);
   }

   public double a(Uw var1, double var2) {
      if (var1.maxY > this.minY && var1.minY < this.maxY && var1.maxZ > this.minZ && var1.minZ < this.maxZ) {
         if (var2 > 0.0 && var1.maxX <= this.minX) {
            double var6 = this.minX - var1.maxX;
            if (var6 < var2) {
               var2 = var6;
            }
         } else if (var2 < 0.0 && var1.minX >= this.maxX) {
            double var4 = this.maxX - var1.minX;
            if (var4 > var2) {
               var2 = var4;
            }
         }
      }

      return var2;
   }

   public double b(Uw var1, double var2) {
      if (var1.maxX > this.minX && var1.minX < this.maxX && var1.maxZ > this.minZ && var1.minZ < this.maxZ) {
         if (var2 > 0.0 && var1.maxY <= this.minY) {
            double var6 = this.minY - var1.maxY;
            if (var6 < var2) {
               var2 = var6;
            }
         } else if (var2 < 0.0 && var1.minY >= this.maxY) {
            double var4 = this.maxY - var1.minY;
            if (var4 > var2) {
               var2 = var4;
            }
         }
      }

      return var2;
   }

   public double c(Uw var1, double var2) {
      if (var1.maxX > this.minX && var1.minX < this.maxX && var1.maxY > this.minY && var1.minY < this.maxY) {
         if (var2 > 0.0 && var1.maxZ <= this.minZ) {
            double var6 = this.minZ - var1.maxZ;
            if (var6 < var2) {
               var2 = var6;
            }
         } else if (var2 < 0.0 && var1.minZ >= this.maxZ) {
            double var4 = this.maxZ - var1.minZ;
            if (var4 > var2) {
               var2 = var4;
            }
         }
      }

      return var2;
   }

   public boolean b(Uw var1) {
      return var1.maxX > this.minX && var1.minX < this.maxX && var1.maxY > this.minY && var1.minY < this.maxY && var1.maxZ > this.minZ && var1.minZ < this.maxZ;
   }

   public double Wm() {
      double var1 = this.maxX - this.minX;
      double var3 = this.maxY - this.minY;
      double var5 = this.maxZ - this.minZ;
      return (var1 + var3 + var5) / 3.0;
   }

   public Uw w(double var1, double var3, double var5) {
      double var7 = this.minX + var1;
      double var9 = this.minY + var3;
      double var11 = this.minZ + var5;
      double var13 = this.maxX - var1;
      double var15 = this.maxY - var3;
      double var17 = this.maxZ - var5;
      return new Uw(var7, var9, var11, var13, var15, var17);
   }

   @Override
   public String toString() {
      return "box[" + this.minX + ", " + this.minY + ", " + this.minZ + " -> " + this.maxX + ", " + this.maxY + ", " + this.maxZ + "]";
   }
}
