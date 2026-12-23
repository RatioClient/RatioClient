package net.badlion.a;
import mc.*;

import java.io.File;

class aDw implements Runnable {
   aDw(aDu var1, aDt var2) {
      this.cva = var1;
      this.BG = var2;
   }

   @Override
   public void run() {
      File var1 = new File(aDu.a(this.cva), this.BG.getName() + ".json");
      if (aDu.a(this.cva, this.BG, var1)) {
         aDu.LC().info("Saved cosmetic outfit: " + var1.getName());
      } else {
         aDu.LC().warn("Failed to load cosmetic outfit: " + var1.getName());
      }
   }
}
