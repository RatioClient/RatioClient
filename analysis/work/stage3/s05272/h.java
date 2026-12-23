package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;
import mc.*;

import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.XG;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.gI;
import net.badlion.a.gP;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.W;

public class h extends ait {
   private static final int bMS = -237;
   private static final int bMT = -168;
   private static final int bMU = 236;
   private static final int bMV = 286;

   public h() {
      super("DwarvenMinesMap", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.0F, 0.0F, 402.0F, 402.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled() && !db.minecraft.getGameSettings().agU().ahW()) {
         UP var2 = db.minecraft.UP();
         if (var2 != null) {
            ais var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            boolean var4 = db.getInstance().fD().isOpen();
            float var5;
            float var6;
            if (var4) {
               var5 = 0.5F;
               var6 = 0.5F;
            } else {
               var5 = (float)var2.lO();
               var6 = (float)var2.lQ();
               var5 = XG.v(var5, -237.0F, 236.0F);
               var6 = XG.v(var6, -168.0F, 286.0F);
               var5 = (var5 - -237.0F) / 473.0F;
               var6 = (var6 - -168.0F) / 454.0F;
            }

            this.aDY();
            db.iW.adZ();
            short var7 = 402;
            var5 *= var7;
            var6 *= var7;
            if (db.jl.c(gP.xS)) {
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               gI.b(0.0F, 0.0F, 0.0F, 0.0F, var7, var7);
            }

            if (db.jl.c(gP.xT)) {
               W.a(var3.dwarvenMinesMapColor.Ay());
               db.iW.aes();
               db.iW.s(var5, var6, 0.0F);
               db.iW.A(db.minecraft.Vj().WG() + 180.0F, 0.0F, 0.0F, 1.0F);
               gI.b(-7.5F, -10.5F, 0.0F, 0.0F, 15.0F, 21.0F);
               db.iW.aet();
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            }

            db.iW.aea();
            this.aDZ();
         }
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled()
         && var1.showDwarvenMinesMap.isTrue()
         && asw.isOnSkyblock()
         && asw.getCurrentLocation() != null
         && asw.getCurrentLocation().isDwarvenMines()
         && !asw.getCurrentLocation().isCrystalHollows();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showDwarvenMinesMap.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Dwarven Mines Map");
   }
}
