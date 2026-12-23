package net.badlion.a;
import mc.*;

class rf implements At.a {
   rf(qZ var1) {
      this.LV = var1;
   }

   @Override
   public void onClick() {
      Yl var1 = db.getInstance().getWrapper().getActiveModProfile();
      db.getInstance().fI().f(new rE(var1));
   }
}
