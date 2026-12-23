package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class aqJ extends ait {
   private final transient MutableInt stringRenderId = new MutableInt(-1);

   public aqJ() {
      super("DungeonRoomName", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.TOP_RIGHT, 0.6594F, 0.375F, 160.0F, 18.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public String aDP() {
      return LC.b("Dungeon Room Name");
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.showDungeonRoomName.isTrue() && asw.isInDungeon();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled()) {
         ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         String var3 = "Room Not Found";
         boolean var4 = db.getInstance().fD().isOpen();
         this.aDY();
         if (!var4 && ais.bhD.aJA().isPresent()) {
            alB var5 = ais.bhD.aJA().get().aKV();
            alH var6;
            if (var5 != null && (var6 = var5.aLk()) != null) {
               var3 = var6.fu(false);
            }
         }

         if (var3 == null) {
            var3 = "Looking for room";
         }

         this.b(0, 0, var2.fancyFont.isTrue(), new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.stringRenderId, var3, 1.0F)});
         this.aDZ();
      }
   }
}
