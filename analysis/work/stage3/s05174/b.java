package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining;
import mc.*;

import java.io.BufferedReader;
import net.badlion.a.apN;
import net.badlion.a.apO;
import net.badlion.a.db;
import net.badlion.clientcommon.util.x;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;

class b implements Runnable {
   b(a var1) {
      this.bzS = var1;
   }

   @Override
   public void run() {
      a.access$000().debug("[GemstoneMiningProfit] Getting Bazaar data from server...");
      HttpGet var1 = new HttpGet("https://api.hypixel.net/skyblock/bazaar");
      var1.setHeader("User-Agent", "BadlionClient " + db.getInstance().getWrapper().getBlcVersion());

      try {
         CloseableHttpResponse var2 = x.bAs().execute(var1);
         Throwable var3 = null;

         try {
            a.access$000().debug("[GemstoneMiningProfit] Got response code " + var2.getStatusLine().getStatusCode());

            try (BufferedReader var4 = x.j(var2.getEntity().getContent())) {
               apO var6 = (apO)db.iR.fromJson(var4, apO.class);

               for (String var10 : a.aPc()) {
                  apN var11 = var6.products.get("FINE_" + var10 + "_GEM");
                  if (var11 != null) {
                     a.a(this.bzS).put(var10, var11.quickStatus.sellPrice);
                  }
               }
            }
         } catch (Throwable var37) {
            var3 = var37;
            throw var37;
         } finally {
            if (var2 != null) {
               if (var3 != null) {
                  try {
                     var2.close();
                  } catch (Throwable var33) {
                     var3.addSuppressed(var33);
                  }
               } else {
                  var2.close();
               }
            }
         }
      } catch (Exception var39) {
         a.access$000().warn("[GemstoneMiningProfit] Failed to get bazaar data from the server: " + var39.getMessage());
      }
   }
}
