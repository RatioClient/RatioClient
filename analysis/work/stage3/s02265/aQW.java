package net.badlion.a;
import mc.*;

public class aQW {
   private final aQQ cXQ;
   private final aQS cXJ;

   public aQW(aQQ var1) {
      this.cXQ = var1;
      this.cXJ = var1.bJQ();
   }

   public aRh b(String var1, int var2, aRe var3) {
      aRh var4 = new aRh(var1, false, var3);
      if (var1.startsWith("RUNE_") && !aRa.cYF.contains(var1)) {
         return var4;
      } else {
         var4.a(this.cXJ.getPrice(var1) * var2, aRg.BASE_PRICE, var2, var1);
         return var4;
      }
   }
}
