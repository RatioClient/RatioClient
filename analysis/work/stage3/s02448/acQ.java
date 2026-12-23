package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

public class acQ {
   private final ExecutorService executor = aBu.newFixedThreadPool(5, this.fx("AutotipThread"));
   private final ScheduledExecutorService arP = Executors.newScheduledThreadPool(3, this.fx("AutotipScheduler"));
   private final Map<acQ.a, Future<?>> aWE = new ConcurrentHashMap<>();

   public ExecutorService atL() {
      return this.executor;
   }

   public <T> T a(Callable<T> var1, long var2) {
      try {
         return this.arP.<T>schedule(var1, var2, TimeUnit.SECONDS).get();
      } catch (ExecutionException | InterruptedException var5) {
         return null;
      }
   }

   public void a(acQ.a var1, Runnable var2) {
      if (!this.aWE.containsKey(var1)) {
         Future var3 = this.executor.submit(var2);
         this.aWE.put(var1, var3);
         this.a(var1, var3);
      }
   }

   public void a(acQ.a var1, Runnable var2, long var3, long var5) {
      if (!this.aWE.containsKey(var1)) {
         ScheduledFuture var7 = this.arP.scheduleAtFixedRate(var2, var3, var5, TimeUnit.SECONDS);
         this.aWE.put(var1, var7);
         this.a(var1, var7);
      }
   }

   public void a(acQ.a var1) {
      Future var2 = this.aWE.remove(var1);
      if (var2 != null) {
         var2.cancel(true);
      }
   }

   private void a(acQ.a var1, Future<?> var2) {
      this.executor.execute(new acR(this, var2, var1));
   }

   private ThreadFactory fx(String var1) {
      return new ThreadFactoryBuilder().setNameFormat(var1).build();
   }

   public static enum a {
      LOGIN,
      KEEP_ALIVE,
      TIP_WAVE,
      TIP_CYCLE,
      LOGOUT;
   }
}
