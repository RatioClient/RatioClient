package net.badlion.a;
import mc.*;

import java.util.Set;

public class au extends PW {
   private final av eJ;

   public au(int var1, av var2) {
      super(var1);
      this.eJ = var2;
   }

   @Override
   protected void a(Set<Integer> var1, int var2) {
      for (PY var4 : this.eJ.dg()) {
         if (var1.contains(var4.getId())) {
            Qa var5 = var4.Tu();
            Qa.b var6 = var5.TI();
            var6.cA(var2);
            avs var7 = this.eJ.D(var4.getId());
            if (var7 != null) {
               var7.h = var5.aL(var4.getWidth(), this.eJ.l);
               var7.i = var5.aM(var4.getHeight(), this.eJ.m);
            }
         }
      }
   }
}
