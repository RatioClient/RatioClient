package net.badlion.a;
import mc.*;

import java.util.stream.Stream;

public interface anA<Point extends anA<Point>> {
   int getX();

   int getY();

   int getZ();

   Stream<Point> aPY();

   default double a(Point var1) {
      return this.ag(var1.getX(), var1.getY(), var1.getZ());
   }

   default double ag(int var1, int var2, int var3) {
      return Math.sqrt(Math.pow(var1 - this.getX(), 2.0) + Math.pow(var2 - this.getY(), 2.0) + Math.pow(var3 - this.getZ(), 2.0));
   }
}
