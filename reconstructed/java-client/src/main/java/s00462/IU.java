package net.badlion.a;
import mc.*;


class IU implements Runnable {
    final IS ame;
   IU(IS var1) {
      this.ame = var1;
   }

   @Override
   public void run() {
      db.minecraft.q(new IV(this));
   }
}
