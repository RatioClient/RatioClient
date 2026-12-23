package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import org.apache.commons.io.FileUtils;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class cw implements Runnable {
   private static final Logger LOGGER = LogManager.getLogger(cw.class);
   private final Ly.b hM;
   private final bma hN;

   public cw(bma var1, Ly.b var2) {
      this.hN = var1;
      this.hM = var2;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void run() {
      switch (this.hM) {
         case SKIN_IMAGE:
            this.eL();
            break;
         case SKIN_CACHE:
            this.eM();
      }
   }

   private void eL() {
      LOGGER.debug("Downloading http texture from {} to {}", new Object[]{this.hN.j, this.hN.i});

      try {
         CloseableHttpResponse var1 = net.badlion.clientcommon.util.x.bAs().execute(new HttpGet(this.hN.j));
         Throwable var2 = null;

         try {
            BufferedImage var3;
            if (this.hN.i != null) {
               FileUtils.copyInputStreamToFile(var1.getEntity().getContent(), this.hN.i);
               var3 = ImageIO.read(this.hN.i);
            } else {
               var3 = bml.a(var1.getEntity().getContent());
            }

            if (this.hN.k != null) {
               var3 = this.hN.k.a(var3);
            }

            this.hN.a(var3);
         } catch (Throwable var12) {
            var2 = var12;
            throw var12;
         } finally {
            if (var1 != null) {
               if (var2 != null) {
                  try {
                     var1.close();
                  } catch (Throwable var11) {
                     var2.addSuppressed(var11);
                  }
               } else {
                  var1.close();
               }
            }
         }
      } catch (Exception var14) {
         LOGGER.error("Couldn't download http texture: " + var14.getClass().getName() + ": " + var14.getMessage());
      }
   }

   private void eM() {
      LOGGER.debug("Loading http texture from local cache ({})", this.hN.i);

      try {
         BufferedImage var1 = ImageIO.read(this.hN.i);
         if (this.hN.k != null) {
            var1 = this.hN.k.a(var1);
         }

         this.hN.a(var1);
      } catch (IOException var2) {
         LOGGER.error("Couldn't load skin " + this.hN.i, var2);
         this.eL();
      }
   }
}
