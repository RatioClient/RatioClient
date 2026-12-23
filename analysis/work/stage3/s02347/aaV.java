package net.badlion.a;
import mc.*;

import java.util.Map;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class aaV extends Ys {
   private static final float aUg = 70.0F;
   private static final float aUh = 73.0F;
   private static final float aUi = 67.525F;
   private static final float aUj = 83.95F;
   private static final float aUk = 80.3F;
   private static final float aUl = 80.3F;
   private static final float aUm = 10.0F;
   private static final float aUn = 150.0F;
   public static final float aUo = 1.15F;
   public static final float aUp = 0.925F;
   public static final float aUq = 1.1F;
   public static final float aUr = 1.1F;
   @Deprecated
   @aBP
   private final MutableBoolean newFov = new MutableBoolean(false);
   @Deprecated
   @aBP
   private final MutableBoolean dynamicSwiftness = new MutableBoolean(true);
   @Deprecated
   @aBP
   private final MutableBoolean defaultB = new MutableBoolean(false);
   @Deprecated
   @aBP
   private final MutableBoolean sprintingB = new MutableBoolean(false);
   @Deprecated
   @aBP
   private final MutableBoolean swiftnessB = new MutableBoolean(false);
   @Deprecated
   @aBP
   private final MutableBoolean slownessB = new MutableBoolean(false);
   @Deprecated
   @aBP
   private final MutableBoolean flyingB = new MutableBoolean(false);
   @aBP
   private float defaultFov = 73.0F;
   @aBP
   private float sprinting = 83.95F;
   @aBP
   private float swiftness = 80.3F;
   @aBP
   private float slowness = 67.525F;
   @aBP
   private float flying = 80.3F;
   @aBX(
      bpW = "3.5"
   )
   @aBP
   private final MutableBoolean dynamicSprint = new MutableBoolean(true);
   @aBX(
      bpW = "3.5"
   )
   @aBP
   private final MutableBoolean dynamicStatusEffect = new MutableBoolean(true);
   @aBX(
      bpW = "3.5"
   )
   @aBP
   private final MutableBoolean dynamicBowFOV = new MutableBoolean(true);
   @aBX(
      bpW = "3.5"
   )
   @aBP
   private aaV.a fovType = aaV.a.VANILLA;
   @aBP
   private boolean migrated = false;
   private transient float aUs;
   private transient float aUt = -1.0F;
   private transient float aUu = -1.0F;
   private transient float aUv = -1.0F;

   public aaV() {
      super(LC.cW("FOV Changer"), LC.cW("Change your field of view"), false, Yv.PVP);
      this.iconDimension = new net.badlion.clientcommon.util.aU(76, 76);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991719-FOV-Changer-Mod");
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      if (!this.migrated) {
         if (this.newFov.booleanValue()) {
            this.fovType = aaV.a.SMOOTH;
         } else {
            this.fovType = aaV.a.VANILLA;
         }

         this.migrated = true;
      }

      if (this.apV()) {
         this.setDefaultValues();
      }

      super.init();
   }

   @Override
   public void reset() {
      this.fovType = aaV.a.VANILLA;
      this.dynamicSprint.setValue(true);
      this.dynamicStatusEffect.setValue(true);
      this.dynamicBowFOV.setValue(true);
      this.setDefaultValues();
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Ze<>(LC.b("FOV Changer"), this.fovType, aaV.a.values(), var1x -> this.fovType = var1x),
            new Zq(LC.b("Default FOV"), (var1x, var2x) -> this.defaultFov = var2x, this.defaultFov, 10.0F, 150.0F, 0.1F).r(() -> {
               this.defaultFov = db.minecraft.getGameSettings().ahm();
               this.refreshSettingsPage();
            }),
            new Zq(LC.b("Sprinting FOV"), LC.b("FOV x {0}", 1.15F), (var1x, var2x) -> this.sprinting = var2x, this.sprinting, 10.0F, 150.0F, 0.1F).r(() -> {
               this.sprinting = db.minecraft.getGameSettings().ahm() * 1.15F;
               this.refreshSettingsPage();
            }),
            new Zq(LC.b("Speed FOV"), LC.b("FOV x {0}", 1.1F), (var1x, var2x) -> this.swiftness = var2x, this.swiftness, 10.0F, 150.0F, 0.1F).r(() -> {
               this.swiftness = db.minecraft.getGameSettings().ahm() * 1.1F;
               this.refreshSettingsPage();
            }),
            new Zq(LC.b("Slowness FOV"), LC.b("FOV x {0}", 0.925F), (var1x, var2x) -> this.slowness = var2x, this.slowness, 10.0F, 150.0F, 0.1F).r(() -> {
               this.slowness = db.minecraft.getGameSettings().ahm() * 0.925F;
               this.refreshSettingsPage();
            }),
            new Zq(LC.b("Flying FOV"), LC.b("FOV x {0}", 1.1F), (var1x, var2x) -> this.flying = var2x, this.flying, 10.0F, 150.0F, 0.1F).r(() -> {
               this.flying = db.minecraft.getGameSettings().ahm() * 1.1F;
               this.refreshSettingsPage();
            }),
            new Zh(LC.b("Dynamic Sprint"), LC.b("Removes FOV Change when sprinting{0}when this option is off", "\n"), this.dynamicSprint),
            new Zh(
               LC.b("Dynamic Status Effect"), LC.b("Removes FOV Change when afflicted with speed/slowness when this option is off"), this.dynamicStatusEffect
            ),
            new Zh(LC.b("Dynamic Bow"), LC.b("Removes FOV Change when using a bow{0}when this option is off", "\n"), this.dynamicBowFOV)
         );
      return var3.r(this);
   }

   private void setDefaultValues() {
      float var1 = db.minecraft.getGameSettings().ahm();
      this.defaultFov = var1;
      this.flying = var1 * 1.1F;
      this.sprinting = var1 * 1.15F;
      this.slowness = var1 * 0.925F;
      this.swiftness = var1 * 1.1F;
   }

   private boolean apV() {
      return this.defaultFov == 73.0F && this.sprinting == 83.95F && this.swiftness == 80.3F && this.slowness == 67.525F && this.flying == 80.3F;
   }

   public float cF(float var1) {
      return this.flying - var1;
   }

   public float apW() {
      return this.defaultFov;
   }

   public float apX() {
      return this.slowness;
   }

   public float cG(float var1) {
      Us var2 = db.minecraft;
      UP var3 = var2.UP();
      Vj var4 = var2.Ve().ack();
      Vj var5 = var2.Ve().acl();
      int var6 = 0;
      if (this.fovType == aaV.a.SMOOTH) {
         boolean var10 = var3.a(var4);

         for (Xy var9 : var3.YJ()) {
            if (var9.ajY() == var4.getID()) {
               var6 += var9.ajZ() + 1;
            } else if (var9.ajY() == var5.getID()) {
               var6 -= var9.ajZ() + 1;
            }
         }

         return var10 ? (this.swiftness - var1) * var6 : (var1 - this.slowness) * var6;
      } else {
         for (Xy var8 : var3.YJ()) {
            if (var8.ajY() == var4.getID()) {
               var6 = var8.ajZ() + 1;
               break;
            }
         }

         return var1 + (this.swiftness - var1) * var6;
      }
   }

   public float cH(float var1) {
      return this.sprinting - var1;
   }

   public float d(UP var1) {
      float var2 = 1.0F;
      int var3 = var1.YS();
      float var4 = var3 / 20.0F;
      if (var4 > 1.0F) {
         var4 = 1.0F;
      } else {
         var4 *= var4;
      }

      return var2 * (1.0F - var4 * 0.15F);
   }

   @aBP
   public static float getDefaultFOV(float var0) {
      aaV var1 = db.getInstance().getWrapper().getActiveModProfile().getFovChanger();
      return var1.isEnabled() && var1.fovType == aaV.a.VANILLA ? 70.0F : var0;
   }

   @aBP
   public static float getFOVModifier(float var0, boolean var1) {
      aaV var2 = db.getInstance().getWrapper().getActiveModProfile().getFovChanger();
      var1 &= var2.dynamicBowFOV.booleanValue();
      if (!var2.isEnabled() || var2.fovType != aaV.a.VANILLA) {
         return var0;
      } else if (var1) {
         float var9 = var2.apW();
         float var10 = var9 / 70.0F;
         return var10 * var0;
      } else {
         float var3 = 1.0F;
         Us var4 = db.minecraft;
         UP var5 = var4.UP();
         boolean var6 = true;
         if (var5.YL()) {
            var6 = false;
            var3 += var2.flying / 70.0F - 1.0F;
         }

         if (var5.YK() && var2.dynamicSprint.booleanValue()) {
            var6 = false;
            var3 += var2.sprinting / 70.0F - 1.0F;
         }

         if (var5.a(var4.Ve().ack()) && var2.dynamicStatusEffect.booleanValue()) {
            var6 = false;
            var3 += var2.swiftness / 70.0F - 1.0F;
         }

         if (var5.a(var4.Ve().acl()) && var2.dynamicStatusEffect.booleanValue()) {
            var6 = false;
            var3 += var2.slowness / 70.0F - 1.0F;
         }

         if (var6) {
            float var7 = var2.apW();
            var3 = var7 / 70.0F;
         }

         return var3;
      }
   }

   @aBP
   public static float getFov(float var0, float var1) {
      aaV var2 = db.getInstance().getWrapper().getActiveModProfile().getFovChanger();
      if (var2.isEnabled() && var2.fovType != aaV.a.VANILLA) {
         Us var3 = db.minecraft;
         UP var4 = var3.UP();
         var0 = var2.apW();
         float var5 = var0;
         if (var2.fovType != aaV.a.SMOOTH) {
            var0 = var2.defaultFov;
            if (var4.YK() && var2.dynamicSprint.booleanValue()) {
               var0 += var2.sprinting - var0;
            }

            if (var4.a(var3.Ve().ack()) && var2.dynamicStatusEffect.booleanValue()) {
               var0 += var2.cG(var0) - var0;
            }

            if (var4.a(var3.Ve().acl()) && var2.dynamicStatusEffect.booleanValue()) {
               var0 += var2.slowness - var0;
            }

            if (var4.YL()) {
               var0 += var2.flying - var0;
            }

            if (var4.YM() && var2.dynamicBowFOV.booleanValue()) {
               var0 = (float)(var0 - (var0 - var0 * 0.85));
            }

            var0 = Math.min(Math.max(10.0F, var0), 150.0F);
            if (var2.aUt == -1.0F) {
               var2.aUt = var0;
            }

            if (var2.aUu != var0) {
               var2.aUv = -1.0F;
            }

            if (var2.aUv == -1.0F) {
               var2.aUv = var0 - var2.aUt;
               var2.aUu = var0;
            }

            var2.aUt = (float)(var2.aUt + var2.aUv / 15.0F * (60.0 / Math.max(1, db.minecraft.UL())));
            if (var2.aUv < 0.0F) {
               if (var2.aUt < var0) {
                  var2.aUt = var0;
               }
            } else {
               if (var2.aUt > var0) {
                  var2.aUt = var0;
               }

               var0 = var2.flying;
            }

            return !(var2.aUt < 10.0F) && !(var2.aUt > 150.0F) ? var2.aUt : var0;
         } else {
            if ((var4.a(var3.Ve().ack()) || var4.a(var3.Ve().acl())) && var2.dynamicStatusEffect.booleanValue()) {
               var5 = var0 + var2.cG(var0);
            }

            if (var4.YL()) {
               var5 += var2.cF(var0);
            }

            if (var4.YK() && var2.dynamicSprint.booleanValue()) {
               var5 += var2.cH(var0);
            }

            if (var4.YM() && var2.dynamicBowFOV.booleanValue()) {
               var5 *= var2.d(var4);
            }

            if (var2.aUu == -1.0F) {
               var2.aUt = var5;
               var2.aUs = var5;
            }

            var2.aUu = Math.min(Math.max(var5, 10.0F), 150.0F);
            if (var3.Vs()) {
               tickFov();
            }

            return var2.aUs + (var2.aUt - var2.aUs) * var1;
         }
      } else {
         return var0;
      }
   }

   @aBP
   public static void tickFov() {
      aaV var0 = db.getInstance().getWrapper().getActiveModProfile().getFovChanger();
      if (var0.fovType == aaV.a.SMOOTH) {
         var0.aUs = var0.aUt;
         var0.aUt = (float)(var0.aUt + (var0.aUu - var0.aUt) * 0.5);
      }
   }

   public static float apY() {
      Yl var0 = db.getInstance().getActiveModProfile();
      if (var0 != null) {
         aaV var1 = var0.getFovChanger();
         if (var1 != null && var1.isEnabled() && var1.fovType == aaV.a.VANILLA) {
            return 2.142857F;
         }
      }

      return 1.5F;
   }

   private static enum a {
      VANILLA,
      SMOOTH,
      OLD;
   }
}
