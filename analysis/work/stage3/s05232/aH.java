package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.Vi;
import net.badlion.a.WJ;
import net.badlion.a.WY;
import net.badlion.a.XG;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fR;
import net.badlion.a.fT;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class aH extends ait {
   private static final List<String> bLW = Arrays.asList("NECRON_BLADE", "HYPERION", "ASTRAEA", "VALKYRIE", "SCYLLA");
   private static final WJ bJd = db.jd.n("skyblockaddons", "icons/wither.png");
   private final transient MutableInt stringRenderId = new MutableInt(-1);
   private transient boolean bLX = false;

   public aH() {
      super("WitherImpactTimer", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.MIDDLE_CENTER, 0.259375F, 0.2979351F, 147.0F, 31.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.SOUND_EVENT);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (var2.isEnabled() && var2.showWitherImpactTimer.isTrue() && this.bLX) {
            boolean var3 = db.getInstance().fD().isOpen();
            long var4 = ais.bho.gF("WITHER_IMPACT");
            String var6 = "";
            if (var3) {
               var4 = 2000L;
            }

            if (var4 != 0L) {
               double var10 = var4 / 1000.0;
               Object var9;
               if (var2.witherImpact1Dp.isTrue()) {
                  var9 = String.format(Locale.ROOT, "%.1f", var10);
               } else {
                  var9 = String.format(Locale.ROOT, "%d", (int)var10 + 1);
               }

               String var8;
               switch (var2.witherImpactDisplayMode) {
                  case FULL:
                     var8 = " second";
                     break;
                  case REDUCED:
                     var8 = " s";
                     break;
                  case TINY:
                     var8 = "s";
                     break;
                  default:
                     var8 = "";
               }

               WY var7;
               if (var4 < 1000L) {
                  var7 = WY.GOLD;
               } else {
                  var7 = WY.RED;
               }

               var6 = var7 + var9 + var8;
            } else {
               if (var2.witherImpactHideWhenReady.isTrue()) {
                  return;
               }

               switch (var2.witherImpactDisplayMode) {
                  case FULL:
                     var6 = WY.GREEN + LC.b("Ready");
                     break;
                  case REDUCED:
                     if (var2.witherImpact1Dp.isTrue()) {
                        var6 = WY.GREEN + "0.0 s";
                     } else {
                        var6 = WY.GREEN + "0 s";
                     }
                     break;
                  case TINY:
                     if (var2.witherImpact1Dp.isTrue()) {
                        var6 = WY.GREEN + "0.0s";
                     } else {
                        var6 = WY.GREEN + "0s";
                     }
               }
            }

            this.aDY();
            if (var2.witherImpactDisplayMode != aH.a.TINY) {
               net.badlion.clientcommon.util.aF.glPushMatrix();
               net.badlion.clientcommon.util.aF.glScalef(2.0F, 2.0F, 1.0F);
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               db.iW.adZ();
               db.jl.a(bJd);
               db.iY.b(0, 0, 16.0F, 0.0F, 16, 16, 16.0F, 16.0F);
               net.badlion.clientcommon.util.aF.glPopMatrix();
            }

            this.b(
               18, 0, var2.fancyFont.isTrue(), new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.stringRenderId, var6, 1.0F)}
            );
            this.aDZ();
         }
      }

      if (var1 instanceof fT) {
         ais var12 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (var12.isEnabled() && var12.showWitherImpactTimer.isTrue()) {
            this.bLX = false;
            UP var14 = db.minecraft.UP();
            if (var14 != null) {
               Vi var15 = var14.YF();

               for (Vg var16 : var15.getContents()) {
                  if (var16 != null) {
                     String var17 = asA.ad(var16);
                     if (var17 != null && bLW.contains(var17)) {
                        this.bLX = true;
                        break;
                     }
                  }
               }
            }
         }
      }

      if (var1 instanceof fR) {
         fR var13 = (fR)var1;
         if ((var13.lM().equals("mob.zombie.remedy") || var13.lM().equals("entity.zombie_villager.cure"))
            && XG.F(var13.lS(), 0.698, 0.01)
            && var13.lR() == 1.0F) {
            ais.bho.y("WITHER_IMPACT", 5);
         }
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && asw.isOnSkyblock() && var1.showWitherImpactTimer.isTrue();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showWitherImpactTimer.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Wither Impact Timer");
   }

   public static enum a {
      FULL,
      REDUCED,
      TINY;
   }
}
