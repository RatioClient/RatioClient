package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

class Bl implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   Bl(Bk var1) {
      this.ZI = var1;
   }

   public void g(MutableBoolean var1) {
      Bm var2 = new Bm(this);
      aCX var3 = db.getInstance().eY();
      if (var1.booleanValue()) {
         var3.b(this.ZI.Cf, var2);
      } else {
         var3.a(this.ZI.Cf, var2);
      }
   }
}
