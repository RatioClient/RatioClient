package net.badlion.clientcommon.mods.misc;

import mc.b;
import mc.c;
import mc.e;

public final class CrashRef {
   private CrashRef() {
   }

   public static b make(Throwable var0, String var1) {
      return b.a(var0, var1);
   }

   public static c category(Object crash, String var1) {
      return ((b)crash).a(var1);
   }

   public static void put(Object category, String var1, java.util.concurrent.Callable<?> var2) {
      ((c)category).a(var1, var2);
   }

   public static RuntimeException asThrow(Object crash) {
      return new e((b)crash);
   }
}
