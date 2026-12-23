package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.util.Pair;

class qd implements net.badlion.clientcommon.util.cx<Pair<String, String>> {
   qd(qc var1) {
      this.Le = var1;
   }

   public void a(Pair<String, String> var1) {
      if (var1 != null) {
         pY.a(this.Le.Lc, (String)var1.getA(), (String)var1.getB());
      } else {
         pY.a(this.Le.Lc, null, null);
      }
   }
}
