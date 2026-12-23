package net.badlion.a;
import mc.*;

import java.io.File;

class aDx implements Runnable {
   aDx(aDu var1, aDt var2) {
      this.cva = var1;
      this.BG = var2;
   }

   @Override
   public void run() {
      File var1 = new File(aDu.a(this.cva), this.BG.getName() + ".json");
      if (var1.exists()) {
         if (var1.delete()) {
            aDu.LC().info("Deleted cosmetic outfit: " + var1.getName());
         } else {
            aDu.LC().warn("Failed to delete cosmetic outfit: " + var1.getName());
         }
      }
   }
}
