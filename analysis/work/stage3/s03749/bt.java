package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

class bt implements bh {
   bt(bk var1) {
      this.fI = var1;
   }

   @Override
   public List<cq> a(List<cq> var1, alz var2) {
      ArrayList var3 = new ArrayList();
      aiw.a var4 = (aiw.a)var2.b(aiw.a);

      for (cq var6 : var1) {
         if ((var4 != aiw.a.d || var6.k() == cq.a.a) && (var4 != aiw.a.c || var6.k() == cq.a.b) && (var4 != aiw.a.e || var6.k() == cq.a.c)) {
            var3.add(var6);
         }
      }

      return var3;
   }
}
