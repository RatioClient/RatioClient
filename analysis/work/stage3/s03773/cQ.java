package net.badlion.a;
import mc.*;

import com.sun.jna.Function;
import com.sun.jna.NativeLibrary;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class cQ {
   private static final Logger LOGGER = LogManager.getLogger(cQ.class);
   private static final int iA = 0;

   public static void init() {
      if (SystemUtils.IS_OS_WINDOWS) {
         try {
            Class var0 = Class.forName("org.lwjgl.opengl.WindowsKeycodes");
            Method var1 = var0.getDeclaredMethod("mapVirtualKeyToLWJGLCode", int.class);
            var1.setAccessible(true);
            Field[] var2 = var0.getDeclaredFields();
            Function var3 = NativeLibrary.getInstance("User32").getFunction("MapVirtualKeyW");
            HashMap var4 = new HashMap();
            HashMap var5 = new HashMap();

            for (Field var9 : var2) {
               var9.setAccessible(true);
               int var10 = var9.getInt(null);
               int var11 = (Integer)var1.invoke(null, var10);
               var4.put(var11, var10);
               int var12 = var3.invokeInt(new Object[]{var10, 0});
               var5.put(var10, var12);
            }

            XD.aOk = var2x -> {
               Integer var3x = (Integer)var4.get(var2x);
               if (var3x == null) {
                  return 0;
               } else {
                  Integer var4x = (Integer)var5.get(var3x);
                  return var4x == null ? 0 : var4x;
               }
            };
         } catch (Throwable var13) {
            LOGGER.error("Failed to setup lwjgl key to scan code convert", var13);
         }
      }
   }
}
