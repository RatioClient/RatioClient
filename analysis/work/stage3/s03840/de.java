package net.badlion.a;
import mc.*;

import java.io.File;
import java.nio.file.Files;
import net.badlion.clientcommon.main.Launch;

class de implements Runnable {
   de(db var1) {
      this.kU = var1;
   }

   @Override
   public void run() {
      try {
         String var1 = Launch.BADLION_PATH;
         if (!var1.endsWith("/")) {
            var1 = var1 + "/";
         }

         var1 = var1 + "native-modules/launcher.node";
         File var2 = new File(var1);
         if (!var2.isFile()) {
            return;
         }

         long var3 = Files.size(var2.toPath());
         if (var3 == 15295920L) {
            yc.Sv = true;
         }
      } catch (Exception var5) {
         db.eR().error("Failed to check launcher node size", var5);
      }
   }
}
