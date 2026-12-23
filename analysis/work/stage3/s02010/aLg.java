package net.badlion.a;
import mc.*;

public class aLg extends aLb {
   @Override
   public int e(aKU var1) {
      int var2 = ((aLb)aLz.HORIZONTAL.strategyInstance).e(var1);
      if (var2 != 3) {
         return var2;
      } else {
         var2 = ((aLb)aLz.VERTICAL.strategyInstance).e(var1);
         int var3 = var1.bFa().size();
         return var2 == 3 && var3 == 7 ? 3 : (var2 + 4) % 8;
      }
   }
}
