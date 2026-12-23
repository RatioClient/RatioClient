package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import net.badlion.a.LC;
import net.badlion.a.Vg;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class o extends ait {
   private static final Vg bGE = asA.b(
      "§f§f§7[Lvl 100] §6Dolphin", null, "48f53ffe-a3f0-3280-aac0-11cc0d6121f4", "cefe7d803a45aa2af1993df2544a28df849a762663719bfefc58bf389ab7f5"
   );
   private final transient MutableInt stringRenderId = new MutableInt(-1);

   public o() {
      super("DolphinPetCounter", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_CENTER, 0.5F, 0.2F, 102.0F, 31.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof fC) {
            this.aDY();
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            net.badlion.clientcommon.util.aF.glPushMatrix();
            net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
            this.a(bGE, 0, -1);
            net.badlion.clientcommon.util.aF.glPopMatrix();
            ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            String var3 = String.valueOf(ais.bhq.aFe().seaCreaturesKilled);
            this.b(
               18, 0, var2.fancyFont.isTrue(), new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.stringRenderId, var3, 1.0F)}
            );
            this.aDZ();
         }

         super.onEvent(var1);
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.showDolphinPetCounter.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showDolphinPetCounter.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Dolphin Pet Counter");
   }
}
