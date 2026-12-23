package net.badlion.a;
import mc.*;

class nH implements At.a {
   nH(nG var1) {
      this.Ho = var1;
   }

   @Override
   public void onClick() {
      this.Ho.close();
      yM var1 = db.getInstance().fI().k(nc.rb());
      if (var1 != null) {
         ((nc)var1).d(db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons());
      }
   }
}
