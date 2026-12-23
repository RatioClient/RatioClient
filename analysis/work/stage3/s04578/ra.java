package net.badlion.a;
import mc.*;

class ra implements At.a {
   ra(qZ var1) {
      this.LV = var1;
   }

   @Override
   public void onClick() {
      db.getInstance().getWrapper().getModProfileManager().aob();
      this.LV.close();
      yM var1 = db.getInstance().fI().k(qW.rb());
      var1.b(this.LV.zH());
   }
}
