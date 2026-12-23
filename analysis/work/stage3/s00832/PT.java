package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class PT implements Um<Float> {
   PT(PP var1, String var2) {
      this.aGD = var1;
      this.aGE = var2;
   }

   public String b(@Nullable Float var1) {
      return var1 == null ? this.aGE : this.aGE + var1;
   }
}
