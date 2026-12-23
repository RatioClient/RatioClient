package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.WJ;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.eY;
import net.badlion.a.fC;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class j extends ait {
   private static final Vg bGt = db.minecraft.UW().b(Vl.IRON_SWORD);
   private static final Vg bGu = db.minecraft.UW().b(Vl.NETHER_STAR);
   private static final WJ bFV = db.jd.n("skyblockaddons", "icons/warp.png");
   private final transient MutableInt[] bFY = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};
   private transient long bGv = -1L;

   public j() {
      super("CombatTimerDisplay", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_RIGHT, 0.7688F, 0.1083F, 162.0F, 62.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.registerEvent(net.badlion.clientcommon.event.a.ENTITY_HURT_EFFECT);
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof fC) {
            boolean var2 = db.getInstance().fD().isOpen();
            long var3 = this.bGv + 1000L;
            double var5 = (var3 - System.currentTimeMillis()) / 1000.0;
            if (var5 <= 0.0) {
               if (!var2) {
                  return;
               }

               var5 = 5.0;
            }

            this.aDY();
            net.badlion.clientcommon.util.aF.glPushMatrix();
            net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
            byte var7 = 15;
            int var8 = this.cq("IN COMBAT") + 16 + 2;
            String var9 = this.ad(var5) + "s";
            int var10 = this.cq(var9);
            byte var11 = 4;
            byte var12 = 2;
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            this.a(bGt, 0, 0);
            this.a(bGu, var8 / 2 - var10 - var11 / 2 - 16 - 2, var7);
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            db.iW.adZ();
            db.jl.a(bFV);
            db.iY.b(var8 / 2 + var11 / 2, var7 + 2, 0.0F, 0.0F, 13, 13, 13.0F, 13.0F);
            net.badlion.clientcommon.util.aF.glPopMatrix();
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            this.drawString("IN COMBAT", 18, 4, 0);
            this.drawString(var9, var8 / 2 - var10 - var11 / 2, var7 + 4, 1);
            this.drawString(var9, var8 / 2 + var11 / 2 + 13 + var12, var7 + 4, 2);
            this.aDZ();
         } else if (var1 instanceof eY) {
            UI var13 = ((eY)var1).kw();
            UP var14 = db.minecraft.UP();
            if (var13 == var14) {
               List var4 = db.minecraft.kA().e(var14.lO() - 3.0, var14.lP() - 2.0, var14.lQ() - 3.0, var14.lO() + 3.0, var14.lP() + 2.0, var14.lQ() + 3.0);
               boolean var15 = false;

               for (UI var16 : var4) {
                  if (var16.WC() || var16.Xl() || var16.Xo()) {
                     var15 = true;
                     break;
                  }
               }

               if (var15) {
                  this.bGv = System.currentTimeMillis();
               }
            }
         }

         super.onEvent(var1);
      }
   }

   private void drawString(String var1, int var2, int var3, int var4) {
      ais var5 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      this.a(this.bFY[var4], var2, var3, var1, var5.fancyFont.isTrue(), true, var5.combatTimerDisplayColor);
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

   private String ad(double var1) {
      long var3 = (int)Math.round(var1 * 10.0);
      long var5 = var3 % 10L;
      return var5 == 0L ? var3 / 10L + ".0" : var3 / 10L + "." + var5;
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.showCombatTimerDisplay.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showCombatTimerDisplay.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Show Combat Timer Display");
   }
}
