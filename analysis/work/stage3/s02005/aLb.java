package net.badlion.a;
import mc.*;

import java.util.List;

public abstract class aLb implements aLa {
   public abstract int e(aKU var1);

   @Override
   public void d(aKU var1) {
      int var2 = this.e(var1);
      if (var2 != -1) {
         List var3 = var1.bFa();
         if (var2 < var3.size()) {
            aKX var4 = var1.cMk;
            var4.iT(var2);
            var4.a(null, (WJ)var3.get(var2));
         }
      }
   }

   @Override
   public boolean isOverlay() {
      return false;
   }
}
