package net.badlion.clientcommon.util;
import mc.*;

import java.util.concurrent.atomic.AtomicInteger;
import net.badlion.a.db;

public class bT {
   private static final AtomicInteger cIH = new AtomicInteger(0);
   private static long tL = -1L;
   private static long cII = -2147483648L;
   private static int cIJ = 0;
   private static long cIK = -1L;
   private static int cIL = 0;

   public static void bCK() {
      long var0 = System.currentTimeMillis();
      if (cIK != -1L) {
         long var2 = var0 - cIK;
         cII = Math.max(var2, cII);
      }

      cIK = var0;
      if (tL == -1L || var0 - tL >= 1000L) {
         tL = var0;
         cIL = cIH.getAndSet(0);
         cIJ = (int)(1000L / cII);
         cII = -2147483648L;
      }
   }

   public static void bCL() {
      cIH.incrementAndGet();
   }

   public static String at(int var0, int var1, int var2) {
      return String.format("%d/%d, C: %d, E: %d+%d, U: %d", db.minecraft.UL(), cIJ, var0, var1, var2, cIL);
   }
}
