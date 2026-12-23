package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.imageio.ImageIO;

class aIz implements Runnable {
   aIz(aIv var1) {
      this.cBB = var1;
   }

   @Override
   public void run() {
      while (true) {
         aIM.a var1;
         try {
            var1 = this.cBB.cBz.take();
         } catch (InterruptedException var26) {
            return;
         }

         if (!var1.loaded) {
            HttpURLConnection var2 = null;

            try {
               var2 = (HttpURLConnection)new URL(var1.image_url).openConnection();
               var2.addRequestProperty("User-Agent", "Badlion Client");

               BufferedImage var3;
               try (InputStream var4 = var2.getInputStream()) {
                  var3 = ImageIO.read(var4);
               }

               if (var3 != null) {
                  if (var3.getWidth() > 4000 || var3.getHeight() > 4000) {
                     float var30 = Math.max(var3.getHeight(), var3.getWidth()) / 4000.0F;
                     int var31 = (int)(var3.getWidth() / var30);
                     int var6 = (int)(var3.getHeight() / var30);
                     BufferedImage var7 = new BufferedImage(var31, var6, 2);
                     var7.createGraphics().drawImage(var3, 0, 0, var31, var6, 0, 0, var3.getWidth(), var3.getHeight(), null, null);
                     var3 = var7;
                  }

                  db.minecraft.q(new aIA(this, var1, var3));
               }
            } catch (Exception var28) {
               aIv.eR().error("Failed to download screenshot ( " + var1.image_url + " )  : " + var28.getMessage(), var28);
               var1.loaded = true;
            } finally {
               if (var2 != null) {
                  var2.disconnect();
               }
            }
         }
      }
   }
}
