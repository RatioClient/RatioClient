package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.LC;

class cK extends net.badlion.a.aug {
   cK(cJ var1) {
      this.cev = var1;
   }

   @Override
   public String getText() {
      return cJ.a(this.cev) < 0 ? LC.b("Unknown") : String.valueOf(cJ.a(this.cev));
   }
}
