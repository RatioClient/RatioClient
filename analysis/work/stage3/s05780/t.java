package net.badlion.clientcommon.util;
import mc.*;

import java.io.IOException;
import net.badlion.a.aBN;
import net.badlion.a.db;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.util.EntityUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class t {
   private static final Logger LOGGER = LogManager.getLogger(t.class);

   public static void c(String var0, cx<t.a> var1) {
      a(var0, 5, var1);
   }

   public static void a(String var0, int var1, cx<t.a> var2) {
      db.jp.l(new u(var1, var2, var0));
   }

   private static String get(String var0) {
      try {
         CloseableHttpResponse var1 = x.bAs().execute(new HttpGet(var0));
         Throwable var2 = null;

         try {
            if (var1.getStatusLine().getStatusCode() != 200) {
               LOGGER.error("[AssetUtil] Failed to execute web GET request on: " + var0 + ", encountered " + var1.getStatusLine().getStatusCode());
               return null;
            }

            if (var1.getEntity().getContentType() != null) {
               return EntityUtils.toString(var1.getEntity());
            }
         } catch (Throwable var15) {
            var2 = var15;
            throw var15;
         } finally {
            if (var1 != null) {
               if (var2 != null) {
                  try {
                     var1.close();
                  } catch (Throwable var14) {
                     var2.addSuppressed(var14);
                  }
               } else {
                  var1.close();
               }
            }
         }

         return null;
      } catch (IOException var17) {
         LOGGER.error("[AssetUtil] Failed to execute web GET request on: " + var0, var17);
         return null;
      }
   }

   private static int ie(int var0) {
      if (var0 <= 1) {
         return var0;
      } else {
         byte var1 = 1;
         byte var2 = 1;

         for (int var3 = 2; var3 < var0; var3++) {
            byte var4 = var1;
            var1 += var2;
            var2 = var4;
         }

         return var1;
      }
   }

   @aBN
   public static class a {
      private final boolean success;
      private final t.b error;
      private final String content;

      public a(String var1) {
         this.success = true;
         this.error = null;
         this.content = var1;
      }

      public a(t.b var1) {
         this.success = false;
         this.error = var1;
         this.content = null;
      }

      public boolean isSuccess() {
         return this.success;
      }

      public t.b bAr() {
         return this.error;
      }

      public String getContent() {
         return this.content;
      }
   }

   public static enum b {
      MAX_ATTEMPTS,
      INTERRUPTED;
   }
}
