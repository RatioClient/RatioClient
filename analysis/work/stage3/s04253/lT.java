package net.badlion.a;
import mc.*;

import java.lang.reflect.Constructor;
import java.util.List;

final class lT implements Runnable {
   lT(List var1) {
      this.Ee = var1;
   }

   @Override
   public void run() {
      try {
         Class var1 = wx.rb();
         Constructor var2 = var1.getConstructor();
         wx var3 = (wx)var2.newInstance();

         for (wF var7 : wF.settings()) {
            if (var7 != wF.NONE) {
               this.Ee.add(new lQ.d(var7));

               for (zV.a var9 : var3.c(var7)) {
                  if (var9 != null && var9.BO() != null && var9.BO().size() > 0 && !var9.BO().get(0).isEmpty()) {
                     this.Ee.add(new lQ.d(var7, var9.BO().get(0)));
                  }
               }
            }
         }
      } catch (Exception var10) {
      }
   }
}
