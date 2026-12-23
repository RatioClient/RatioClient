package net.badlion.a;
import mc.*;

import java.util.ArrayList;

class ly implements net.badlion.clientcommon.util.cx<Boolean> {
   ly(net.badlion.a.lx var1) {
      this.DO = var1;
   }

   public void f(Boolean var1) {
      if (var1) {
         ArrayList var2 = new ArrayList();

         for (Yq var4 : db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
            if (var4 instanceof net.badlion.clientcommon.mods.render.bF) {
               var4.reset();
            } else if (var4 instanceof net.badlion.clientcommon.mods.render.aO) {
               var2.add(var4);
            }
         }

         for (Yq var6 : var2) {
            var6.reset();
         }
      }
   }
}
