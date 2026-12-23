package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

class atr implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   atr(atn var1) {
      this.bZf = var1;
   }

   public void g(MutableBoolean var1) {
      atn.a(this.bZf).getGraphicModeSettings().jq().setValue(var1.getValue());
      db.jn.clearCache();
   }
}
