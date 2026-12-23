package net.badlion.clientcommon.util;
import mc.*;

public final class bL extends RuntimeException {
   public bL() {
      super(null, null, false, false);
   }

   public bL(String var1) {
      super(var1, null, false, false);
   }

   @Override
   public Throwable fillInStackTrace() {
      return this;
   }

   @Override
   public Throwable initCause(Throwable var1) {
      return this;
   }
}
