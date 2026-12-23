package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

class bs implements bh {
   bs(bk var1) {
      this.fI = var1;
   }

   @Override
   public List<cq> a(List<cq> var1, alz var2) {
      ArrayList var3 = new ArrayList();
      ahu.a var4 = (ahu.a)var2.b(ahu.a);

      for (cq var6 : var1) {
         if (var4.c().d() == var6) {
            var3.add(var6);
         }
      }

      return var3;
   }
}
