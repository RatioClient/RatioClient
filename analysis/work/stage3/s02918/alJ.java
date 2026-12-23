package net.badlion.a;
import mc.*;

public enum alJ {
   NORTH_WEST(-1, 0, -1),
   NORTH_EAST(1, 0, -1),
   SOUTH_WEST(-1, 0, 1),
   SOUTH_EAST(1, 0, 1);

   public final int x;
   public final int y;
   public final int z;

   private alJ(int var3, int var4, int var5) {
      this.x = var3;
      this.y = var4;
      this.z = var5;
   }
}
