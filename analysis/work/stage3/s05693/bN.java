package net.badlion.clientcommon.util;
import mc.*;

public final class bN {
   private bN() {
   }

   public static void recycle(Object var0) {
      if (var0 instanceof bM) {
         ((bM)var0).recycle();
      }
   }
}
