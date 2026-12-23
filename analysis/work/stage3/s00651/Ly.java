package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.HashMap;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Ly {
   private static final Logger LOGGER = LogManager.getLogger(Ly.class);
   public static final Thread arM = new Thread("Dummy Thread");
   public static final int arN = 2 * Math.max(8, Runtime.getRuntime().availableProcessors());
   private final ExecutorService arO = Executors.newFixedThreadPool(4, new ThreadFactoryBuilder().setNameFormat("Badlion Pipeline Thread %d").build());
   private final ScheduledExecutorService arP = Executors.newScheduledThreadPool(1, new ThreadFactoryBuilder().setNameFormat("Badlion Scheduler").build());
   private final ExecutorService arQ = cV("Badlion Worker Thread %d");
   private final HashMap<String, Future> arR = new HashMap<>();
   private final Queue<FutureTask<?>> arS = new ConcurrentLinkedQueue<>();
   private final ExecutorService arT = cV("Optifine Worker Thread %d");

   public <T> net.badlion.clientcommon.util.ag<T> b(Callable<T> var1) {
      net.badlion.clientcommon.util.ag var2 = new net.badlion.clientcommon.util.ag(var1);
      this.arQ.submit(var2);
      return var2;
   }

   public net.badlion.clientcommon.util.ag<Void> l(Runnable var1) {
      net.badlion.clientcommon.util.ag var2 = new net.badlion.clientcommon.util.ag(Executors.callable(var1, (Void)null));
      this.arQ.submit(var2);
      return var2;
   }

   public Future<?> a(Runnable var1, boolean var2) {
      return this.arO.submit(var1);
   }

   public Future<?> a(Runnable var1, long var2) {
      Ly.a var4 = new Ly.a<>(Executors.callable(var1), this.arQ);
      this.arP.schedule(var4, var2, TimeUnit.MILLISECONDS);
      return var4;
   }

   public net.badlion.clientcommon.util.ag<?> b(Runnable var1, long var2) {
      net.badlion.clientcommon.util.ag var4 = new net.badlion.clientcommon.util.ag<>(Executors.callable(var1));
      this.arP.schedule(new Lz(this, var4), var2, TimeUnit.MILLISECONDS);
      return var4;
   }

   public net.badlion.clientcommon.util.ag<?> a(Runnable var1, long var2, TimeUnit var4) {
      net.badlion.clientcommon.util.ag var5 = new net.badlion.clientcommon.util.ag<>(Executors.callable(var1));
      this.arP.schedule(var1, var2, var4);
      return var5;
   }

   public <V> net.badlion.clientcommon.util.ag<V> a(Callable<V> var1, String var2) {
      net.badlion.clientcommon.util.ag var3 = new net.badlion.clientcommon.util.ag(var1);
      this.arQ.submit(var3);
      this.arR.put(var2, var3);
      return var3;
   }

   public net.badlion.clientcommon.util.ag<?> a(Runnable var1, String var2) {
      return this.a(Executors.callable(var1), var2);
   }

   public <V> net.badlion.clientcommon.util.ag<V> cT(String var1) {
      return (net.badlion.clientcommon.util.ag<V>)this.arR.get(var1);
   }

   public <V> void a(String var1, net.badlion.clientcommon.util.aB<V> var2) {
      Objects.requireNonNull(this.cT(var1), var1).a(var2);
   }

   public void Ma() {
      this.arR.clear();
   }

   public void h(String var1, boolean var2) {
      try {
         Future var3 = this.arR.get(var1);
         if (var3 == null) {
            LOGGER.info("Not waiting for task {} as it does not exist", var1);
            return;
         }

         long var4 = System.nanoTime();
         if (var2 && !db.minecraft.isMainThread()) {
            if (LOGGER.isDebugEnabled()) {
               LOGGER.debug("Attempt to heartbeat on non-main thread", new Exception("Stack trace"));
            }

            var2 = false;
         }

         if (var2) {
            while (!var3.isDone()) {
               int var6 = this.Mb();
               if (var6 > 0) {
                  LOGGER.debug("Ran {} tasks while waiting for {}", var6, var1);
               }

               try {
                  Thread.sleep(2L);
               } catch (InterruptedException var8) {
               }
            }
         } else {
            var3.get();
         }

         LOGGER.debug("$$$ Waited " + (float)(System.nanoTime() - var4) / 1000000.0F + "ms for task " + var1);
      } catch (Exception var9) {
         LOGGER.error("$$$ Failed to complete task " + var1);
         LOGGER.catching(var9);
      }
   }

   public void cU(String var1) {
      this.h(var1, false);
   }

   public Future<?> m(Runnable var1) {
      return this.c(Executors.callable(var1));
   }

   public <T> Future<T> c(Callable<T> var1) {
      if (db.minecraft.isMainThread()) {
         try {
            Object var4 = var1.call();
            return Futures.immediateFuture(var4);
         } catch (Throwable var3) {
            LOGGER.error("Error executing task on main thread", var3);
            return Futures.immediateFailedFuture(var3);
         }
      } else {
         net.badlion.clientcommon.util.ag var2 = new net.badlion.clientcommon.util.ag(var1);
         this.arS.add(var2);
         return var2;
      }
   }

   public void a(FutureTask<?> var1) {
      this.arS.add(var1);
   }

   public int Mb() {
      net.badlion.clientcommon.util.v.a(net.badlion.clientcommon.util.v.b.cDp);
      Queue var1 = this.arS;

      int var2;
      FutureTask var3;
      for (var2 = 0; (var3 = (FutureTask)var1.poll()) != null; var2++) {
         b(var3);
      }

      return var2;
   }

   public void shutdown() {
      this.arO.shutdown();
      this.arQ.shutdown();
      this.arP.shutdown();
      this.arT.shutdown();
   }

   public static void b(FutureTask<?> var0) {
      try {
         var0.run();
         var0.get();
      } catch (Exception var2) {
         LOGGER.error("Error executing task", var2);
      }
   }

   public static void n(Runnable var0) {
      if (var0 != null) {
         try {
            var0.run();
         } catch (Exception var2) {
            LOGGER.error("Error executing runnable", var2);
         }
      }
   }

   public static <T> void a(net.badlion.clientcommon.util.ac<T> var0, T var1) {
      if (var0 != null) {
         try {
            var0.accept(var1);
         } catch (Exception var3) {
            LOGGER.error("Error executing consumer", var3);
         }
      }
   }

   public Executor Mc() {
      return this.arT;
   }

   private static ExecutorService cV(String var0) {
      ExecutorService var1 = Executors.newFixedThreadPool(arN, new ThreadFactoryBuilder().setNameFormat(var0).build());
      ((ThreadPoolExecutor)var1).prestartAllCoreThreads();
      return var1;
   }

   private static final class a<V> extends FutureTask<V> {
      private final Callable<V> arW;
      private final Executor Qz;

      a(Callable<V> var1, Executor var2) {
         super(net.badlion.clientcommon.util.aC.bBx());
         this.arW = var1;
         this.Qz = var2;
      }

      @Override
      public void run() {
         this.Qz.execute(new LA(this));
      }
   }

   public static enum b {
      SKIN_IMAGE,
      SKIN_CACHE,
      HTTP_SENDER,
      HTTP_RECEIVER,
      FILE_DOWNLOAD;
   }
}
