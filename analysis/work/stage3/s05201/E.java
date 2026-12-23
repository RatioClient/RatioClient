package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import net.badlion.a.arA;
import net.badlion.a.db;
import net.badlion.clientcommon.util.cx;

class E implements cx<net.badlion.clientcommon.util.t.a> {
   E(D var1) {
      this.bHM = var1;
   }

   public void a(net.badlion.clientcommon.util.t.a var1) {
      String var2 = var1.getContent();
      if (var1.isSuccess() && !var2.isEmpty() && !var2.startsWith("<?xml")) {
         D.a(this.bHM).set(db.iR.fromJson(var2, arA.class));
      } else {
         D.b(this.bHM);
      }
   }
}
