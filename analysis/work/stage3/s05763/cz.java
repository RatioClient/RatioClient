package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.WJ;
import net.badlion.a.dF;
import net.badlion.a.db;

public class cz {
   public static final WJ cJz = db.jd.dY("blc/textures/menu/home/bl-client-logo.png");

   public static void m(int var0, int var1, int var2, int var3, int var4, int var5) {
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.getInstance().getWrapper().getActiveModProfile().getShowProtection().render(var4, var5);
      db.iW.adZ();
      db.iW.adT();
      db.jl.a(cJz);
      dF.h var6 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getWatermarkLocation();
      if (var6 == dF.h.ABOVE_INVENTORY && var1 - 27 - 2 < 0) {
         var6 = dF.h.BOTTOM_RIGHT;
      } else if (var6 == dF.h.UNDER_INVENTORY && var1 + var3 + 2 + 27 > var5) {
         var6 = dF.h.BOTTOM_RIGHT;
      }

      switch (var6) {
         case ABOVE_INVENTORY:
            db.iY.b(var0 + var2 / 2 - 53, var1 - 27 - 2, 0.0F, 0.0F, 106, 24, 106.0F, 24.0F);
            break;
         case UNDER_INVENTORY:
            db.iY.b(var0 + (var2 - 106), var1 + var3 + 2, 0.0F, 0.0F, 106, 24, 106.0F, 24.0F);
            break;
         case BOTTOM_RIGHT:
            db.iY.b(var4 - 106 - 5, var5 - 27 - 2, 0.0F, 0.0F, 106, 24, 106.0F, 24.0F);
      }

      db.iW.aea();
   }
}
