package net.badlion.clientcommon.util;
import mc.*;

import java.lang.reflect.Field;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Matrix4f;
import sun.misc.Unsafe;

public class av {
   private static final Logger LOGGER = LogManager.getLogger(av.class);

   public static void bBp() {
      try {
         Math.class.getDeclaredMethod("fma", float.class, float.class, float.class);
         Class var0 = Class.forName("org.joml.Runtime");
         Field var1 = var0.getField("HAS_Math_fma");
         Unsafe var2 = Internals.UNSAFE;
         long var3 = var2.staticFieldOffset(var1);
         var2.putBoolean(var0, var3, false);
         Matrix4f var5 = new Matrix4f(1.0F, 2.0F, 3.0F, 4.0F, 5.0F, 6.0F, 7.0F, 8.0F, 9.0F, 10.0F, 11.0F, 12.0F, 13.0F, 14.0F, 15.0F, 16.0F);
         Matrix4f var6 = new Matrix4f(var5);

         for (int var7 = 0; var7 < 100; var7++) {
            var5.mul(var6, var6);
         }

         long var19 = System.nanoTime();

         for (int var9 = 0; var9 < 100; var9++) {
            var5.mul(var6, var6);
         }

         long var21 = System.nanoTime();
         long var11 = var21 - var19;
         var2.putBoolean(var0, var3, true);
         var5 = new Matrix4f(1.0F, 2.0F, 3.0F, 4.0F, 5.0F, 6.0F, 7.0F, 8.0F, 9.0F, 10.0F, 11.0F, 12.0F, 13.0F, 14.0F, 15.0F, 16.0F);
         var6 = new Matrix4f(var5);

         for (int var13 = 0; var13 < 100; var13++) {
            var5.mul(var6, var6);
         }

         var19 = System.nanoTime();

         for (int var23 = 0; var23 < 100; var23++) {
            var5.mul(var6, var6);
         }

         var21 = System.nanoTime();
         long var24 = var21 - var19;
         boolean var15 = var24 * 2L < var11;
         LOGGER.info("fma: {} nofma {}", var24, var11);
         LOGGER.info("Setting fma to: {}", var15);
         if (!var15) {
            var2.putBoolean(var0, var3, false);
         }
      } catch (Throwable var16) {
         LOGGER.info("FMA DISABLED");
      }
   }
}
