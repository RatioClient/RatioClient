package net.badlion.a;
import mc.*;

import java.util.Iterator;
import java.util.stream.Stream;
import org.jetbrains.annotations.NotNull;

public interface anB<Point extends anA<Point>> extends Iterable<Point> {
   Stream<Point> aPZ();

   @NotNull
   @Override
   default Iterator<Point> iterator() {
      return this.aPZ().iterator();
   }

   default Point ah(int var1, int var2, int var3) {
      anA var4 = null;
      double var5 = Double.POSITIVE_INFINITY;

      for (anA var8 : this) {
         double var9 = var8.ag(var1, var2, var3);
         if (var9 < var5) {
            var5 = var9;
            var4 = var8;
         }
      }

      return (Point)var4;
   }

   default any<Point> a(int var1, int var2, int var3, int var4, int var5, int var6, double var7) {
      anA var9 = this.ah(var1, var2, var3);
      anA var10 = this.ah(var4, var5, var6);
      return anx.a((Point)var9, (Point)var10, var7);
   }
}
