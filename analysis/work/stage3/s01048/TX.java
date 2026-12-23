package net.badlion.a;
import mc.*;

import java.util.Comparator;

class TX implements Comparator<TQ> {
   TX(TW var1) {
      this.aKF = var1;
   }

   public int a(TQ var1, TQ var2) {
      int var3 = Math.abs(var2.aKv - var1.aKv);
      int var4 = Math.abs(var2.aKw - var1.aKw);
      if (var3 == 0 && var4 == 0) {
         return 0;
      } else if (var3 == 0) {
         return Integer.compare(var1.aKw, var2.aKw);
      } else if (var4 == 0) {
         return Integer.compare(var1.aKv, var2.aKv);
      } else {
         int var5 = var1.aKv + var1.aKw;
         int var6 = var2.aKv + var2.aKw;
         return Integer.compare(var6, var5);
      }
   }
}
