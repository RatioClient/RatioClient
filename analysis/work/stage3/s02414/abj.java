package net.badlion.a;
import mc.*;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.badlion.clientcommon.event.Event;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3dc;

public class abj extends Ys {
   private static final Logger LOGGER = LogManager.getLogger(abj.class);
   private static Thread aUG;
   public static boolean initialized = false;

   private static synchronized void aqP() {
      if (aUG == null) {
         aUG = new aBC();
         aUG.start();
      }
   }

   public abj() {
      super(LC.cW("Mumble Link"), LC.cW("Link Mumble 3D sound to Minecraft"), false);
      this.iconDimension = new net.badlion.clientcommon.util.aU(80, 80);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013917040-Mumble-Link-Mod");
      aqP();
      this.hasModOptions = false;
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
      super.init();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fq && initialized && this.isEnabled()) {
         try {
            Yc var2 = db.minecraft.kA();
            UP var3 = db.minecraft.UP();
            UI var4 = db.minecraft.Vj();
            Vector3dc var5 = var3.WJ();
            Vector3dc var6 = var3.WK();
            Vector3dc var7 = var4.WJ();
            Vector3dc var8 = var4.WK();
            JsonArray var9 = new JsonArray();
            var9.add(this.z(var2.and()));
            var9.add(this.z(var2.ane()));
            var9.add(this.z(var2.anf()));
            JsonObject var10 = new JsonObject();
            var10.add("name", new JsonPrimitive(var3.getName()));
            var10.add("worldSpawn", var9);
            var10.add("dimension", new JsonPrimitive(var3.getDimension()));
            JsonObject var11 = new JsonObject();
            var11.add("domain", new JsonPrimitive("AllTalk"));
            dh var12 = db.getInstance().getWrapper();
            int var13 = var12.updateMumbleContext(var10.toString(), var11.toString());
            int var14 = var12.updateMumblePosition(
               Float.parseFloat(Double.toString(var3.lO())),
               Float.parseFloat(Double.toString(var3.lQ())),
               Float.parseFloat(Double.toString(var3.lP())),
               Float.parseFloat(Double.toString(var5.x())),
               Float.parseFloat(Double.toString(var5.z())),
               Float.parseFloat(Double.toString(var5.y())),
               Float.parseFloat(Double.toString(var6.x())),
               Float.parseFloat(Double.toString(var6.z())),
               Float.parseFloat(Double.toString(var6.y())),
               Float.parseFloat(Double.toString(var4.lO())),
               Float.parseFloat(Double.toString(var4.lQ())),
               Float.parseFloat(Double.toString(var4.lP())),
               Float.parseFloat(Double.toString(var7.x())),
               Float.parseFloat(Double.toString(var7.z())),
               Float.parseFloat(Double.toString(var7.y())),
               Float.parseFloat(Double.toString(var8.x())),
               Float.parseFloat(Double.toString(var8.z())),
               Float.parseFloat(Double.toString(var8.y()))
            );
            if (var13 != 0 || var14 != 0) {
               throw new Exception("Invalid result : " + var13 + " | " + var14);
            }
         } catch (Throwable var15) {
            LOGGER.error("Failed to update Mumble Link : " + var15.getMessage());
         }
      }

      super.onEvent(var1);
   }

   private JsonPrimitive z(double var1) {
      int var3 = XG.w(var1);
      return var3 == var1 ? new JsonPrimitive(var3) : new JsonPrimitive(var1);
   }
}
