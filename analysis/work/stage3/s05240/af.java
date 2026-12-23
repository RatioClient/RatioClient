package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.concurrent.TimeUnit;
import net.badlion.a.LC;
import net.badlion.a.Vg;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.eL;
import net.badlion.a.fC;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.PersistentValuesManager;
import org.apache.commons.lang3.mutable.MutableInt;

public class af extends ait {
   private static final Vg bJq = asA.b(
      "§f§f§7[Lvl 100] §6Rock", null, "1ed7c993-8190-3055-a48c-f70f71b17284", "cb2b5d48e57577563aca31735519cb622219bc058b1f34648b67b8e71bc0fa"
   );
   private final transient MutableInt stringRenderId = new MutableInt(-1);
   private final transient Cache<Xk, Boolean> bJr = Caffeine.newBuilder().expireAfterWrite(1L, TimeUnit.SECONDS).build();

   public af() {
      super("RockPetDisplay", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_CENTER, 0.5F, 0.0F, 102.0F, 31.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.registerEvent(net.badlion.clientcommon.event.a.BLOCK_CHANGE);
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         PersistentValuesManager var2 = ais.bhq;
         PersistentValuesManager.a var3 = var2.aFe();
         if (var1 instanceof eL) {
            eL var4 = (eL)var1;
            Xk var5 = var4.kx();
            if (this.bJr.getIfPresent(var5) != null && (var4.kz().alW().akK() || var4.kz().alW().alN())) {
               var3.oresMined++;
               this.bJr.invalidate(var5);
            }
         }

         if (var1 instanceof fC) {
            this.aDY();
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            net.badlion.clientcommon.util.aF.glPushMatrix();
            net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
            this.a(bJq, 0, -1);
            net.badlion.clientcommon.util.aF.glPopMatrix();
            ais var6 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            String var7 = String.valueOf(var3.oresMined);
            this.b(
               18, 0, var6.fancyFont.isTrue(), new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.stringRenderId, var7, 1.0F)}
            );
            this.aDZ();
         }

         super.onEvent(var1);
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.showRockPetCounter.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showRockPetCounter.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Rock Pet Counter");
   }

   public void d(XX var1, Xk var2) {
      if (this.isEnabled() && this.i(var1)) {
         this.bJr.put(var2, true);
      }
   }

   public boolean i(XX var1) {
      return var1.alW().akm() || var1.aml() || var1.amm() || var1.alW().alM();
   }
}
