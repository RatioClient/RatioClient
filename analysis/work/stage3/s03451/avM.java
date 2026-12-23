package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class avM extends Ys {
   private static final Logger LOGGER = LogManager.getLogger(avM.class);
   @aBP
   private final MutableDouble lightSensitivity = new MutableDouble(db.getInstance().fr().is1_18AndUp() ? 0.0 : 7.0);
   @aBP
   private final MutableDouble reach = new MutableDouble(3.0);
   @aBP
   private final MutableDouble lineWidth = new MutableDouble(1.0);
   @aBP
   private aCN redColor = new aCN(-65536);
   @aBP
   private aCN yellowColor = new aCN(-256);
   @aBP
   private final MutableBoolean checkWater = new MutableBoolean(false);
   @aBP
   private final MutableBoolean checkSkylight = new MutableBoolean(true);
   @aBP
   private final MutableBoolean checkBiome = new MutableBoolean(false);
   @aBP
   private final Xv.a renderKey = Xv.a.KEY_UNKNOWN;
   @aBP
   private boolean migratedKeys = false;
   @aBP
   private final gm renderKeybind = new gm();
   private final transient AtomicBoolean ciP = new AtomicBoolean(false);
   private final transient AtomicReference<ArrayList<avM.b>> ciQ = new AtomicReference<>(new ArrayList<>());
   private final transient ExecutorService ciR = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Light Overlay").setDaemon(true).build());
   private transient boolean bBj = false;

   public avM() {
      super(LC.cW("Light Overlay"), LC.cW("Display Potential Mob Spawn Positions"), false);
      this.iconDimension = new net.badlion.clientcommon.util.aU(88, 78);
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.HIGHLIGHT_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      super.init();
   }

   @Override
   public void reset() {
      this.reach.setValue(this.reach);
      this.lightSensitivity.setValue(7.0);
      this.lineWidth.setValue(1.0);
      this.reach.setValue(3.0);
      this.redColor = new aCN(-65536);
      this.yellowColor = new aCN(-256);
      this.checkWater.setValue(false);
      this.checkSkylight.setValue(true);
      this.checkBiome.setValue(false);
      this.renderKeybind.reset();
      super.reset();
   }

   @Override
   public void registerKeybinds(Yr var1) {
      if (!this.migratedKeys) {
         this.renderKeybind.b(this.renderKey);
         this.migratedKeys = true;
      }

      super.registerKeybinds(var1);
      var1.a(new gn(LC.cW("Light Overlay"), LC.cW("Enable Light Overlay"), this.renderKeybind, new avN(this)));
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      String var4 = db.getInstance().fr().is1_18AndUp() ? LC.b("Since 1.18 mobs only spawn on block light level 0!") : null;
      var3.a(YJ.GENERAL)
         .a(
            new Zh(LC.b("Check Water"), this.checkWater),
            new Zh(LC.b("Sky-level Check"), this.checkSkylight),
            new Zh(LC.b("Check Biome"), LC.b("Only displays the overlay if the biome can spawn hostile mobs."), this.checkBiome),
            new Zp(LC.b("Render Keybind"), this.renderKeybind),
            new Zl(LC.b("Light Sensitivity"), var4, this.lightSensitivity, 0.0F, 12.0F, 1.0F),
            new Zl(LC.b("Cross Thickness"), this.lineWidth, 1.0F, 10.0F, 0.5F),
            new Zl(LC.b("Cross Reach"), this.reach, 1.0F, 10.0F, 1.0F)
         );
      var3.a(YJ.COLOR).a(new Zj(LC.b("Ceiling Cross Color"), this.redColor), new Zj(LC.b("Sky Cross Color"), this.yellowColor));
      this.yellowColor.init();
      this.redColor.init();
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled() && this.bBj) {
         if (var1 instanceof fC) {
            this.redColor.awq();
            this.yellowColor.awq();
         } else if (var1 instanceof fT) {
            if (this.ciP.compareAndSet(false, true)) {
               this.ciR.submit(new avO(this));
            }
         } else if (var1 instanceof fg) {
            this.render();
         }

         super.onEvent(var1);
      }
   }

   public void render() {
      VZ var1 = db.jb;
      GL11.glEnable(2848);
      var1.p(this.lineWidth.doubleValue());
      var1.m(1, true);

      for (avM.b var3 : this.ciQ.get()) {
         this.a(var1, var3.x, var3.y, var3.z, var3.ciT == avM.a.BLOCK_LIGHT ? this.redColor : this.yellowColor);
      }

      var1.RH();
      GL11.glDisable(2848);
   }

   private void a(VZ var1, int var2, int var3, int var4, aCN var5) {
      int var6 = var5.Z(var2 * 10, var3 * 10);
      int var7 = var6 >> 16 & 0xFF;
      int var8 = var6 >> 8 & 0xFF;
      int var9 = var6 & 0xFF;
      float var10 = var5.getAlpha();
      Vector3dc var11 = db.ja.afe();
      float var12 = (float)var11.x();
      float var13 = (float)(var11.y() - 0.005F);
      float var14 = (float)var11.z();
      var1.a(var2 - var12, var3 - var13, var4 - var14, var2 + 1 - var12, var3 - var13, var4 + 1 - var14, var7 / 255.0F, var8 / 255.0F, var9 / 255.0F, var10);
      var1.a(var2 + 1 - var12, var3 - var13, var4 - var14, var2 - var12, var3 - var13, var4 + 1 - var14, var7 / 255.0F, var8 / 255.0F, var9 / 255.0F, var10);
   }

   private void bjx() {
      Yc var1 = db.minecraft.kA();
      UP var2 = db.minecraft.UP();
      if (var1 != null && var2 != null) {
         ArrayList var3 = new ArrayList(this.ciQ.get().size());
         int var4 = this.reach.intValue();
         XH var5 = new XH();
         int var6 = (int)Math.floor(var2.lO());
         int var7 = (int)Math.floor(var2.lP());
         int var8 = (int)Math.floor(var2.lQ());

         for (int var9 = var6 - var4; var9 <= var6 + var4; var9++) {
            for (int var10 = var7 - var4; var10 <= var7 + var4; var10++) {
               for (int var11 = var8 - var4; var11 <= var8 + var4; var11++) {
                  var5.Q(var9, var10, var11);
                  avM.a var12 = var1.a(
                     var5, this.checkWater.booleanValue(), this.checkSkylight.getValue(), this.checkBiome.booleanValue(), this.lightSensitivity.intValue()
                  );
                  if (var12 != avM.a.NONE) {
                     var3.add(new avM.b(var5, var12));
                  }
               }
            }
         }

         this.ciQ.set(var3);
      }
   }

   private boolean bjy() {
      if (this.isEnabled()) {
         this.bBj = !this.bBj;
         return true;
      } else {
         return false;
      }
   }

   public static enum a {
      SKY_LIGHT,
      BLOCK_LIGHT,
      NONE;
   }

   private static class b {
      public final int x;
      public final int y;
      public final int z;
      public final avM.a ciT;

      public b(Xk var1, avM.a var2) {
         this.x = var1.getX();
         this.y = var1.getY();
         this.z = var1.getZ();
         this.ciT = var2;
      }
   }
}
