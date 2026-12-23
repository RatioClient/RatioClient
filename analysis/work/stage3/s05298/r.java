package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import net.badlion.a.LC;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class r extends ait {
   private static Vg bGK;
   private final transient MutableInt stringRenderId = new MutableInt(-1);

   public r() {
      super("DungeonDeathCounter", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.0F, 0.0F, 78.0F, 31.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled()) {
         int var2 = ais.bhD.aIJ();
         boolean var3 = db.getInstance().fD().isOpen();
         if (!var3 && !asw.isInDungeon()) {
            return;
         }

         String var4 = Integer.toString(var2);
         this.aDY();
         ais var5 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         this.b(
            18,
            0,
            var5.fancyFont.isTrue(),
            new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.stringRenderId, var4, 1.0F, var5.dungeonDeathCounterColor)}
         );
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
         this.a(bGK, 0, -1);
         net.badlion.clientcommon.util.aF.glPopMatrix();
         this.aDZ();
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.showDungeonDeathCounter.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showDungeonDeathCounter.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Dungeon Death Counter");
   }

   static {
      if (db.getInstance().fr().is1_14AndUp()) {
         bGK = db.minecraft.UW().b(Vl.SKELETON_SKULL);
      } else {
         bGK = db.minecraft.UW().b(Vl.SKULL);
      }
   }
}
