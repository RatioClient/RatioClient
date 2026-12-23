package net.badlion.a;
import mc.*;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class anx {
   public static <Point extends anA<Point>> any<Point> a(Point var0, Point var1, double var2) {
      if (var0.a((Point)var1) > var2) {
         return any.aPU();
      } else {
         HashMap var4 = new HashMap();
         HashMap var5 = new HashMap();
         PriorityQueue var6 = new PriorityQueue<>(Comparator.comparingDouble(var2x -> var1.a((Point)var2x) + (Double)var5.get(var2x)));
         var5.put(var0, 0.0);
         var4.put(var0, null);
         var6.add(var0);

         while (!var6.isEmpty()) {
            anA var7 = (anA)var6.poll();
            if (var7.equals(var1)) {
               return a((Point)var7, var4);
            }

            double var8 = (Double)var5.get(var7);
            if (var8 + var7.a((Point)var1) > var2) {
               return any.aPU();
            }

            var7.aPY().forEach(var6x -> {
               if (!var4.containsKey(var6x)) {
                  var4.put(var6x, var7);
                  var5.put(var6x, var8 + var7.a((Point)var6x));
                  var6.add(var6x);
               }
            });
         }

         return any.aPU();
      }
   }

   private static <Point extends anA<Point>> any<Point> a(Point var0, Map<Point, Point> var1) {
      ArrayList var2 = new ArrayList();

      while (var0 != null) {
         var2.add(var0);
         var0 = (anA)var1.get(var0);
      }

      return any.am(Lists.reverse(var2));
   }
}
