package net.badlion.clientcommon.mods.render;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

class R implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   R(M var1) {
      this.caL = var1;
   }

   public void g(MutableBoolean var1) {
      M.a(this.caL, var1.booleanValue(), true);
   }
}
