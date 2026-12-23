package net.badlion.a;
import mc.*;

class lS implements Runnable {
   lS(lQ var1) {
      this.Ed = var1;
   }

   @Override
   public void run() {
      try {
         lQ.a(lQ.a(this.Ed), lQ.b(this.Ed));
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }
}
