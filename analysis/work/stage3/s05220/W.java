package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.amR;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.clientcommon.event.Event;

public class W extends ait {
   public static final aCN baT = new aCN();
   private static final List<amR> bJb = new ArrayList<>(
      Arrays.asList(new amR(WY.DARK_PURPLE + "Forceful Ember Chestplate", null, 1), new amR("Boat", null, -1), new amR(WY.BLUE + "Aspect of the End", null, 1))
   );

   public W() {
      super("ItemPickupLog", LC.cW("Item Pickup Log"), true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.0F, 0.0F, 338.0F, 60.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (!var2.isEnabled() || var2.itemPickupLog.isFalse() || !asw.isOnSkyblock()) {
            return;
         }

         Object var3 = db.getInstance().fD().isOpen() ? bJb : ais.bhb.aFU();
         if (var3.isEmpty()) {
            return;
         }

         this.aDY();
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         byte var4 = 0;

         for (amR var6 : var3) {
            String var7 = (var6.aOy() > 0 ? WY.GREEN + "+" : WY.RED + "-") + " " + Math.abs(var6.aOy()) + "x " + WY.RESET + var6.getDisplayName();
            this.a(var6.getRenderStringId(), 1.0F, var4, var7, var2.fancyFont.isTrue(), baT);
            var4 += 10;
         }

         this.aDZ();
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.itemPickupLog.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.itemPickupLog.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.cW("Item Pickup Log");
   }
}
