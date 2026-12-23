package net.badlion.a;
import mc.*;

class asR implements Runnable {
   asR(asQ var1, Vg var2, int var3) {
      this.bYg = var1;
      this.bYe = var2;
      this.bYf = var3;
   }

   @Override
   public void run() {
      if (this.bYe.isEmpty() || this.bYe.getStackSize() == 0) {
         asQ.a(this.bYg).remove(this.bYf);
      }
   }
}
