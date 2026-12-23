package net.badlion.clientcommon.util;
import mc.*;

public class cg<T> implements co<T> {
   private final T value;

   public cg(T var1) {
      this.value = (T)var1;
   }

   @Override
   public T get() {
      return this.value;
   }
}
