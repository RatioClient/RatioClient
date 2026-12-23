package net.badlion.a;
import mc.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aBF extends Thread {
   private static final Logger LOGGER = LogManager.getLogger(aBF.class);

   public aBF() {
      super("PlayerVisibilityThread");
   }

   @Override
   public void run() {
      int var1 = -1;

      while (true) {
         while (true) {
            if (db.getInstance().getPlayerVisManager().LY() && var1 == -1) {
               var1 = 5;
            }

            if (!db.getInstance().getPlayerVisManager().LY() || var1 != 0) {
               break;
            }

            try {
               net.badlion.clientcommon.type.cosmetics.request.f var2 = db.getInstance().getPlayerVisManager().LZ();
               String var3 = db.iR.toJson(var2);
               LOGGER.debug("PlayerVisUpdateRequest: '" + var3 + "'");
               String var4 = db.getInstance().getWrapper().sendPlayerUpdate(var3);
               LOGGER.debug("PlayerVisUpdate Res: '" + var4 + "'");
               if (!var4.contains("error")) {
                  var1 = -1;
                  break;
               }

               LOGGER.info("Error sending player update.");
               var1 = -1;
            } catch (UnsatisfiedLinkError var6) {
               LOGGER.info("Error sending player update: " + var6.getMessage());
               break;
            }
         }

         try {
            if (var1 > 0) {
               var1--;
            }

            Thread.sleep(1000L);
         } catch (InterruptedException var5) {
            var5.printStackTrace();
         }
      }
   }
}
