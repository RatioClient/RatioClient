package net.badlion.a;
import mc.*;

import java.util.Map;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class abW extends Ys {
   private static boolean aVL = false;
   private transient boolean aVM = false;
   private transient boolean aVN = false;
   private transient float aVO = 0.0F;
   @aBP
   private final MutableDouble defaultZoomFactor = new MutableDouble(4.0);
   @aBP
   private final MutableBoolean adaptiveSensitivity = new MutableBoolean(true);
   @aBP
   private final MutableDouble adaptiveSensitivityRatio = new MutableDouble(1.0);
   @aBP
   private final MutableBoolean smoothMoving = new MutableBoolean(true);
   @aBP
   private final MutableBoolean scrollToZoomIn = new MutableBoolean(true);
   @aBP
   private final MutableDouble scrollZoomInSpeed = new MutableDouble(1.0);
   @aBP
   private final MutableBoolean smoothZoom = new MutableBoolean(true);
   @aBP
   private final Xv.a zoomKeybindKeyToSave = Xv.a.KEY_UNKNOWN;
   @aBP
   private boolean migratedKeys = false;
   @aBP
   private final net.badlion.clientcommon.util.az useOptifineZoom = new net.badlion.clientcommon.util.az(false);
   @aBP
   private final gm zoomKeybind = new gm(Xv.a.KEY_O, false, false, false);
   @aBP
   private final MutableBoolean zoomKeybindToggle = new MutableBoolean(false);
   private transient int aVP;
   private transient boolean aVQ = false;
   private transient float aVR = 0.0F;
   private transient long lastSmoothUpdate = -1L;
   private transient float aVS = Float.MIN_VALUE;
   private transient boolean aVT = false;

   public abW() {
      super(LC.cW("Zoom"), LC.cW("Use a key to lower your FOV and zoom in"), false, Yv.POPULAR, Yv.PVP);
      this.iconDimension = new net.badlion.clientcommon.util.aU(79, 79);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013917120-Zoom-Mod");
      this.forceAddMod = true;
   }

   @Override
   public void registerKeybinds(Yr var1) {
      if (!this.migratedKeys) {
         this.zoomKeybind.b(this.zoomKeybindKeyToSave);
         this.migratedKeys = true;
      }

      WD var2 = db.minecraft.getGameSettings().et("of.key.zoom");
      if (var2 != null) {
         Xv.a var3 = db.jG.dL(var2.getKeyCode());
         if (var3 != Xv.a.KEY_UNKNOWN) {
            this.aVP = var2.getKeyCode();
            aVL = true;
            if (this.zoomKeybind.mh() == Xv.a.KEY_UNKNOWN) {
               this.zoomKeybind.b(db.jG.dL(this.aVP));
            }
         }
      } else {
         this.useOptifineZoom.a(false, LC.b("This setting is only available when using Optifine."));
      }

      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("Zoom"), LC.b("Zoom Keybind"), this.zoomKeybind, new abX(this)));
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      YQ var4 = var3.a(YJ.GENERAL);
      var4.a(
         new Zp(LC.b("Badlion Zoom"), this.zoomKeybind),
         new Zh(
            LC.b("Use Optifine Zoom"),
            LC.b("Uses the Optifine keybind and zoom instead of BLC. Doesn't support mulit-keybinds or BLC Zoom Mod features."),
            this.useOptifineZoom,
            new abY(this)
         )
      );
      if (this.useOptifineZoom.isTrue() && aVL) {
         var4.a(new Zt(LC.b("Optifine Zoom"), db.minecraft.getGameSettings().et("of.key.zoom"), new abZ(this)));
         return var3.r(this);
      } else {
         var4.a(
            new Zh(
               LC.b("Keybind (Toggle)"),
               LC.b("If enabled, the keybind will toggle the zoom state, meaning the key won't have to be held down to zoom"),
               this.zoomKeybindToggle,
               new aca(this)
            ),
            new Zh(LC.b("Scroll to Zoom In Farther"), this.scrollToZoomIn),
            new Zh(LC.b("Smooth Camera Movement"), this.smoothMoving),
            new Zh(LC.b("Smooth Zoom"), this.smoothZoom),
            new Zl(LC.b("Scroll Zoom In Speed"), this.scrollZoomInSpeed, 0.1F, 10.0F, 0.1F)
         );
         var4.a(new Zl(LC.b("Default Zoom"), new acb(this), this.defaultZoomFactor.floatValue(), 1.0F, 20.0F, 0.1F));
         var3.fg(LC.b("Sensitivity"))
            .a(
               new Zo(
                     LC.b("Zoom Mouse Sensitivity"),
                     LC.b(
                        "A ratio of 1.0 means that at 2.0x zoom, your mouse sensitivity is halved, and so on. Higher ratio = higher sensitivity at lower zoom."
                     ),
                     this.adaptiveSensitivityRatio,
                     0.05F,
                     2.0F,
                     0.01F
                  )
                  .P(this.adaptiveSensitivity)
            );
         return var3.r(this);
      }
   }

   @Override
   public void reset() {
      this.defaultZoomFactor.setValue(4.0);
      this.adaptiveSensitivity.setValue(true);
      this.adaptiveSensitivityRatio.setValue(1.0);
      this.scrollToZoomIn.setValue(true);
      this.scrollZoomInSpeed.setValue(1.0);
      this.smoothMoving.setValue(true);
      this.smoothZoom.setValue(true);
      this.zoomKeybindToggle.setValue(false);
      this.aVO = 0.0F;
      this.aVM = false;
      this.aVN = false;
      this.useOptifineZoom.setValue(false);
      if (!aVL) {
         this.useOptifineZoom.a(false, LC.b("This setting is only available when using Optifine."));
      }

      this.zoomKeybind.reset();
      super.reset();
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
      super.init();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled() && !this.useOptifineZoom.isTrue() && !this.smoothZoom.isFalse()) {
         if (var1 instanceof fY) {
            boolean var2 = this.aVT || this.zoomKeybind.mh() != Xv.a.KEY_UNKNOWN && this.zoomKeybind.matches();
            var2 &= db.minecraft.US() == null;
            if (!var2 && !this.aVQ && this.aVR > 0.001F) {
               db.minecraft.getGameSettings().ec(false);
            }

            if (this.smoothMoving.isFalse()) {
               if (!var2 && this.aVS != Float.MIN_VALUE) {
                  db.minecraft.getGameSettings().ct(this.aVS);
                  this.aVS = Float.MIN_VALUE;
               } else if (var2) {
                  if (this.aVS == Float.MIN_VALUE) {
                     this.aVS = db.minecraft.getGameSettings().ahx();
                  }

                  if (this.adaptiveSensitivity.isTrue()) {
                     float var3 = this.defaultZoomFactor.floatValue() + this.aVO;
                     float var4 = db.minecraft.getGameSettings().ahm();
                     float var5 = var4 / var3;
                     float var6 = this.aVS * (var5 / var4) * this.adaptiveSensitivityRatio.floatValue();
                     if (var6 <= 0.0F || var3 <= 1.0F) {
                        var6 = this.aVS;
                     }

                     db.minecraft.getGameSettings().ct(var6);
                  }
               }
            }

            long var9 = System.currentTimeMillis();
            float var10 = 0.006F;
            if (this.lastSmoothUpdate != -1L) {
               long var11 = var9 - this.lastSmoothUpdate;
               if (!var2) {
                  var11 *= -1L;
               }

               this.aVR += var10 * (float)var11;
            } else {
               this.aVR += var10;
            }

            this.aVR = Math.min(1.0F, Math.max(0.0F, this.aVR));
            this.lastSmoothUpdate = var9;
         }
      }
   }

   public float asw() {
      return !this.aVM && !this.smoothZoom.isFalse()
         ? 1.0F + Math.max(1.0F, this.defaultZoomFactor.floatValue() - 1.0F) * this.aVR * this.aVR * this.aVR
         : this.defaultZoomFactor.floatValue();
   }

   public boolean asx() {
      if (this.smoothMoving.isTrue()) {
         return this.smoothZoom.isFalse() ? true : this.aVT || this.zoomKeybind.mh() != Xv.a.KEY_UNKNOWN && this.zoomKeybind.matches();
      } else {
         return false;
      }
   }

   public boolean asy() {
      return this.aVM;
   }

   public boolean isPressed() {
      if (!this.isEnabled() || this.useOptifineZoom.isTrue()) {
         return false;
      } else {
         return !this.smoothZoom.isFalse() ? this.aVR != 0.0F : this.aVT || this.zoomKeybind.mh() != Xv.a.KEY_UNKNOWN && this.zoomKeybind.matches();
      }
   }

   public void eJ(boolean var1) {
      this.aVN = var1;
   }

   public boolean asz() {
      return this.aVN;
   }

   public void cN(float var1) {
      this.aVO = var1;
   }

   public float asA() {
      return this.smoothZoom.isFalse() ? this.aVO : this.aVO * this.aVR * this.aVR * this.aVR;
   }

   public boolean A(double var1) {
      if (this.isEnabled() && this.scrollToZoomIn.isTrue() && this.isPressed()) {
         if (var1 > 0.0) {
            this.aVO = (float)(this.aVO + this.scrollZoomInSpeed.getValue());
         } else {
            this.aVO = (float)(this.aVO - this.scrollZoomInSpeed.getValue());
         }

         this.a(this.defaultZoomFactor);
         return false;
      } else {
         return true;
      }
   }

   public void a(MutableDouble var1) {
      if (var1.floatValue() + this.aVO < 1.0F) {
         this.aVO = -var1.floatValue() + 1.0F;
      }

      if (this.aVO > 50.0F) {
         this.aVO = 50.0F;
      }
   }

   public void eK(boolean var1) {
      this.aVQ = var1;
   }

   public boolean asB() {
      return this.aVQ;
   }

   public boolean asC() {
      return !this.isEnabled() ? true : this.useOptifineZoom.booleanValue();
   }
}
