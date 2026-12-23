package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import net.badlion.a.At;

class T implements At.a {
   T(Q var1) {
      this.bIM = var1;
   }

   @Override
   public void onClick() {
      this.bIM.close();
   }
}
