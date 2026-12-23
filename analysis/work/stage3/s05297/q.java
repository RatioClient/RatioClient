package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.EnumMap;
import java.util.Map;
import net.badlion.a.LC;
import net.badlion.a.Us;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asl;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fN;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aP;
import org.apache.commons.lang3.mutable.MutableInt;

public class q extends ait {
   private final transient MutableInt[] bFY = new MutableInt[]{
      new MutableInt(-1),
      new MutableInt(-1),
      new MutableInt(-1),
      new MutableInt(-1),
      new MutableInt(-1),
      new MutableInt(-1),
      new MutableInt(-1),
      new MutableInt(-1)
   };
   private final transient Map<asl, Integer> bGJ = new EnumMap<>(asl.class);

   public q() {
      super("DungeonCollectedEssencesDisplay", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.MIDDLE_LEFT, 0.68F, 0.5F, 145.0F, 135.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.registerEvent(net.badlion.clientcommon.event.a.SKYBLOCK_ESSENCE_UPDATE);
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         if (this.isEnabled()) {
            boolean var2 = db.getInstance().fD().isOpen();
            if (!var2 && !asw.isInDungeon()) {
               return;
            }

            this.aDY();
            this.a(0, 0, var2, !var2);
            this.aDZ();
         }
      } else if (var1 instanceof fN) {
         fN var3 = (fN)var1;
         this.bGJ.compute(var3.lE(), (var1x, var2x) -> var2x == null ? var3.lG() : var2x + var3.lG());
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.showDungeonCollectedEssencesDisplay.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showDungeonCollectedEssencesDisplay.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Collected Essences Display");
   }

   public void a(int var1, int var2, boolean var3, boolean var4) {
      if (this.isEnabled()) {
         Us var5 = db.minecraft;
         int var6 = var1;
         int var8 = var5.UO().cq("99");
         int var9 = 0;

         for (asl var13 : asl.values()) {
            int var14 = this.bGJ.getOrDefault(var13, 0);
            if (var3) {
               var14 = 99;
            } else if (var14 <= 0 && var4) {
               continue;
            }

            int var15 = var9 % 2;
            int var16 = var9 / 2;
            if (var15 == 0) {
               var6 = var1;
            } else if (var15 == 1) {
               var6 = var1 + 18 + 2 + var8 + 5;
            }

            int var7 = var2 + var16 * 18;
            net.badlion.clientcommon.util.aF.glPushMatrix();
            net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            db.iW.adZ();
            var5.UM().q(var13.getResourceLocation());
            aP.a(var6, var7, 0.0F, 0.0F, 16.0, 16.0, 16.0F, 16.0F);
            net.badlion.clientcommon.util.aF.glPopMatrix();
            ais var17 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            this.a(this.bFY[var9], var6 + 18 + 2, var7 + 2, String.valueOf(var14), var17.fancyFont.isTrue(), true, var17.collectedEssencesDisplayColor);
            var9++;
         }
      }
   }

   public void aTk() {
      this.bGJ.clear();
   }
}
