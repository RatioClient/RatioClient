package net.badlion.clientcommon.util;
import mc.*;

import java.nio.ByteOrder;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bE {
   private static final Logger LOGGER = LogManager.getLogger(bE.class);
   private static final float[] cIm = new float[28];
   public static boolean cIn = false;
   private static int index = 0;
   private static float r;
   private static float g;
   private static float b;
   private static float a;
   private static Object cIo;

   public static void Q(Object var0) {
      if (!db.getInstance().fr().is1_21AndUp()) {
         if (var0 != null) {
            cIn = true;
            cIo = var0;
         } else {
            LOGGER.error("Supplied worldrenderer should not be null!");
         }
      }
   }

   public static void bCy() {
      cIn = false;
   }

   public static boolean R(Object var0) {
      return db.getInstance().fr().is1_21AndUp() ? false : cIn && cIo != null && cIo.equals(var0);
   }

   public static void a(float var0, float var1, float var2, float var3, int var4) {
      int var5 = (int)(var0 * 255.0F) & 0xFF;
      int var6 = (int)(var1 * 255.0F) & 0xFF;
      int var7 = (int)(var2 * 255.0F) & 0xFF;
      int var8 = (int)(var3 * 255.0F) & 0xFF;
      int var9;
      if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
         var9 = var8 << 24 | var7 << 16 | var6 << 8 | var5;
      } else {
         var9 = var5 << 24 | var6 << 16 | var7 << 8 | var8;
      }

      float var10 = Float.intBitsToFloat(var9);
      float var11 = Float.intBitsToFloat(var4);

      for (int var12 = 0; var12 < 4; var12++) {
         cIm[var12 * 7 + 5] = var10;
         cIm[var12 * 7 + 6] = var11;
      }
   }

   public static void O(float var0, float var1, float var2) {
      cIm[index] = var0;
      cIm[index + 1] = var1;
      cIm[index + 2] = var2;
   }

   public static void af(float var0, float var1) {
      cIm[index + 3] = var0;
      cIm[index + 4] = var1;
   }

   public static void I(float var0, float var1, float var2, float var3) {
      if (index == 0) {
         r = var0;
         g = var1;
         b = var2;
         a = var3;
      }
   }

   public static void cd(int var0, int var1) {
      if (index == 0) {
         int var2;
         if (db.getInstance().fr().is1_15AndUp()) {
            var2 = var1 << 16 | var0;
         } else {
            var2 = var0 << 16 | var1;
         }

         a(r, g, b, a, var2);
      }

      index += 7;
   }

   public static boolean bCz() {
      return index == 28;
   }

   public static float[] bCA() {
      index = 0;
      return cIm;
   }
}
