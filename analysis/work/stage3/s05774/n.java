package net.badlion.clientcommon.util;
import mc.*;

import com.sun.management.ThreadMXBean;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.util.List;

public final class n implements Runnable {
   private static final long cCV = 2000L;
   private long cCW;
   private long cCX = -1L;
   private Thread cCY;
   private final long cCZ;
   private final MemoryMXBean cDa;
   private final ThreadMXBean cDb;
   private final List<GarbageCollectorMXBean> cDc;

   private n(long var1) {
      this.cCZ = var1;
      this.cDa = ManagementFactory.getMemoryMXBean();
      this.cDb = (ThreadMXBean)ManagementFactory.getThreadMXBean();
      this.cDc = ManagementFactory.getGarbageCollectorMXBeans();
   }

   @Override
   public void run() {
      long var1 = 0L;
      long var3 = -1L;
      long var5 = -1L;
      long var7 = -1L;

      try {
         while (true) {
            long var9 = System.currentTimeMillis();
            double var11 = 1000.0 / (var9 - var1);
            long var13 = this.bAm();
            long var15 = this.bAn();
            long var17 = var13 - var3;
            long var19 = this.bAo();
            long var21 = var19 - var7;
            if (var1 != 0L) {
               if (var15 == var5 && var17 >= 0L) {
                  this.cCW = Math.round(var17 * var11);
               } else if ((var19 | var7 | var21) >= 0L) {
                  this.cCW = Math.round(var21 * var11);
               }
            }

            Thread.sleep(this.cCZ);
            var1 = var9;
            var3 = var13;
            var5 = var15;
            var7 = var19;
         }
      } catch (InterruptedException var23) {
      }
   }

   public long bAj() {
      return this.cCW;
   }

   public Thread bAk() {
      long var1 = this.cCX;
      if (var1 == -1L) {
         return null;
      } else {
         Thread var3 = this.cCY;
         if (var3 == null) {
            if (var1 == -2L) {
               return null;
            }

            for (Thread var5 : Thread.getAllStackTraces().keySet()) {
               if (var1 == var5.getId()) {
                  var3 = var5;
                  break;
               }
            }

            if (var3 == null) {
               this.cCX = -2L;
            }

            this.cCY = var3;
         }

         return var3;
      }
   }

   public static n aE(long var0) {
      return new n(var0);
   }

   public static n bAl() {
      return aE(2000L);
   }

   private long bAm() {
      return this.cDa.getHeapMemoryUsage().getUsed();
   }

   private long bAn() {
      long var1 = 0L;
      List var3 = this.cDc;
      int var4 = 0;

      for (int var5 = var3.size(); var4 < var5; var4++) {
         var1 += ((GarbageCollectorMXBean)var3.get(var4)).getCollectionCount();
      }

      return var1;
   }

   private long bAo() {
      ThreadMXBean var1 = this.cDb;
      long[] var2 = var1.getAllThreadIds();
      long[] var3 = var1.getThreadAllocatedBytes(var2);
      long var4 = 0L;
      long var6 = Long.MIN_VALUE;
      long var8 = 0L;
      int var10 = 0;

      for (int var11 = var3.length; var10 < var11; var10++) {
         long var12 = var3[var10];
         var4 += var12;
         if (var12 > var6) {
            var6 = var12;
            var8 = var2[var10];
         }
      }

      if (this.cCX != var8) {
         this.cCX = var8;
         this.cCY = null;
      }

      return var4;
   }
}
