package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public abstract class ahA extends aht {
   private final int bfH;
   private Map<ahL<?>, List<ahD>> bfE = new HashMap<>();
   private Map<ahN, ahA.b> bfI = new HashMap<>();

   protected ahA(int var1) {
      this.bfH = var1;
   }

   @Override
   protected Map<ahN, ahx> o(Map<ahN, ahx> var1) {
      this.bfE.clear();

      for (ahG var3 : this.Df()) {
         for (ahL var5 : this.aBn()) {
            if (var3.aBb().d(var5).isPresent()) {
               this.a(this.bfE, var5, var3.aBb());
            }

            if (var3.aBc().d(var5).isPresent()) {
               this.a(this.bfE, var5, var3.aBc());
            }
         }
      }

      this.bfI.clear();
      HashMap var6 = new HashMap(var1);

      for (Entry var8 : this.bfE.entrySet()) {
         this.a((ahL)var8.getKey(), (List<ahD>)var8.getValue(), var6);
      }

      return var6;
   }

   private <U> void a(ahL<U> var1, List<ahD> var2, Map<ahN, ahx> var3) {
      for (ahN var5 : var1.aAx()) {
         if (var5.aBw()) {
            double[] var6 = new double[var2.size()];
            double[] var7 = new double[var2.size()];
            int var8 = 0;

            for (ahD var10 : var2) {
               var6[var8] = var10.getTime();
               var7[var8++] = var5.E(var10.d(var1).get());
            }

            ahA.b var19 = this.a(var5, var6, var7, (ahx)var3.get(var5));
            double var20 = var6[var6.length - 1];
            ahA.a var12 = var19.bfK[var19.bfK.length - 1];
            double var13 = var12.E(var20) + var19.yOffset;
            ahA.a var21;
            double var15 = (var21 = var12.aBt()).E(var20);
            double var17 = var21.aBt().E(var20);
            var3.put(var5, new ahx(var13, var15, var17));
            this.bfI.put(var5, var19);
         }
      }
   }

   private void a(Map<ahL<?>, List<ahD>> var1, ahL var2, ahD var3) {
      Object var4 = (List)var1.get(var2);
      if (var4 == null) {
         var1.put(var2, var4 = new ArrayList());
      }

      if (!var4.contains(var3)) {
         var4.add(var3);
      }
   }

   protected <U> ahA.b a(ahN<U> var1, double[] var2, double[] var3, ahx var4) {
      int var5 = this.bfH + 1;
      int var6 = var2.length - 1;
      if (var6 == 0) {
         return new ahA.b(0.0, new ahA.a[]{new ahA.a(new double[]{var3[0]})}, null);
      } else {
         for (int var7 = 0; var7 < var2.length; var7++) {
            var2[var7] /= 1000.0;
         }

         double var21;
         if (Double.isNaN(var1.aBx())) {
            double var9 = 0.0;

            for (double var14 : var3) {
               var9 += var14;
            }

            var21 = var9 / var3.length;

            for (int var24 = 0; var24 < var3.length; var24++) {
               var3[var24] -= var21;
            }

            if (var4 != null) {
               var4 = new ahx(var4.getValue() - var21, var4.aBr(), var4.aBs());
            }
         } else {
            double var22 = var1.aBx();
            double var25 = var22 / 2.0;
            double var28 = var4 != null ? var4.getValue() : var3[0];
            int var15 = (int)Math.floor(var28 / var22);
            double var16 = this.e(var28, var22);

            for (int var18 = 1; var18 < var3.length; var18++) {
               double var19 = this.e(var3[var18], var22);
               if (Math.abs(var19 - var16) > var25) {
                  if (var16 < var25) {
                     var15--;
                  } else {
                     var15++;
                  }
               }

               var3[var18] = var19 + var15 * var22;
               var16 = var19;
            }

            var21 = 0.0;
         }

         double[][] var23 = new double[var6 * var5][var6 * var5 + 1];
         this.a(var23, var2, var3, var6, var4);
         a(var23);
         ahA.a[] var10 = new ahA.a[var6];

         for (int var26 = 0; var26 < var6; var26++) {
            double[] var27 = new double[this.bfH + 1];

            for (int var29 = 0; var29 <= this.bfH; var29++) {
               var27[var29] = var23[var26 * var5 + var29][var6 * var5];
            }

            var10[var26] = new ahA.a(var27);
         }

         return new ahA.b(var21, var10, null);
      }
   }

   private double e(double var1, double var3) {
      double var5 = Math.floor(var1 / var3);
      return var1 - var5 * var3;
   }

   protected abstract void a(double[][] var1, double[] var2, double[] var3, int var4, ahx var5);

   protected static void a(double[][] var0) {
      for (int var1 = 0; var1 < var0.length; var1++) {
         if (var0[var1][var1] == 0.0) {
            for (int var2 = var1 + 1; var2 < var0.length; var2++) {
               if (var0[var2][var1] != 0.0) {
                  double[] var3 = var0[var2];
                  var0[var2] = var0[var1];
                  var0[var1] = var3;
                  break;
               }
            }
         }

         double var7 = var0[var1][var1];
         if (var7 != 1.0) {
            var0[var1][var1] = 1.0;

            for (int var4 = var1 + 1; var4 < var0[var1].length; var4++) {
               var0[var1][var4] = var0[var1][var4] / var7;
            }
         }

         for (int var11 = var1 + 1; var11 < var0.length; var11++) {
            var7 = var0[var11][var1];
            if (var7 != 0.0) {
               var0[var11][var1] = 0.0;

               for (int var5 = var1 + 1; var5 < var0[var11].length; var5++) {
                  var0[var11][var5] = var0[var11][var5] - var0[var1][var5] * var7;
               }
            }
         }
      }

      for (int var6 = var0.length - 1; var6 >= 0; var6--) {
         for (int var9 = var6 - 1; var9 >= 0; var9--) {
            if (var0[var9][var6] != 0.0) {
               int var10 = var0[var9].length - 1;
               var0[var9][var10] = var0[var9][var10] - var0[var9][var6] / var0[var6][var6] * var0[var6][var10];
               var0[var9][var6] = 0.0;
            }
         }
      }
   }

   @Override
   public <T> aim<T> a(ahL<T> var1, long var2) {
      List var4 = this.bfE.get(var1);
      if (var4 == null) {
         return aim.aCm();
      } else {
         ahD var5 = null;
         ahD var6 = null;
         int var7 = 0;

         for (ahD var9 : var4) {
            if (var9.getTime() == var2) {
               return var9.d(var1);
            }

            if (var9.getTime() < var2) {
               var5 = var9;
            } else if (var9.getTime() > var2) {
               var6 = var9;
               var7--;
               break;
            }

            var7++;
         }

         if (var5 != null && var6 != null) {
            if (this.b(var5, var6)) {
               return var5.d(var1);
            } else {
               Object var13 = var5.d(var1).get();

               for (ahN var10 : var1.aAx()) {
                  if (var10.aBw()) {
                     double var11 = this.bfI.get(var10).d(var2, var7);
                     if (!Double.isNaN(var10.aBx())) {
                        var11 = this.e(var11, var10.aBx());
                     }

                     var13 = var10.a(var13, var11);
                  }
               }

               return aim.F((T)var13);
            }
         } else {
            return aim.aCm();
         }
      }
   }

   public static class a {
      public final double[] bfJ;

      public a(double[] var1) {
         this.bfJ = var1;
      }

      public double E(double var1) {
         double var3 = 0.0;

         for (double var8 : this.bfJ) {
            var3 = var3 * var1 + var8;
         }

         return var3;
      }

      public ahA.a aBt() {
         if (this.bfJ.length == 0) {
            return this;
         } else {
            ahA.a var1 = new ahA.a(new double[this.bfJ.length - 1]);

            for (int var2 = 0; var2 < this.bfJ.length - 1; var2++) {
               var1.bfJ[var2] = this.bfJ[var2] * (this.bfJ.length - 1 - var2);
            }

            return var1;
         }
      }
   }

   private static class b {
      private final double yOffset;
      private final ahA.a[] bfK;

      private b(double var1, ahA.a[] var3) {
         this.yOffset = var1;
         this.bfK = var3;
      }

      public double d(double var1, int var3) {
         return this.bfK[var3].E(var1 / 1000.0) + this.yOffset;
      }
   }
}
