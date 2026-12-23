package net.badlion.a;
import mc.*;

class iM implements At.a {
   iM(iE var1) {
      this.Bx = var1;
   }

   @Override
   public void onClick() {
      yM var1 = db.getInstance().fI().l(wx.rb());
      if (var1 != null) {
         wx var2 = (wx)var1;
         var2.b(this.Bx);
         var2.b(wF.FRIENDS);
      }
   }
}
