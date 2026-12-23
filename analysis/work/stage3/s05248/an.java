package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.UUID;
import net.badlion.a.LC;
import net.badlion.a.WJ;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.PersistentValuesManager;
import org.apache.commons.lang3.mutable.MutableInt;

public class an extends ait {
   private static final WJ bFV = db.jd.n("skyblockaddons", "icons/summoningeye.png");
   private final transient MutableInt stringRenderId = new MutableInt(-1);

   public an() {
      super("SummoningEyeCounter", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_RIGHT, 0.3594F, 0.3833F, 124.0F, 31.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled()) {
         this.aDY();
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
         ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         PersistentValuesManager.a var3 = ais.bhq.aFe();
         boolean var4 = db.getInstance().fD().isOpen();
         UUID var5 = db.getInstance().getActiveModProfile().getModProfileInfo().anH();
         PersistentValuesManager.b var6 = var3.z(var5);
         if (var6 == null) {
            if (var3.kills <= 0 && var3.totalKills <= 0 && var3.summoningEyeCount <= 0) {
               var6 = new PersistentValuesManager.b();
            } else {
               var6 = new PersistentValuesManager.b(var3.kills, var3.totalKills, var3.summoningEyeCount);
               var3.kills = 0;
               var3.totalKills = 0;
               var3.summoningEyeCount = 0;
            }

            var3.a(var6);
         }

         String var7 = var4 ? "12345" : String.valueOf(var6.summoningEyeCount);
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.adZ();
         db.jl.a(bFV);
         db.iY.b(0, 0, 0.0F, 16.0F, 16, 16, 16.0F, 16.0F);
         net.badlion.clientcommon.util.aF.glPopMatrix();
         this.b(
            18,
            0,
            var2.fancyFont.isTrue(),
            new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.stringRenderId, var7, 1.0F, var2.summoningEyeCountColor)}
         );
         this.aDZ();
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled()
         && var1.showSummoningEyeCount.isTrue()
         && asw.isOnSkyblock()
         && asw.getCurrentLocation() != null
         && (!var1.zealotCounterEndOnly.getValue() || asw.getCurrentLocation().isInEnd());
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showSummoningEyeCount.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Zealot Counter - Summoning Eye Count");
   }
}
