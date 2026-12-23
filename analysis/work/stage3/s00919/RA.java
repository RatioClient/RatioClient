package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class RA implements Ui<String> {
   RA(Rq var1, String var2, azX var3) {
      this.aIn = var1;
      this.aHN = var2;
      this.aHF = var3;
   }

   public void dx(@Nullable String var1) {
      boolean var2 = this.aHN.equals(var1);
      this.aHF.k(Rq.a.access$000(Rq.a.LAZY_CHUNK_LOADING), var2);
      db.getInstance().getActiveModProfile().getBetterframesConfig().setChunkLoadingSpeed(var2 ? dF.b.BALANCE : dF.b.OFF);
   }
}
