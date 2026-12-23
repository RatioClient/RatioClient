package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.Date;
import java.util.Locale;

class Q extends net.badlion.a.aug {
   Q(M var1) {
      this.caL = var1;
   }

   @Override
   public String getText() {
      return M.bdP().format(new Date()).toUpperCase(Locale.ROOT);
   }
}
