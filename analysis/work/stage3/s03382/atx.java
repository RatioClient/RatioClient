package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

class atx implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   atx(atn var1) {
      this.bZf = var1;
   }

   public void g(MutableBoolean var1) {
      atn.a(this.bZf).setEnabled(var1.booleanValue());
      this.bZf.refreshSettingsPage();
   }
}
