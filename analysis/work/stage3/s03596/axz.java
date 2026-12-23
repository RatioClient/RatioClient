package net.badlion.a;
import mc.*;

class axz implements Runnable {
   axz(axy var1) {
      this.cmD = var1;
   }

   @Override
   public void run() {
      axB var1 = new axB();
      var1.type = "ping";
      var1.cmH = axy.a(this.cmD);

      try {
         db.getInstance().getWrapper().spotifyRequest(db.iR.toJson(var1));
      } catch (Exception var3) {
         axy.eR().info("[Music] Error pinging spotify service.");
         axy.eR().catching(var3);
      }
   }
}
