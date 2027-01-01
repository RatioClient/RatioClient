package net.badlion.clientcommon.util;
import mc.*;


final class aE<V> implements aB<V> {
   private final Runnable cFH;
   aE(Runnable var1) {
      this.cFH = var1;
   }

   @Override
   public void a(V var1, Throwable var2) {
      this.cFH.run();
   }
}
