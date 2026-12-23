package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

class atG implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   atG(atE var1) {
      this.cfo = var1;
   }

   public void g(MutableBoolean var1) {
      this.cfo.bgA();

      for (atO var3 : atE.a(this.cfo)) {
         var3.resetCache();
      }
   }
}
