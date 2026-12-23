package net.badlion.a;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.util.EntityUtils;

public class aeZ {
   private final Cache<String, String> baR = Caffeine.newBuilder().expireAfterAccess(10L, TimeUnit.MINUTES).build();
   private final Cache<String, ArrayList<aeW>> baS = Caffeine.newBuilder().expireAfterAccess(10L, TimeUnit.MINUTES).build();

   public ArrayList<aeW> fJ(String var1) {
      ArrayList var2 = new ArrayList();
      String var3 = this.fL(var1);
      if (var3 != null && !var3.isEmpty()) {
         return this.fK(var3);
      } else {
         var2.add(new aeW(WY.RED + LC.b("No names found for \"{0}\"", var1), -1L));
         return var2;
      }
   }

   public ArrayList<aeW> fK(String var1) {
      ArrayList var2 = new ArrayList();
      ArrayList var3 = (ArrayList)this.baS.getIfPresent(var1);
      if (var3 != null) {
         return var3;
      } else {
         String var4 = this.fM("https://api.mojang.com/user/profiles/" + var1 + "/names");
         JsonArray var5 = new JsonParser().parse(var4).getAsJsonArray();
         if (var5.size() == 0) {
            return var2;
         } else {
            for (int var6 = var5.size() - 1; var6 >= 0; var6--) {
               JsonObject var7 = var5.get(var6).getAsJsonObject();
               String var8 = var7.get("name").getAsString();
               Long var9 = -1L;
               if (var7.get("changedToAt") != null) {
                  var9 = var7.get("changedToAt").getAsLong();
               }

               var2.add(new aeW(var8, var9));
            }

            this.baS.put(var1, var2);
            return var2;
         }
      }
   }

   private String fL(String var1) {
      String var2 = (String)this.baR.getIfPresent(var1);
      if (var2 != null) {
         return var2;
      } else {
         String var3 = this.fM("https://api.mojang.com/users/profiles/minecraft/" + var1);
         if (var3.isEmpty()) {
            return null;
         } else {
            JsonElement var4 = new JsonParser().parse(var3);
            String var5 = var4.getAsJsonObject().get("id").getAsString();
            this.baR.put(var1, var5);
            return var5;
         }
      }
   }

   private String fM(String var1) {
      HttpGet var2 = new HttpGet(var1);

      try {
         CloseableHttpResponse var3 = net.badlion.clientcommon.util.x.bAs().execute(var2);
         Throwable var4 = null;

         String var8;
         try {
            HttpEntity var5 = var3.getEntity();
            Header var6 = var5.getContentType();
            if (var6 == null) {
               return "";
            }

            String var7 = EntityUtils.toString(var5);
            var8 = var7;
         } catch (Throwable var19) {
            var4 = var19;
            throw var19;
         } finally {
            if (var3 != null) {
               if (var4 != null) {
                  try {
                     var3.close();
                  } catch (Throwable var18) {
                     var4.addSuppressed(var18);
                  }
               } else {
                  var3.close();
               }
            }
         }

         return var8;
      } catch (Exception var21) {
         return "";
      }
   }
}
