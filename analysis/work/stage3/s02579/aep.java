package net.badlion.a;
import mc.*;

import java.awt.Color;
import java.util.List;

public class aep {
   public static Color a(Uu var0, int var1) {
      int var2 = 0;
      int var3 = 0;
      int var4 = 0;
      int var5 = 0;
      int var6 = 0;

      for (int var7 = 0; var7 < var0.getWidth(); var7++) {
         for (int var8 = 0; var8 < var0.getHeight(); var8++) {
            int var9 = var0.bN(var7, var8);
            int var10 = net.badlion.clientcommon.util.W.getRed(var9);
            int var11 = net.badlion.clientcommon.util.W.getGreen(var9);
            int var12 = net.badlion.clientcommon.util.W.getBlue(var9);
            int var13 = net.badlion.clientcommon.util.W.getAlpha(var9);
            if (var13 > var1) {
               var2 += var10;
               var3 += var11;
               var4 += var12;
               var5 += var13;
               var6++;
            }
         }
      }

      return var6 == 0 ? null : new Color(var2 / var6, var3 / var6, var4 / var6, var5 / var6);
   }

   public static Color K(List<Color> var0) {
      if (var0.isEmpty()) {
         return Color.BLACK;
      } else {
         int var1 = 0;
         int var2 = 0;
         int var3 = 0;
         int var4 = 0;

         for (Color var6 : var0) {
            var1 += var6.getRed();
            var2 += var6.getGreen();
            var3 += var6.getBlue();
            var4 += var6.getAlpha();
         }

         return new Color(var1 / var0.size(), var2 / var0.size(), var3 / var0.size(), var4 / var0.size());
      }
   }
}
