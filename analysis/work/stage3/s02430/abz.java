package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

class abz implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   abz(abq var1) {
      this.aUT = var1;
   }

   public void g(MutableBoolean var1) {
      abq.c(this.aUT).setValue(var1.getValue());
      this.aUT.refreshSettingsPage();
   }
}
