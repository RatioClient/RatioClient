package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;
import mc.*;

import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Yc;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.gI;
import net.badlion.a.gP;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.W;

public class e extends ait {
   private static final int bMS = 202;
   private static final int bMT = 202;
   private static final int bMU = 621;
   private static final int bMV = 621;
   private transient ais bGf;

   public e() {
      super("Crystal Hollows Map", "", true);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.0F, 0.0F, 302.0F, 302.0F, 1920, 1080));
      this.setShowInModslist(false);
   }

   @Override
   public void init() {
      this.bGf = this.getActiveModProfile().getSkyblockAddons();
      this.setDynamicallyEnabled();
      super.init();
   }

   @Override
   public boolean isEnabled() {
      asw var1 = asw.getCurrentLocation();
      return this.bGf.isEnabled() && this.bGf.showCrystalHollowsMap.isTrue() && var1 != null && var1.isCrystalHollows();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showCrystalHollowsMap.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Crystal Hollows Map");
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled()) {
         if (!db.minecraft.getGameSettings().agU().ahW()) {
            UP var2 = db.minecraft.UP();
            if (var2 != null) {
               Yc var3 = var2.kA();
               if (var3 != null) {
                  boolean var4 = db.getInstance().fD().isOpen();
                  float var5;
                  float var6;
                  if (var4) {
                     var5 = 0.5F;
                     var6 = 0.5F;
                  } else {
                     var5 = (float)var2.lO();
                     var6 = (float)var2.lQ();
                     var5 = (var5 - 202.0F) / 621.0F;
                     var6 = (var6 - 202.0F) / 621.0F;
                  }

                  this.aDY();
                  db.iW.adZ();
                  short var7 = 302;
                  var5 *= var7;
                  var6 *= var7;
                  if (db.jl.c(gP.xU)) {
                     db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                     gI.b(0.0F, 0.0F, 0.0F, 0.0F, var7, var7);
                  }

                  if (this.bGf.showCrystalHollowsWaypoints.isTrue() && this.bGf.showCrystalHollowsWaypointOnMap.isTrue() && this.bGf.aDg() != null) {
                     for (f.a var9 : this.bGf.aDg().aXO()) {
                        if (var9.aXR() != null && !var9.aXR().isEmpty() && db.jl.lZ(var9.aXR())) {
                           float var10 = var9.getX();
                           float var11 = var9.getZ();
                           var10 = (var10 - 202.0F) / 621.0F;
                           var11 = (var11 - 202.0F) / 621.0F;
                           var10 *= var7;
                           var11 *= var7;
                           db.iW.aes();
                           db.iW.s(var10, var11, 0.0F);
                           gI.b(-10.5F, -10.5F, 0.0F, 0.0F, 25.0F, 25.0F);
                           db.iW.aet();
                           db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                        }
                     }
                  }

                  if (db.jl.c(gP.xT)) {
                     W.a(this.bGf.dwarvenMinesMapColor.Ay());
                     db.iW.aes();
                     db.iW.s(var5, var6, 0.0F);
                     db.iW.A(db.minecraft.Vj().WG() + 180.0F, 0.0F, 0.0F, 1.0F);
                     gI.b(-7.5F, -10.5F, 0.0F, 0.0F, 15.0F, 21.0F);
                     db.iW.aet();
                     db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                  }

                  db.iW.aea();
                  this.aDZ();
                  super.onEvent(var1);
               }
            }
         }
      }
   }
}
