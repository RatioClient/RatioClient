package net.badlion.a;
import mc.*;


class HY implements Runnable {
    final HX akb;
   HY(HX var1) {
      this.akb = var1;
   }

   @Override
   public void run() {
      db.minecraft.q(new HZ(this));
   }
}
