package net.badlion.clientcommon.hooks;
import mc.*;

import java.util.List;
import net.badlion.a.UP;
import net.badlion.a.aCU;
import net.badlion.a.aCX;
import net.badlion.a.aFq;
import net.badlion.a.aNH;
import net.badlion.a.db;

public final class l {
   public static void a(UP var0, float var1, float var2, float var3) {
      aCX var4 = db.getInstance().eY();
      List var5 = var4.a(var0.WI(), aNH.PROJECTILE);
      if (var5 != null && !var5.isEmpty()) {
         aCU var6 = (aCU)var5.get(0);
         aFq var7 = db.getInstance().eY().bsN();
         var7.o(new aFq.a(var6, var0.Zr(), var1, var2, var3));
      }
   }
}
