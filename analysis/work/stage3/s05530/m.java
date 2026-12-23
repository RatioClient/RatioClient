package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.At;

class m implements At.a {
   m(g var1) {
      this.bZw = var1;
   }

   @Override
   public void onClick() {
      g.b(this.bZw).add(new g.b(null));
      this.bZw.refreshSettingsPage();
   }
}
