package net.badlion.a;
import mc.*;

class OE implements Runnable {
   OE(OD var1, String var2) {
      this.aDN = var1;
      this.aqX = var2;
   }

   @Override
   public void run() {
      db.getInstance().getWrapper().sendStreamsMessage(this.aqX);
   }
}
