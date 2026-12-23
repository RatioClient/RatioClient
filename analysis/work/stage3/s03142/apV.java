package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class apV extends ait {
   private static final int bMS = -765;
   private static final int bMT = -1085;
   private static final int bMU = 29;
   private static final int bMV = -415;
   private transient ais bGf;

   public apV() {
      super("Crimson Isle Map", "", true);
      this.h(new net.badlion.a.b(l.TOP_LEFT, 0.0F, 0.0F, 370.0F, 320.0F, 1920, 1080));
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
      ais var1 = this.getActiveModProfile().getSkyblockAddons();
      if (!var1.isEnabled()) {
         return false;
      } else {
         asw var2 = asw.getCurrentLocation();
         return var2 != null && var2.isInNether() && this.bGf.enableCrimsonIsleMap.isTrue();
      }
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.enableCrimsonIsleMap.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Crimson Isle Map");
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled() && !db.minecraft.getGameSettings().agU().ahW()) {
         UP var2 = db.minecraft.UP();
         if (var2 == null) {
            return;
         }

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
               var5 = XG.v(var5, -765.0F, 29.0F);
               var6 = XG.v(var6, -1085.0F, -415.0F);
               var5 = (var5 - -765.0F) / 794.0F;
               var6 = (var6 - -1085.0F) / 670.0F;
            }

            this.aDY();
            db.iW.adZ();
            short var7 = 567;
            short var8 = 481;
            var5 *= var7;
            var6 *= var8;
            if (db.jl.c(gP.yj)) {
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               db.iW.r(0.65F, 0.65F, 0.0F);
               gI.b(0.0F, 0.0F, 0.0F, 0.0F, var7, var8);
            }

            if (db.jl.c(gP.xT)) {
               net.badlion.clientcommon.util.W.a(this.bGf.crimsonMapMarkerColor.Ay());
               double var9 = this.bGf.crimsonMapMarkerScale.getValue();
               db.iW.aes();
               db.iW.s(var5, var6, 0.0F);
               db.iW.y(var9, var9, 0.0);
               db.iW.A(db.minecraft.Vj().WG() + 180.0F, 0.0F, 0.0F, 1.0F);
               gI.b(-7.5F, -10.5F, 0.0F, 0.0F, 15.0F, 21.0F);
               db.iW.aet();
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            }

            db.iW.aea();
            this.aDZ();
         }
      }
   }
}
