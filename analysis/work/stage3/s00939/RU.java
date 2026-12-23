package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class RU implements Ui<String> {
   RU(RC var1, PP var2, Wr var3) {
      this.aIN = var1;
      this.aHI = var2;
      this.aHJ = var3;
   }

   public void dx(@Nullable String var1) {
      this.aHI.d(this.aHJ);
   }
}
