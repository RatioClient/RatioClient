package net.badlion.a;
import mc.*;

import java.util.function.Supplier;

public class KA<T> {
   private final boolean aph;
   private final boolean api;
   private boolean apj = false;
   private T apk = (T)null;
   private Supplier<T> apl = null;

   public KA(T var1, boolean var2) {
      this((T)var1, var2, false);
   }

   public KA(T var1, boolean var2, boolean var3) {
      this.aph = var2;
      this.apk = (T)var1;
      this.api = var3;
   }

   public KA<T> l(T var1) {
      if (!this.aph && var1 == null) {
         throw new NullPointerException();
      } else {
         this.apl = null;
         this.apk = (T)var1;
         return this;
      }
   }

   public KA<T> a(Supplier<T> var1) {
      if (!this.aph && var1 == null) {
         throw new NullPointerException();
      } else {
         this.apl = var1;
         return this;
      }
   }

   public T get() {
      if (this.apl != null) {
         if (this.api && this.apj) {
            return this.apk;
         } else {
            Object var1 = this.apl.get();
            if (var1 == null && !this.aph) {
               throw new NullPointerException();
            } else {
               if (this.api) {
                  this.apk = (T)var1;
                  this.apj = true;
               }

               return (T)var1;
            }
         }
      } else {
         return this.apk;
      }
   }

   public void clearCache() {
      if (!this.api) {
         throw new IllegalStateException("Not a caching MaybeShared!");
      } else if (this.apl != null) {
         this.apj = false;
         this.apk = null;
      }
   }
}
