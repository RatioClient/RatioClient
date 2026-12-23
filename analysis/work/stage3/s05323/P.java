package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.Date;

class P extends net.badlion.a.aug {
   P(M var1) {
      this.caL = var1;
   }

   @Override
   public String getText() {
      return M.bdO().format(new Date());
   }
}
