package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.Map;
import net.badlion.a.db;
import net.badlion.clientcommon.util.cx;

class I implements cx<net.badlion.clientcommon.util.t.a> {
   I(FairySoulWaypoints var1) {
      this.bHU = var1;
   }

   public void a(net.badlion.clientcommon.util.t.a var1) {
      if (!var1.isSuccess()) {
         this.bHU.aTS();
      } else {
         FairySoulWaypoints.a(this.bHU, (Map)db.iQ.fromJson(var1.getContent(), new J(this).getType()));
      }
   }
}
