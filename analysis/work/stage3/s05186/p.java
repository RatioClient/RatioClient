package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import net.badlion.a.Wn;
import net.badlion.a.afn;
import net.badlion.a.db;

class p implements Runnable {
   p(o var1) {
      this.blk = var1;
   }

   @Override
   public void run() {
      try {
         if (db.minecraft.UP() != null) {
            Wn var1 = db.minecraft.UT().aft();
            if (o.a(this.blk).getAndSet(false) && var1 != null) {
               var1.afz().a(var1x -> var1x.b(o.c(this.blk)), 25);
               afn.nickManager.axp();
               var1.afx();
            }
         }
      } finally {
         db.jp.b(o.b(this.blk), 1000L);
      }
   }
}
