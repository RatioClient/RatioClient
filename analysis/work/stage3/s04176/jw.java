package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

class jw implements net.badlion.clientcommon.util.cx<Boolean> {
   jw(jn var1, MutableBoolean var2) {
      this.BR = var1;
      this.BV = var2;
   }

   public void f(Boolean var1) {
      if (var1) {
         if (this.BR.BL == aNG.SPRAYS) {
            this.BV.setValue(false);
         } else {
            this.BV.setValue(true);
         }
      }
   }
}
