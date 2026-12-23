package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ahv extends aht {
   private static final Logger LOGGER = LogManager.getLogger(net.badlion.a.ahv.class);
   private final double bfC;
   private Map<ahN<?>, ahA.a[]> bfD = new HashMap<>();
   private Map<ahL<?>, List<ahD>> bfE = new HashMap<>();

   public ahv(double var1) {
      this.bfC = var1;
   }

   public double aBo() {
      return this.bfC;
   }

   private void a(ahL var1, ahD var2) {
      Object var3 = this.bfE.get(var1);
      if (var3 == null) {
         this.bfE.put(var1, (List<ahD>)(var3 = new ArrayList()));
      }

      if (!var3.contains(var2)) {
         var3.add(var2);
      }
   }

   @Override
   protected Map<ahN, ahx> o(Map<ahN, ahx> var1) {
      this.bfE.clear();

      for (ahG var3 : this.Df()) {
         for (ahL var5 : this.aBn()) {
            if (var3.aBb().d(var5).isPresent()) {
               this.a(var5, var3.aBb());
            }

            if (var3.aBc().d(var5).isPresent()) {
               this.a(var5, var3.aBc());
            }
         }
      }

      this.aBp();
      HashMap var15 = new HashMap();

      for (ahL var17 : this.aBn()) {
         for (ahN var6 : var17.aAx()) {
            ahA.a[] var7 = this.bfD.get(var6);
            if (var7 != null && var7.length >= 1) {
               ahA.a var8 = var7[var7.length - 1];
               double var9 = var8.E(1.0);
               double var11 = var8.aBt().E(1.0);
               double var13 = var8.aBt().aBt().E(1.0);
               var15.put(var6, new ahx(var9, var11, var13));
            } else {
               LOGGER.warn("Polynomials {}. Something broke skipping...", var7 == null ? "are null" : "size is less than 1");
            }
         }
      }

      return var15;
   }

   protected void aBp() {
      for (Entry var2 : this.bfE.entrySet()) {
         ahL var3 = (ahL)var2.getKey();
         List var4 = (List)var2.getValue();

         for (ahN var6 : var3.aAx()) {
            if (var6.aBw()) {
               ArrayList var7 = new ArrayList();
               if (Double.isNaN(var6.aBx())) {
                  for (ahD var9 : var4) {
                     var7.add(this.a(var9, var6));
                  }
               } else {
                  double var8 = var6.aBx();
                  double var10 = var8 / 2.0;
                  Iterator var12 = var4.iterator();
                  Double var13 = null;
                  Integer var14 = null;

                  while (var12.hasNext()) {
                     ahD var15 = (ahD)var12.next();
                     double var16 = this.e(this.a(var15, var6), var8);
                     if (var13 == null) {
                        var13 = var16;
                        var14 = (int)Math.floor(var16 / var8);
                     }

                     if (Math.abs(var16 - var13) > var10) {
                        if (var13 < var10) {
                           var14 = var14 - 1;
                        } else {
                           var14 = var14 + 1;
                        }
                     }

                     var7.add(var16 + var14.intValue() * var8);
                     var13 = var16;
                  }
               }

               ahA.a[] var24 = new ahA.a[var7.size() - 1];

               for (int var25 = 0; var25 < var7.size() - 1; var25++) {
                  double var27 = (Double)var7.get(var25);
                  double var28 = (Double)var7.get(var25 + 1);
                  double var26;
                  if (var25 > 0) {
                     var26 = (Double)var7.get(var25 - 1);
                  } else {
                     var26 = var27;
                  }

                  double var29;
                  if (var25 < var4.size() - 2) {
                     var29 = (Double)var7.get(var25 + 2);
                  } else {
                     var29 = var28;
                  }

                  double var18 = this.bfC * (var28 - var26);
                  double var20 = this.bfC * (var29 - var27);
                  double[] var22 = new double[]{2.0 * var27 - 2.0 * var28 + var18 + var20, -3.0 * var27 + 3.0 * var28 - 2.0 * var18 - var20, var18, var27};
                  var24[var25] = new ahA.a(var22);
               }

               this.bfD.put(var6, var24);
            }
         }
      }
   }

   private double e(double var1, double var3) {
      double var5 = Math.floor(var1 / var3);
      return var1 - var5 * var3;
   }

   private <T> double a(ahD var1, ahN<T> var2) {
      return var2.E(var1.d(var2.aBv()).get());
   }

   @Override
   public <T> aim<T> a(ahL<T> var1, long var2) {
      List var4 = this.bfE.get(var1);
      if (var4 == null) {
         return aim.aCm();
      } else {
         Object var5 = null;
         ahD var6 = null;
         ahD var7 = null;
         int var8 = 0;
         int var9 = 0;

         for (ahD var11 : var4) {
            if (var11.getTime() == var2) {
               return var11.d(var1);
            }

            if (var11.getTime() < var2) {
               var8 = var9;
               var6 = var11;
               var5 = var11.d(var1).get();
            } else if (var11.getTime() > var2) {
               var7 = var11;
               break;
            }

            var9++;
         }

         if (var6 != null && var7 != null) {
            if (this.b(var6, var7)) {
               return var6.d(var1);
            } else {
               long var20 = var6.getTime();
               long var12 = var7.getTime();
               double var14 = (double)(var2 - var20) / (var12 - var20);
               Object var16 = var5;

               for (ahN var18 : var1.aAx()) {
                  if (var18.aBw()) {
                     ahA.a[] var19 = this.bfD.get(var18);
                     var16 = var18.a(var16, var19[var8].E(var14));
                  }
               }

               return aim.F((T)var16);
            }
         } else {
            return aim.aCm();
         }
      }
   }

   @Override
   public ahy aBq() {
      net.badlion.a.ahv var1 = new net.badlion.a.ahv(this.bfC);

      for (ahL var3 : this.aBn()) {
         var1.f(var3);
      }

      return var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 instanceof net.badlion.a.ahv) {
         net.badlion.a.ahv var2 = (net.badlion.a.ahv)var1;
         boolean var3 = var2.bfC == this.bfC;
         boolean var4 = this.c(var2);
         return var3 && var4;
      } else {
         return super.equals(var1);
      }
   }
}
