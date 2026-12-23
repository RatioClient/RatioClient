package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.Map;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class aar extends Ys {
   @aBP
   private MutableBoolean f5MenuOption = new MutableBoolean(false);
   @aBP
   private Xv.a keyBind = Xv.a.KEY_LMENU;
   @aBP
   private boolean migratedKeys = false;
   @aBP
   private gm toggleKeybind = new gm(Xv.a.KEY_LMENU, false, false, false);
   @aBP
   @aBX(
      bpW = "3.18.2"
   )
   private MutableBoolean togglePerspective = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.18.2"
   )
   private MutableBoolean smoothCamera = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.18.2"
   )
   private aar.a start = aar.a.BACK;
   private transient int lastPov = -1;
   protected static float prevUnlockedYaw = 0.0F;
   protected static float prevUnlockedPitch = 0.0F;
   protected static float unlockedYaw = 0.0F;
   protected static float unlockedPitch = 0.0F;
   public static boolean unlocked = false;
   private transient boolean keybindWasHeld = false;
   private transient boolean state = false;
   private transient float smoothProgress = 0.5F;
   private transient float smoothProgressPrev = 0.5F;
   private transient long lastSmoothUpdate = -1L;

   public aar() {
      super(LC.cW("Perspective"), LC.cW("View your player from 360 degrees"), false, Yv.PVP);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991119-Perspective-Mod");
      this.names.addAll(Arrays.asList("360", "Freelook", "F5"));
      this.iconDimension = new net.badlion.clientcommon.util.aU(106, 86);
      this.forceAddMod = true;
   }

   @Override
   public void registerKeybinds(Yr var1) {
      if (!this.migratedKeys) {
         this.toggleKeybind.b(this.keyBind);
         this.migratedKeys = true;
      }

      this.toggleKeybind.c(Xv.a.KEY_LMENU);
      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("Perspective"), LC.b("Perspective Keybind"), this.toggleKeybind, var1x -> {
         if (var1x) {
            this.state = !this.state;
            return true;
         } else {
            return false;
         }
      }));
   }

   @Override
   public void reset() {
      this.f5MenuOption.setValue(false);
      this.toggleKeybind.reset();
      this.togglePerspective.setValue(false);
      this.smoothCamera.setValue(false);
      this.start = aar.a.BACK;
      this.state = false;
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Zh(LC.b("F5 Menu"), LC.b("Add an extra F5 mode to look around unlocked."), this.f5MenuOption),
            new Zp(LC.b("Perspective Keybind"), this.toggleKeybind),
            new Zh(LC.b("Toggle Perspective"), this.togglePerspective, var1x -> this.state = false),
            new Zh(LC.b("Smooth Camera"), this.smoothCamera, var1x -> this.lastSmoothUpdate = -1L),
            new Ze<>(LC.b("Perspective Start"), this.start, aar.a.values(), var1x -> this.start = var1x, aar.a::getDisplay)
         );
      return var3.r(this);
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      this.state = false;
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
      this.state = false;
      super.init();
   }

   @Override
   public boolean isEnabled() {
      UP var1 = db.minecraft.UP();
      return super.isEnabled() || var1 != null && var1.cB();
   }

   public boolean isActuallyEnabled() {
      return super.isEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (db.minecraft.UP() == null && var1 instanceof fT) {
         this.state = false;
         this.lastSmoothUpdate = -1L;
      }

      if (var1 instanceof fq) {
         boolean var2 = unlocked;
         boolean var3 = db.minecraft.UP().cB();
         int var4 = db.minecraft.getGameSettings().ahf();
         if (this.isEnabled() && (var4 == 3 || db.minecraft.Vi())) {
            boolean var5 = this.isPressed();
            if ((var4 == 3 || var5) && var5) {
               this.keybindWasHeld = true;
            }

            if (!unlocked) {
               if (var5) {
                  if (this.gameInstance.getGameSettings().ahf() != 3) {
                     this.lastPov = this.gameInstance.getGameSettings().ahf();
                     this.gameInstance.getGameSettings().dv(1);
                  }

                  unlocked = true;
                  prevUnlockedYaw = this.gameInstance.Vj().WG();
                  prevUnlockedPitch = this.gameInstance.Vj().WH();
                  unlockedYaw = this.gameInstance.Vj().WG();
                  unlockedPitch = this.gameInstance.Vj().WH();
                  if (var3 || this.start == aar.a.FRONT) {
                     prevUnlockedYaw -= 180.0F;
                     unlockedYaw -= 180.0F;
                     prevUnlockedPitch = -prevUnlockedPitch;
                     unlockedPitch = -unlockedPitch;
                  }

                  db.minecraft.Vk();
               }
            } else if (var5) {
               if (var4 == 0) {
                  this.lastPov = 0;
                  this.gameInstance.getGameSettings().dv(1);
               }
            } else {
               if (this.keybindWasHeld) {
                  this.keybindWasHeld = false;
                  if (this.lastPov >= 0 && this.lastPov < 3) {
                     this.gameInstance.getGameSettings().dv(this.lastPov);
                     this.lastPov = -1;
                  } else {
                     this.gameInstance.getGameSettings().dv(0);
                  }
               }

               unlocked = false;
               this.gameInstance.Vk();
            }
         } else if (unlocked) {
            if (this.lastPov != -1) {
               this.gameInstance.getGameSettings().dv(this.lastPov);
               this.lastPov = -1;
            } else {
               this.gameInstance.getGameSettings().dv(0);
            }

            unlocked = false;
            this.gameInstance.Vk();
         }

         if (var2 != unlocked) {
            this.smoothProgress = this.smoothProgressPrev = this.lastPov != 0 ? 1.0F : 0.5F;
         }
      }

      if (this.smoothCamera.isTrue() && var1 instanceof fY) {
         long var7 = System.currentTimeMillis();
         float var8 = 0.004F;
         if (this.lastSmoothUpdate != -1L) {
            long var9 = var7 - this.lastSmoothUpdate;
            this.smoothProgress += var8 * (float)var9;
         } else {
            this.smoothProgress += var8;
         }

         this.smoothProgress = Math.min(1.0F, Math.max(0.0F, this.smoothProgress));
         this.lastSmoothUpdate = var7;
      }

      super.onEvent(var1);
   }

   public boolean isF5MenuOption() {
      return this.f5MenuOption.getValue();
   }

   public gm getToggleKeybind() {
      return this.toggleKeybind;
   }

   public boolean isPressed() {
      return !this.isEnabled()
         ? false
         : this.toggleKeybind.mh() != Xv.a.KEY_UNKNOWN && this.toggleKeybind.matches()
            || this.gameInstance.getGameSettings().ahf() == 3
            || this.togglePerspective.isTrue() && this.state;
   }

   public static float getSmoothProgress(float var0) {
      Yl var1 = db.getInstance().getActiveModProfile();
      if (var1 == null) {
         return 1.0F;
      } else {
         aar var2 = var1.getPerspective();
         if (var2.smoothCamera.isTrue() && var2.isActuallyEnabled()) {
            float var3 = 1.0F * var2.smoothProgress * var2.smoothProgress * var2.smoothProgress;
            float var4 = var2.smoothProgressPrev + (var3 - var2.smoothProgressPrev) * var0;
            var2.smoothProgressPrev = var3;
            return var4;
         } else {
            return 1.0F;
         }
      }
   }

   public static enum a {
      BACK(LC.cW("Back")),
      FRONT(LC.cW("Front"));

      private final String display;

      private a(String var3) {
         this.display = var3;
      }

      public String getDisplay() {
         return LC.translate(this.display);
      }
   }
}
