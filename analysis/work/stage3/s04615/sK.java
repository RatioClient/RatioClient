package net.badlion.a;
import mc.*;

class sK implements At.a {
   sK(sA var1) {
      this.NK = var1;
   }

   @Override
   public void onClick() {
      agC var1 = db.getInstance().fC().ayj().azl();
      if (sA.a(this.NK).FI() == null) {
         long var2 = sA.a(this.NK).getLongValue();
         aho var4 = new aho(var2, "");
         var1.a(var4);
         db.getInstance().fI().d(new ua(sA.a(this.NK).FD(), var4), true);
      } else {
         var1.aBj().remove(sA.a(this.NK).FI());
         sA.a(this.NK).FE();
      }
   }
}
