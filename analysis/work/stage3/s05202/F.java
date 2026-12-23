package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import net.badlion.a.LC;
import net.badlion.a.Us;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asl;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aP;
import org.apache.commons.lang3.mutable.MutableInt;

public class F extends ait {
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

   public F() {
      super("EssenceDisplay", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.d(net.badlion.a.l.MIDDLE_RIGHT, 0.68F, 0.5F, 2.0F));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled()) {
         this.aTM();
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.showEssenceHud.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showEssenceHud.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Essence Hud Element");
   }

   public void aTM() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      if (this.isEnabled()) {
         byte var2 = 0;
         int var3 = 0;

         for (asl var7 : asl.values()) {
            if (!this.a(var7)) {
               int var8 = ais.bhh.b(var7);
               String var9 = String.format("%,d", var8);
               int var10 = var1.fancyFont.isTrue() ? db.badlionFontRenderer.a(var9, 15.0F, net.badlion.clientcommon.util.h.a.TEXT) : db.minecraft.UO().cq(var9);
               var3 = Math.max(var3, var10 + 6 + 18);
               var2 += 18;
            }
         }

         this.bn(var3 * 2, var2 * 2 + 2);
         Us var12 = db.minecraft;
         int var13 = 0;

         for (asl var17 : asl.values()) {
            if (!this.a(var17)) {
               int var18 = ais.bhh.b(var17);
               String var11 = String.format("%,d", var18);
               net.badlion.clientcommon.util.aF.glPushMatrix();
               net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               db.iW.adZ();
               var12.UM().q(var17.getResourceLocation());
               aP.a(2.0, var13 * 18 + 2, 0.0F, 0.0F, 16.0, 16.0, 16.0F, 16.0F);
               net.badlion.clientcommon.util.aF.glPopMatrix();
               this.a(this.bFY[var13], 22.0F, var13 * 18 + 4, var11, var1.fancyFont.isTrue(), true, var1.showEssenceHudColor);
               var13++;
            }
         }

         this.aDZ();
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean a(asl var1) {
      ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      if (!var2.essenceHudIslandSpecific.isTrue()) {
         switch (var1) {
            case WITHER:
               return var2.showWitherEssenceInHud.isFalse();
            case SPIDER:
               return var2.showSpiderEssenceInHud.isFalse();
            case UNDEAD:
               return var2.showUndeadEssenceInHud.isFalse();
            case DRAGON:
               return var2.showDragonEssenceInHud.isFalse();
            case GOLD:
               return var2.showGoldEssenceInHud.isFalse();
            case DIAMOND:
               return var2.showDiamondEssenceInHud.isFalse();
            case ICE:
               return var2.showIceEssenceInHud.isFalse();
            case CRIMSON:
               return var2.showCrimsonEssenceInHud.isFalse();
            default:
               throw new IllegalStateException();
         }
      } else {
         asw.b var3 = asw.getCurrentIsland();
         return (var1 != asl.DRAGON || var3 != asw.b.THE_END)
            && (var1 != asl.CRIMSON || var3 != asw.b.CRIMSON_ISLE)
            && (var1 != asl.DIAMOND || var3 != asw.b.CRYSTAL_HOLLOWS)
            && (var1 != asl.GOLD || var3 != asw.b.DWARVEN_MINES)
            && (var1 != asl.ICE || var3 != asw.b.WINTER_ISLAND)
            && (var1 != asl.SPIDER || var3 != asw.b.SPIDERS_DEN)
            && (var1 != asl.UNDEAD || var3 != asw.b.DUNGEON_HUB)
            && (var1 != asl.WITHER || var3 != asw.b.DUNGEON_HUB);
      }
   }
}
