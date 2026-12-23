package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class abi extends net.badlion.clientcommon.mods.render.bF {
   private transient MutableInt renderStringId = new MutableInt(-1);
   private transient auh aUF = new auh(this);
   @aBP
   private MutableBoolean showText = new MutableBoolean(true);
   @aBP
   private MutableBoolean fancyFont = new MutableBoolean(true);
   @aBP
   private aCN backgroundColor = new aCN(Integer.MIN_VALUE);
   @aBP
   private aCN labelColor = new aCN(-1);

   public abi() {
      super(LC.cW("Minecraft Monday"), LC.cW("Turn off all mods at once"), false);
      this.setShowInModslist(db.getInstance().getWrapper().getPermissions().contains("famous"));
      this.iconDimension = new net.badlion.clientcommon.util.aU(95, 42);
   }

   @Override
   public void init() {
      super.init();
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_JOIN);
      this.registerEvent(net.badlion.clientcommon.event.a.SINGLEPLAYER_JOIN);
      if (this.isEnabled()) {
         this.aqO();
      }
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      if (var1) {
         this.aqO();
      }
   }

   @Override
   public void onEvent(Event var1) {
      if ((var1 instanceof fJ || var1 instanceof fM) && this.isEnabled()) {
         this.aqO();
      }

      if (var1 instanceof fC && this.isEnabled() && this.showText.isTrue()) {
         this.backgroundColor.awq();
         this.labelColor.awq();
         boolean var2 = this.fancyFont.getValue() || !db.jn.Mm() || ((fC)var1).lw();
         this.fd(var2);
         this.aUF.c(0.0F, 0.0F, 90.0F, 12.0F, this.backgroundColor);
         if (!this.fancyFont.getValue()) {
            if (!((fC)var1).lw() && db.jn.Mm()) {
               db.jn.a(this.renderStringId, LC.translate("Minecraft Monday"), 6, 3, this.labelColor, false);
            } else {
               db.minecraft.UO().a(LC.translate("Minecraft Monday"), 6, 3, this.labelColor, false, false);
            }
         } else {
            db.badlionFontRenderer.a(2.0F, 1.0F, LC.translate("Minecraft Monday"), 11.0F, net.badlion.clientcommon.util.h.a.TITLE, this.labelColor, true);
         }

         this.fe(var2);
         if (var2) {
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         }
      }

      super.onEvent(var1);
   }

   private void aqO() {
      dh var1 = db.getInstance().getWrapper();

      for (Yq var3 : var1.getActiveModProfile().getAllMods()) {
         if (var3 != this && var3 instanceof Ys) {
            boolean var4 = ((Ys)var3).isEnabledByDefault();
            if (var4) {
               var3.setForceEnabled(true);
               var3.setForceDisabled(false);
            } else {
               var3.setForceEnabled(false);
               var3.setForceDisabled(true);
            }
         }
      }
   }
}
