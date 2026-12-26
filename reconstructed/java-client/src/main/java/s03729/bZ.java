package net.badlion.a;
import mc.*;
import mc.adm;
import mc.afh;
import mc.alz;
import mc.cj;
import mc.yo;
import mc.zw;
import mc.zx;


import org.apache.logging.log4j.LogManager;

public class bZ {
   public static zx a(alz var0, mc.adm var1, cj var2) {
      afh var3 = var0.c();

      try {
         zx var4 = null;
         zw var5 = var3.c((mc.adm)var1, var2);
         if (var5 != null) {
            afh var6 = var5 instanceof yo && !var3.M() ? afh.a(var5) : var3;
            var4 = new zx(var5, 1, var6.j(var1, var2));
         }

         if (var4 != null) {
            return var4;
         }
      } catch (Exception var7) {
         LogManager.getLogger().debug("Could not get the pick block for: {}", var0, var7);
      }

      return null;
   }
}
