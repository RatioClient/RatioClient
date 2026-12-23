package net.badlion.a;
import mc.*;

class OH implements Runnable {
   OH(OG var1) {
      this.aDX = var1;
   }

   @Override
   public void run() {
      while (!OG.a(this.aDX)) {
         OG.b(this.aDX).Rl();

         try {
            Thread.sleep(30000L);
         } catch (InterruptedException var2) {
            var2.printStackTrace();
         }
      }
   }
}
