package net.badlion.a;
import mc.*;

class kn implements At.a {
   kn(kj var1) {
      this.CK = var1;
   }

   @Override
   public void onClick() {
      try {
         yM var1 = db.getInstance().fI().l(wx.rb());
         if (var1 instanceof wx) {
            ((wx)var1).b(wF.EMOTES);
            var1.b(this.CK);
         }
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }
}
