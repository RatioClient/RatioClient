package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WF;
import net.badlion.a.Wr;
import net.badlion.a.Ws;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.fT;
import net.badlion.a.fZ;
import net.badlion.a.qk;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aZ extends Ys {
   private static final Logger LOGGER = LogManager.getLogger(aZ.class);
   public static final List<String> cbS = new ArrayList<>();
   @aBP
   private final MutableBoolean darkInventoryBackground = new MutableBoolean(false);
   @aBP
   private final MutableDouble blurAmount = new MutableDouble(0.4);
   @aBP
   private final net.badlion.clientcommon.util.az oldBlur = new net.badlion.clientcommon.util.az(false);
   private static float cbT;

   public aZ() {
      super(LC.cW("Inventory Blur"), LC.cW("Blurs the background of inventories and overlays"), false, Yv.VISUAL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(70, 58);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931280-Inventory-Blur");
      this.forceAddMod = true;
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER_LAST);
      super.init();
      if (net.badlion.a.db.getInstance().fr().is1_21_5AndUp()) {
         this.oldBlur.a(false, "Old blur broken in 1.21.5");
      }
   }

   @Override
   public void reset() {
      this.blurAmount.setValue(0.4);
      this.oldBlur.setValue(false);
      this.darkInventoryBackground.setValue(false);
      net.badlion.clientcommon.util.E.bAE();
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      if (WF.aic()) {
         var3.a(YJ.GENERAL).fh(LC.b("The Optifine \"Fast Render\" option must be disabled for this feature to work."));
      }

      var3.a(YJ.GENERAL).a(new Zh(LC.b("Old Blur"), this.oldBlur, new ba(this)));
      var3.a(YJ.GENERAL)
         .a(
            new Zl(LC.b("Blur Amount"), new bb(this), this.blurAmount.floatValue(), 0.0F, 2.0F, 0.01F),
            new Zh(LC.b("Dark Inventory"), this.darkInventoryBackground)
         );
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fT) {
         if (this.oldBlur.isTrue() && net.badlion.clientcommon.util.E.isRunning()) {
            this.gk(false);
         }
      } else if (var1 instanceof fZ && net.badlion.a.db.minecraft.Vv().isEnabled() && net.badlion.a.db.js.AD() && this.beV()) {
         net.badlion.a.db.js.an(4.0F * this.blurAmount.floatValue());
      }

      super.onEvent(var1);
   }

   public boolean beU() {
      if (!this.isEnabled()) {
         return false;
      } else {
         return this.oldBlur.isFalse() ? false : this.beV();
      }
   }

   public boolean beV() {
      if (net.badlion.a.db.getInstance().fC().ayv()) {
         return false;
      } else {
         Wr var1 = net.badlion.a.db.minecraft.US();
         if (!this.isEnabled() || var1 == null) {
            return false;
         } else if (var1 instanceof Ws) {
            return false;
         } else if (var1.afU()) {
            return false;
         } else {
            return var1.afR() ? true : net.badlion.a.db.minecraft.kA() != null;
         }
      }
   }

   @Override
   public void setForceDisabled(boolean var1) {
      boolean var2 = this.isEnabled();
      super.setForceDisabled(var1);
      if (var1 && var2 && this.oldBlur.isTrue()) {
         net.badlion.clientcommon.util.E.bAB();
      }
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      net.badlion.clientcommon.util.E.bAB();
      this.gk(true);
      if (var1 && !net.badlion.a.db.minecraft.Vv().isEnabled()) {
         net.badlion.a.db.getInstance()
            .fI()
            .a(new qk(LC.b("Shader Mod"), LC.b("Fast Render and Anti Aliasing must be disabled for this feature to work."), LC.b("Ok"), null, null), true);
         super.setEnabled(false);
      }
   }

   public void bdQ() {
      if (this.isEnabled()) {
         this.bdR();
      }
   }

   private void bdR() {
      if (this.oldBlur.isTrue()) {
         net.badlion.clientcommon.util.E.bdQ();
         this.gk(true);
      }
   }

   public void gk(boolean var1) {
      if (this.oldBlur.isTrue()) {
         float var2 = this.beU() ? 1.0F : 0.0F;
         if (var1 || cbT != var2) {
            cbS.forEach(var2x -> {
               if (net.badlion.clientcommon.util.E.a(var2x, "Inventory", var2, 0.0F, 0.0F)) {
                  net.badlion.clientcommon.util.E.a(var2x, "BlurDir", this.blurAmount.floatValue(), 0.0F);
                  cbT = var2;
                  LOGGER.info("[InventoryBlur] Uniforms updated to : " + var2);
               }
            });
         }
      }
   }

   public void bdS() {
      cbT = -1.0F;
   }

   public boolean beW() {
      return this.darkInventoryBackground.booleanValue();
   }

   static {
      if (net.badlion.a.db.getInstance().fr().is1_21_6AndUp()) {
         cbS.add("minecraft:blc_blur_v2.0-1.21.6/1");
         cbS.add("minecraft:blc_blur_v2.0-1.21.6/2");
      } else if (net.badlion.a.db.getInstance().fr().is1_21_2AndUp()) {
         cbS.add("program/blc_inventoryblur-new");
      } else {
         cbS.add("blc_inventoryblur");
      }
   }
}
