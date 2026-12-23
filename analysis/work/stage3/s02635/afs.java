package net.badlion.a;
import mc.*;

import java.util.Map;

class afs implements VA.a {
   afs(afr var1) {
      this.bbz = var1;
   }

   @Override
   public void a(VA.b var1, WJ var2, Map<String, String> var3) {
      if (var1 == VA.b.SKIN) {
         afr.a(this.bbz, var2);
         afr.a(this.bbz, (String)var3.get("model"));
         if (afr.a(this.bbz) == null) {
            afr.a(this.bbz, "default");
         }
      } else if (var1 == VA.b.CAPE) {
         afr.b(this.bbz, var2);
      } else if (var1 == VA.b.ELYTRA) {
         afr.c(this.bbz, var2);
      }
   }
}
