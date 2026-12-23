package net.badlion.a;
import mc.*;

class FX implements At.a {
   FX(FW var1, net.badlion.clientcommon.util.bo var2) {
      this.ahb = var1;
      this.agi = var2;
   }

   @Override
   public void onClick() {
      this.agi.w(this.ahb.GR);
      String var1 = this.agi.getName().equals("Favorites") ? "Default" : "Favorites";
      net.badlion.clientcommon.util.bo var2 = db.getInstance().getActiveModProfile().getModCategories().my(var1);
      var2.s(this.ahb.GR);
      this.ahb.GR.setFavorite("Favorites".equals(var2.getName()));
      nc var3 = db.getInstance().fI().r(nc.rb());
      var3.sa();
      var3.sh();
   }
}
