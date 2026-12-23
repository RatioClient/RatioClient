package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.text.DecimalFormat;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.akA;
import net.badlion.a.akD;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class u extends ait {
   private final transient MutableInt[] bFY = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};

   public u() {
      super("DungeonMilestone", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.0F, 0.0F, 193.0F, 41.0F, 1920, 1080));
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
         if (!var2 && !asw.isInDungeon()) {
            return;
         }

         akD var3 = ais.bhD.aIX();
         if (var3 == null) {
            if (!var2) {
               return;
            }

            var3 = new akD(akA.HEALER);
         }

         this.aDY();
         String var4 = "Milestone " + var3.getLevel();
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
         this.a(var3.aJD().getItem(), 0, -1);
         net.badlion.clientcommon.util.aF.glPopMatrix();
         ais var5 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         aCN var6 = var5.dungeonMilestoneColor;
         aCN var7 = var5.dungeonMilestoneValueColor;
         double var8 = Double.parseDouble(var3.getValue());
         DecimalFormat var10 = new DecimalFormat("#,###");
         float var11 = 2.0F * (float)this.getScaleY();
         float var12 = db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0F * var11, var4) / var11;
         this.a(
            (int)(var12 / 2.0F + 18.0F),
            0,
            0,
            this.getHeight(),
            var5.fancyFont.isTrue(),
            true,
            new net.badlion.clientcommon.util.cq[]{
               new net.badlion.clientcommon.util.cq(this.bFY[0], var4, 1.0F, var6),
               new net.badlion.clientcommon.util.cq(this.bFY[1], var10.format(var8), 1.0F, var7)
            }
         );
         this.aDZ();
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.showDungeonMilestoneDisplay.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showDungeonMilestoneDisplay.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Milestone Display");
   }
}
