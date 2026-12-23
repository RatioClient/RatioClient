package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

class bp implements bh {
   bp(bk var1) {
      this.fI = var1;
   }

   @Override
   public List<cq> a(List<cq> var1, alz var2) {
      ArrayList var3 = new ArrayList();
      amo var4 = bY.a(var2, "facing");
      if (var4 != null && var4.b().equals(cq.class)) {
         cq var5 = (cq)var2.b(var4);

         for (cq var7 : var1) {
            if (var5.d() == var7) {
               var3.add(var7);
            }
         }
      }

      return var3;
   }
}
