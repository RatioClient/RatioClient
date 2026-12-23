package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.VF;
import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.WJ;
import net.badlion.a.WY;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class Y extends ait {
   private static final WJ bJd = db.jd.n("skyblockaddons", "icons/book.png");
   private final transient MutableInt stringRenderId = new MutableInt(-1);

   public Y() {
      super("LegionCounter", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.MIDDLE_RIGHT, 0.2484375F, 0.2979351F, 147.0F, 31.0F, 1920, 1080));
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
         if (!var2.isEnabled() || var2.showLegionCounter.isFalse()) {
            return;
         }

         UP var3 = db.minecraft.UP();
         if (var3 == null) {
            return;
         }

         this.aDY();
         boolean var4 = false;

         for (int var5 = 1; var5 < 5; var5++) {
            Vg var6 = var3.cI(var5);
            if (!var6.isEmpty() && var6.aaM()) {
               Optional var7 = var6.aaO();
               if (var7.isPresent()) {
                  VN var8 = (VN)var7.get();
                  if (var8.ej("enchantments") && var8.en("enchantments").ej("ultimate_legion")) {
                     var4 = true;
                     break;
                  }
               }
            }
         }

         String var11;
         if (!var4) {
            var11 = WY.RED + "0";
         } else {
            int var12 = 0;

            for (UP var14 : db.minecraft.kA().ang()) {
               UUID var9 = var14.WI();
               VF var10 = db.minecraft.UY();
               if (!Objects.equals(var3.WI(), var9) && var9.version() == 4 && var3.c(var14) <= 900.0 && var10 != null && var10.o(var9) != null) {
                  var12++;
               }
            }

            var11 = String.valueOf(Math.min(var12, 20));
            if (var12 > 20) {
               var11 = var11 + "+";
            }
         }

         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glScalef(2.0F, 2.0F, 1.0F);
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.adZ();
         db.jl.a(bJd);
         db.iY.b(0, 0, 16.0F, 0.0F, 16, 16, 16.0F, 16.0F);
         net.badlion.clientcommon.util.aF.glPopMatrix();
         this.b(20, 0, var2.fancyFont.isTrue(), new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.stringRenderId, var11, 1.0F)});
         this.aDZ();
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.showLegionCounter.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showLegionCounter.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Legion Player Counter");
   }
}
