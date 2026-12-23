package net.badlion.clientcommon.mods.render;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

class ad implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   ad(Z var1) {
      this.cba = var1;
   }

   public void g(MutableBoolean var1) {
      net.badlion.a.db.jn.clearCache();
      Z.e(this.cba).update(null);
   }
}
