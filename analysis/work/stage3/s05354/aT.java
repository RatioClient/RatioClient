package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.Map;

class aT implements net.badlion.clientcommon.util.cx<net.badlion.clientcommon.util.t.a> {
   aT(aQ var1) {
      this.cbP = var1;
   }

   public void a(net.badlion.clientcommon.util.t.a var1) {
      if (var1.isSuccess()) {
         aQ.a(this.cbP, (Map)net.badlion.a.db.iQ.fromJson(var1.getContent(), new aU(this).getType()));
      }
   }
}
