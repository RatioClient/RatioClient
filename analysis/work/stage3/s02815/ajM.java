package net.badlion.a;
import mc.*;

class ajM implements Runnable {
   ajM(ajI var1, int var2) {
      this.bpY = var1;
      this.bqb = var2;
   }

   @Override
   public void run() {
      ajI.c(this.bpY).addLast(this.bqb);
   }
}
