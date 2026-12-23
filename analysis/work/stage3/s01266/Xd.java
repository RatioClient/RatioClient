package net.badlion.a;
import mc.*;

import java.awt.image.IndexColorModel;

public class Xd {
   private static final IndexColorModel aNB;

   public static byte dH(int var0) {
      return ((byte[])aNB.getDataElements(var0, null))[0];
   }

   static {
      int[] var0 = new int[16];
      int var1 = 0;

      for (WY var5 : WY.values) {
         if (var5.isColor()) {
            var0[var1++] = var5.getColor();
         }
      }

      int var6 = (int)Math.ceil(Math.log(var0.length) / Math.log(2.0));
      aNB = new IndexColorModel(var6, var0.length, var0, 0, false, -1, 0);
   }
}
