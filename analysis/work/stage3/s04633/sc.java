package net.badlion.a;
import mc.*;

import java.util.Map;

class sc implements net.badlion.clientcommon.util.cx<String> {
   sc(rQ var1) {
      this.MH = var1;
   }

   public void av(String var1) {
      afR var2 = db.getInstance().fC();
      if (var1.isEmpty()) {
         var1 = LC.b("Empty layer");
      }

      if (var1.equals(LC.b("Default"))) {
         var1 = "";
      }

      Map var3 = var2.ayj().azj();
      if (var3.size() >= 7) {
         rQ.a(this.MH, LC.b("You can not create more than 7 timelines!"), new sd(this));
      } else {
         if (!var3.containsKey(var1)) {
            var3.put(var1, agf.bdz.aAu());
            rQ.h(this.MH);
            sA var4 = db.getInstance().fI().r(sA.class);
            if (var4 != null) {
               var4.f(rQ.class);
            }
         } else {
            rQ.a(this.MH, LC.b("You can not use an existing layer name!"), new se(this));
         }
      }
   }
}
