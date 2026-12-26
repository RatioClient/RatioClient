package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;
import mc.*;


import net.badlion.a.db;

class c implements Runnable {
    final a bRa;
   c(a var1) {
      this.bRa = var1;
   }

   @Override
   public void run() {
      db.minecraft.q(new d(this));
   }
}
