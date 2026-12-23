package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

class aca implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   aca(abW var1) {
      this.aVU = var1;
   }

   public void g(MutableBoolean var1) {
      abW.a(this.aVU).setValue(var1.getValue());
      if (var1.isFalse()) {
         abW.a(this.aVU, false);
      }
   }
}
