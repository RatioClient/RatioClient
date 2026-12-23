package net.badlion.clientcommon.util;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.gson.JsonObject;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import net.badlion.a.db;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.util.EntityUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bq {
   private static final Logger LOGGER = LogManager.getLogger(bq.class);
   private static final Cache<String, Pair<String, UUID>> cHf = Caffeine.newBuilder().expireAfterAccess(10L, TimeUnit.MINUTES).build();

   public static Optional<Pair<String, UUID>> mz(String var0) {
      Pair var1 = (Pair)cHf.getIfPresent(var0.toLowerCase(Locale.ROOT));
      if (var1 != null) {
         return Optional.of(var1);
      } else {
         try {
            HttpGet var2 = new HttpGet("https://api.mojang.com/users/profiles/minecraft/" + var0);

            try {
               CloseableHttpResponse var3 = x.bAs().execute(var2);
               Throwable var4 = null;

               Optional var11;
               try {
                  HttpEntity var5 = var3.getEntity();
                  Header var6 = var5.getContentType();
                  if (var6 == null) {
                     return Optional.empty();
                  }

                  String var7 = EntityUtils.toString(var5);
                  JsonObject var8 = (JsonObject)db.iR.fromJson(var7, JsonObject.class);
                  if (!var8.has("id")) {
                     return Optional.empty();
                  }

                  String var9 = var8.get("id").getAsString();
                  if (var9.length() != 36) {
                     var9 = var9.replaceAll("(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})", "$1-$2-$3-$4-$5");
                  }

                  String var10 = var8.get("name").getAsString();
                  cHf.put(var0.toLowerCase(Locale.ROOT), var1 = Pair.of(var10, UUID.fromString(var9)));
                  var11 = Optional.of(var1);
               } catch (Throwable var23) {
                  var4 = var23;
                  throw var23;
               } finally {
                  if (var3 != null) {
                     if (var4 != null) {
                        try {
                           var3.close();
                        } catch (Throwable var22) {
                           var4.addSuppressed(var22);
                        }
                     } else {
                        var3.close();
                     }
                  }
               }

               return var11;
            } catch (Exception var25) {
               LOGGER.warn("Failed to fetch UUID from username via Mojang: " + var25.getMessage());
            }
         } catch (Exception var26) {
            LOGGER.warn("Failed to fetch UUID from username via Mojang: " + var26.getMessage());
         }

         return Optional.empty();
      }
   }
}
