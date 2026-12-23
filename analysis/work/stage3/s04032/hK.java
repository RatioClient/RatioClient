package net.badlion.a;
import mc.*;

class hK implements At.a {
   hK(hm var1) {
      this.Ap = var1;
   }

   @Override
   public void onClick() {
      this.Ap.close();
      db.getInstance().fI().zW();
      yM var1 = db.getInstance().fI().k(wx.rb());
      if (var1 != null) {
         var1.g(hm.class);
      }
   }
}
