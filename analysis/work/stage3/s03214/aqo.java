package net.badlion.a;
import mc.*;

public class aqo {
   public final int x;
   public final int y;
   public final int button;

   public aqo(int var1, int var2, int var3) {
      this.x = var1;
      this.y = var2;
      this.button = var3;
   }

   public boolean E(int var1, int var2, int var3, int var4) {
      return this.x >= var1 && this.x <= var1 + var3 && this.y >= var2 && this.y <= var2 + var4;
   }

   public int getButton() {
      return this.button;
   }
}
