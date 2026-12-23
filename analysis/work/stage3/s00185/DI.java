package net.badlion.a;
import mc.*;

import java.io.File;

class DI implements At.a {
   DI(DF var1, File var2) {
      this.acS = var1;
      this.acT = var2;
   }

   @Override
   public void onClick() {
      DF.c(this.acS).update(this.acT);
   }
}
