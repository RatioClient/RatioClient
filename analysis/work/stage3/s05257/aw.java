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

public class aw extends ait {
   private static final WJ bFV = db.jd.n("skyblockaddons", "icons/endermangroup.png");
   private final transient MutableInt stringRenderId = new MutableInt(-1);

   public aw() {
      super("TotalZealotCounter", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_RIGHT, 0.3609F, 0.525F, 124.0F, 31.0F, 1920, 1080));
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
         String var5 = "";
         if (var4) {
            var5 = "12345";
         } else {
            UUID var6 = db.getInstance().getActiveModProfile().getModProfileInfo().anH();
            PersistentValuesManager.b var7 = var3.z(var6);
            if (var7 == null) {
               if (var3.kills <= 0 && var3.totalKills <= 0 && var3.summoningEyeCount <= 0) {
                  var7 = new PersistentValuesManager.b();
               } else {
                  var7 = new PersistentValuesManager.b(var3.kills, var3.totalKills, var3.summoningEyeCount);
                  var3.kills = 0;
                  var3.totalKills = 0;
                  var3.summoningEyeCount = 0;
               }

               var3.a(var7);
            }

            if (var7.totalKills <= 0) {
               var5 = String.valueOf(var7.kills);
            } else {
               var5 = String.valueOf(var7.totalKills + var7.kills);
            }
         }

         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.adZ();
         db.jl.a(bFV);
         db.iY.b(0, 0, 0.0F, 16.0F, 16, 16, 16.0F, 16.0F);
         net.badlion.clientcommon.util.aF.glPopMatrix();
         this.b(
            18,
            0,
            var2.fancyFont.isTrue(),
            new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.stringRenderId, var5, 1.0F, var2.totalZealotCountColor)}
         );
         this.aDZ();
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled()
         && var1.showTotalZealotCount.isTrue()
         && asw.isOnSkyblock()
         && asw.getCurrentLocation() != null
         && (!var1.zealotCounterEndOnly.getValue() || asw.getCurrentLocation().isInEnd());
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showTotalZealotCount.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Zealot Counter - Total Zealot Count");
   }
}
