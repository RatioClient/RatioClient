package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Map;

class oO implements net.badlion.clientcommon.util.cx<Map<amQ, aIR.t>> {
   oO(oL var1) {
      this.Jq = var1;
   }

   public void g(Map<amQ, aIR.t> var1) {
      List var2 = oL.a(this.Jq, var1, amQ.ENDERCHEST);
      List var3 = oL.a(this.Jq, var1, amQ.BACKPACK);
      List var4 = oL.a(this.Jq, var1);
      db.jp.b(new oP(this, var2, var3, var4), 0L);
   }
}
