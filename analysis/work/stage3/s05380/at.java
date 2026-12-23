package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.List;

class at implements net.badlion.clientcommon.util.cx<String> {
   at(as var1) {
      this.cbn = var1;
   }

   public void av(String var1) {
      List var2 = net.badlion.a.db.customFontManager.Lu().get(var1);
      if (var2 == null) {
         net.badlion.a.db.customFontManager.s(null);
         as.a(this.cbn, "Default");
      } else {
         if (this.cbn.isEnabled()) {
            net.badlion.a.db.customFontManager.s(var2);
         }

         as.a(this.cbn, var1);
      }
   }
}
