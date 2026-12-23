package net.badlion.a;
import mc.*;

import java.net.URI;

class aHK implements Wt {
   aHK(aHJ var1, URI var2) {
      this.cBm = var1;
      this.cBl = var2;
   }

   @Override
   public void e(boolean var1, int var2) {
      if (var2 == 0) {
         if (var1) {
            db.minecraft.b(this.cBl);
         }

         db.minecraft.UP().Zi();
      }
   }
}
