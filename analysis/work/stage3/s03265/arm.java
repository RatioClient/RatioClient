package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class arm extends ait {
   private final transient MutableInt bSz = new MutableInt(-1);
   private final transient MutableInt bSA = new MutableInt(-1);
   private final transient auh aUF;

   public arm() {
      super("FishingRodCastTimer", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.MIDDLE_LEFT, 0.0234F, 0.5F, 270.0F, 26.0F, 1920, 1080));
      this.aUF = new auh(this);
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
   }

   @Override
   public void onEvent(Event var1) {
      super.onEvent(var1);
      if (asw.isOnSkyblock()) {
         net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.a var2 = db.getInstance().getActiveModProfile().getSkyblockAddons().biz;
         ais var3 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         if (this.isEnabled() && var1 instanceof fY && var3.showFishBobTimerOnBob.isTrue()) {
            var2.da(db.minecraft.UR().ake());
         }

         if (this.isEnabled() && var3.showFishBobTimerHUD.isTrue() && var1 instanceof fC) {
            boolean var4 = db.getInstance().fD().isOpen();
            String var5 = var2.aNU();
            if (var5 == null) {
               if (!var4) {
                  return;
               }

               var5 = "12.30";
            }

            boolean var6 = var3.fancyFont.isTrue();
            boolean var7 = this.graphicModeSettings.jp().booleanValue();
            boolean var8 = var3.showFishBobTimerHudPrefix.isTrue();
            int var9 = var8 ? this.ayg() : 60;
            int var10 = this.ayf();
            this.bn(var9, var10);
            int var11 = var6 ? 1 : 2;
            this.aUF.c(0.0F, 0.0F, var9, var10, this.graphicModeSettings.jg());
            if (var6) {
               db.iW.aes();
               db.iW.r(0.8F, 0.8F, 0.0F);
            }

            if (var3.showFishBobTimerHudPrefix.isTrue()) {
               float var12 = this.a(this.bSz, var11, var11, LC.b("Time Since Rod Cast:{0}", " "), var6, var7, var3.fishBobPrefixColor);
               var12 += var6 ? 24.0F : 0.0F;
               var12 += 6 * (5 - var5.length());
               this.a(this.bSA, var11 + var12, var11, var5, var6, var7, var3.fishBobTimerTextColor);
            } else {
               this.a(this.bSA, var11, var11, var5, var3.fishBobTimerTextColor);
            }

            if (var6) {
               db.iW.aet();
            }

            this.aDZ();
         }
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.enableFishBobTimer.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.enableFishBobTimer.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Rod Cast Timer");
   }
}
