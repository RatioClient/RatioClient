package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadFactory;

class KO implements ThreadFactory {
   KO(KN var1) {
      this.aqz = var1;
   }

   @Override
   public Thread newThread(Runnable var1) {
      return new Thread(var1, "Custom-Font-Loader-Thread");
   }
}
