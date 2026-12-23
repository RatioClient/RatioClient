package net.badlion.a;
import mc.*;

class Fy implements At.a {
   Fy(Fu var1, net.badlion.clientcommon.util.bo var2) {
      this.agg = var1;
      this.agi = var2;
   }

   @Override
   public void onClick() {
      this.agi.w(this.agg.GR);
      String var1 = this.agi.getName().equals("Favorites") ? "Default" : "Favorites";
      net.badlion.clientcommon.util.bo var2 = db.getInstance().getWrapper().getActiveModProfile().getModCategories().my(var1);
      var2.u(this.agg.GR);
      this.agg.GR.setFavorite("Favorites".equals(var2.getName()));
      this.agg.GV.sa();
      this.agg.GV.sh();
   }
}
