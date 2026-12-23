package net.badlion.a;
import mc.*;

import java.util.List;
import org.jetbrains.annotations.Nullable;

public class any<Point extends anA<Point>> {
   @Nullable
   private final List<Point> bBq;

   private any(@Nullable List<Point> var1) {
      this.bBq = var1;
   }

   public static <Point extends anA<Point>> any<Point> am(List<Point> var0) {
      return new any<>(var0);
   }

   public static <Point extends anA<Point>> any<Point> aPU() {
      return new any<>(null);
   }

   public boolean isSuccess() {
      return this.bBq != null;
   }

   public boolean aPV() {
      return this.bBq == null;
   }

   public List<Point> getPath() {
      if (this.bBq == null) {
         throw new IllegalStateException();
      } else {
         return this.bBq;
      }
   }

   public double length() {
      if (this.aPV()) {
         return 0.0;
      } else {
         double var1 = 0.0;
         anA var3 = null;

         for (anA var5 : this.getPath()) {
            if (var3 != null) {
               var1 += var3.a((Point)var5);
            }

            var3 = var5;
         }

         return var1;
      }
   }
}
