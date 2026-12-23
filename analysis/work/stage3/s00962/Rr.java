package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class Rr implements Ui<String> {
   Rr(Rq var1, azX var2, String var3) {
      this.aIn = var1;
      this.aHF = var2;
      this.aHN = var3;
   }

   public void dx(@Nullable String var1) {
      this.aHF.k(Rq.a.access$000(Rq.a.FAST_RENDER), this.aHN.equals(var1));
   }
}
