package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class aJC {
   private static final Logger LOGGER = LogManager.getLogger(aJC.class);
   private static final List<aJB> cJS = new ArrayList<>();
   private static aJA cJT = aJE.cJW;
   private static aJA cJU;

   private aJC() {
   }

   public static void a(aJA var0) {
      if (cJU != null) {
         throw new IllegalStateException("Can only set local allocator once!");
      } else {
         cJU = var0;
      }
   }

   public static void b(aJA var0) {
      cJT = var0;
   }

   public static aJA bDB() {
      return cJT;
   }

   public static aJA bDC() {
      return cJU;
   }

   public static void a(aJB var0) {
      cJS.add(var0);
   }

   public static void reload() {
      for (aJB var1 : cJS) {
         var1.reload();
      }

      LOGGER.info("Reloaded memory buffers - allocator: {}", cJT);
   }
}
