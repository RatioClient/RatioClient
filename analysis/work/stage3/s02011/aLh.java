package net.badlion.a;
import mc.*;

public class aLh extends aLb {
   @Override
   public int e(aKU var1) {
      boolean var2 = var1.bEQ();
      boolean var3 = var1.bER();
      byte var4 = 3;
      if (!var2 && var3) {
         var4 = 0;
      } else if (var2 && var3) {
         var4 = 1;
      } else if (var2 && !var3) {
         var4 = 2;
      } else if (!var2 && !var3) {
         var4 = 3;
      }

      return var4;
   }
}
