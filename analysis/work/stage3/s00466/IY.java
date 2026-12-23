package net.badlion.a;
import mc.*;

import java.io.File;

class IY implements Runnable {
   IY(IS var1, String var2) {
      this.ame = var1;
      this.FN = var2;
   }

   @Override
   public void run() {
      File var1 = new File(IS.c(this.ame), this.FN + ".json");
      if (var1.exists()) {
         if (var1.delete()) {
            IS.qI().info("Deleted menu style: " + var1.getName());
         } else {
            IS.qI().warn("Failed to delete menu style: " + var1.getName());
         }
      }
   }
}
