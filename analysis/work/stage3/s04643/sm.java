package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Date;

class sm implements Runnable {
   sm(sg var1) {
      this.MT = var1;
   }

   @Override
   public void run() {
      File[] var1 = sg.e(this.MT).listFiles(new sn(this));
      if (var1 != null && var1.length != 0) {
         for (File var5 : var1) {
            String var6 = var5.getName();
            if (afR.bcg.equals(var6)) {
               while (afR.bch) {
               }
            }

            agW var7;
            try {
               var7 = new agW(var5);
            } catch (Exception var20) {
               sg.qI().warn("Replay file " + var6 + " failed to load: " + var20.getMessage(), var20);
               var7 = null;
            }

            sg.a var8 = new sg.a(var5, var7, var6);
            if (!var8.Ne) {
               air var9 = air.currentVersion();

               try {
                  BufferedImage var10 = var8.MX.aAE().aAK();
                  if (var10 != null) {
                     var8.MY = var10;
                  }

                  aio var11 = var8.Na;
                  if (var11.getFileFormatVersion() != var9.getFileFormatVersion() || var11.getProtocolVersion() != db.minecraft.getProtocolVersion()) {
                     var8.Nf = var11.getProtocolVersion() != db.minecraft.getProtocolVersion();
                     var8.Ng = LC.b(
                        "(File version: {0}, expected {1}, MC version: {2}, expected {3})",
                        var11.getFileFormatVersion(),
                        var9.getFileFormatVersion(),
                        var11.aCo(),
                        db.getInstance().fr()
                     );
                  }

                  int var12 = var11.ke() / 1000;
                  int var13 = var12 / 3600;
                  int var14 = var12 / 60 % 60;
                  int var15 = var12 % 60;
                  var8.Nb = (var13 > 0 ? var13 + ":" : "") + (var14 < 10 ? "0" : "") + var14 + ":" + (var15 < 10 ? "0" : "") + var15;
                  var8.Nc = sg.wm().format(new Date(var11.getDate()));
                  sg.d(this.MT).add(var8);
               } catch (Exception var21) {
                  var8.Ne = true;
               } finally {
                  var8.MX.close();
               }
            } else {
               var8.Nb = "";
               sg.d(this.MT).add(var8);
            }

            var8.Nd = false;
         }

         db.minecraft.q(new so(this));
      }
   }
}
