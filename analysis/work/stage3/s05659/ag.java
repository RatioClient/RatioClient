package net.badlion.clientcommon.util;
import mc.*;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ag<V> extends FutureTask<V> {
   private static final Logger LOGGER = LogManager.getLogger(ag.class);
   private final List<aB<V>> cEF = new ArrayList<>();
   private volatile V value;
   private volatile Throwable cEG;

   public ag(@NotNull Callable<V> var1) {
      super(var1);
   }

   public ag(@NotNull Runnable var1, @Nullable V var2) {
      super(var1, (V)var2);
   }

   public ag() {
      super(aC.bBx());
   }

   @Override
   public final void set(V var1) {
      this.value = (V)var1;
      super.set((V)var1);
   }

   @Override
   public final void setException(Throwable var1) {
      this.cEG = var1;
      super.setException(var1);
   }

   @Override
   protected void done() {
      super.done();
      this.bBd();
   }

   public final V getNow(V var1) {
      return (V)(this.cEG != null ? var1 : this.value);
   }

   public final ag<Void> U(Runnable var1) {
      ag var2 = new ag();
      this.a(new ag.c<>(var2, var1));
      return var2;
   }

   public final ag<Void> f(ac<V> var1) {
      ag var2 = new ag();
      this.a(new ag.a<>(var2, var1, null));
      return var2;
   }

   public final <U> ag<U> b(Function<? super V, ? extends U> var1) {
      ag var2 = new ag();
      this.a(new ag.b<>(var2, var1));
      return var2;
   }

   public final ag<V> c(Function<Throwable, ? extends V> var1) {
      ag var2 = new ag();
      this.a(new ag.d<>(var2, var1));
      return var2;
   }

   public final synchronized ag<V> a(aB<V> var1) {
      if (this.isDone()) {
         this.b(var1);
      } else {
         this.cEF.add(var1);
      }

      return this;
   }

   private synchronized void bBd() {
      List var1 = this.cEF;
      if (!var1.isEmpty()) {
         int var2 = 0;

         for (int var3 = var1.size(); var2 < var3; var2++) {
            this.b((aB<V>)var1.get(var2));
         }

         var1.clear();
      }
   }

   private void b(aB<V> var1) {
      try {
         var1.a(this.value, this.cEG);
      } catch (Throwable var3) {
         LOGGER.error("Failed to fire listener {}", var1, var3);
      }
   }

   public static <V> ag<V> N(V var0) {
      ag var1 = new ag();
      var1.set(var0);
      return var1;
   }

   public static <V> ag<V> a(Throwable var0) {
      ag var1 = new ag();
      var1.setException(var0);
      return var1;
   }

   private static final class a<V> implements aB<V> {
      private final ag<Void> cEH;
      private final ac<V> cBI;

      private a(ag<Void> var1, ac<V> var2) {
         this.cEH = var1;
         this.cBI = var2;
      }

      @Override
      public void a(V var1, Throwable var2) {
         ag var3 = this.cEH;
         if (var2 == null) {
            try {
               this.cBI.accept((V)var1);
               var3.set(null);
               return;
            } catch (Throwable var5) {
               var2 = var5;
            }
         }

         var3.setException(var2);
      }
   }

   private static final class b<V, U> implements aB<V> {
      private final ag<U> cEH;
      private final Function<? super V, ? extends U> cEI;

      b(ag<U> var1, Function<? super V, ? extends U> var2) {
         this.cEH = var1;
         this.cEI = var2;
      }

      @Override
      public void a(V var1, Throwable var2) {
         ag var3 = this.cEH;
         if (var2 == null) {
            try {
               var3.set(this.cEI.apply(var1));
               return;
            } catch (Throwable var5) {
               var2 = var5;
            }
         }

         var3.setException(var2);
      }
   }

   private static final class c<V> implements aB<V> {
      private final ag<Void> cEH;
      private final Runnable cEJ;

      c(ag<Void> var1, Runnable var2) {
         this.cEH = var1;
         this.cEJ = var2;
      }

      @Override
      public void a(V var1, Throwable var2) {
         ag var3 = this.cEH;
         if (var2 == null) {
            try {
               this.cEJ.run();
               var3.set(null);
               return;
            } catch (Throwable var5) {
               var2 = var5;
            }
         }

         var3.setException(var2);
      }
   }

   private static final class d<V> implements aB<V> {
      private final ag<V> cEH;
      private final Function<Throwable, ? extends V> cEK;

      d(ag<V> var1, Function<Throwable, ? extends V> var2) {
         this.cEH = var1;
         this.cEK = var2;
      }

      @Override
      public void a(V var1, Throwable var2) {
         ag var3 = this.cEH;
         if (var2 != null) {
            var1 = this.cEK.apply(var2);
         }

         var3.set(var1);
      }
   }
}
