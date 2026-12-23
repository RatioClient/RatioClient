package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.Yc;
import net.badlion.a.aBP;
import net.badlion.a.abS;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.gb;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.NotNull;

public class Z extends ait {
   @aBP
   public final MutableBoolean showLobbyDayUnder30 = new MutableBoolean(true);
   private final transient MutableInt bIW = new MutableInt(-1);

   public Z() {
      super("LobbyDay", "", true);
      this.setShowInModslist(false);
      this.a(new gb[]{gb.GRAPHICS});
      this.h(new net.badlion.a.b(net.badlion.a.l.MIDDLE_LEFT, 0.0234F, 0.5F, 130.0F, 30.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   protected void eF(boolean var1) {
      Yc var2 = db.minecraft.kA();
      if (var2 != null) {
         Pair var3 = aUy();
         if (!((Double)var3.getA() > 30.0) || !this.showLobbyDayUnder30.isTrue() || var1) {
            boolean var4 = this.graphicModeSettings.iG().getValue() || !db.jn.Mm() || var1;
            this.fd(var4);
            this.a(this.bIW, (Xl)var3.getB());
            this.fe(var4);
            super.eF(var1);
         }
      }
   }

   @NotNull
   public static Pair<Double, Xl> aUy() {
      long var0 = abS.asi();
      double var2 = var0 / 20.0 / 60.0 / 20.0;
      String var4 = String.valueOf(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.e(var2, 2));
      return Pair.of(
         var2,
         net.badlion.clientcommon.util.ab.a(
            net.badlion.clientcommon.util.ab.a("Day", WY.GOLD),
            net.badlion.clientcommon.util.ab.a("> ", WY.GRAY),
            net.badlion.clientcommon.util.ab.a(var4, WY.WHITE)
         )
      );
   }

   @Override
   public void reset() {
      this.showLobbyDayUnder30.setValue(true);
      super.reset();
   }

   @Override
   public String aDP() {
      return LC.b("Show Current Lobby Day");
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.enableLobbyDay.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.enableLobbyDay.setValue(false);
      super.setDisabled();
   }
}
