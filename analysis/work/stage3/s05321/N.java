package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.Date;

class N extends net.badlion.a.aug {
   N(M var1) {
      this.caL = var1;
   }

   @Override
   public String getText() {
      return M.bdM().format(new Date());
   }
}
