package net.badlion.a;
import mc.*;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

class aFY implements Runnable {
   aFY(aFX var1, File var2, String var3, net.badlion.clientcommon.util.cx var4, net.badlion.clientcommon.util.cx var5) {
      this.czx = var1;
      this.czu = var2;
      this.Lg = var3;
      this.czv = var4;
      this.czw = var5;
   }

   @Override
   public void run() {
      if (!this.czu.exists() && !this.czu.mkdirs()) {
         aFX.access$000().error("Failed to make datapacks dir!");
      }

      String[] var1 = this.Lg.split("/");
      if (var1.length == 0) {
         aFX.access$000().info("File download failed because an invalid url has been provided.");
         this.czv.update(false);
      } else {
         String var2 = var1[var1.length - 1];
         String var3 = this.czu.getPath() + "/" + var2.replace("+", " ");
         File var4 = new File(var3);
         if (var4.exists()) {
            this.czv.update(true);
         } else {
            String var5 = this.Lg.replace(var2, "");

            try {
               var5 = var5 + URLEncoder.encode(this.Lg.replace(var5, ""), "UTF-8");
            } catch (UnsupportedEncodingException var55) {
               aFX.access$000().error("Failed while encoding the url: " + var55.getMessage());
               return;
            }

            HttpURLConnection var6 = null;
            this.czw.update(LC.b("Downloading..."));

            try {
               var6 = (HttpURLConnection)new URL(var5).openConnection();
               var6.addRequestProperty("User-Agent", "Badlion Client");

               try (
                  FileOutputStream var7 = new FileOutputStream(var3);
                  InputStream var9 = var6.getInputStream();
               ) {
                  byte[] var11 = new byte[4096];

                  int var12;
                  while ((var12 = var9.read(var11)) > 0) {
                     var7.write(var11, 0, var12);
                  }
               } catch (Exception var60) {
                  aFX.access$000().error("Failed while downloading: " + var60.getMessage());
               }
            } catch (Exception var61) {
               aFX.access$000().error("Failed to download file (" + var2 + ") : " + var61.getMessage(), var61);
            } finally {
               if (var6 != null) {
                  var6.disconnect();
               }
            }

            if (var4.exists()) {
               this.czv.update(true);
            } else {
               this.czv.update(false);
            }
         }
      }
   }
}
