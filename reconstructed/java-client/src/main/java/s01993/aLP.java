package net.badlion.a;
import mc.*;


import java.util.ArrayList;
import java.util.List;

class aLP implements aMo<List<aLS.b>> {
   public List parse(String var1, net.badlion.a.aMb.a var2) throws Exception {
      return this.h(var1, var2);
   }
   private final aLO cPA;
   aLP(aLO var1) {
      this.cPA = var1;
   }

   public List<aLS.b> h(String var1, aMb.a var2) throws Exception {
      String[] var3 = var1.split("[ ,]+");
      ArrayList var4 = new ArrayList();
      aLS.b[] var5 = aLO.a(this.cPA, (aLS.a)aLO.a(this.cPA).get());

      for (String var9 : var3) {
         for (aLS.b var13 : var5) {
            if (var13.name().equalsIgnoreCase(var9)) {
               var4.add(var13);
            }
         }
      }

      return var4;
   }
}
