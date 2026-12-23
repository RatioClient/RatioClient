package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.imageio.ImageIO;

class aAk implements Runnable {
   aAk(aAj var1) {
      this.cqe = var1;
   }

   @Override
   public void run() {
      while (true) {
         aAj.a var1;
         try {
            var1 = (aAj.a)aAj.a(this.cqe).take();
         } catch (InterruptedException var26) {
            return;
         }

         HttpURLConnection var2 = null;

         try {
            var2 = (HttpURLConnection)new URL(var1.getUrl()).openConnection();

            BufferedImage var3;
            try (InputStream var4 = var2.getInputStream()) {
               var3 = this.cqe.l(ImageIO.read(var4));
            }

            if (var3 != null) {
               db.minecraft.q(new aAl(this, var1, var3));
            }
         } catch (Throwable var28) {
            aAj.vV().error("Failed to download HD skin! ( " + var1.getUrl() + " )  : " + var28.getMessage(), var28);
         } finally {
            if (var2 != null) {
               var2.disconnect();
            }
         }
      }
   }
}
