package net.badlion.clientcommon.mods.render;
import mc.*;

import com.google.common.base.Function;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.Xl;

class v implements Function<Boolean, Boolean> {
   v(g.c var1) {
      this.bZB = var1;
   }

   public Boolean d(Boolean var1) {
      g var2 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getAutoText();
      if (var1 && var2.isEnabled() && this.bZB.isEnabled() && g.c.e(this.bZB) != null && !g.c.e(this.bZB).isEmpty() && net.badlion.a.db.minecraft.UP() != null) {
         boolean var3 = true;
         if (g.c(var2) != null) {
            var3 = false;

            for (g.d var5 : g.c(var2)) {
               if (g.d.a(var5, g.c.e(this.bZB))) {
                  var3 = true;
                  break;
               }
            }

            if (!var3) {
               Xl var6 = net.badlion.clientcommon.util.ab.a(
                  LC.translate("You can't use this command on that server. Check the mod settings for more information."), WY.RED
               );
               net.badlion.a.db.minecraft.UP().f(var6);
            }
         }

         if (var3) {
            net.badlion.a.db.minecraft.UP().dP(g.c.e(this.bZB));
         }

         return true;
      } else {
         return false;
      }
   }
}
