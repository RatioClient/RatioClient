package net.badlion.a;
import mc.*;

import java.util.NoSuchElementException;

public class aim<T> {
   public T value;

   public static <T> aim<T> aCm() {
      return new aim<>(null);
   }

   public static <T> aim<T> F(T var0) {
      if (var0 == null) {
         throw new NoSuchElementException("Value is null");
      } else {
         return new aim<>((T)var0);
      }
   }

   public aim(T var1) {
      this.value = (T)var1;
   }

   public boolean isPresent() {
      return this.value != null;
   }

   public T get() {
      if (this.value == null) {
         throw new NoSuchElementException("Value is null");
      } else {
         return this.value;
      }
   }

   public T orElse(T var1) {
      return (T)(this.value != null ? this.value : var1);
   }
}
