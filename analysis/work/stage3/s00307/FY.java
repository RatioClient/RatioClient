package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

class FY implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   FY(FW var1, nc var2) {
      this.ahb = var1;
      this.agj = var2;
   }

   public void g(MutableBoolean var1) {
      this.ahb.GR.setEnabled(var1.getValue());
      if (this.agj != null) {
         this.agj.sh();
      }
   }
}
