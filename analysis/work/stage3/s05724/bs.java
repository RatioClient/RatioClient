package net.badlion.clientcommon.util;
import mc.*;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.badlion.a.db;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bs {
   private static final Logger LOGGER = LogManager.getLogger(bs.class);

   private bs() {
   }

   public static void hB(boolean var0) {
      if (SystemUtils.IS_OS_WINDOWS && !db.getInstance().fr().is1_14AndUp()) {
         try {
            Class var1 = Class.forName("org.lwjgl.opengl.WindowsDisplay");
            Field var2 = var1.getDeclaredField("current_display");
            var2.setAccessible(true);
            Method var3 = var1.getDeclaredMethod("toggleRawInput", boolean.class);
            var3.setAccessible(true);
            Object var4 = var2.get(null);
            var3.invoke(var4, var0);
         } catch (Exception var5) {
            LOGGER.catching(var5);
         }
      }
   }
}
