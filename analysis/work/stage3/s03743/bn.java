package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

class bn implements bh {
   bn(bk var1) {
      this.fI = var1;
   }

   @Override
   public List<cq> a(List<cq> var1, alz var2) {
      ArrayList var3 = new ArrayList();
      ahw.a var4 = (ahw.a)var2.b(ahw.a);

      for (cq var6 : var1) {
         if (var4 == ahw.a.a(var6.k())) {
            var3.add(var6);
         }
      }

      return var3;
   }
}
