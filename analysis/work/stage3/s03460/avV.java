package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

class avV implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   avV(avQ var1) {
      this.cjs = var1;
   }

   public void g(MutableBoolean var1) {
      avQ.a(this.cjs, true);
      this.cjs.refreshSettingsPage();
   }
}
