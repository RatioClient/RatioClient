package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;

class LK implements Runnable {
   LK(LJ var1) {
      this.atq = var1;
   }

   @Override
   public void run() {
      while (!LJ.a(this.atq)) {
         LJ.a(this.atq, new LR("FETCH_CHANNELS", new JsonObject()));

         try {
            Thread.sleep(60000L);
         } catch (InterruptedException var2) {
            var2.printStackTrace();
         }
      }
   }
}
