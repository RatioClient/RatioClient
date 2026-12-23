package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashSet;
import java.util.zip.GZIPOutputStream;
import net.badlion.clientcommon.main.Launch;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.Charsets;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aAa {
   private static final Logger LOGGER = LogManager.getLogger(aAa.class);

   public void a(aAe var1) {
      String var2 = db.iR.toJson(var1.boR());

      ByteArrayOutputStream var3;
      try (GZIPOutputStream var4 = new GZIPOutputStream(var3 = new ByteArrayOutputStream())) {
         byte[] var6 = var2.getBytes(Charsets.UTF_8);
         var4.write(var6);
      } catch (IOException var17) {
         LOGGER.error("Unable to compress trace json data!", var17);
         return;
      }

      String var18 = Base64.encodeBase64String(var3.toByteArray());
      db.minecraft.q(new aAb(this, var18));
   }

   private void lo(String var1) {
      azZ.c var2 = this.boQ();
      azZ var3 = new azZ(var1, var2);
      this.a(var3);
   }

   private azZ.c boQ() {
      azZ.c var1 = new azZ.c();
      var1.operatingSystem = XR.akk().name();
      var1.badlionVersion = db.getInstance().getWrapper().getVersionName();
      var1.minecraftVersion = db.minecraft.getVersionName();
      var1.serverAddress = db.minecraft.Vy();
      Yl var2 = db.getInstance().getActiveModProfile();
      if (var2 != null) {
         aKv var3 = var2.getHypixelDetector();
         aKv.b var4 = var3.bEb();
         var1.hypixelGameType = var4 != null ? var4.bEk() : null;
         var1.activeMods = new HashSet<>();

         for (Yq var6 : var2.getAllMods()) {
            var6 = var6.getParentMod() != null ? var6.getParentMod() : var6;
            String var7 = var6.getName();
            if (!var7.isEmpty()) {
               var1.activeMods.add(var7);
            }
         }
      }

      dm var8 = db.getInstance().getWrapper().getGlData();
      var1.glFlags = var8.gl;
      var1.glRenderer = var8.glRenderer;
      var1.glVersion = var8.glVer;
      var1.glVendor = var8.glVendor;
      var1.cpu = var8.cpu;
      var1.cpuVendor = var8.cpuVendor;
      var1.optifine = Launch.OPTIFINE_LOADED;
      WC var9 = db.minecraft.getGameSettings();
      var1.shadersActive = WF.aif();
      var1.shaderPackName = db.iV.isPresent() ? db.iV.get().Wh() : null;
      var1.fpsLimit = var9.agp();
      var1.menuOpened = db.getInstance().fX().boN();
      var1.renderDistance = var9.agq();
      if (Launch.OPTIFINE_LOADED) {
         var1.optifinePerformanceSettings = azZ.b.boP();
      }

      var1.badlionPerformanceSettings = azZ.a.boO();
      var1.averageEntityCount = db.getInstance().fX().boK();
      var1.averageParticleCount = db.getInstance().fX().boL();
      return var1;
   }

   private void a(azZ var1) {
      JsonObject var2 = db.iR.toJsonTree(var1).getAsJsonObject();
      aJb var3 = new aJb(db.minecraft.lT().getPlayerUUID(), "profiler-service", db.iR.toJsonTree(new aJd("TRACE_PROFILER_DATA", var2)).getAsJsonObject());
      String var4 = db.iR.toJson(var3);
      db.jp.l(new aAc(this, var4));
      LOGGER.info("Sending trace profiler data to backend services");
   }
}
