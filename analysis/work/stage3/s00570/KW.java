package net.badlion.a;
import mc.*;

class KW implements Runnable {
   KW(KV var1) {
      this.aqT = var1;
   }

   @Override
   public void run() {
      while (!KV.a(this.aqT)) {
         aGq var1 = new aGq(aGq.a.FRIENDS_AND_PENDING);
         KV.a(this.aqT, new aJd("FETCH_LIST", db.iR.toJsonTree(var1).getAsJsonObject()));

         try {
            Thread.sleep(5000L);
         } catch (InterruptedException var3) {
            var3.printStackTrace();
         }
      }
   }
}
