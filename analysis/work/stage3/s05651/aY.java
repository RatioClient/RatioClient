package net.badlion.clientcommon.util;
import mc.*;

public abstract class aY<V> {
   private volatile V value = (V)null;

   public final V get() {
      Object var1 = this.value;
      if (var1 == null) {
         synchronized (this) {
            var1 = this.value;
            if (var1 == null) {
               this.value = (V)(var1 = this.run());
            }
         }
      }

      return (V)var1;
   }

   protected abstract V run();

   public static <T> aY<T> v(co<T> var0) {
      return new aZ(var0);
   }
}
