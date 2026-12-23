package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import net.badlion.a.At;

class S implements At.a {
   S(Q var1) {
      this.bIM = var1;
   }

   @Override
   public void onClick() {
      Q.a(this.bIM);
      this.bIM.close();
   }
}
