package net.badlion.a;
import mc.*;

import java.util.HashMap;

class pn implements At.a {
   pn(pm var1) {
      this.Ke = var1;
   }

   @Override
   public void onClick() {
      HashMap var1 = new HashMap();
      PJ var2 = db.jJ.SV();
      if (var2 != null && var2.micMuted) {
         var1.put("client_input_muted", "0");
         var1.put("client_input_deactivated", "0");
      } else {
         var1.put("client_input_muted", "1");
      }

      db.jJ.a("clientupdate", var1);
   }
}
