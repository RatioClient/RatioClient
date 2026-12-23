package net.badlion.a;
import mc.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class aBh {
   private static final Logger LOGGER = LogManager.getLogger(aBh.class);
   private static long startTime;
   private static long crn;

   private aBh() {
   }

   public static void lt(String var0) {
      long var1 = System.currentTimeMillis();
      if (startTime == 0L) {
         startTime = var1;
      }

      LOGGER.info("STARTUP: {} : {} ms total: {}", var0, var1 - crn, var1 - startTime);
      crn = var1;
   }

   public static void bpM() {
      crn = System.currentTimeMillis();
   }
}
