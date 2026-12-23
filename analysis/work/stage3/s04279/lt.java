package net.badlion.a;
import mc.*;

import java.util.Set;

class lt implements net.badlion.a.zq.a {
   lt(ls var1) {
      this.DN = var1;
   }

   @Override
   public void a(net.badlion.clientcommon.mods.render.aY var1, net.badlion.clientcommon.mods.render.dq var2) {
      Set var3 = db.getInstance().fD().mV().mN();
      if (var3 != null && var3.size() != 0) {
         for (gq var5 : var3) {
            for (Yq var7 : db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
               if (var7 != null && var7.isEnabled() && var7 instanceof net.badlion.clientcommon.mods.render.bF) {
                  net.badlion.clientcommon.mods.render.bF var8 = (net.badlion.clientcommon.mods.render.bF)var7;
                  if (var8.mz() == var5.mz()) {
                     var8.a(var1);
                     var8.a(var2);
                     break;
                  }
               }
            }
         }
      } else {
         ls.d(this.DN).b(null, null);
         this.DN.af(true);
      }
   }
}
