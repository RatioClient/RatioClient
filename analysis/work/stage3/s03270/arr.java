package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.PersistentValuesManager;
import org.apache.commons.lang3.mutable.MutableInt;

public class arr extends ait {
   private final transient MutableInt[] bzG = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};

   public arr() {
      super("JerryBoxTracker", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.MIDDLE_RIGHT, 0.5F, 0.5F, 250.0F, 90.0F, 1920, 1080));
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
         if (var2.isEnabled() && var2.jerrySpawnTracker.isTrue() && asw.isOnSkyblock() && "Jerry".equals(ais.bhL.aNh())) {
            this.aDY();
            PersistentValuesManager.a var3 = ais.bhq.aFe();
            this.b(
               0,
               0,
               var2.fancyFont.isTrue(),
               new net.badlion.clientcommon.util.cq[]{
                  new net.badlion.clientcommon.util.cq(this.bzG[0], LC.b("{0}Green Jerry Boxes: {1}", WY.GREEN, var3.greenJerryBoxes), 1.0F, aCN.afV),
                  new net.badlion.clientcommon.util.cq(this.bzG[1], LC.b("{0}Blue Jerry Boxes: {1}", WY.BLUE, var3.blueJerryBoxes), 1.0F, aCN.afV),
                  new net.badlion.clientcommon.util.cq(this.bzG[2], LC.b("{0}Purple Jerry Boxes: {1}", WY.DARK_PURPLE, var3.purpleJerryBoxes), 1.0F, aCN.afV),
                  new net.badlion.clientcommon.util.cq(this.bzG[3], LC.b("{0}Golden Jerry Boxes: {1}", WY.GOLD, var3.goldenJerryBoxes), 1.0F, aCN.afV)
               }
            );
            this.aDZ();
         }
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.jerrySpawnTracker.isTrue() && asw.isOnSkyblock() && "Jerry".equals(ais.bhL.aNh());
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.jerrySpawnTracker.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Jerry Mayor - Jerry Spawn Tracker");
   }
}
