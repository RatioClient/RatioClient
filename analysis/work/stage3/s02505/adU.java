package net.badlion.a;
import mc.*;

import java.nio.file.Path;
import java.util.Map;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector2d;
import org.joml.Vector2dc;

public class adU extends Ys {
   private static final Logger LOGGER = LogManager.getLogger(adU.class);
   private transient aeG aXv;
   private transient aeC aXw;
   @aBP
   private adU.a lodResolution = adU.a.MEDIUM;
   @aBP
   private adU.a cpuUtilization = adU.a.MEDIUM;
   @aBP
   private MutableBoolean instancedRendering = new MutableBoolean(false);
   @aBP
   private MutableDouble renderDistance = new MutableDouble(64.0);
   @aBP
   private MutableBoolean smartFogDistance = new MutableBoolean(true);
   public transient Vector2dc aXx = new Vector2d();
   public final transient net.badlion.clientcommon.util.p aXy = new net.badlion.clientcommon.util.p(0.0, net.badlion.clientcommon.util.p.a.SIN_IN_OUT);

   public adU() {
      super(LC.cW("Better Chunks"), LC.cW("Allows Super High Render Distances"), false, Yv.VISUAL);
      this.names.add("Distant Horizons");
   }

   @Override
   protected String getIconPath() {
      return "blc/textures/mod/menu/icon/distanthorizons.png";
   }

   public static boolean aux() {
      adU var0 = db.getInstance().getActiveModProfile().getDistantHorizons();
      return var0.isEnabled() && var0.auC();
   }

   public static boolean auy() {
      return aux();
   }

   public static boolean auz() {
      return aux();
   }

   public static float auA() {
      adU var0 = db.getInstance().getActiveModProfile().getDistantHorizons();
      return var0.auH() * 16 * 4;
   }

   public static float auB() {
      int var0 = db.minecraft.getGameSettings().agq();
      return var0 * 16 - Math.min(16, var0 * 2);
   }

   public static float aee() {
      return net.badlion.clientcommon.mods.render.aK.bew().dq(aef() * 4.0F / 5.0F);
   }

   public static float aef() {
      adU var0 = db.getInstance().getActiveModProfile().getDistantHorizons();
      if (var0.smartFogDistance.isFalse()) {
         return var0.auH() * 16 - 16;
      } else {
         UP var1 = db.minecraft.UP();
         float var2 = db.minecraft.UR().ake();
         Vector2d var3 = new Vector2d(var1.bV(var2), var1.bX(var2));
         double var4 = var3.distance(var0.aXx);
         return (float)Math.max(Math.max(0.0, var0.aXy.getValue() - var4), (double)auB());
      }
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.BLOCK_CHANGE);
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
      this.registerEvent(net.badlion.clientcommon.event.a.SINGLEPLAYER_DISCONNECT);
      adT.a(this.cpuUtilization);
      super.init();
   }

   @Override
   public void reset() {
      this.lodResolution = adU.a.MEDIUM;
      this.cpuUtilization = adU.a.MEDIUM;
      this.instancedRendering.setFalse();
      this.renderDistance.setValue(64.0);
      this.smartFogDistance.setTrue();
      adT.a(this.cpuUtilization);
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Ze<>(LC.b("LOD Resolution"), this.lodResolution, adU.a.values(), var1x -> this.lodResolution = var1x, adU.a::getName),
            new Ze<>(LC.b("CPU Utilization"), this.cpuUtilization, adU.a.values(), var1x -> {
               this.cpuUtilization = var1x;
               adT.a(this.cpuUtilization);
            }, adU.a::getName),
            new Zl(LC.b("Render Distance"), this.renderDistance, 16.0F, 512.0F, 16.0F)
         );
      var3.fg(LC.b("Fog")).a(new Zh(LC.b("Smart Fog Distance"), this.smartFogDistance));
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (!this.auC()) {
         if (this.aXw != null || this.aXv != null) {
            this.auD();
         }
      } else {
         if (var1 instanceof fT && this.aXv == null && this.aXw == null && this.auC()) {
            this.auF();
            this.auG();
         }

         if (var1 instanceof fT && this.aXw != null) {
            this.aXw.KO();
         }

         if (var1 instanceof eL && this.aXw != null) {
            this.aXw.a((eL)var1);
         }

         if (var1 instanceof fo && ((fo)var1).lb()) {
            this.auE();
            if (this.auC()) {
               this.auF();
               this.auG();
            }
         }

         if (var1 instanceof fI || var1 instanceof fL) {
            this.auE();
         }

         super.onEvent(var1);
      }
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      if (!var1) {
         this.auD();
      }
   }

   private boolean auC() {
      return db.getInstance().fr().is1_20AndUp() && db.minecraft.Vt() && !WF.aif();
   }

   private void auD() {
      if (this.aXv != null) {
         try {
            this.aXv.close();
         } catch (Exception var2) {
            throw new RuntimeException(var2);
         }

         this.aXv = null;
      }

      this.auE();
   }

   private void auE() {
      this.aXy.d(0.0, 0L);
      if (this.aXw != null) {
         this.aXw.delete();
         this.aXw = null;
      }
   }

   private void auF() {
      if (db.minecraft.kA() != null) {
         Path var1 = db.minecraft.kA().anm();
         if (this.aXv != null) {
            if (this.aXv.b(var1)) {
               return;
            }

            this.auD();
         }

         try {
            this.aXv = new aeI(var1);
         } catch (Exception var3) {
            LOGGER.throwing(var3);
         }
      }
   }

   private void auG() {
      if (this.aXw == null && this.aXv != null) {
         this.aXw = new aeC(this.aXv, this, this.auJ());
      }
   }

   public void a(aev var1) {
      if (this.auC()) {
         if (!this.isEnabled()) {
            this.auD();
         } else {
            if (this.aXw != null) {
               this.aXw.b(var1);
            }
         }
      }
   }

   public int auH() {
      return XG.O(this.renderDistance.getValue().intValue(), 0, 512);
   }

   public int auI() {
      return this.lodResolution.getQualityDropoff();
   }

   public boolean auJ() {
      return false;
   }

   public static boolean auK() {
      return false;
   }

   public static boolean auL() {
      return true;
   }

   public static enum a {
      POTATO(LC.cW("Potato"), 100, 0.0),
      LOW(LC.cW("Low"), 200, 0.25),
      MEDIUM(LC.cW("Medium"), 400, 0.5),
      HIGH(LC.cW("High"), 800, 0.8),
      CRAZY(LC.cW("Crazy"), 1400, 1.25);

      private final String name;
      private final int qualityDropoff;
      private final int concurrency;

      private a(String var3, int var4, double var5) {
         this.name = var3;
         this.qualityDropoff = var4;
         this.concurrency = (int)Math.max(1.0, Runtime.getRuntime().availableProcessors() * var5);
      }

      public String getName() {
         return LC.translate(this.name);
      }

      public int getQualityDropoff() {
         return this.qualityDropoff;
      }

      public int getConcurrency() {
         return this.concurrency;
      }
   }
}
