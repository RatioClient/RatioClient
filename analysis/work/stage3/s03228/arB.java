package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class arB extends ait {
   private static final int bMS = -368;
   private static final int bMT = -400;
   private static final int bMU = 302;
   private static final int bMV = 320;

   public arB() {
      super("Rift Map", "", true);
      this.h(new net.badlion.a.b(l.TOP_LEFT, 0.0F, 0.0F, 302.0F, 302.0F, 1920, 1080));
      this.setShowInModslist(false);
   }

   @Override
   public void onEvent(Event var1) {
      super.onEvent(var1);
      UP var2 = db.minecraft.UP();
      if (var1 instanceof fC && var2 != null) {
         boolean var3 = db.getInstance().fD().isOpen();
         float var4;
         float var5;
         if (var3) {
            var4 = 0.5F;
            var5 = 0.5F;
         } else {
            var4 = (float)var2.lO();
            var5 = (float)var2.lQ();
            var4 = XG.v(var4, -368.0F, 302.0F);
            var5 = XG.v(var5, -400.0F, 320.0F);
            var4 = (var4 - -368.0F) / 670.0F;
            var5 = (var5 - -400.0F) / 720.0F;
         }

         short var6 = 302;
         var4 *= var6;
         var5 *= var6;
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         this.aDY();
         db.iW.adZ();
         if (db.jl.c(gP.yl)) {
            net.badlion.clientcommon.util.cc.V((int)this.box.getX(), (int)this.box.getY(), (int)this.box.getWidth(), (int)this.box.getHeight());
            db.iW.aes();
            db.iW.s(var4, var5, 0.0F);
            db.iW.r(5.0F, 5.0F, 1.0F);
            db.iW.s(-var4, -var5, 0.0F);
            gI.b(0.0F, 0.0F, 0.0F, 0.0F, var6, var6);
            db.iW.aet();
            net.badlion.clientcommon.util.cc.bCY();
         }

         if (db.jl.c(gP.xT)) {
            ais var7 = this.getActiveModProfile().getSkyblockAddons();
            net.badlion.clientcommon.util.W.a(var7.riftMapMarkerColor.Ay());
            double var8 = var7.riftMapMarkerScale.getValue();
            db.iW.aes();
            db.iW.s(var4, var5, 0.0F);
            db.iW.y(var8, var8, 0.0);
            db.iW.A(db.minecraft.Vj().WG() + 180.0F, 0.0F, 0.0F, 1.0F);
            gI.b(-7.0F, -10.5F, 0.0F, 0.0F, 14.0F, 22.0F);
            db.iW.aet();
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         }

         this.aDZ();
      }
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public boolean isEnabled() {
      ais var1 = this.getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.showRiftMap.isTrue() && asw.isInTheRift();
   }

   @Override
   public void setDisabled() {
      ais var1 = this.getActiveModProfile().getSkyblockAddons();
      var1.showRiftMap.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Rift Map");
   }
}
