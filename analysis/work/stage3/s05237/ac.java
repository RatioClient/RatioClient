package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.text.DecimalFormat;
import java.util.LinkedList;
import java.util.Locale;
import net.badlion.a.LC;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.anP;
import net.badlion.a.anQ;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class ac extends ait {
   public static final aCN baT = new aCN();
   private static final DecimalFormat bJk = new DecimalFormat("#,###.##");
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

   public ac() {
      super("PowerOrbStatus", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.1F, 0.1F, 196.0F, 75.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      anQ.a var2 = ais.bhr.aQI();
      if (var1 instanceof fC && this.isEnabled()) {
         ais var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         boolean var4 = db.getInstance().fD().isOpen();
         anP var5 = null;
         int var6 = 0;
         if (var4) {
            var5 = anQ.bCy.aQJ();
            var6 = anQ.bCy.getSeconds();
         } else if (var2 != null) {
            var5 = var2.aQJ();
            var6 = var2.getSeconds();
         }

         if (var5 == null) {
            return;
         }

         String var7 = String.format(Locale.ROOT, "§e%ss", var6);
         byte var8 = 1;
         byte var9 = 9;
         int var10 = var9 * 3;
         int var11 = var10 + var9;
         int var12 = ais.bhe.aEx();
         double var13 = var12 * var5.getHealthRegen();
         this.aDY();
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
         int var15 = 0;
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.adZ();
         db.jl.a(var5.getResourceLocation());
         db.iY.b(0, 0, 0.0F, 0.0F, var10, var10, var10, var10);
         net.badlion.clientcommon.util.aF.glPopMatrix();
         if (var3.powerOrbDetailedMode.isTrue()) {
            LinkedList var16 = new LinkedList();
            if (var13 > 0.0) {
               var16.add(String.format(Locale.ROOT, "§c+%s ❤/s", af(var13)));
            }

            if (var5.getManaRegen() > 0.0) {
               int var17 = ais.bhe.aEv();
               double var18 = var17 / 50.0;
               var18 += var18 * var5.getManaRegen();
               var16.add(String.format(Locale.ROOT, "§b+%s ✎/s", af(var18)));
            }

            var16.addAll(var5.getDisplayLines());
            int var20 = (var9 + var8) * var16.size();
            if (!var5.isFlare()) {
               this.drawString(var7, Math.round(var10 / 2.0F - this.cq(var7) / 2.0F), var10, var15);
            }

            int var22 = Math.round(var11 / 2.0F - var20 / 2.0F);

            for (int var19 = 0; var19 < var16.size(); var19++) {
               this.drawString((String)var16.get(var19), var10 + 3, var22 + var19 * (var9 + var8), ++var15);
            }
         } else if (!var5.isFlare()) {
            this.drawString(var7, var10, Math.round(var10 / 2.0F - var9 / 2.0F), var15);
         }

         this.aDZ();
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.showPowerOrbStatus.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showPowerOrbStatus.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Show Power Orb Status");
   }

   public static String af(double var0) {
      return bJk.format(var0);
   }

   private void drawString(String var1, int var2, int var3, int var4) {
      ais var5 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      this.a(this.bFY[var4], var2, var3, var1, var5.fancyFont.isTrue(), baT);
   }

   private int cq(String var1) {
      ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var2.fancyFont.isTrue() ? db.badlionFontRenderer.a(var1, 12.0F, net.badlion.clientcommon.util.h.a.TEXT) : db.minecraft.UO().cq(var1);
   }
}
