package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

class Fx implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   Fx(Fu var1) {
      this.agg = var1;
   }

   public void g(MutableBoolean var1) {
      this.agg.GR.setEnabled(var1.getValue());
      if (this.agg.GV != null) {
         this.agg.GV.sh();
      }
   }
}
