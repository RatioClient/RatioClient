package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.At;
import net.badlion.a.LC;
import net.badlion.a.gm;

class h implements At.a {
   h(g var1) {
      this.bZw = var1;
   }

   @Override
   public void onClick() {
      g.c var1 = new g.c(LC.b("Name"), "", new gm());
      g.a(this.bZw).add(var1);
      this.bZw.refreshSettingsPage();
   }
}
