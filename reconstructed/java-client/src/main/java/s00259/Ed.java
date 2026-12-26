package net.badlion.a;
import mc.*;


class Ed implements Runnable {
    final Ec ads;
   Ed(Ec var1) {
      this.ads = var1;
   }

   @Override
   public void run() {
      db.jp.l(new Ee(this));
   }
}
