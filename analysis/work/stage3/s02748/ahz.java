package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class ahz extends aht {
   private Map<ahL, Set<ahD>> bfE = new HashMap<>();

   private void a(ahL var1, ahD var2) {
      Object var3 = this.bfE.get(var1);
      if (var3 == null) {
         this.bfE.put(var1, (Set<ahD>)(var3 = new LinkedHashSet()));
      }

      var3.add(var2);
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

      ahD var10 = this.Df().get(this.Df().size() - 1).aBc();
      HashMap var11 = new HashMap();

      for (ahL var13 : this.aBn()) {
         aim var6 = var10.d(var13);
         if (var6.isPresent()) {
            Object var7 = var6.get();

            for (ahN var9 : var13.aAx()) {
               var11.put(var9, new ahx(var9.E(var7), 1.0, 0.0));
            }
         }
      }

      return var11;
   }

   @Override
   public <T> aim<T> a(ahL<T> var1, long var2) {
      Set var4 = this.bfE.get(var1);
      if (var4 == null) {
         return aim.aCm();
      } else {
         ahD var5 = null;
         ahD var6 = null;

         for (ahD var8 : var4) {
            if (var8.getTime() == var2) {
               return var8.d(var1);
            }

            if (var8.getTime() < var2) {
               var5 = var8;
            } else if (var8.getTime() > var2) {
               var6 = var8;
               break;
            }
         }

         if (var5 != null && var6 != null) {
            if (this.b(var5, var6)) {
               return var5.d(var1);
            } else {
               Object var22 = var5.d(var1).get();
               Object var23 = var6.d(var1).get();
               double var9 = (double)(var2 - var5.getTime()) / (var6.getTime() - var5.getTime());
               Object var11 = var22;

               for (ahN var13 : var1.aAx()) {
                  if (var13.aBw()) {
                     double var14 = var13.E(var22);
                     double var16 = var13.E(var23);
                     double var18 = var13.aBx();
                     if (!Double.isNaN(var18)) {
                        var14 = this.e(var14, var18);
                        var16 = this.e(var16, var18);
                        if (var14 < var18 / 2.0 ^ var16 < var18 / 2.0) {
                           if (var14 < var18 / 2.0) {
                              var16 -= var18;
                           } else {
                              var16 += var18;
                           }
                        }
                     }

                     double var20 = (var16 - var14) * var9 + var14;
                     if (!Double.isNaN(var18)) {
                        var20 = this.e(var20, var18);
                     }

                     var11 = var13.a(var11, var20);
                  }
               }

               return aim.F((T)var11);
            }
         } else {
            return aim.aCm();
         }
      }
   }

   private double e(double var1, double var3) {
      double var5 = Math.floor(var1 / var3);
      return var1 - var5 * var3;
   }

   @Override
   public ahy aBq() {
      ahz var1 = new ahz();

      for (ahL var3 : this.aBn()) {
         var1.f(var3);
      }

      return var1;
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof ahz && this.c((ahy)var1);
   }
}
