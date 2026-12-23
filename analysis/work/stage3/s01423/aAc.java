package net.badlion.a;
import mc.*;

class aAc implements Runnable {
   aAc(aAa var1, String var2) {
      this.cpL = var1;
      this.cpM = var2;
   }

   @Override
   public void run() {
      db.getInstance().getWrapper().sendStreamsMessage(this.cpM);
   }
}
