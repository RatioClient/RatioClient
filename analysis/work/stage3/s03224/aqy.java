package net.badlion.a;
import mc.*;

public class aqy {
   public final int x;
   public final int y;
   public final int w;
   public final int h;

   public aqy(int var1, int var2, int var3, int var4) {
      this.x = var1;
      this.y = var2;
      this.w = var3;
      this.h = var4;
   }

   public aqy a(aqy var1) {
      int var2 = Math.max(this.x, var1.x);
      int var3 = Math.max(this.y, var1.y);
      int var4 = Math.min(this.x + this.w, var1.x + var1.w);
      int var5 = Math.min(this.y + this.h, var1.y + var1.h);
      return new aqy(var2, var3, var4 - var2, var5 - var3);
   }

   public boolean contains(int var1, int var2) {
      return var1 >= this.x && var2 >= this.y && var1 <= this.x + this.w && var2 <= this.y + this.h;
   }
}
