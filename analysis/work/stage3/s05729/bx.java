package net.badlion.clientcommon.util;
import mc.*;

public final class bx {
   private static final boolean cHj = true;

   private bx() {
   }

   public static int parseInt(String var0, int var1, int var2) {
      if (var1 > var2) {
         throw new StringIndexOutOfBoundsException();
      } else {
         int var3 = 0;
         boolean var4 = false;
         if (var2 != var1) {
            int var5 = var1;
            int var6 = -2147483647;
            char var7 = var0.charAt(var1);
            if (var7 < '0') {
               if (var7 == '-') {
                  var4 = true;
                  var6 = Integer.MIN_VALUE;
               } else if (var7 != '+') {
                  j(var0, var1, var2);
               } else if (var2 == 1) {
                  j(var0, var1, var2);
               }

               var5 = var1 + 1;
            }

            int var8 = var6 / 10;

            while (var5 < var2) {
               int var9 = var0.charAt(var5++) - '0';
               if (var9 < 0 || var3 < var8 || (var3 *= 10) < var6 + var9) {
                  j(var0, var1, var2);
               }

               var3 -= var9;
            }
         } else {
            j(var0, var1, var2);
         }

         return var4 ? var3 : -var3;
      }
   }

   public static float i(String var0, int var1, int var2) {
      return Float.parseFloat(var0.substring(var1, var2));
   }

   private static float h(float var0, boolean var1) {
      return var1 ? -var0 : var0;
   }

   private static double iy(int var0) {
      switch (var0) {
         case 1:
            return 10.0;
         case 2:
            return 100.0;
         case 3:
            return 1000.0;
         case 4:
            return 10000.0;
         case 5:
            return 100000.0;
         case 6:
            return 1.0E7;
         case 7:
            return 1.0E8;
         case 8:
            return 1.0E9;
         case 9:
            return 1.0E10;
         case 10:
            return 1.0E11;
         default:
            return Math.pow(10.0, var0);
      }
   }

   private static void j(String var0, int var1, int var2) {
      throw new NumberFormatException(var0.substring(var1, var2));
   }
}
