package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

class atq implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   atq(atn var1) {
      this.bZf = var1;
   }

   public void g(MutableBoolean var1) {
      atn.a(this.bZf).getGraphicModeSettings().iG().setValue(var1.getValue());
   }
}
