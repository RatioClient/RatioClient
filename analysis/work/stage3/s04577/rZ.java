package net.badlion.a;
import mc.*;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

class rZ implements net.badlion.clientcommon.util.cx<String> {
   rZ(rQ var1) {
      this.MH = var1;
   }

   public void av(String var1) {
      afR var2 = db.getInstance().fC();
      if (var1.equals(LC.b("Default"))) {
         var1 = "";
      }

      if (!var2.ayj().azm().equals(var1)) {
         Map var3 = var2.ayj().azj();
         if (var3.size() >= 7) {
            rQ.a(this.MH, LC.b("You can not create more than 7 timelines!"), new sa(this));
            return;
         }

         agC var4 = var2.ayj().azl();
         List var5 = (List)rQ.g(this.MH).get();
         Iterator var6 = var5.iterator();

         while (var6.hasNext()) {
            rQ.a var7 = (rQ.a)var6.next();
            if (rQ.a.a(var7).equals(var1)) {
               var6.remove();
               break;
            }
         }

         var5.add(new rQ.a(var1, var4, null));
         var3.put(var1, var4);
         var2.ayj().gb(var1);
         rQ.h(this.MH);
         sA var8 = db.getInstance().fI().r(sA.class);
         if (var8 != null) {
            var8.f(rQ.class);
         }
      } else {
         rQ.a(this.MH, LC.b("You can not use an existing layer name!"), new sb(this));
      }
   }
}
