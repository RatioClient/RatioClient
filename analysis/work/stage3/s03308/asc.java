package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class asc extends ait {
   private static final long bVO = 1000000L;
   private static final long bVP = 3850000L;
   private static final long bVQ = 15400000L;
   private static final long bVR = 1668571356000L;
   private final transient MutableInt bVS = new MutableInt(-1);
   private final transient MutableInt bVT = new MutableInt(-1);
   private final transient auh aUF;
   private transient asc.a bVU = this.baf();
   private transient int adj = 0;

   public asc() {
      super("DenRainTimer", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.TOP_CENTER, 0.05F, 0.07F, 202.0F, 44.0F, 1920, 1080));
      this.aUF = new auh(this);
   }

   @Override
   public void init() {
      super.init();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof fT) {
            this.adj++;
            if (this.adj > 20) {
               this.adj = 0;
               this.bVU = this.baf();
               if (!XG.F(this.mz().getWidth() / this.mz().getHeight(), 4.590909F, 0.1)) {
                  this.box.setSize(this.box.getWidth(), this.box.getWidth() * 44.0F / 202.0F);
               }
            }
         }

         if (var1 instanceof fC) {
            ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (!var2.showDenRainTimer.isTrue() && !var2.showDenThunderTimer.isTrue()) {
               return;
            }

            boolean var3 = db.getInstance().fD().isOpen();
            String var4 = WY.GOLD + "Den thunder" + WY.GRAY + ": " + this.bVU.bah();
            String var5 = WY.GOLD + "Den rain" + WY.GRAY + ": " + this.bVU.bag();
            if (var3) {
               var4 = WY.GOLD + "Den thunder" + WY.GRAY + ": 4h 32m";
               var5 = WY.GOLD + "Den rain" + WY.GRAY + ": 29m 51s";
            }

            if (var2.showDenRainTimerOnlyInDen.isTrue() && (asw.getCurrentLocation() == null || !asw.getCurrentLocation().isInSpidersDen()) && !var3) {
               return;
            }

            byte var7 = 22;
            int var6;
            if ((!var2.showDenRainTimer.isTrue() || !var2.showDenThunderTimer.isTrue()) && !var3) {
               if (var2.showDenRainTimer.isTrue()) {
                  var6 = db.minecraft.UO().cq(var5) + 2;
               } else {
                  if (!var2.showDenThunderTimer.isTrue()) {
                     return;
                  }

                  var6 = db.minecraft.UO().cq(var4) + 2;
               }
            } else {
               var6 = Math.max(db.minecraft.UO().cq(var4), db.minecraft.UO().cq(var5)) + 2;
               var7 = 44;
            }

            var6 = (int)(var6 * (2.0 * this.getScaleY() / this.getScaleX()));
            this.bn(var6, var7);
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            if (var2.showDenRainTimerBackground.isTrue()) {
               this.aUF.c(0.0F, 0.0F, var6, var7, this.graphicModeSettings.jg());
            }

            byte var8 = -5;
            if (var2.showDenThunderTimer.isTrue() || var3) {
               this.b(1, var8, var2.fancyFont.isTrue(), new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.bVT, var4, 1.0F)});
               var8 += 10;
            }

            if (var2.showDenRainTimer.isTrue() || var3) {
               this.b(1, var8, var2.fancyFont.isTrue(), new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.bVS, var5, 1.0F)});
            }

            this.aDZ();
         }

         super.onEvent(var1);
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && (var1.showDenRainTimer.isTrue() || var1.showDenThunderTimer.isTrue()) && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showDenRainTimer.setValue(false);
      var1.showDenThunderTimer.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Spiders Den");
   }

   public asc.a baf() {
      asc.a var1 = new asc.a();
      long var2 = (System.currentTimeMillis() - 1668571356000L) % 15400000L;
      long var4 = 15400000L - var2;
      long var6 = var4 % 3850000L;
      var1.bVV = var6 < 1000000L;
      var1.bVW = var4 < 1000000L;
      var1.bVX = var1.bVV ? var6 : var6 - 1000000L;
      var1.bVY = var1.bVW ? var4 : var4 - 1000000L;
      return var1;
   }

   private static String al(long var0) {
      if (var0 < 60000L) {
         return WY.WHITE.toString() + var0 / 1000L + "s";
      } else {
         return var0 < 3600000L
            ? WY.WHITE.toString() + var0 / 1000L / 60L + "m " + var0 / 1000L % 60L + "s"
            : WY.WHITE.toString() + var0 / 1000L / 60L / 60L + "h " + var0 / 1000L / 60L % 60L + "m";
      }
   }

   public static class a {
      public boolean bVV;
      public boolean bVW;
      public long bVX;
      public long bVY;

      public String bag() {
         return this.bVV ? WY.GREEN + "NOW! " + WY.WHITE + "(Ends in: " + asc.al(this.bVX) + ")" : WY.WHITE + asc.al(this.bVX);
      }

      public String bah() {
         return this.bVW ? WY.GREEN + "NOW! " + WY.WHITE + "(Ends in: " + asc.al(this.bVY) + ")" : WY.WHITE + asc.al(this.bVY);
      }
   }
}
