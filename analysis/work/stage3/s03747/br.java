package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

class br implements bh {
   br(bk var1) {
      this.fI = var1;
   }

   @Override
   public List<cq> a(List<cq> var1, alz var2) {
      ArrayList var3 = new ArrayList();
      cq var4 = (cq)var2.b(ahn.a);

      for (cq var6 : var1) {
         if (var4 == var6) {
            var3.add(var6);
         }
      }

      return var3;
   }
}
