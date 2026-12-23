package net.badlion.a;
import mc.*;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class aBu {
   private static final Executor crC = var0 -> {};
   private static final Executor crD = Runnable::run;

   private aBu() {
   }

   public static ExecutorService newSingleThreadExecutor(ThreadFactory var0) {
      return new ThreadPoolExecutor(1, 1, 5L, TimeUnit.MINUTES, new LinkedBlockingQueue<>(), var0);
   }

   public static ExecutorService newFixedThreadPool(int var0, ThreadFactory var1) {
      return new ThreadPoolExecutor(var0, var0, 5L, TimeUnit.MINUTES, new LinkedBlockingQueue<>(), var1);
   }

   public static Executor bpP() {
      return crC;
   }

   public static Executor bpQ() {
      return crD;
   }
}
