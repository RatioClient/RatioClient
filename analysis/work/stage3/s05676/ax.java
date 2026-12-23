package net.badlion.clientcommon.util;
import mc.*;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ThreadFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class ax implements ThreadFactory {
   private static final Logger LOGGER = LogManager.getLogger(ax.class);
   private final Constructor<? extends Thread> cFh;

   public ax() {
      Constructor var1 = null;

      try {
         Class var2 = Class.forName("io.netty.util.concurrent.FastThreadLocalThread");
         var1 = var2.getConstructor(Runnable.class);
         var1.setAccessible(true);
      } catch (ClassNotFoundException var3) {
      } catch (NoSuchMethodException var4) {
         LOGGER.error("Could not find FastThreadLocalThread constructor");
         LOGGER.catching(var4);
      }

      this.cFh = var1;
   }

   @Override
   public Thread newThread(@NotNull Runnable var1) {
      Constructor var2 = this.cFh;
      if (var2 != null) {
         try {
            return (Thread)var2.newInstance(var1);
         } catch (InstantiationException | IllegalAccessException | InvocationTargetException var4) {
            LOGGER.error("Could not instantiate FastThreadLocalThread");
            LOGGER.catching(var4);
         }
      }

      return new Thread(var1);
   }
}
