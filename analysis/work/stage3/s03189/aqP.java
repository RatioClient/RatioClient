package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class aqP extends ait {
   private static final WJ bFV = db.jd.n("skyblockaddons", "icons/livid.png");
   private final transient MutableInt stringRenderId = new MutableInt(-1);

   public aqP() {
      super("LividHealthDisplay", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.TOP_RIGHT, 0.3609F, 0.525F, 124.0F, 31.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled()) {
         ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         boolean var3 = ais.bhD.aIH();
         this.aDY();
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
         boolean var4 = db.getInstance().fD().isOpen();
         Object var5;
         WY var6;
         if (var4) {
            var5 = "6.2M";
            var6 = WY.GREEN;
         } else if (!var3) {
            var5 = "Not in boss room";
            var6 = WY.RED;
         } else if (ais.bhD.aIE() == -1) {
            var5 = "Not spawned yet";
            var6 = WY.RED;
         } else {
            var5 = ais.bhD.aIG() + WY.RED + " ❤";
            var6 = WY.WHITE;
         }

         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.adZ();
         db.jl.a(bFV);
         db.iY.b(0, 0, 0.0F, 16.0F, 16, 16, 16.0F, 16.0F);
         net.badlion.clientcommon.util.aF.glPopMatrix();
         this.b(
            18,
            0,
            var2.fancyFont.isTrue(),
            new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.stringRenderId, var6 + var5, 1.0F)}
         );
         this.aDZ();
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      boolean var2 = ais.bhD.aIH();
      return var1.isEnabled() && var1.lividHealthDisplay.isTrue() && asw.isInDungeon() && (!var1.lividHealthDisplayOnlyInBossRoom.isTrue() || var2);
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.lividHealthDisplay.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Livid Health Display");
   }
}
