package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.aHf;

class i implements net.badlion.clientcommon.util.cx<aHf> {
   i(g var1) {
      this.bZw = var1;
   }

   public void c(aHf var1) {
      if (var1 instanceof g.c) {
         g.a(this.bZw).remove(var1);
      }
   }
}
