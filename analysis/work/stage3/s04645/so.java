package net.badlion.a;
import mc.*;

class so implements Runnable {
   so(sm var1) {
      this.MU = var1;
   }

   @Override
   public void run() {
      sg.a(this.MU.MT, false);
      sg.b(this.MU.MT, true);
      if (sg.a(this.MU.MT) == null && !sg.d(this.MU.MT).isEmpty()) {
         sg.a(this.MU.MT, (sg.a)sg.d(this.MU.MT).get(0));
      }
   }
}
