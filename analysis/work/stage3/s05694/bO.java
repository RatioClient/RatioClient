package net.badlion.clientcommon.util;
import mc.*;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public final class bO {
   private bO() {
   }

   public static ParameterizedType a(Type var0, Type... var1) {
      return new bP(var1, var0);
   }

   public static void b(Throwable var0) {
      c(var0);
   }

   private static <T extends Throwable> T c(Throwable var0) throws T {
      throw var0;
   }
}
