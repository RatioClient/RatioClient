package net.badlion.a;
import mc.*;

import java.util.HashMap;

class po implements At.a {
   po(pm var1) {
      this.Ke = var1;
   }

   @Override
   public void onClick() {
      HashMap var1 = new HashMap();
      PJ var2 = db.jJ.SV();
      var1.put("client_output_muted", var2 != null && var2.soundMuted ? "0" : "1");
      db.jJ.a("clientupdate", var1);
   }
}
