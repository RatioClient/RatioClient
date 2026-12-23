package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;

class axw implements Runnable {
   axw(net.badlion.a.axv var1) {
      this.cmx = var1;
   }

   @Override
   public void run() {
      String var1 = db.getInstance().getWrapper().getPendingSpotifyUpdate();
      net.badlion.a.axv.a(this.cmx, false);
      if (var1 != null && !var1.isEmpty()) {
         axE var2 = (axE)db.iR.fromJson(var1, axE.class);
         if (!var2.error.equals("NO_ERROR")) {
            return;
         }

         long var3 = var2.timestamp;
         if (net.badlion.a.axv.a(this.cmx) > var3) {
            return;
         }

         if (net.badlion.a.axv.b(this.cmx).blr().blB() != var2.cmI) {
            return;
         }

         net.badlion.a.axv.a(this.cmx, var3);
         if (var2.cmJ == null) {
            net.badlion.a.axu var8 = net.badlion.a.axv.b(this.cmx).blq();
            var8.name = "";
            var8.artist = "";
            var8.cmp = 0.0;
            var8.image = "";
            net.badlion.a.axv.b(this.cmx).k(null);
            var8.cmq = 0.0;
            var8.cmr = false;
            axx var10 = net.badlion.a.axv.b(this.cmx).blp();
            var10.cmB = true;
            var10.premium = var2.cmK.premium;
            var10.cmz = false;
            var10.volume = 0;
            var10.cmy = "off";
            return;
         }

         net.badlion.a.axu var5 = net.badlion.a.axv.b(this.cmx).blq();
         var5.name = var2.cmJ.name;
         var5.artist = var2.cmJ.artist;
         var5.cmp = var2.cmJ.cmp;
         if (!net.badlion.a.axv.b(this.cmx).blt()) {
            long var6 = 0L;
            var5.cmq = var2.cmJ.cmq + var6;
            net.badlion.a.axv.b(this.cmx, System.currentTimeMillis());
         }

         var5.cmr = var2.cmJ.cmr;
         axx var9 = net.badlion.a.axv.b(this.cmx).blp();
         var9.cmB = true;
         var9.premium = var2.cmK.premium;
         var9.cmy = var2.cmK.cmy;
         if (!net.badlion.a.axv.b(this.cmx).bls()) {
            var9.volume = var2.cmK.volume;
         }

         var9.cmz = var2.cmK.cmz;
         if (var5.image == null || !var5.image.equals(var2.cmJ.image)) {
            var5.image = var2.cmJ.image;
            if (var5.image.equals("")) {
               net.badlion.a.axv.b(this.cmx).k(null);
            } else {
               BufferedImage var7 = net.badlion.clientcommon.util.j.kK(var5.image);
               net.badlion.a.axv.b(this.cmx).k(var7);
            }
         }
      }
   }
}
