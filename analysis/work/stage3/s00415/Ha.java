package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.concurrent.Callable;

class Ha implements Callable<BufferedImage> {
   Ha(GZ var1) {
      this.aiL = var1;
   }

   public BufferedImage Fr() {
      try {
         if (GU.g(this.aiL.aiJ)) {
            return null;
         } else {
            GU.a(this.aiL.aiJ, true);
            BufferedImage var1 = net.badlion.clientcommon.util.j.kK(this.aiL.aiK);
            if (var1 == null) {
               throw new IOException("ImageIO#read() returned null");
            } else {
               if (var1.getWidth() > 80 || var1.getHeight() > 70) {
                  BufferedImage var2 = new BufferedImage(80, 70, 2);
                  var2.createGraphics().drawImage(var1, 0, 0, 80, 70, 0, 0, var1.getWidth(), var1.getHeight(), null, null);
                  var1 = var2;
               }

               db.jl.e(GU.d(this.aiL.aiJ), var1);
               return var1;
            }
         }
      } catch (Exception var3) {
         GU.Fp()
            .warn(
               "Failed to load mod profile icon for '" + GU.e(this.aiL.aiJ).getName() + "' (" + GU.e(this.aiL.aiJ).randomUUID() + "): " + var3.getMessage(),
               var3
            );
         return null;
      }
   }
}
