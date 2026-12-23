package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public final class g {
   public static h a(f... var0) {
      return e(Arrays.asList(var0));
   }

   public static h e(Collection<f> var0) {
      if (var0.isEmpty()) {
         return null;
      } else {
         ArrayList var1 = new ArrayList();

         for (f var3 : var0) {
            if (var3 instanceof h) {
               var1.addAll(a((h)var3));
            } else if (var3 != null) {
               var1.add(var3);
            }
         }

         float var14 = 2.1474836E9F;
         float var15 = -2.1474836E9F;
         float var4 = 2.1474836E9F;
         float var5 = -2.1474836E9F;

         for (f var7 : var1) {
            var14 = Math.min(var14, var7.getX());
            var15 = Math.max(var15, var7.getX() + var7.getWidth());
            var4 = Math.min(var4, var7.getY());
            var5 = Math.max(var5, var7.getY() + var7.getHeight());
         }

         ArrayList var16 = new ArrayList();

         for (f var8 : var1) {
            float var9 = (var8.getX() - var14) / (var15 - var14);
            float var10 = (var8.getY() - var4) / (var5 - var4);
            float var11 = var8.getWidth() / (var15 - var14);
            float var12 = var8.getHeight() / (var5 - var4);
            i var13 = new i(var9, var10, var11, var12);
            var13.setIdentifier(var8.getIdentifier());
            var16.add(var13);
         }

         l var18 = l.fromDisplay(var14 + (var15 - var14) / 2.0, var4 + (var5 - var4) / 2.0);
         float var19 = var18.getRelativeX(var14, var15 - var14);
         float var20 = var18.getRelativeY(var4, var5 - var4);
         int var21 = var18.getWidth() * l.DIMENSIONS;
         int var22 = var18.getHeight() * l.DIMENSIONS;
         return new h(var16, var18, var19, var20, var15 - var14, var5 - var4, var21, var22);
      }
   }

   public static List<net.badlion.a.b> a(h var0) {
      ArrayList var1 = new ArrayList();

      for (i var3 : var0.getBoxes()) {
         float var4 = var3.getX();
         float var5 = var3.getY();
         float var6 = var3.getWidth();
         float var7 = var3.getHeight();
         l var8 = l.fromDisplay(var4 + var6 / 2.0, var5 + var7 / 2.0);
         float var9 = var8.getRelativeX(var4, var6);
         float var10 = var8.getRelativeY(var5, var7);
         int var11 = var8.getWidth() * l.DIMENSIONS;
         int var12 = var8.getHeight() * l.DIMENSIONS;
         net.badlion.a.b var13 = new net.badlion.a.b(var8, var9, var10, var6, var7, var11, var12);
         var13.setIdentifier(var3.getIdentifier());
         var1.add(var13);
      }

      return var1;
   }
}
