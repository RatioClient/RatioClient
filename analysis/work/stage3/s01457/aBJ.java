package net.badlion.a;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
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

public class aBJ extends Thread {
   private static final String crW = "https://sessionserver.mojang.com/session/minecraft/profile/";
   private static final Logger LOGGER = LogManager.getLogger(aBJ.class);
   private final BlockingDeque<aBJ.c> crT = new LinkedBlockingDeque<>();
   private final Cache<UUID, String> blb = Caffeine.newBuilder().expireAfterWrite(2L, TimeUnit.MINUTES).build();
   private long crX = -1L;

   public aBJ() {
      super("UuidToNameThread");
   }

   public void a(UUID var1, aBJ.b var2) {
      this.a(var1, false, var2);
   }

   public void a(UUID var1, boolean var2, aBJ.b var3) {
      if (var1 != null && var3 != null) {
         String var4 = (String)this.blb.getIfPresent(var1);
         if (var4 != null) {
            var3.onLookupFinish(var1, var4);
         } else {
            if (var2) {
               this.crT.push(new aBJ.c(var1, var3));
            } else {
               this.crT.add(new aBJ.c(var1, var3));
            }
         }
      }
   }

   @Override
   public void run() {
      while (true) {
         if (this.crX != -1L && System.currentTimeMillis() < this.crX) {
            try {
               Thread.sleep(1000L);
            } catch (InterruptedException var28) {
            }
         } else {
            this.crX = -1L;
            aBJ.c var1 = this.crT.peek();
            if (var1 != null) {
               try {
                  String var2 = "https://sessionserver.mojang.com/session/minecraft/profile/" + var1.uuid.toString().replace("-", "");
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
                  } catch (Throwable var31) {
                     var6 = var31;
                     throw var31;
                  } finally {
                     if (var5 != null) {
                        if (var6 != null) {
                           try {
                              var5.close();
                           } catch (Throwable var30) {
                              var6.addSuppressed(var30);
                           }
                        } else {
                           var5.close();
                        }
                     }
                  }

                  if (var4 == 429) {
                     LOGGER.info("Hit rate limit! {}", this.crT.size());
                     this.crX = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(65L);
                  } else if (var4 == 200 && var3 != null) {
                     aBJ.a var35 = (aBJ.a)db.iR.fromJson(var3, aBJ.a.class);
                     if (var35.id != null && var35.name != null) {
                        var1.success = true;
                        this.blb.put(var1.uuid, var35.name);
                        var1.crY.onLookupFinish(var1.uuid, var35.name);
                        LOGGER.info("Success: {}, {}", var1.uuid, var35.name);
                     } else {
                        LOGGER.info("Null response: {}", var3);
                     }
                  } else {
                     LOGGER.info("Failure: {}, {}", var4, var3);
                  }
               } catch (Exception var33) {
                  LOGGER.info("Error: " + var33.getMessage());
               } finally {
                  if (var1.success || ++var1.crV == 3) {
                     this.crT.remove();
                     var1.crY.ha(var1.success);
                  }
               }
            }

            try {
               Thread.sleep(500L);
            } catch (InterruptedException var29) {
               var29.printStackTrace();
               return;
            }
         }
      }
   }

   @aBN
   private static class a {
      private String id;
      private String name;
   }

   public interface b {
      void onLookupFinish(UUID var1, String var2);

      default void ha(boolean var1) {
      }
   }

   private static class c {
      private final UUID uuid;
      private final aBJ.b crY;
      private int crV = 0;
      private boolean success = false;

      public c(UUID var1, aBJ.b var2) {
         this.uuid = var1;
         this.crY = var2;
      }
   }
}
