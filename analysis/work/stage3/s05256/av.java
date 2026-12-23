package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import net.badlion.a.LC;
import net.badlion.a.WJ;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.clientcommon.event.Event;

public class av extends ait {
   private static final WJ ICONS = db.jd.n("skyblockaddons", "ticker.png");

   public av() {
      super("TickerChargesDisplay", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.BOTTOM_RIGHT, 0.9F, 0.3F, 84.0F, 18.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled()) {
         boolean var2 = db.getInstance().fD().isOpen();
         int var3 = ais.bhe.aEC();
         int var4 = var2 ? 3 : var3;
         if (var3 == -1 && !var2) {
            return;
         }

         this.aDY();
         net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.adZ();
         db.minecraft.UM().q(ICONS);
         int var5 = var2 ? 4 : ais.bhe.aED();

         for (int var6 = 0; var6 < var5; var6++) {
            if (var6 < var4) {
               db.iY.b(var6 * 11, 0, 0.0F, 0.0F, 9, 9, 18.0F, 9.0F);
            } else {
               db.iY.b(var6 * 11, 0, 9.0F, 0.0F, 9, 9, 18.0F, 9.0F);
            }
         }

         this.aDZ();
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.showTickerChargesDisplay.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showTickerChargesDisplay.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Show Ticker Charges");
   }
}
