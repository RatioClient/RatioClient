package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.imageio.ImageIO;

class aIx implements Runnable {
   aIx(aIv var1) {
      this.cBB = var1;
   }

   @Override
   public void run() {
      while (true) {
         aIM var1;
         try {
            var1 = this.cBB.cBy.take();
         } catch (InterruptedException var26) {
            return;
         }

         if (!var1.thumbnailLoaded) {
            HttpURLConnection var2 = null;

            try {
               var2 = (HttpURLConnection)new URL(var1.thumbnail).openConnection();
               var2.addRequestProperty("User-Agent", "Badlion Client");

               BufferedImage var3;
               try (InputStream var4 = var2.getInputStream()) {
                  var3 = ImageIO.read(var4);
               }

               if (var3 != null) {
                  if (var3.getWidth() > 180 || var3.getHeight() > 180) {
                     BufferedImage var30 = new BufferedImage(180, 180, 2);
                     var30.createGraphics().drawImage(var3, 0, 0, 180, 180, 0, 0, var3.getWidth(), var3.getHeight(), null, null);
                     var3 = var30;
                  }

                  db.minecraft.q(new aIy(this, var1, var3));
               }
            } catch (Exception var28) {
               aIv.eR().error("Failed to download thumbnail for pack " + var1.rp_id + " ( " + var1.thumbnail + " )  : " + var28.getMessage(), var28);
               var1.thumbnailLoaded = true;
            } finally {
               if (var2 != null) {
                  var2.disconnect();
               }
            }
         }
      }
   }
}
