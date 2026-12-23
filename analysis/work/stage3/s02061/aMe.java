package net.badlion.a;
import mc.*;

import com.google.common.base.Predicate;
import org.jetbrains.annotations.Nullable;

public class aMe<T> {
   private T value;
   private T cQg;
   private net.badlion.clientcommon.util.co<T> cQh;
   private Predicate<T> predicate;
   aMo<T> cQi;

   public aMe(net.badlion.clientcommon.util.co<T> var1, Predicate<T> var2) {
      this.w(var1);
      this.predicate = var2;
   }

   public aMe(net.badlion.clientcommon.util.co<T> var1) {
      this(var1, null);
   }

   public aMe(T var1, Predicate<T> var2) {
      this.Y((T)var1);
      this.predicate = var2;
   }

   public aMe(T var1) {
      this((T)var1, null);
   }

   public aMe() {
      this((net.badlion.clientcommon.util.co<T>)null);
   }

   @Nullable
   public T get() {
      Object var1 = this.value;
      if (var1 != null) {
         return (T)var1;
      } else {
         var1 = this.cQg;
         if (var1 != null) {
            return (T)var1;
         } else {
            net.badlion.clientcommon.util.co var2 = this.cQh;
            return var2 != null ? (this.cQg = (T)var2.get()) : null;
         }
      }
   }

   @Nullable
   public T bGs() {
      Object var1 = this.value;
      return (T)(var1 != null ? var1 : this.cQg);
   }

   public void b(Predicate<T> var1) {
      this.predicate = var1;
   }

   public void w(net.badlion.clientcommon.util.co<T> var1) {
      this.cQh = var1;
   }

   public <R> aMe<R> Y(T var1) {
      this.cQg = (T)var1;
      return (aMe<R>)this;
   }

   void j(String var1, aMb.a var2) {
      this.value = this.cQi.parse(var1, var2);
      if (this.predicate != null && !this.predicate.apply(this.value)) {
         throw new Exception("Invalid property value '" + var1 + "' (" + var2.toString() + ")");
      }
   }
}
