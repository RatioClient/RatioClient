package net.badlion.a;
import mc.*;

class sI implements At.a {
   sI(sA var1) {
      this.NK = var1;
   }

   @Override
   public void onClick() {
      agC var1 = db.getInstance().fC().ayj().azl();
      ahE var2 = var1.aAn();
      if (sA.a(this.NK).FH() == null) {
         long var3 = sA.a(this.NK).getLongValue();
         if (sA.e(var3)) {
            return;
         }

         var1.c(var3, (int)sA.d(this.NK).getLongValue());
      } else {
         var1.b(var2, sA.a(this.NK).FH());
         sA.a(this.NK).FE();
      }

      var2.aBa();
   }
}
