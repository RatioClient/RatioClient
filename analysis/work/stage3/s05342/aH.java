package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.Uj;

class aH implements Uj {
   aH(aB var1) {
      this.cby = var1;
   }

   @Override
   public int aL(int var1, int var2) {
      return var2 / 2 - var1 / 2;
   }

   @Override
   public int aM(int var1, int var2) {
      return var2 / 2 - var1 / 2 - 50;
   }
}
