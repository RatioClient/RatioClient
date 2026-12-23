package net.badlion.clientcommon.hooks;
import mc.*;

import java.util.List;
import java.util.Optional;
import net.badlion.a.UP;
import net.badlion.a.aCU;
import net.badlion.a.aCX;
import net.badlion.a.aDh;
import net.badlion.a.aNH;
import net.badlion.a.db;

public final class a {
   private a() {
   }

   public static void a(UP var0, aDh.a var1) {
      aCX var2 = db.getInstance().eY();
      List var3 = var2.bsd();
      if (var3 != null) {
         Optional var4 = var3.stream().filter(var0x -> var0x.brv().equals(aNH.ARM_BAND)).findFirst();
         if (var4.isPresent()) {
            aCU var5 = (aCU)var4.get();
            if (var5.brH().bua() == var1) {
               var2.bsq().a(var0, var5, var1);
               db.minecraft.UM().q(var0.Zu());
            }
         }
      }
   }
}
