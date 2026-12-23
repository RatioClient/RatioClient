package net.badlion.a;
import mc.*;

final class adJ implements Runnable {
   adJ(UP var1, Xl var2) {
      this.aWT = var1;
      this.aWU = var2;
   }

   @Override
   public void run() {
      this.aWT.f(this.aWU);
   }
}
