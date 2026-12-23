package net.badlion.a;
import mc.*;

public class SY implements Uj {
   private final int x;
   private final int y;

   public SY(int var1, int var2) {
      this.x = var1;
      this.y = var2;
   }

   @Override
   public int aL(int var1, int var2) {
      return var2 / 2 + this.x;
   }

   @Override
   public int aM(int var1, int var2) {
      return var2 / 6 + this.y;
   }
}
