package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.aHf;

class n implements net.badlion.clientcommon.util.cx<aHf> {
   n(g var1) {
      this.bZw = var1;
   }

   public void c(aHf var1) {
      if (var1 instanceof g.b) {
         g.b(this.bZw).remove(var1);
      }
   }
}
