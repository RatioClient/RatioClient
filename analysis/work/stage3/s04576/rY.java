package net.badlion.a;
import mc.*;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

class rY implements net.badlion.clientcommon.util.cx<String> {
   rY(rQ var1) {
      this.MH = var1;
   }

   public void av(String var1) {
      rQ.a var2 = (rQ.a)rQ.f(this.MH).get();
      if (var1.equals("Default")) {
         var1 = "";
      }

      if (!rQ.a.a(var2).equals(var1)) {
         afR var3 = db.getInstance().fC();
         Map var4 = var3.ayj().azj();
         var4.remove(rQ.a.a(var2));
         Iterator var5 = ((List)rQ.g(this.MH).get()).iterator();

         while (var5.hasNext()) {
            rQ.a var6 = (rQ.a)var5.next();
            if (rQ.a.a(var6).equals(var1)) {
               var5.remove();
               break;
            }
         }

         rQ.a.a(var2, var1);
         var4.put(rQ.a.a(var2), rQ.a.b(var2));
         var3.ayj().gb(var1);
         rQ.h(this.MH);
      }
   }
}
