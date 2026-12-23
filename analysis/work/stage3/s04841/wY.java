package net.badlion.a;
import mc.*;

import java.util.List;

class wY implements Runnable {
   wY(wQ var1, List var2) {
      this.RF = var1;
      this.RJ = var2;
   }

   @Override
   public void run() {
      for (HT var2 : this.RJ) {
         wQ.d(this.RF).y(var2);
         wQ.e(this.RF).add(var2);
      }

      wQ.d(this.RF).Bl();
   }
}
