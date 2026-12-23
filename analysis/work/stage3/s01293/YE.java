package net.badlion.a;
import mc.*;

import java.util.Collections;

class YE implements Runnable {
   YE(YC var1) {
      this.aRP = var1;
   }

   @Override
   public void run() {
      Collections.sort(YC.a(this.aRP), new YF(this));
   }
}
