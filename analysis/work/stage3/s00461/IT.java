package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadFactory;

class IT implements ThreadFactory {
   IT(IS var1) {
      this.ame = var1;
   }

   @Override
   public Thread newThread(Runnable var1) {
      return new Thread(var1, "Style Saving Thread");
   }
}
