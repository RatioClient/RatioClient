package mc;
import mc.ahu;

public final class AhuNames {
   private AhuNames() {
   }

   private static Object constAt(int var0) {
      try {
         Class<?> ec = Class.forName("ahu$a");
         Object[] vals = (Object[])ec.getMethod("values").invoke(null);
         return vals[var0];
      } catch (ReflectiveOperationException var1) {
         throw new RuntimeException(var1);
      }
   }

   public static ahu.a gConst() {
      return (ahu.a)constAt(6);
   }

   public static ahu.a aConst() {
      return (ahu.a)constAt(0);
   }

   public static ahu.a resolve(cq var0, cq var1) {
      try {
         Class<?> ec = Class.forName("ahu$a");
         return (ahu.a)ec.getMethod("a", cq.class, cq.class).invoke(null, var0, var1);
      } catch (ReflectiveOperationException var2) {
         throw new RuntimeException(var2);
      }
   }
}
