package net.badlion.a;
import mc.*;

public class aLq extends aLb {
   @Override
   public int e(aKU var1) {
      boolean var2 = var1.bES();
      boolean var3 = var1.bET();
      byte var4 = 3;
      if (var2 && !var3) {
         var4 = 0;
      } else if (var2 && var3) {
         var4 = 1;
      } else if (!var2 && var3) {
         var4 = 2;
      } else if (!var2 && !var3) {
         var4 = 3;
      }

      return var4;
   }
}
