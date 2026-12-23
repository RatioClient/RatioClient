package net.badlion.a;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.gson.JsonObject;
import java.util.UUID;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.util.EntityUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aBH extends Thread {
   private static final Logger LOGGER = LogManager.getLogger(aBH.class);
   private static final String crP = "https://pvptiers-api.badlion.net/?uuid=%s&gamemode=%s";
   private static final String crQ = "stop";
   private static final Byte crR = (byte)1;
   private final Cache<UUID, String> blb = Caffeine.newBuilder().expireAfterWrite(15L, TimeUnit.MINUTES).build();
   private final Cache<UUID, Byte> crS = Caffeine.newBuilder().expireAfterWrite(7L, TimeUnit.SECONDS).build();
   private final BlockingDeque<aBH.a> crT = new LinkedBlockingDeque<>();

   public aBH() {
      super("SkillTierThread");
   }

   public afg a(UUID var1, net.badlion.a.afh var2) {
      String var3 = (String)this.blb.getIfPresent(var1);
      if (var3 == null) {
         this.crS.put(var1, crR);
         this.crT.add(new aBH.a(var1, var2));
         this.blb.put(var1, "stop");
         return null;
      } else if (var3.equals("stop")) {
         this.crS.put(var1, crR);
         return null;
      } else {
         return afg.fromString(var3);
      }
   }

   @Override
   public void run() {
      while (true) {
         aBH.a var1 = this.crT.peek();
         if (var1 != null) {
            if (this.crS.getIfPresent(var1.uuid) == null) {
               this.crT.remove();
               continue;
            }

            try {
               String var2 = String.format(
                  "https://pvptiers-api.badlion.net/?uuid=%s&gamemode=%s", var1.uuid.toString().replace("-", ""), var1.crU.getApiName()
               );
               String var3 = null;
               CloseableHttpResponse var5 = net.badlion.clientcommon.util.x.bAs().execute(new HttpGet(var2));
               Throwable var6 = null;

               int var4;
               try {
                  var4 = var5.getStatusLine().getStatusCode();
                  HttpEntity var7 = var5.getEntity();
                  Header var8 = var7.getContentType();
                  if (var8 != null) {
                     var3 = EntityUtils.toString(var7);
                  }
               } catch (Throwable var28) {
                  var6 = var28;
                  throw var28;
               } finally {
                  if (var5 != null) {
                     if (var6 != null) {
                        try {
                           var5.close();
                        } catch (Throwable var27) {
                           var6.addSuppressed(var27);
                        }
                     } else {
                        var5.close();
                     }
                  }
               }

               if (var4 == 200 && var3 != null) {
                  JsonObject var32 = (JsonObject)db.iR.fromJson(var3, JsonObject.class);
                  if (var32.has("tier")) {
                     String var33 = var32.get("tier").getAsString();
                     var1.success = true;
                     this.blb.put(var1.uuid, var33);
                  }

                  LOGGER.info("Got skill tier {} for {}", var3, var1.uuid);
               } else {
                  LOGGER.info("Failure: {}, {}, {}", var4, var3, var1.uuid);
               }
            } catch (Exception var30) {
               LOGGER.throwing(var30);
            } finally {
               if (var1.success || ++var1.crV == 3) {
                  this.crT.remove();
               }
            }
         }

         try {
            Thread.sleep(200L);
         } catch (InterruptedException var26) {
            LOGGER.throwing(var26);
            return;
         }
      }
   }

   private static class a {
      private final UUID uuid;
      private final net.badlion.a.afh crU;
      private int crV = 0;
      private boolean success = false;

      public a(UUID var1, net.badlion.a.afh var2) {
         this.uuid = var1;
         this.crU = var2;
      }
   }
}
