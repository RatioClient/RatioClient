package net.badlion.a;
import mc.*;

class MS {
   protected final int x;
   protected final int y;
   private final int width;
   private final int height;
   protected MS azu;
   protected MS azv;
   private boolean azw;

   protected MS(int var1, int var2, int var3, int var4) {
      this.x = var1;
      this.y = var2;
      this.width = var3;
      this.height = var4;
      this.azu = null;
      this.azv = null;
      this.azw = false;
   }

   protected MS a(MZ var1) {
      if (this.azu != null && this.azv != null) {
         MS var6 = this.azu.a(var1);
         if (var6 == null) {
            var6 = this.azv.a(var1);
         }

         return var6;
      } else if (this.azw) {
         return null;
      } else {
         int var2 = var1.PU();
         int var3 = var1.PV();
         if (var2 > this.width || var3 > this.height) {
            return null;
         } else if (var2 == this.width && var3 == this.height) {
            this.azw = true;
            return this;
         } else {
            int var4 = this.width - var2;
            int var5 = this.height - var3;
            if (var4 > var5) {
               this.azu = new MS(this.x, this.y, var2, this.height);
               this.azv = new MS(this.x + var2 + 1, this.y, this.width - var2 - 1, this.height);
            } else {
               this.azu = new MS(this.x, this.y, this.width, var3);
               this.azv = new MS(this.x, this.y + var3 + 1, this.width, this.height - var3 - 1);
            }

            return this.azu.a(var1);
         }
      }
   }
}
