package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.LC;
import net.badlion.a.WJ;
import net.badlion.a.Ys;
import net.badlion.a.fC;
import net.badlion.a.fI;
import net.badlion.clientcommon.event.Event;

public class da extends Ys {
   public static boolean ceL = false;
   private static WJ ceM = net.badlion.a.db.jd.dY("blc/textures/mod/credits/sponsored_icon.png");

   public da() {
      super(LC.cW("SponsoredByBLC"), "", false);
      this.setShowInModslist(false);
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
      super.init();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && ceL) {
         float var2 = net.badlion.clientcommon.util.cb.bCT();
         net.badlion.a.db.iW.aes();
         net.badlion.a.db.iW.y(1.0 / var2, 1.0 / var2, 1.0);
         net.badlion.a.db.jl.a(ceM);
         net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         net.badlion.a.db.iW.adZ();
         byte var3 = 125;
         byte var4 = 111;
         net.badlion.a.db.iY
            .b(
               Math.max(0, net.badlion.a.db.minecraft.UH() - var3 - 6),
               Math.max(0, net.badlion.a.db.minecraft.UI() - var4 + 4),
               112.0F,
               0.0F,
               var3,
               var4,
               var3 + 112,
               var4
            );
         net.badlion.a.db.iW.aet();
      }

      if (var1 instanceof fI) {
         ceL = false;
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      return false;
   }

   @Override
   public void setEnabled(boolean var1) {
   }
}
