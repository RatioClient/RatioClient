package net.badlion.clientcommon.util;
import mc.*;

import java.util.Arrays;
import net.badlion.a.Yl;
import net.badlion.a.agf;
import net.badlion.a.dF;
import net.badlion.a.db;

public class aX {
   private static long[] cGx = new long[10];
   private static int cAt;

   public static int ix(int var0) {
      if (agf.aAa()) {
         return var0;
      } else {
         Yl var1 = db.getInstance().getWrapper().getActiveModProfile();
         if (var1 != null && var1.getBetterframesConfig().getChunkLoadingSpeed() != dF.b.OFF) {
            long var2 = var1.getBetterframesConfig().getChunkLoadingSpeed().getSpeed() * 25L;
            long var4 = System.currentTimeMillis();
            int var6 = cAt;
            long[] var7 = cGx;

            for (int var8 = var6 - 1; var8 > -1 && var4 - var7[var8] > var2; var8--) {
               var6--;
            }

            if (var6 > 10) {
               cAt = var6;
               return 0;
            } else {
               int var9 = var6 + var0;
               if (var9 >= var7.length) {
                  var7 = Arrays.copyOf(var7, var9);
                  cGx = var7;
               }

               while (var6 < var9) {
                  var7[var6] = var4;
                  var6++;
               }

               cAt = var9;
               return var0 * 4;
            }
         } else {
            cAt = 0;
            return var0;
         }
      }
   }
}
