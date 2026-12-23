package net.badlion.a;
import mc.*;

class KZ implements Runnable {
   KZ(KV var1, String var2) {
      this.aqT = var1;
      this.aqX = var2;
   }

   @Override
   public void run() {
      db.getInstance().getWrapper().sendStreamsMessage(this.aqX);
   }
}
