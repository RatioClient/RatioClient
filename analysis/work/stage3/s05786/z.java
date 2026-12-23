package net.badlion.clientcommon.util;
import mc.*;

import java.lang.management.ManagementFactory;
import java.lang.management.MonitorInfo;
import java.lang.management.ThreadInfo;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class z extends Thread {
   private static final Logger LOGGER = LogManager.getLogger(z.class);
   private static z cDu;
   private static final long cDv = Long.getLong("BADLION_WATCHDOG_TIMEOUT_PERIOD", 500L);
   private static final long cDw = Long.getLong("BADLION_WATCHDOG_PRINT_TIME_PERIOD", 3000L);
   private final long cDx;
   private long cDy = 0L;
   private volatile long lastTick;
   private volatile boolean cDz;

   private z(long var1) {
      super("Badlion Watchdog Thread");
      this.cDx = var1;
   }

   public static void doStart() {
      if (cDu == null) {
         cDu = new z(Thread.currentThread().getId());
         if (db.getInstance().getWrapper().getBlcVersion().contains("TEST") || db.getInstance().getWrapper().getBlcVersion().contains("CUSTOM")) {
            cDu.start();
         }
      }
   }

   public static void tick() {
      if (cDu != null) {
         cDu.lastTick = System.currentTimeMillis();
      }
   }

   public static void doStop() {
      if (cDu != null) {
         cDu.cDz = true;
      }
   }

   @Override
   public void run() {
      while (!this.cDz) {
         long var1 = System.currentTimeMillis();
         if (this.lastTick != 0L && var1 > this.lastTick + cDv && var1 - this.cDy > cDw) {
            this.cDy = System.currentTimeMillis();
            LOGGER.error("A lag spike on the main thread has been detected!");
            LOGGER.error("Details of the hang are below");
            LOGGER.error("Current Thread State:");
            ThreadInfo var3 = ManagementFactory.getThreadMXBean().getThreadInfo(this.cDx, Integer.MAX_VALUE);
            ThreadInfo var4 = null;
            Thread var5 = null;
            if (db.getInstance().fr().is1_17AndUp()
               && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getMultiCoreOptimization().getValue()) {
               ThreadGroup var6 = Thread.currentThread().getThreadGroup();
               int var7 = var6.activeCount();
               Thread[] var8 = new Thread[var7];
               int var9 = var6.enumerate(var8);

               for (int var10 = 0; var10 < var9; var10++) {
                  Thread var11 = var8[var10];
                  if (var11.getName().equals("RenderThread Logic")) {
                     var5 = var11;
                     break;
                  }
               }

               if (var5 != null) {
                  var4 = ManagementFactory.getThreadMXBean().getThreadInfo(var5.getId());
               }
            }

            LOGGER.error("------------------------------");
            LOGGER.error("Current Thread: {}", var3.getThreadName());
            LOGGER.error(
               "\tPID: {} | Suspended: {} | Native: {} | State: {}, Locked: {}",
               var3.getThreadId(),
               var3.isSuspended(),
               var3.isInNative(),
               var3.getThreadState(),
               var3.getLockName()
            );
            if (var3.getLockedMonitors().length != 0) {
               LOGGER.error("\tThread is waiting on monitor(s):");

               for (MonitorInfo var22 : var3.getLockedMonitors()) {
                  LOGGER.error("\t\tLocked on: {}", var22.getLockedStackFrame());
               }
            }

            LOGGER.error("\tStack:");
            StackTraceElement[] var17 = var3.getStackTrace();
            boolean var19 = false;
            boolean var21 = false;
            if (var4 != null) {
               StackTraceElement[] var23 = var4.getStackTrace();

               for (StackTraceElement var13 : var23) {
                  String var14 = var13.toString();
                  if (var14.contains("RenderThread.addTask")) {
                     var19 = true;
                  } else if (var14.contains("<clinit>")) {
                     var21 = true;
                  }
               }
            }

            for (StackTraceElement var29 : var17) {
               LOGGER.error("\t\t{}", var29);
            }

            LOGGER.error("------------------------------");
            if (var19 && var21) {
               LOGGER.error("OpenGL in static context resulting a class loading lock.");
            }

            LOGGER.error("------------------------------");
         }

         try {
            Thread.sleep(1L);
         } catch (InterruptedException var15) {
            this.interrupt();
         }
      }
   }
}
