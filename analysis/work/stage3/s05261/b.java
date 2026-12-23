package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.badlion.a.Ys;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class b extends Ys {
   private static final Logger LOGGER = LogManager.getLogger(net.badlion.clientcommon.mods.misc.skyblockaddons.mods.b.class);
   private static final String bFS = "blc/skyblock/skyblockadblock.json";
   private transient List<String[]> bFT = Collections.emptyList();

   public b() {
      super("Ad Blocker", "", false);
      this.setShowInModslist(false);
   }

   @Override
   public void init() {
      super.init();
      db.jp.l(new c(this));
   }

   public boolean iI(String var1) {
      if (!this.isEnabled()) {
         return false;
      } else {
         String[] var2 = var1.split(" ");

         for (String[] var4 : this.bFT) {
            int var5 = 0;

            for (String var9 : var2) {
               int var10 = var5 + 1;
               if (var10 > var2.length - 1) {
                  break;
               }

               if (var9.equalsIgnoreCase(var4[0]) || var9.equalsIgnoreCase(var4[0] + ".")) {
                  if (var2[var10].equalsIgnoreCase(var4[1])) {
                     return true;
                  }

                  if (var2[var10].equalsIgnoreCase("." + var4[1])) {
                     return true;
                  }
               }

               var5++;
            }
         }

         return false;
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.enableAdBlock.isTrue() && asw.isOnSkyblock();
   }

   private void aSY() {
      JsonObject var1 = this.axT();
      if (var1 == null) {
         InputStream var2 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/skyblock/skyblockadblock.json");
         if (var2 != null) {
            try (BufferedReader var3 = net.badlion.clientcommon.util.x.j(var2)) {
               var1 = new JsonParser().parse(var3).getAsJsonObject();
            } catch (Exception var16) {
               LOGGER.error("An error occured while trying to load the banned skyblock websites! " + var16.getMessage(), var16);
            }
         } else {
            LOGGER.error("Unable to load load the banned skyblock websites file!");
         }
      }

      if (var1 != null) {
         JsonArray var17 = var1.get("bannedWebsites").getAsJsonArray();
         ArrayList var18 = new ArrayList(var17.size());

         for (int var19 = 0; var19 < var17.size(); var19++) {
            String var5 = var17.get(var19).getAsString();
            var18.add(var5.split("\\."));
         }

         this.bFT = var18;
      }
   }

   private JsonObject axT() {
      HttpGet var1 = new HttpGet("https://assets.badlion.net/mods/skyblockadblock.json");

      try {
         CloseableHttpResponse var2 = net.badlion.clientcommon.util.x.bAs().execute(var1);
         Throwable var3 = null;

         JsonObject var8;
         try {
            HttpEntity var4 = var2.getEntity();
            Header var5 = var4.getContentType();
            if (var5 == null) {
               return null;
            }

            try (BufferedReader var6 = net.badlion.clientcommon.util.x.j(var4.getContent())) {
               var8 = new JsonParser().parse(var6).getAsJsonObject();
            }
         } catch (Throwable var36) {
            var3 = var36;
            throw var36;
         } finally {
            if (var2 != null) {
               if (var3 != null) {
                  try {
                     var2.close();
                  } catch (Throwable var32) {
                     var3.addSuppressed(var32);
                  }
               } else {
                  var2.close();
               }
            }
         }

         return var8;
      } catch (Exception var38) {
         return null;
      }
   }
}
