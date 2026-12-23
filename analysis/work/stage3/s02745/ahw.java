package net.badlion.a;
import mc.*;

public class ahw extends ahA {
   public ahw() {
      super(3);
   }

   @Override
   protected void a(double[][] var1, double[] var2, double[] var3, int var4, ahx var5) {
      int var6 = 0;
      if (var5 != null) {
         var3[0] = var5.getValue();
         double var7 = var2[0];
         var1[var6][0] = 3.0 * var7 * var7;
         var1[var6][1] = 2.0 * var7;
         var1[var6][2] = 1.0;
         var1[var6][var4 * 4] = var5.aBr();
         var1[++var6][0] = 6.0 * var7;
         var1[var6][1] = 2.0;
         var1[var6][var4 * 4] = var5.aBs();
         var6++;
      } else {
         var1[var6][0] = 6.0 * var2[0];
         var1[var6][1] = 2.0;
         var1[++var6][(var4 - 1) * 4] = 6.0 * var2[var2.length - 1];
         var1[var6][(var4 - 1) * 4 + 1] = 2.0;
         var6++;
      }

      for (int var9 = 0; var9 < var4; var9++) {
         double var14 = var2[var9];
         var1[var6][var9 * 4] = var14 * var14 * var14;
         var1[var6][var9 * 4 + 1] = var14 * var14;
         var1[var6][var9 * 4 + 2] = var14;
         var1[var6][var9 * 4 + 3] = 1.0;
         var1[var6][var4 * 4] = var3[var9];
         var6++;
         var14 = var2[var9 + 1];
         var1[var6][var9 * 4] = var14 * var14 * var14;
         var1[var6][var9 * 4 + 1] = var14 * var14;
         var1[var6][var9 * 4 + 2] = var14;
         var1[var6][var9 * 4 + 3] = 1.0;
         var1[var6][var4 * 4] = var3[var9 + 1];
         var6++;
         if (var9 < var4 - 1) {
            var14 = var2[var9 + 1];
            var1[var6][var9 * 4] = -(var1[var6][var9 * 4 + 4] = 3.0 * var14 * var14);
            var1[var6][var9 * 4 + 1] = -(var1[var6][var9 * 4 + 5] = 2.0 * var14);
            var1[var6][var9 * 4 + 2] = -(var1[var6][var9 * 4 + 6] = 1.0);
            var6++;
         }

         if (var9 < var4 - 1) {
            var14 = var2[var9 + 1];
            var1[var6][var9 * 4] = -(var1[var6][var9 * 4 + 4] = 6.0 * var14);
            var1[var6][var9 * 4 + 1] = -(var1[var6][var9 * 4 + 5] = 2.0);
            var6++;
         }
      }
   }

   @Override
   public ahy aBq() {
      ahw var1 = new ahw();

      for (ahL var3 : this.aBn()) {
         var1.f(var3);
      }

      return var1;
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof ahw && this.c((ahy)var1);
   }
}
