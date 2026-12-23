package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class cs {
   private static int cJp = 0;
   private static final Logger LOGGER = LogManager.getLogger(cs.class);

   public static void bDk() {
      cJp = Runtime.getRuntime().availableProcessors();
      if (cJp <= 1) {
         if (db.getInstance().fK().q("ofSmoothWorld", false)) {
            db.jk.setPriority(10);
            iE(1);
            I("Server thread", 1);
         } else {
            db.jk.setPriority(5);
            iE(5);
            I("Server thread", 5);
         }
      } else {
         db.jk.setPriority(10);
         iE(5);
         I("Server thread", 5);
      }
   }

   private static void iE(int var0) {
      db.getInstance().fH().LP().setPriority(var0);
      db.getInstance().fH().LT().setPriority(var0);
      db.getInstance().fH().LR().setPriority(var0);
      db.getInstance().fH().LQ().setPriority(var0);
      db.getInstance().fH().LU().setPriority(var0);
      db.getInstance().fH().LS().setPriority(var0);
   }

   private static void I(String var0, int var1) {
      try {
         ThreadGroup var2 = Thread.currentThread().getThreadGroup();
         if (var2 == null) {
            return;
         }

         int var3 = (var2.activeCount() + 10) * 2;
         Thread[] var4 = new Thread[var3];
         var2.enumerate(var4, false);

         for (int var5 = 0; var5 < var4.length; var5++) {
            Thread var6 = var4[var5];
            if (var6 != null && var6.getName().startsWith(var0)) {
               var6.setPriority(var1);
            }
         }
      } catch (Throwable var7) {
         LOGGER.warn(var7.getClass().getName() + ": " + var7.getMessage());
      }
   }
}
