package mc;
import mc.cq;

public final class CqANames {
   private CqANames() {
   }

   private static final cq.a[][] gK = new cq.a[cq.a.values().length][];

   public static int size() {
      try {
         Class<?> ec = Class.forName("cq$a");
         return ((Object[])ec.getMethod("values").invoke(null)).length;
      } catch (ReflectiveOperationException var1) {
         throw new RuntimeException(var1);
      }
   }

   public static cq.a[][] grid() {
      return gK;
   }

   public static cq.a[] row(int var0) {
      return gK[var0];
   }

   public static void row(int var0, cq.a[] var1) {
      gK[var0] = var1;
   }

   public static cq.a[] of(cq.a... var0) {
      return var0;
   }

   public static cq.a c(int var0) {
      try {
         Class<?> ec = Class.forName("cq$a");
         Object[] vals = (Object[])ec.getMethod("values").invoke(null);
         return (cq.a)vals[var0];
      } catch (ReflectiveOperationException var1) {
         throw new RuntimeException(var1);
      }
   }

   public static ahw.a ahwC(int var0) {
      try {
         Class<?> ec = Class.forName("mc.ahw$a");
         Object[] vals = (Object[])ec.getMethod("values").invoke(null);
         return (ahw.a)vals[var0];
      } catch (ReflectiveOperationException var1) {
         throw new RuntimeException(var1);
      }
   }

   public static int ahwSize() {
      try {
         Class<?> ec = Class.forName("mc.ahw$a");
         return ((Object[])ec.getMethod("values").invoke(null)).length;
      } catch (ReflectiveOperationException var1) {
         throw new RuntimeException(var1);
      }
   }
}
