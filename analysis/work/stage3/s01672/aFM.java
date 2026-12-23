package net.badlion.a;
import mc.*;

public class aFM {
   private double x1;
   private double x2;
   private double y1;
   private double y2;
   private double cyT;
   private double cyU;
   private Xe cyV;
   private float cyW;
   private float cyX;
   private float cyY;
   private float cyZ;
   private int cza;
   private int czb;

   public aFM(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      Xe var13,
      float var14,
      float var15,
      float var16,
      float var17,
      int var18,
      int var19
   ) {
      this.x1 = var1;
      this.x2 = var3;
      this.y1 = var5;
      this.y2 = var7;
      this.cyT = var9;
      this.cyU = var11;
      this.cyV = var13;
      this.bwL();
      this.cyW = var14;
      this.cyX = var16;
      this.cyY = var15;
      this.cyZ = var17;
      this.cza = var18;
      this.czb = var19;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void bwL() {
      double var1 = 0.001 + 1.0E-4 * this.czb;
      switch (this.cyV) {
         case UP:
            this.y1 += var1;
            this.y2 += var1;
            break;
         case DOWN:
            this.y1 -= var1;
            this.y2 -= var1;
            break;
         case NORTH:
            this.cyT -= var1;
            this.cyU -= var1;
            break;
         case EAST:
            this.x1 += var1;
            this.x2 += var1;
            break;
         case SOUTH:
            this.cyT += var1;
            this.cyU += var1;
            break;
         case WEST:
            this.x1 -= var1;
            this.x2 -= var1;
      }
   }

   public void a(Wf var1) {
      boolean var2 = this.cyV.equals(Xe.UP) || this.cyV.equals(Xe.NORTH) || this.cyV.equals(Xe.EAST);
      int var3 = 0;
      this.a(this.a(var1, var3), var3++, var2).endVertex();
      this.a(this.a(var1, var3), var3++, var2).endVertex();
      this.a(this.a(var1, var3), var3++, var2).endVertex();
      this.a(this.a(var1, var3), var3++, var2).endVertex();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private Wf a(Wf var1, int var2) {
      boolean var3 = this.cyV.equals(Xe.UP) || this.cyV.equals(Xe.NORTH) || this.cyV.equals(Xe.EAST);
      if (var2 == 0) {
         return var1.A(this.x1, this.y1, this.cyT);
      } else {
         switch (this.bwM()) {
            case X:
               return var1.A(this.x1, this.a(var2, var3, this.y1, this.y2, false), this.a(var2, var3, this.cyT, this.cyU, true));
            case Y:
               return var1.A(this.a(var2, var3, this.x1, this.x2, true), this.y1, this.a(var2, var3, this.cyT, this.cyU, false));
            case Z:
               return var1.A(this.a(var2, var3, this.x1, this.x2, true), this.a(var2, var3, this.y1, this.y2, false), this.cyT);
            default:
               return var1;
         }
      }
   }

   private double a(int var1, boolean var2, double var3, double var5, boolean var7) {
      if ((!var7 || !var2) && (var7 || var2)) {
         return var1 != 1 && var1 != 2 ? var3 : var5;
      } else {
         return var1 > 1 ? var5 : var3;
      }
   }

   private Xe.a bwM() {
      return this.cyV.getAxis();
   }

   private Wf a(Wf var1, int var2, boolean var3) {
      if (var3) {
         switch (var2 % 4) {
            case 0:
               return var1.b(this.cyW, this.cyY);
            case 1:
               return var1.b(this.cyW, this.cyZ);
            case 2:
               return var1.b(this.cyX, this.cyZ);
            case 3:
               return var1.b(this.cyX, this.cyY);
         }
      } else {
         switch (var2 % 4) {
            case 0:
               return var1.b(this.cyW, this.cyY);
            case 1:
               return var1.b(this.cyX, this.cyY);
            case 2:
               return var1.b(this.cyX, this.cyZ);
            case 3:
               return var1.b(this.cyW, this.cyZ);
         }
      }

      return var1;
   }
}
