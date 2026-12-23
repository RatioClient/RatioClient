package net.badlion.a;
import mc.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aBI extends Thread {
   private static final Logger LOGGER = LogManager.getLogger(aBI.class);

   public aBI() {
      super("StreamsServiceThread");
   }

   @Override
   public void run() {
      try {
         Thread.sleep(1000L);
      } catch (InterruptedException var5) {
      }

      while (true) {
         try {
            String var1 = db.getInstance().getWrapper().getStreamsMessage();
            LOGGER.debug("New Streams Message: {}", var1);
            aJa var2 = (aJa)db.iR.fromJson(var1, aJa.class);
            this.c(var2);
         } catch (Exception var4) {
            LOGGER.error("Error fetching new stream message", var4);
         }

         try {
            Thread.sleep(1L);
         } catch (InterruptedException var3) {
            return;
         }
      }
   }

   private void c(aJa var1) {
      String var2 = var1.bzD();
      switch (var2) {
         case "featureflagservice":
            db.getInstance().fg().a(var1);
            break;
         case "partyservice":
            db.getInstance().fl().a(var1);
            break;
         case "notifications":
            db.getInstance().fJ().g(var1.bqI());
            break;
         case "friendservice":
            db.getInstance().eZ().a(var1);
            break;
         case "chatservice":
            db.jF.a(var1);
            break;
         case "liteaccess":
            db.getInstance().ff().a(var1);
            break;
         case "user-api":
            db.getInstance().ff().d(var1);
            break;
         case "cosmeticservice":
            db.getInstance().fh().a(var1);
            break;
         case "clientsyncservice":
            net.badlion.clientcommon.mods.misc.skyblockaddons.manager.h.b(var1);
            break;
         case "surveyservice":
            db.getInstance().fm().a(var1);
            break;
         case "modprofileservice":
            db.getInstance().fU().a(var1);
            break;
         default:
            if (!db.getInstance().fj().e(var1)) {
               LOGGER.error("Unknown service message: {}", var1.bzD());
            }
      }
   }
}
