package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.At;
import net.badlion.a.WY;

class aC implements At.a {
   aC(aB var1) {
      this.cby = var1;
   }

   @Override
   public void onClick() {
      net.badlion.a.db.minecraft.UP().f(net.badlion.clientcommon.util.ab.b("Test", WY.BLUE, 2));
   }
}
