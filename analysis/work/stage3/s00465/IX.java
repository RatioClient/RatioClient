package net.badlion.a;
import mc.*;

import java.io.File;

class IX implements Runnable {
   IX(IS var1, IR var2) {
      this.ame = var1;
      this.Si = var2;
   }

   @Override
   public void run() {
      File var1 = new File(IS.c(this.ame), this.Si.getName() + ".json");
      if (IS.a(this.ame, this.Si, var1)) {
         IS.qI().info("Saved menu style: " + var1.getName());
      } else {
         IS.qI().warn("Failed to save menu style: " + var1.getName());
      }
   }
}
