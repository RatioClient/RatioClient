package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.UI;
import net.badlion.a.Yc;
import net.badlion.a.db;

final class bz implements Runnable {
   @Override
   public void run() {
      Yc var1 = db.minecraft.kA();
      if (var1 != null) {
         for (UI var3 : var1.getEntities()) {
            net.badlion.clientcommon.hooks.m.a(var3);
         }
      }
   }
}
