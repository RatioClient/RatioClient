package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class arq extends ait {
   private static final WJ bSU = db.jd.n("skyblockaddons", "icons/jerry.png");
   private final transient MutableInt stringRenderId = new MutableInt(-1);

   public arq() {
      super("JerryBoxCooldownTimer", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.MIDDLE_RIGHT, 0.5F, 0.6F, 180.0F, 31.0F, 1920, 1080));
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
         if (var2.isEnabled() && var2.jerrySpawnCooldown.isTrue() && asw.isOnSkyblock() && "Jerry".equals(ais.bhL.aNh())) {
            this.aDY();
            long var3 = ais.bhq.aFe().lastJerryBoxTime;
            long var5 = System.currentTimeMillis() - var3;
            StringBuilder var7 = new StringBuilder();
            if (var5 > 360000L) {
               var7.append("Box available");
            } else {
               var5 /= 1000L;
               var5 = 360L - var5;
               long var8 = var5 / 60L % 60L;
               long var10 = var5 % 60L;
               var7.append("0");
               var7.append(var8).append(":");
               if (var10 < 10L) {
                  var7.append("0");
               }

               var7.append(var10);
            }

            net.badlion.clientcommon.util.aF.glPushMatrix();
            net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            db.iW.adZ();
            db.jl.a(bSU);
            db.iY.b(0, 0, 0.0F, 0.0F, 16, 16, 16.0F, 16.0F);
            net.badlion.clientcommon.util.aF.glPopMatrix();
            String var14 = var7.toString();
            this.b(
               18,
               0,
               var2.fancyFont.isTrue(),
               new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.stringRenderId, var14, 1.0F, aCN.afV)}
            );
            this.aDZ();
         }
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.jerrySpawnCooldown.isTrue() && asw.isOnSkyblock() && "Jerry".equals(ais.bhL.aNh());
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.jerrySpawnCooldown.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Jerry Mayor");
   }
}
