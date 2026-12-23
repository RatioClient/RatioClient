package net.badlion.a;
import mc.*;

import java.util.Locale;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.util.EntityUtils;

class dc implements Runnable {
   dc(db var1) {
      this.kU = var1;
   }

   @Override
   public void run() {
      int var1 = 3;
      boolean var2 = false;

      while (var1-- > 0) {
         try {
            HttpGet var3 = new HttpGet("https://pc.realms.minecraft.net/mco/client/compatible");
            VL var4 = db.minecraft.lT();
            var3.setHeader(
               "Cookie",
               String.format(
                  Locale.ROOT,
                  "sid=token:%s:%s;user=%s;version=%s",
                  var4.getToken(),
                  var4.getPlayerUUID().toString().replaceAll("-", ""),
                  var4.getUsername(),
                  db.minecraft.getVersionName()
               )
            );
            CloseableHttpResponse var5 = net.badlion.clientcommon.util.x.bAs().execute(var3);
            Throwable var6 = null;

            try {
               if (var5.getStatusLine().getStatusCode() < 300) {
                  String var7 = EntityUtils.toString(var5.getEntity());
                  if (var7.equals("COMPATIBLE")) {
                     db.a(this.kU, true);
                     db.eR().info("Version supports Realms!");
                  } else {
                     db.eR().info("Version doesn't support Realms!");
                  }

                  var2 = true;
                  break;
               }

               db.eR().error("Failed to verify realms support: " + var5.getStatusLine().getStatusCode() + " >> " + var5.getStatusLine().getReasonPhrase());
            } catch (Throwable var20) {
               var6 = var20;
               throw var20;
            } finally {
               if (var5 != null) {
                  if (var6 != null) {
                     try {
                        var5.close();
                     } catch (Throwable var19) {
                        var6.addSuppressed(var19);
                     }
                  } else {
                     var5.close();
                  }
               }
            }
         } catch (Exception var22) {
            db.eR().error("Failed to verify if version supports realms! Attempts left: " + var1);
            db.eR().catching(var22);
         }

         try {
            Thread.sleep(1000L);
         } catch (Exception var18) {
         }
      }

      if (!var2) {
         db.a(this.kU, db.a(this.kU).isRealms());
      }

      db.minecraft.q(new dd(this));
   }
}
