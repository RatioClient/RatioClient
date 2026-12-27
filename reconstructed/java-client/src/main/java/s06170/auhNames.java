package mc;

import mc.auh.a;

final class auhNames {
   private auhNames() {}

   public static final a A = Enum.valueOf(a.class, "a");
   public static final a B = Enum.valueOf(a.class, "b");
   public static final a C = Enum.valueOf(a.class, "c");

   public static a[] values() {
      return a.class.getEnumConstants();
   }
}
