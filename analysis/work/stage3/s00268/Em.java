package net.badlion.a;
import mc.*;

class Em implements At.a {
   Em(El var1, Yq var2, boolean var3) {
      this.adA = var1;
      this.Gk = var2;
      this.adz = var3;
   }

   @Override
   public void onClick() {
      if (!this.Gk.isForceDisabled()) {
         yM var1 = db.getInstance().fI().k(nc.rb());
         if (var1 != null) {
            nc var2 = (nc)var1;
            if (El.a(this.adA) instanceof lQ) {
               var2.e(this.Gk, this.adz ? ((lQ)El.b(this.adA)).qT() : "");
            } else if (El.c(this.adA) instanceof hm) {
               Ef var3 = ((hm)El.d(this.adA)).oW();
               var2.e(this.Gk, this.adz ? var3.DI().qT() : "");
            } else if (El.e(this.adA) instanceof hL) {
               Ec var4 = ((hL)El.f(this.adA)).pa();
               var2.e(this.Gk, this.adz ? var4.qT() : "");
            }
         }
      }
   }
}
