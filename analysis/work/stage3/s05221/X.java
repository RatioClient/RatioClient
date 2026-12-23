package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.Calendar;
import java.util.TimeZone;
import net.badlion.a.LC;
import net.badlion.a.WJ;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class X extends ait {
   private static final WJ bJc = db.jd.n("skyblockaddons", "icons/jacob.png");
   private final transient MutableInt stringRenderId = new MutableInt(-1);

   public X() {
      super("JacobsContestTimer", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.MIDDLE_CENTER, 0.9F, 0.2F, 147.0F, 31.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (var2.isEnabled() && var2.showJacobContestTimer.isTrue() && (asw.isOnSkyblock() || var2.showJacobContestTimerInOtherGames.isTrue())) {
            this.aDY();
            Calendar var3 = Calendar.getInstance(TimeZone.getTimeZone("EST"));
            if (var3.get(12) >= 15) {
               var3.add(11, 1);
            }

            var3.set(12, 15);
            var3.set(13, 0);
            int var4 = (int)Math.round((var3.getTimeInMillis() - System.currentTimeMillis()) / 1000.0);
            int var5 = var4 / 3600;
            int var6 = var4 / 60 % 60;
            int var7 = var4 % 60;
            StringBuilder var8 = new StringBuilder();
            if (var5 > 0) {
               var8.append(var5).append(":");
            }

            if (var6 < 10) {
               var8.append("0");
            }

            var8.append(var6).append(":");
            if (var7 < 10) {
               var8.append("0");
            }

            var8.append(var7);
            String var9 = var8.toString();
            net.badlion.clientcommon.util.aF.glPushMatrix();
            net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            db.iW.adZ();
            db.jl.a(bJc);
            db.iY.b(0, 0, 16.0F, 0.0F, 16, 16, 16.0F, 16.0F);
            net.badlion.clientcommon.util.aF.glPopMatrix();
            this.b(
               18,
               0,
               var2.fancyFont.isTrue(),
               new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.stringRenderId, var9, 1.0F, var2.jacobsContestTimerColor)}
            );
            this.aDZ();
         }
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.showJacobContestTimer.isTrue() && (asw.isOnSkyblock() || var1.showJacobContestTimerInOtherGames.isTrue());
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (!asw.isOnSkyblock()) {
         var1.showJacobContestTimerInOtherGames.setValue(false);
      } else {
         var1.showJacobContestTimer.setValue(false);
      }

      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Jacob's Farming Contest Timer");
   }
}
