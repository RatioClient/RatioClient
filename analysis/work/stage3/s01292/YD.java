package net.badlion.a;
import mc.*;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

class YD implements Runnable {
   YD(YC var1, String var2) {
      this.aRP = var1;
      this.aRO = var2;
   }

   @Override
   public void run() {
      try (InputStream var1 = YC.class.getResourceAsStream("/assets/minecraft/blc/modprofiles/" + this.aRO)) {
         if (var1 != null) {
            try (ZipInputStream var3 = new ZipInputStream(var1, StandardCharsets.UTF_8)) {
               ZipEntry var5 = var3.getNextEntry();

               while (var5 != null && !"info.json".equals(var5.getName())) {
                  var5 = var3.getNextEntry();
               }

               if (var5 != null) {
                  YB var6 = this.aRP.a(var3, YB.class);
                  var6.setName(this.aRO.replace(".zip", "").replace("_", " "));
                  var6.ex(true);
                  var6.fb(db.jl.ad("modpreset-" + this.aRO, "blc/textures/mod/presets/" + this.aRO.toLowerCase(Locale.ROOT).replace(".zip", ".png")));
                  YC.a(this.aRP).add(var6);
                  YC.b(this.aRP).put(var6.getName(), var6);
               }
            }
         }
      } catch (Exception var34) {
         YC.vV().error("Failed to load Badlion Client PRESET Mod Profile: " + this.aRO);
         YC.vV().catching(var34);
      }
   }
}
