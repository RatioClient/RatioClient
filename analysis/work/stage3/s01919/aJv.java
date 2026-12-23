package net.badlion.a;
import mc.*;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import net.badlion.clientcommon.util.Internals;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class aJv {
   public static final boolean cJG = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN;
   private static final Logger LOGGER = LogManager.getLogger(aJv.class);
   private static final Class<? extends ByteBuffer> cJH;
   private static final long ADDRESS;
   private static final long cJI;
   private static final long cJJ;
   private static final long cJK;
   private static final long cJL;
   public static final long cJM = Internals.UNSAFE.arrayBaseOffset(int[].class);

   private aJv() {
   }

   public static ByteBuffer iJ(int var0) {
      long var1 = Internals.UNSAFE.allocateMemory(var0);
      return e(var1, var0);
   }

   public static ByteBuffer e(long var0, int var2) {
      return a(var0, -1, 0, var2, var2);
   }

   public static ByteBuffer a(long var0, int var2, int var3, int var4, int var5) {
      try {
         ByteBuffer var6 = ((ByteBuffer)Internals.UNSAFE.allocateInstance(cJH)).order(ByteOrder.nativeOrder());
         Internals.UNSAFE.putLong(var6, ADDRESS, var0);
         Internals.UNSAFE.putInt(var6, cJI, var2);
         Internals.UNSAFE.putInt(var6, cJJ, var3);
         Internals.UNSAFE.putInt(var6, cJK, var4);
         Internals.UNSAFE.putInt(var6, cJL, var5);
         return var6;
      } catch (Exception var7) {
         LOGGER.error("Could not instantiate buffer!", var7);
         throw new UnsupportedOperationException(var7);
      }
   }

   public static long getAddress0(Buffer var0) {
      return Internals.UNSAFE.getLong(var0, ADDRESS);
   }

   public static long getAddress(Buffer var0) {
      return getAddress0(var0) + var0.position();
   }

   public static int a(Buffer var0) {
      return Internals.UNSAFE.getInt(var0, cJI);
   }

   public static void a(Buffer var0, long var1) {
      Internals.UNSAFE.putLong(var0, ADDRESS, var1);
   }

   public static void a(Buffer var0, int var1) {
      Internals.UNSAFE.putLong(var0, cJI, var1);
   }

   public static void b(Buffer var0, int var1) {
      Internals.UNSAFE.putLong(var0, cJL, var1);
   }

   public static int a(aJz var0, int[] var1, int var2, int var3, int var4) {
      int var5 = var1.length;
      int var6 = 0;
      switch (var2) {
         case 0:
            for (int var27 = 0; var27 < var5; var27++) {
               int var29 = var1[var27];
               var0.a(var3 + var6++, (byte)(var29 * var4));
               var0.a(var3 + var6++, (byte)(var29 * var4 + 1));
               var0.a(var3 + var6++, (byte)(var29 * var4 + 2));
               var0.a(var3 + var6++, (byte)(var29 * var4 + 2));
               var0.a(var3 + var6++, (byte)(var29 * var4 + 3));
               var0.a(var3 + var6++, (byte)(var29 * var4));
            }

            return var1.length;
         case 1:
            var6 = -2;

            for (int var26 = 0; var26 < var5; var26++) {
               int var28 = var1[var26];
               int var16 = var6 + 2;
               var0.b(var3 + var16, (short)(var28 * var4));
               int var17 = var16 + 2;
               var0.b(var3 + var17, (short)(var28 * var4 + 1));
               int var18 = var17 + 2;
               var0.b(var3 + var18, (short)(var28 * var4 + 2));
               int var19 = var18 + 2;
               var0.b(var3 + var19, (short)(var28 * var4 + 2));
               int var20 = var19 + 2;
               var0.b(var3 + var20, (short)(var28 * var4 + 3));
               var6 = var20 + 2;
               var0.b(var3 + var6, (short)(var28 * var4));
            }

            return var1.length * 2;
         case 2:
            var6 = -4;

            for (int var7 = 0; var7 < var5; var7++) {
               int var8 = var1[var7];
               int var10 = var6 + 4;
               var0.cg(var3 + var10, var8 * var4);
               int var11 = var10 + 4;
               var0.cg(var3 + var11, var8 * var4 + 1);
               int var12 = var11 + 4;
               var0.cg(var3 + var12, var8 * var4 + 2);
               int var13 = var12 + 4;
               var0.cg(var3 + var13, var8 * var4 + 2);
               int var14 = var13 + 4;
               var0.cg(var3 + var14, var8 * var4 + 3);
               var6 = var14 + 4;
               var0.cg(var3 + var6, var8 * var4);
            }

            return var1.length * 4;
         default:
            throw new RuntimeException("Unsupported type " + var2);
      }
   }

   static {
      try {
         ByteBuffer var0 = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
         cJH = (Class<? extends ByteBuffer>)var0.getClass();
         Field var1 = Buffer.class.getDeclaredField("address");
         Field var2 = Buffer.class.getDeclaredField("mark");
         Field var3 = Buffer.class.getDeclaredField("position");
         Field var4 = Buffer.class.getDeclaredField("limit");
         Field var5 = Buffer.class.getDeclaredField("capacity");
         ADDRESS = Internals.UNSAFE.objectFieldOffset(var1);
         cJI = Internals.UNSAFE.objectFieldOffset(var2);
         cJJ = Internals.UNSAFE.objectFieldOffset(var3);
         cJK = Internals.UNSAFE.objectFieldOffset(var4);
         cJL = Internals.UNSAFE.objectFieldOffset(var5);
      } catch (Exception var6) {
         LOGGER.error("Unable to set up buffer field accessors!", var6);
         throw new UnsupportedOperationException(var6);
      }
   }
}
