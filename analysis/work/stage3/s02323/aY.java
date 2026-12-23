package net.badlion.a;
import mc.*;

class aY {
   private static float[] a(aui var0, bew var1) {
      aui var2 = a(var1);
      double var3 = var0.a - var2.a;
      double var5 = var0.b - var2.b;
      double var7 = var0.c - var2.c;
      double var9 = Math.sqrt(var3 * var3 + var7 * var7);
      float var11 = (float)Math.toDegrees(Math.atan2(var7, var3)) - 90.0F;
      float var12 = (float)(-Math.toDegrees(Math.atan2(var5, var9)));
      return new float[]{var1.y + ns.g(var11 - var1.y), var1.z + ns.g(var12 - var1.z)};
   }

   public static void b(aui var0, bew var1) {
   }

   private static aui a(bew var0) {
      return new aui(var0.s, var0.t + var0.aS(), var0.u);
   }
}
