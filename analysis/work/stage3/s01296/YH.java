package net.badlion.a;
import mc.*;

import java.io.File;
import java.util.List;
import java.util.concurrent.Callable;
import net.badlion.clientcommon.util.Pair;

class YH implements Callable<Yl> {
   YH(YC var1, File var2, List var3) {
      this.aRP = var1;
      this.acT = var2;
      this.aRU = var3;
   }

   public Yl aot() {
      Pair var1 = YC.a(this.aRP, this.acT);
      if ((Boolean)var1.getA()) {
         return (Yl)var1.getB();
      } else {
         YC.vV().info("Failed to load mod profile, trying to load a backup if there is one.");

         for (File var3 : this.aRU) {
            if (var3.getName().startsWith(this.acT.getName())) {
               YC.vV().info("Found backup mod profile trying to load that...");
               var1 = YC.a(this.aRP, var3);
               if ((Boolean)var1.getA()) {
                  YC.vV().info("Successfully loaded backup mod profile: " + var3.getName());
                  return (Yl)var1.getB();
               }

               YC.vV().info("Failed to load backup mod profile: " + var3.getName());
            }
         }

         return null;
      }
   }
}
