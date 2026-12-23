package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.WY;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class aE extends ait {
   private final transient MutableInt stringRenderId = new MutableInt(-1);
   private transient net.badlion.clientcommon.mods.misc.skyblockaddons.manager.I.c bLO = null;

   public aE() {
      super("VoidgloomNukeTimer", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.MIDDLE_RIGHT, 0.23125F, 0.020648967F, 146.0F, 31.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (var2.isEnabled() && var2.voidgloomBeaconTimer.isTrue()) {
            this.aDY();
            String var3;
            if (this.bLO == null) {
               var3 = WY.RED + LC.b("No Beacon");
            } else {
               long var4 = 5000L - (System.currentTimeMillis() - this.bLO.aHb());
               if (var4 > 0L) {
                  long var6 = var4 / 10L % 100L;
                  var3 = "" + WY.RED + var4 / 1000L + "." + (var6 < 10L ? "0" : "") + var6;
               } else {
                  this.bLO = null;
                  var3 = WY.RED + LC.b("No Beacon");
               }
            }

            this.a(0, 0, var2.fancyFont.isTrue(), new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.stringRenderId, var3, 1.0F)});
            this.aDZ();
         }
      }

      if (var1 instanceof fT) {
         ais var8 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (var8.isEnabled() && var8.voidgloomBeaconTimer.isTrue()) {
            UP var9 = db.minecraft.UP();
            if (var9 != null) {
               this.bLO = ais.bhF.I(var9.lO(), var9.lP(), var9.lQ());
            } else {
               this.bLO = null;
            }
         }
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled()
         && var1.showVoidgloomInfo.isTrue()
         && asw.isOnSkyblock()
         && asw.getCurrentLocation() != null
         && asw.getCurrentLocation().isInEnd();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showVoidgloomInfo.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Voidgloom Info");
   }
}
