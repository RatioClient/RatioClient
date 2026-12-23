package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

class abM implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   abM(abL var1) {
      this.aUY = var1;
   }

   public void g(MutableBoolean var1) {
      db.getInstance().fc().invalidateAll();
   }
}
