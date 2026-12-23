package net.badlion.a;
import mc.*;

public class ahO {
   private ahO() {
   }

   public static class a extends ahK<net.badlion.clientcommon.util.cv<Double, Double, Double>> {
      private final ahO.d bfQ;

      public a(ahL<net.badlion.clientcommon.util.cv<Double, Double, Double>> var1, boolean var2, ahO.d var3) {
         super(var1, var2);
         this.bfQ = var3;
      }

      public a(ahL<net.badlion.clientcommon.util.cv<Double, Double, Double>> var1, boolean var2, double var3, ahO.d var5) {
         super(var1, var2, var3);
         this.bfQ = var5;
      }

      // $VF: Unable to simplify switch on enum
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public double a(net.badlion.clientcommon.util.cv<Double, Double, Double> var1) {
         switch (this.bfQ) {
            case LEFT:
               return (Double)var1.getLeft();
            case MIDDLE:
               return (Double)var1.getMiddle();
            case RIGHT:
               return (Double)var1.getRight();
            default:
               throw new AssertionError(this.bfQ);
         }
      }

      // $VF: Unable to simplify switch on enum
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public net.badlion.clientcommon.util.cv<Double, Double, Double> a(net.badlion.clientcommon.util.cv<Double, Double, Double> var1, double var2) {
         switch (this.bfQ) {
            case LEFT:
               return net.badlion.clientcommon.util.cv.b(var2, (Double)var1.getMiddle(), (Double)var1.getRight());
            case MIDDLE:
               return net.badlion.clientcommon.util.cv.b((Double)var1.getLeft(), var2, (Double)var1.getRight());
            case RIGHT:
               return net.badlion.clientcommon.util.cv.b((Double)var1.getLeft(), (Double)var1.getMiddle(), var2);
            default:
               throw new AssertionError(this.bfQ);
         }
      }
   }

   public static class b extends ahK<net.badlion.clientcommon.util.cv<Float, Float, Float>> {
      private final ahO.d bfQ;

      public b(ahL<net.badlion.clientcommon.util.cv<Float, Float, Float>> var1, boolean var2, ahO.d var3) {
         super(var1, var2);
         this.bfQ = var3;
      }

      public b(ahL<net.badlion.clientcommon.util.cv<Float, Float, Float>> var1, boolean var2, float var3, ahO.d var4) {
         super(var1, var2, var3);
         this.bfQ = var4;
      }

      // $VF: Unable to simplify switch on enum
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public double a(net.badlion.clientcommon.util.cv<Float, Float, Float> var1) {
         switch (ahP.bfP[this.bfQ.ordinal()]) {
            case 1:
               return ((Float)var1.getLeft()).floatValue();
            case 2:
               return ((Float)var1.getMiddle()).floatValue();
            case 3:
               return ((Float)var1.getRight()).floatValue();
            default:
               throw new AssertionError(this.bfQ);
         }
      }

      // $VF: Unable to simplify switch on enum
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public net.badlion.clientcommon.util.cv<Float, Float, Float> a(net.badlion.clientcommon.util.cv<Float, Float, Float> var1, double var2) {
         switch (ahP.bfP[this.bfQ.ordinal()]) {
            case 1:
               return net.badlion.clientcommon.util.cv.b((float)var2, (Float)var1.getMiddle(), (Float)var1.getRight());
            case 2:
               return net.badlion.clientcommon.util.cv.b((Float)var1.getLeft(), (float)var2, (Float)var1.getRight());
            case 3:
               return net.badlion.clientcommon.util.cv.b((Float)var1.getLeft(), (Float)var1.getMiddle(), (float)var2);
            default:
               throw new AssertionError(this.bfQ);
         }
      }
   }

   public static class c extends ahK<Integer> {
      public c(ahL<Integer> var1, boolean var2) {
         super(var1, var2);
      }

      public c(ahL<Integer> var1, boolean var2, int var3) {
         super(var1, var2, var3);
      }

      public double n(Integer var1) {
         return var1.intValue();
      }

      public Integer a(Integer var1, double var2) {
         return (int)Math.round(var2);
      }
   }

   public static enum d {
      LEFT,
      MIDDLE,
      RIGHT;
   }
}
