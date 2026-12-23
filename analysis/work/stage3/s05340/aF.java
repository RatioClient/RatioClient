package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.PO;
import net.badlion.a.Ul;

class aF implements Ul {
   aF(aB var1) {
      this.cby = var1;
   }

   @Override
   public void onResize(PO var1, int var2, int var3) {
      net.badlion.a.db.minecraft.k(null);
      this.cby.bes();
   }
}
