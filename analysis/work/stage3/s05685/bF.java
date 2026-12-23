package net.badlion.clientcommon.util;
import mc.*;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import net.badlion.a.aBZ;
import net.badlion.a.aCd;
import net.badlion.a.aCi;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bF {
   private static final Logger LOGGER = LogManager.getLogger(bF.class);
   private static final bF cIp = new bF();
   private final AtomicBoolean cIq = new AtomicBoolean(false);
   private final AtomicLong cIr = new AtomicLong(-1L);

   private bF() {
   }

   public void bCB() {
      this.W(new bG(this));
   }

   public void W(Runnable var1) {
      if (this.cIq.compareAndSet(false, true) && System.currentTimeMillis() - 3000L > this.cIr.get()) {
         db.jp.l(new bH(this, var1));
      } else {
         var1.run();
      }
   }

   public void bCC() {
      int var1 = 1;

      while (true) {
         LOGGER.debug("Calling getWebPermissions()");
         String var2 = db.getInstance().getWrapper().getWebPermissions();
         LOGGER.debug("Received json in permissionworker: " + var2);
         JsonObject var3 = new JsonParser().parse(var2).getAsJsonObject();
         if (!var3.has("error") && var3.has("permissions")) {
            List var8 = db.getInstance().getWrapper().getPermissions();

            for (JsonElement var6 : var3.get("permissions").getAsJsonArray()) {
               LOGGER.debug("Adding permission: " + var6.getAsString());
               var8.add(var6.getAsString());
            }

            if (var8.contains("insider")) {
               db.jF.a(aBZ.BLC, new aCi(aBZ.BLC, "Premium", "LC:INSIDER", "prem_256.png"));
            } else {
               Iterator var9 = db.jF.MM().get(aBZ.BLC).iterator();

               while (var9.hasNext()) {
                  if ("Premium".equals(((aCd)var9.next()).getName())) {
                     var9.remove();
                  }
               }
            }

            return;
         }

         int var4 = this.ie(var1);

         try {
            Thread.sleep(var4 * 1000);
         } catch (InterruptedException var7) {
            var7.printStackTrace();
         }

         if (var4 < 210) {
            var1++;
         }
      }
   }

   private int ie(int var1) {
      if (var1 <= 1) {
         return var1;
      } else {
         byte var2 = 1;
         byte var3 = 1;

         for (int var4 = 2; var4 < var1; var4++) {
            byte var5 = var2;
            var2 += var3;
            var3 = var5;
         }

         return var2;
      }
   }

   public static bF bCD() {
      return cIp;
   }
}
