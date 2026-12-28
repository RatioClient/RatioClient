package net.badlion.clientcommon.util;
import mc.*;


import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public final class aC {
   private static final Callable<?> cFG = new aD();

   private aC() {
   }

   public static <V> aB<V> V(Runnable var0) {
      return new aE<V>(var0);
   }

   public static ag<?> a(ag<?>... var0) {
      ag var1 = new ag();
      aC.a var2 = new aC.a(var1, var0.length);

      for (ag var6 : var0) {
         var6.a(var2);
      }

      return var1;
   }

   public static ag<?> w(Collection<? extends ag<?>> var0) {
      ag var1 = new ag();
      aC.a var2 = new aC.a(var1, var0.size());

      for (ag var4 : var0) {
         var4.a(var2);
      }

      return var1;
   }

   public static ag<?> b(ag<?>... var0) {
      ag var1 = new ag();
      aC.b var2 = new aC.b(var1, null);

      for (ag var6 : var0) {
         var6.a(var2);
      }

      return var1;
   }

   public static ag<?> x(Collection<? extends ag<?>> var0) {
      ag var1 = new ag();
      aC.b var2 = new aC.b(var1, null);

      for (ag var4 : var0) {
         var4.a(var2);
      }

      return var1;
   }

   public static <V> Callable<V> bBx() {
      return (Callable<V>)cFG;
   }

   private static final class a implements aB<Object> {
      private final AtomicBoolean cFI = new AtomicBoolean();
      private final ag<?> cFJ;
      private final AtomicInteger cFK;

      a(ag<?> var1, int var2) {
         this.cFJ = var1;
         this.cFK = new AtomicInteger(var2);
      }

      @Override
      public void a(Object var1, Throwable var2) {
         if (var2 != null) {
            if (this.cFI.compareAndSet(false, true)) {
               this.cFK.set(0);
               this.cFJ.setException(var2);
            }
         } else if (this.cFK.decrementAndGet() == 0) {
            this.cFJ.set(null);
         }
      }
   }

   private static final class b implements aB<Object> {
      private final AtomicBoolean cFL = new AtomicBoolean();
      private final ag<?> cFJ;

      private b(ag<?> var1) {
         this.cFJ = var1;
      }

      b(net.badlion.clientcommon.util.ag v0,  net.badlion.clientcommon.util.aD v1) {
         this(v0);
      }

      @Override
      public void a(Object var1, Throwable var2) {
         if (this.cFL.compareAndSet(false, true)) {
            ag var3 = this.cFJ;
            if (var2 != null) {
               var3.setException(var2);
            } else {
               var3.set(null);
            }
         }
      }
   }
}
