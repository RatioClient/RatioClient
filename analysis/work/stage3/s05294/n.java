package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import net.badlion.a.UI;
import net.badlion.a.Ys;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.eK;
import net.badlion.a.eU;
import net.badlion.a.fT;
import net.badlion.clientcommon.event.Event;

public class n extends Ys {
   private static final int bGC = 1;
   private transient int adj = 0;
   private transient boolean bGD = false;

   public n() {
      super("Disable Enderman Teleport", "", true);
      this.setShowInModslist(false);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.enableDisableEndermanTeleportation.isTrue();
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.ATTACK_ENTITY);
      this.registerEvent(net.badlion.clientcommon.event.a.ENDERMAN_TELEPORT);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof eK) {
         UI var2 = ((eK)var1).kw();
         if (var2.Xk() && !var2.isDead()) {
            this.bGD = true;
         }
      }

      if (var1 instanceof fT && this.bGD && this.adj++ > 1) {
         this.adj = 0;
         this.bGD = false;
      }

      if (var1 instanceof eU && this.bGD) {
         var1.setCancelled(true);
      }
   }
}
