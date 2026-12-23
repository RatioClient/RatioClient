package net.badlion.a;
import mc.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aBC extends Thread {
   private static final Logger LOGGER = LogManager.getLogger(aBC.class);

   @Override
   public void run() {
      Thread.currentThread().setName("Mumble Thread");

      while (!Thread.currentThread().isInterrupted()) {
         try {
            if (db.getInstance().getWrapper().getActiveModProfile().getMumbleLink().isEnabled()) {
               try {
                  int var1 = db.getInstance().getWrapper().initMumble();
                  if (var1 >= 0) {
                     abj.initialized = true;
                     return;
                  }
               } catch (Exception var2) {
                  LOGGER.error("Failed to init Mumble Link : " + var2.getMessage());
               } catch (UnsatisfiedLinkError var3) {
                  return;
               }
            }
         } catch (Exception var5) {
         }

         try {
            Thread.sleep(1000L);
         } catch (InterruptedException var4) {
            return;
         }
      }
   }
}
