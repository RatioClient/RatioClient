package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import net.badlion.a.At;

class R implements At.a {
   R(Q var1) {
      this.bIM = var1;
   }

   @Override
   public void onClick() {
      this.bIM.close(true);
   }
}
