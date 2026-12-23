package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.Objects;
import java.util.stream.Stream;

public class anF implements anA<anF> {
   private final int x;
   private final int y;
   private final int z;

   public anF(int var1, int var2, int var3) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
   }

   @Override
   public int getX() {
      return this.x;
   }

   @Override
   public int getY() {
      return this.y;
   }

   @Override
   public int getZ() {
      return this.z;
   }

   @Override
   public Stream<anF> aPY() {
      XH var1 = new XH(this.x, this.y, this.z);
      return Arrays.stream(Xe.VALUES).map(var1x -> {
         Xk var2 = var1.a(var1x, 1);
         Yg var3 = db.minecraft.kA().m(var2);
         anF var4 = null;
         if (var3.isLoaded() && db.minecraft.kA().k(var2).akK()) {
            var4 = new anF(var2.getX(), var2.getY(), var2.getZ());
         }

         return var4;
      }).filter(Objects::nonNull);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         anF var2 = (anF)var1;
         return this.x == var2.x && this.y == var2.y && this.z == var2.z;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.x, this.y, this.z);
   }
}
