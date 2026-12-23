package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

class auU implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   auU(auG var1) {
      this.cie = var1;
   }

   public void g(MutableBoolean var1) {
      db.jn.clearCache();

      for (auV var3 : auG.e(this.cie)) {
         var3.getGraphicModeSettings().jq().setValue(var1.getValue());
      }
   }
}
