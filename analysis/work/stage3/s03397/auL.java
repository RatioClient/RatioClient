package net.badlion.a;
import mc.*;

import java.util.Locale;

class auL implements net.badlion.clientcommon.util.cx<String> {
   auL(auK var1, auV var2) {
      this.cig = var1;
      this.cif = var2;
   }

   public void av(String var1) {
      try {
         if (this.cif.aaF().equals(var1)) {
            return;
         }

         Vg var2 = net.badlion.clientcommon.util.aW.H(var1.toLowerCase(Locale.ROOT), 0);
         if (!var2.isEmpty()) {
            this.cif.x(var2);
            this.cif.setName(var2.getDisplayName());
            this.cif.gG(net.badlion.clientcommon.util.aW.mv(var2.aaF()));
         }
      } catch (Exception var3) {
      }
   }
}
