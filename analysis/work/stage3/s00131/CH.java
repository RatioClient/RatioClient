package net.badlion.a;
import mc.*;

import java.util.Set;
import net.badlion.clientcommon.mods.render.crosshair.Preset;

class CH implements net.badlion.clientcommon.util.cx<Preset> {
   CH(CF var1, Set var2) {
      this.abp = var1;
      this.abo = var2;
   }

   public void a(Preset var1) {
      boolean var2 = this.abo.contains(var1);
      if (var2) {
         this.abo.remove(var1);
      } else {
         this.abo.add(var1);
      }

      db.getInstance().fI().e(CF.a(this.abp));
   }
}
