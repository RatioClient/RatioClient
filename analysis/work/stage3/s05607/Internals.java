package net.badlion.clientcommon.util;
import mc.*;

import java.lang.reflect.Field;
import net.badlion.a.aBP;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sun.misc.Unsafe;

@aBP
public final class Internals {
   private static final Logger LOGGER = LogManager.getLogger(Internals.class);
   public static final Unsafe UNSAFE;

   static {
      try {
         Field var0 = Unsafe.class.getDeclaredField("theUnsafe");
         var0.setAccessible(true);
         UNSAFE = (Unsafe)var0.get(null);
      } catch (Exception var1) {
         LOGGER.error("Could not set up internal utilities!", var1);
         throw new RuntimeException(var1);
      }
   }
}
