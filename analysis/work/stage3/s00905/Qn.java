package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class Qn implements Um<Integer> {
   Qn(Qm var1, Qm.a var2) {
      this.aHE = var1;
      this.aHD = var2;
   }

   public String i(@Nullable Integer var1) {
      int var2 = var1 == null ? 0 : var1;
      return this.aHD + ": " + this.aHD.getSettings()[var2];
   }
}
