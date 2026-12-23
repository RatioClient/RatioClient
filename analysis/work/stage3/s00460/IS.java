package net.badlion.a;
import mc.*;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Executor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class IS {
   private static final Logger LOGGER = LogManager.getLogger(IS.class);
   private final Executor alZ = aBu.newSingleThreadExecutor(new IT(this));
   private final File ama;
   private IR amb;
   private final Map<String, IR> amc = new LinkedHashMap<>();
   private final Map<Integer, IS.a> amd = new LinkedHashMap<>();

   public IS() {
      this.ama = new File(db.minecraft.UE(), "BLClient-Menu-Styles/");
      this.HW();
      this.cE("Default");
      this.HZ();
   }

   public void HW() {
      this.amc.clear();
      this.j(new Jy().GI().Hw());
      this.j(new JB().GI().Hw());
      this.j(new JA().GI().Hw());
   }

   public void init() {
      db.getInstance().eY().R(new IU(this));
   }

   public IR cD(String var1) {
      return this.amc.get(var1);
   }

   public void j(IR var1) {
      this.amc.put(var1.getName(), var1);
   }

   public void k(IR var1) {
      this.amc.values().remove(var1);
   }

   public IR HX() {
      return this.amb;
   }

   public void cE(String var1) {
      IR var2 = this.amc.get(var1);
      if (var2 != null) {
         this.amb = var2;
      }
   }

   public Collection<IR> HY() {
      return this.amc.values();
   }

   public void HZ() {
      if (!this.ama.isDirectory()) {
         this.ama.mkdir();
      }

      File[] var1 = this.ama.listFiles(new IW(this));
      if (var1 != null) {
         for (File var5 : var1) {
            if (this.h(var5)) {
               LOGGER.info("Loaded menu style: " + var5.getName());
            } else {
               LOGGER.warn("Failed to load menu style: " + var5.getName());
            }
         }
      }
   }

   private void Ia() {
      for (String var3 : Arrays.asList("Christmas_Theme.json", "Hanukkah_Theme.json", "Halloween_Theme.json")) {
         try (InputStreamReader var4 = new InputStreamReader(YC.class.getResourceAsStream("/assets/minecraft/blc/theme/" + var3))) {
            JsonObject var6 = (JsonObject)db.iR.fromJson(var4, JsonObject.class);
            if (this.a(var3, var6)) {
               this.cD(var6.get("name").getAsString()).cJ(false);
            }
         } catch (Exception var17) {
            LOGGER.error("Failed to load Badlion Theme Preset: " + var3);
            LOGGER.catching(var17);
         }
      }
   }

   public void l(IR var1) {
      this.alZ.execute(new IX(this, var1));
   }

   public void m(IR var1) {
      String var2 = var1.getName();
      this.alZ.execute(new IY(this, var2));
   }

   private boolean h(File var1) {
      try (BufferedReader var2 = net.badlion.clientcommon.util.x.w(var1)) {
         return this.a(var1.getName(), (JsonObject)db.iR.fromJson(var2, JsonObject.class));
      } catch (Exception var16) {
         LOGGER.error("Could not load Badlion Client Menu Style from file: " + var1.getName());
         LOGGER.catching(var16);
         return false;
      }
   }

   private boolean a(String var1, JsonObject var2) {
      try {
         if (var2.has("name")) {
            String var3 = var2.get("name").getAsString();
            IR var4 = this.amc.get(var3);
            if (var4 != null) {
               LOGGER.error("Badlion Client Menu Style: " + var1 + " is a duplicate!");
               return false;
            }
         }

         int var8 = var2.has("version") ? var2.get("version").getAsInt() : 0;
         if (!this.a(var1, var8, var2)) {
            return false;
         } else {
            IR var9 = this.cD(var2.get("baseName").getAsString());
            JsonObject var5 = db.iQ.toJsonTree(var9).getAsJsonObject();
            this.a(var5, var2);
            Jx var6 = (Jx)db.iQ.fromJson(var2, Jx.class);
            var9.h(var6);
            var6.cJ(true);
            if (var6.version >= 2) {
               this.j(var6.GI().Hw());
               return true;
            } else {
               return false;
            }
         }
      } catch (Exception var7) {
         LOGGER.error("Failed to load Badlion Client Menu Style: " + var1);
         LOGGER.catching(var7);
         return false;
      }
   }

   private boolean a(String var1, int var2, JsonObject var3) {
      if (var2 >= IR.CURRENT_STYLE_VERSION) {
         return var2 == IR.CURRENT_STYLE_VERSION;
      } else {
         try {
            LOGGER.info("Converting old menu style: " + var1);

            for (Entry var5 : this.amd.entrySet()) {
               int var6 = (Integer)var5.getKey();
               IS.a var7 = (IS.a)var5.getValue();
               if (var6 > var2) {
                  var7.f(var3);
               }
            }

            return true;
         } catch (Exception var8) {
            LOGGER.error("Something went wrong converting an old menu style to the current version: " + var1, var8);
            return false;
         }
      }
   }

   private void a(JsonObject var1, JsonObject var2) {
      for (Entry var4 : var1.entrySet()) {
         if (!var2.has((String)var4.getKey())) {
            var2.add((String)var4.getKey(), (JsonElement)var4.getValue());
         } else if (((JsonElement)var4.getValue()).isJsonObject() && var2.get((String)var4.getKey()).isJsonObject()) {
            JsonObject var5 = ((JsonElement)var4.getValue()).getAsJsonObject();
            JsonObject var6 = var2.get((String)var4.getKey()).getAsJsonObject();
            this.a(var5, var6);
         }
      }
   }

   private boolean a(IR var1, File var2) {
      try {
         if (net.badlion.clientcommon.util.x.x(var2) < 1024L) {
            db.getInstance()
               .fJ()
               .a(new aHI().lM(LC.b("Menu Style")).lN(LC.b("You are low on disk space, Badlion Client did not save your settings.")).a(aHH.a.WARNING).byS());
            return false;
         } else {
            LOGGER.info("Saving menu style to config: " + var2.getName());

            try (BufferedWriter var3 = net.badlion.clientcommon.util.x.v(var2)) {
               db.iQ.toJson(var1, var3);
               return true;
            } catch (Exception var18) {
               LOGGER.error("Failed to save Badlion Client Menu Style: " + var2.getName());
               LOGGER.catching(var18);
               return false;
            }
         }
      } catch (IOException var19) {
         LOGGER.info("Failed to save menu style: " + var2.getName());
         LOGGER.catching(var19);
         return false;
      }
   }

   public interface a {
      void f(JsonObject var1);
   }
}
