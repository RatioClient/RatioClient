package net.badlion.clientcommon.util;
import mc.*;

final class aE implements aB<V> {
   aE(Runnable var1) {
      this.cFH = var1;
   }

   @Override
   public void a(V var1, Throwable var2) {
      this.cFH.run();
   }
}
