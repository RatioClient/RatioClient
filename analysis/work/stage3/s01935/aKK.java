package net.badlion.a;
import mc.*;

class aKK implements aKG {
   @Override
   public VC a(Xk var1, Xj var2, Xe var3, boolean var4, aKF var5) {
      VC var6 = null;
      if (var4) {
         if (var5.cLo.get() && (!var5.bEE() || var5.a(var1, var3, var2).alt())) {
            var6 = var5.a(aKF.a.SNOW_BLOCK);
         }
      } else if (var5.cLj.get() && (!var5.bEE() || var5.a(var1.a(Xe.DOWN, 1), var3, var2).alp())) {
         var6 = var5.a(aKF.a.MYCELIUM_BLOCK);
      }

      return var6;
   }
}
