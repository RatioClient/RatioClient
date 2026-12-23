package net.badlion.a;
import mc.*;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

public class adT {
   public static final int aXd = 512;
   public static volatile int aXe = 1;
   public static final int aXf = 4;
   public static final int aXg = 31 - Integer.numberOfLeadingZeros(4);
   public static final int aXh = 8;
   public static final int aXi = 3;
   public static final ExecutorService aXj = Executors.newSingleThreadExecutor(var0 -> new Thread(var0, "Distant Horizons Work Queuing Thread"));
   public static volatile int aXk = Math.max(1, aXe / 2);
   public static volatile Semaphore aXl = new Semaphore(aXk);
   public static volatile ExecutorService aXm = Executors.newFixedThreadPool(aXk, var0 -> new Thread(var0, "Distant Horizons Chunk Loading Thread"));
   public static volatile int aXn = aXe;
   public static volatile Semaphore aXo = new Semaphore(Math.min(aXn, Math.max(1, (int)(Runtime.getRuntime().maxMemory() / 500000000L))));
   public static volatile Semaphore aXp = new Semaphore(Math.max(1, (int)(Runtime.getRuntime().maxMemory() / 2000000000L)));
   public static volatile Semaphore aXq = new Semaphore(Math.max(1, (int)(Runtime.getRuntime().maxMemory() / 500000000L)));
   public static volatile ExecutorService aXr = Executors.newFixedThreadPool(aXn, var0 -> new Thread(var0, "Distant Horizons Chunk Generation Thread"));
   public static volatile ExecutorService aXs = Executors.newFixedThreadPool(aXn, var0 -> new Thread(var0, "Distant Horizons MC Thread"));
   private static final int aXt = 128;
   public static final int aXu = 63;

   public static void a(adU.a var0) {
      aXe = var0.getConcurrency();
      aXk = aXe;
      aXl = new Semaphore(aXk);
      aXm = Executors.newFixedThreadPool(aXk, var0x -> new Thread(var0x, "Distant Horizons Chunk Loading Thread"));
      aXn = Math.max(1, aXe / 2);
      aXo = new Semaphore(Math.min(aXn, Math.max(1, (int)(Runtime.getRuntime().maxMemory() / 250000000L))));
      aXp = new Semaphore(Math.max(1, (int)(Runtime.getRuntime().maxMemory() / 500000000L)));
      aXq = new Semaphore(Math.max(1, (int)(Runtime.getRuntime().maxMemory() / 250000000L)));
      aXr = Executors.newFixedThreadPool(aXn, var0x -> new Thread(var0x, "Distant Horizons Chunk Generation Thread"));
      aXs = Executors.newFixedThreadPool(aXn, var0x -> new Thread(var0x, "Distant Horizons MC Thread"));
   }
}
