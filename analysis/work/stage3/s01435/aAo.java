package net.badlion.a;
import mc.*;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.Future;
import javax.imageio.ImageIO;
import org.apache.commons.codec.binary.Base64;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.util.EntityUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class aAo {
   private static final Logger LOGGER = LogManager.getLogger(aAo.class);
   private static final String cqk = "https://api.minecraftservices.com/minecraft/profile/skins";
   private static final String cql = "https://sessionserver.mojang.com/session/minecraft/profile/";
   private static final String cqm = "?unsigned=false";
   private static final String cqn = "https://api.mojang.com/users/profiles/minecraft/";
   private static final File cqo = new File(db.minecraft.UE(), "badlion_skins.json");
   private WJ WC;
   private BufferedImage cqj;
   private aAn.a variant;

   public void i(Set<aAn> var1) {
      db.jp.l(new aAp(this, var1));
   }

   public Future<Set<aAn>> bpf() {
      return db.jp.b(new aAq(this));
   }

   public boolean c(@NotNull aAn var1) {
      try {
         String var2 = Long.toHexString(System.currentTimeMillis());
         HttpURLConnection var3 = (HttpURLConnection)new URL("https://api.minecraftservices.com/minecraft/profile/skins").openConnection();
         var3.setRequestMethod("POST");
         var3.setDoOutput(true);
         var3.setDoInput(true);
         var3.setRequestProperty("User-Agent", "BadlionClient " + db.getInstance().getWrapper().getBlcVersion());
         var3.setRequestProperty("Authorization", "Bearer " + db.minecraft.lT().getToken());
         var3.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + var2);
         var3.connect();

         try (DataOutputStream var4 = new DataOutputStream(var3.getOutputStream())) {
            var4.writeBytes("--" + var2 + "\r\n");
            var4.writeBytes("Content-Disposition: form-data; name=\"variant\"\r\n\r\n");
            var4.writeBytes(var1.bpa() + "\r\n");
            var4.writeBytes("--" + var2 + "\r\n");
            var4.writeBytes("Content-Disposition: form-data; name=\"file\"; filename=\"skin.png\"\r\n");
            var4.writeBytes("Content-Type: image/png\r\n\r\n");
            ByteArrayOutputStream var6 = new ByteArrayOutputStream();
            ImageIO.write(var1.getImage(), "png", var6);
            var4.write(var6.toByteArray());
            var4.writeBytes("\r\n");
            var4.writeBytes("--" + var2 + "--\r\n");
         }

         int var18 = var3.getResponseCode();
         if (var18 != 200) {
            LOGGER.error("Failed to changed skin response was not ok {}", var18);
         }

         return var18 == 200;
      } catch (IOException var17) {
         LOGGER.error("Something went wrong changing skin", var17);
         return false;
      }
   }

   @Nullable
   public aAn lq(@NotNull String var1) {
      String var2 = this.ls(var1);
      return this.lr(var2);
   }

   @Nullable
   public aAn lr(String var1) {
      if (var1 == null) {
         return null;
      } else {
         HttpGet var2 = new HttpGet("https://sessionserver.mojang.com/session/minecraft/profile/" + var1 + "?unsigned=false");
         var2.setHeader("User-Agent", "BadlionClient " + db.getInstance().getWrapper().getBlcVersion());

         try {
            CloseableHttpResponse var3 = net.badlion.clientcommon.util.x.bAs().execute(var2);
            Throwable var4 = null;

            try {
               int var5 = var3.getStatusLine().getStatusCode();
               if (var5 != 200) {
                  LOGGER.error("Something went wrong fetching user profile request {}", var5);
                  return null;
               } else {
                  String var6 = EntityUtils.toString(var3.getEntity());
                  JsonObject var7 = new JsonParser().parse(var6).getAsJsonObject();
                  String var8 = var7.get("name").getAsString();
                  JsonArray var9 = var7.get("properties").getAsJsonArray();
                  String var10 = null;

                  for (JsonElement var12 : var9) {
                     JsonObject var13 = var12.getAsJsonObject();
                     String var14 = var13.get("name").getAsString();
                     if (var14.equals("textures")) {
                        var10 = var13.get("value").getAsString();
                        break;
                     }
                  }

                  if (var10 == null) {
                     LOGGER.error("Failed to get skin value property");
                     return null;
                  } else {
                     String var40 = new String(Base64.decodeBase64(var10), StandardCharsets.UTF_8);
                     JsonObject var42 = new JsonParser().parse(var40).getAsJsonObject();
                     JsonObject var43 = var42.getAsJsonObject("textures");
                     JsonObject var44 = var43.getAsJsonObject("SKIN");
                     String var15 = var44.get("url").getAsString();
                     String var16 = var15.lastIndexOf("/") == -1 ? var15 : var15.substring(var15.lastIndexOf("/") + 1);

                     int var18;
                     BufferedImage var45;
                     try {
                        var45 = net.badlion.clientcommon.util.x.b(new URL(var15));
                        var18 = Arrays.hashCode(net.badlion.clientcommon.hooks.o.getPixelData(var45));
                        var45 = new aAs().o(var45);
                     } catch (IOException var35) {
                        LOGGER.error("Failed to parse skin image {}", var15, var35);
                        return null;
                     }

                     aAn.a var19 = aAn.a.classic;
                     JsonElement var46 = var44.get("metadata");
                     if (var46 != null) {
                        String var21 = var46.getAsJsonObject().get("model").getAsString();
                        if (var21.equals("slim")) {
                           var19 = aAn.a.slim;
                        }
                     }

                     return new aAn(var8, var19, var45, var18, var16);
                  }
               }
            } catch (Throwable var36) {
               var4 = var36;
               throw var36;
            } finally {
               if (var3 != null) {
                  if (var4 != null) {
                     try {
                        var3.close();
                     } catch (Throwable var34) {
                        var4.addSuppressed(var34);
                     }
                  } else {
                     var3.close();
                  }
               }
            }
         } catch (IOException var38) {
            LOGGER.error("Failed to get UUID from username", var38);
            return null;
         }
      }
   }

   @Nullable
   public String ls(@NotNull String var1) {
      HttpGet var2 = new HttpGet("https://api.mojang.com/users/profiles/minecraft/" + var1);
      var2.setHeader("User-Agent", "BadlionClient " + db.getInstance().getWrapper().getBlcVersion());

      try {
         CloseableHttpResponse var3 = net.badlion.clientcommon.util.x.bAs().execute(var2);
         Throwable var4 = null;

         String var6;
         try {
            int var5 = var3.getStatusLine().getStatusCode();
            if (var5 == 200) {
               var6 = EntityUtils.toString(var3.getEntity());
               JsonObject var7 = new JsonParser().parse(var6).getAsJsonObject();
               return var7.get("id").getAsString().replace("-", "");
            }

            LOGGER.error("Failed to get UUID from username request status code {}", var5);
            var6 = null;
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

         return var6;
      } catch (IOException var21) {
         LOGGER.error("Failed to get UUID from username", var21);
         return null;
      }
   }

   public void a(String var1, aHH.a var2) {
      db.getInstance().fJ().a(new aHI().lM(xa.RK).lN(var1).a(var2).byS());
   }

   public void a(BufferedImage var1, WJ var2, aAn.a var3) {
      this.cqj = var1;
      this.WC = var2;
      this.variant = var3;
   }

   public BufferedImage getImage() {
      return this.cqj;
   }

   public WJ blv() {
      return this.WC;
   }

   public aAn.a bpa() {
      return this.variant;
   }
}
