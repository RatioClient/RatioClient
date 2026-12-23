package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.Locale;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.WJ;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class C extends ait {
   private static final WJ bHF = db.jd.n("skyblockaddons", "icons/irongolem.png");
   private static final WJ bHG = db.jd.n("skyblockaddons", "icons/endermangroup.png");
   private final transient MutableInt[] bFY = new MutableInt[]{new MutableInt(-1), new MutableInt(-1)};

   public C() {
      super("EndstoneProtectorDisplay", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.0F, 0.0F, 171.0F, 32.0F, 1920, 1080));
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
         if ((asw.getCurrentLocation() == null || !asw.getCurrentLocation().isInEnd() || ais.bhu.aER() == null) && !var2) {
            return;
         }

         this.aDY();
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
         net.badlion.clientcommon.mods.misc.skyblockaddons.manager.m.a var3 = ais.bhu.aER();
         if (var2 && var3 == null) {
            var3 = net.badlion.clientcommon.mods.misc.skyblockaddons.manager.m.a.STAGE_3;
         }

         int var4 = Math.min(var3.ordinal(), 5);
         String var5 = String.format(Locale.ROOT, "Stage %s", var4);
         int var6 = 20 + this.cq(var5) + 2;
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.adZ();
         db.jl.a(bHF);
         db.iY.b(0, 0, 0.0F, 16.0F, 16, 16, 16.0F, 16.0F);
         db.jl.a(bHG);
         db.iY.b(var6, 0, 0.0F, 16.0F, 16, 16, 16.0F, 16.0F);
         net.badlion.clientcommon.util.aF.glPopMatrix();
         ais var7 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         this.b(
            18,
            0,
            var7.fancyFont.isTrue(),
            new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.bFY[0], var5, 1.0F, var7.endstoneProtectorDisplayColor)}
         );
         String var8 = String.valueOf(ais.bhu.aES());
         this.b(
            var6 + 16 + 2,
            0,
            var7.fancyFont.isTrue(),
            new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.bFY[1], var8, 1.0F, var7.endstoneProtectorDisplayColor)}
         );
         this.aDZ();
      }

      super.onEvent(var1);
   }

   private int cq(String var1) {
      ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (var2.fancyFont.isTrue()) {
         float var3 = 2.0F * (float)this.getScaleY();
         return (int)(db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0F * var3, var1) / var3);
      } else {
         return db.minecraft.UO().cq(var1);
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.showEndstoneProtectorDisplay.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showEndstoneProtectorDisplay.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Endstone Protector Display");
   }
}
