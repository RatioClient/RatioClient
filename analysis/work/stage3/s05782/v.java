package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class v {
   private static final Logger LOGGER = LogManager.getLogger(v.class);
   private static final Object cDm = new Object();

   public static v.a mj(String var0) {
      return new v.a(var0);
   }

   public static void a(v.a var0) {
      if (!db.minecraft.isMainThread()) {
         synchronized (cDm) {
            if (var0.cDn) {
               return;
            }

            var0.cDn = true;
         }

         LOGGER.fatal("Asynchronous {}!", var0.message, new RuntimeException("Stack trace"));
      }
   }

   public static final class a {
      volatile boolean cDn;
      final String message;

      a(String var1) {
         this.message = var1;
      }
   }

   public static final class b {
      public static final v.a cDo = v.mj("setWorldAndLoadRenders call");
      public static final v.a cDp = v.mj("mainThreadHeartbeat");
   }
}
