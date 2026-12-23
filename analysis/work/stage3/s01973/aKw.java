package net.badlion.a;
import mc.*;

class aKw implements Runnable {
   aKw(aKv var1, aeU var2) {
      this.cKR = var1;
      this.cKQ = var2;
   }

   @Override
   public void run() {
      String var1 = this.cKQ.get();
      if (var1 != null) {
         String var2 = this.cKR.a(aKv.a(this.cKR)) + "|" + var1;
         OD var3 = db.getInstance().fl().Rx();
         var3.dm(var2);
      }
   }
}
