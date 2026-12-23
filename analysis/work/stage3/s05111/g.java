package net.badlion.clientcommon.hooks;
import mc.*;

import net.badlion.a.PP;
import net.badlion.a.aKC;
import net.badlion.a.db;

final class g implements Runnable {
   @Override
   public void run() {
      PP.aGA.UA();
      if (aKC.bEy()) {
         db.jV.reload();
      }

      if (db.jz != null) {
         db.jz.SC();
      }
   }
}
