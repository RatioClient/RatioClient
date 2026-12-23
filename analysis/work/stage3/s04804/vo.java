package net.badlion.a;
import mc.*;

class vo implements At.a {
   vo(uT var1, String var2) {
      this.PZ = var1;
      this.Qd = var2;
   }

   @Override
   public void onClick() {
      yM var1 = db.getInstance().fI().e(new uw(this.PZ, this.Qd));
      if (var1 != null) {
         var1.focus();
      }

      uT.f(this.PZ).o(0, 0, 0);
   }
}
