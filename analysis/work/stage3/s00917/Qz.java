package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class Qz implements Ui<String> {
   Qz(Qw var1, String var2, azX var3) {
      this.aHM = var1;
      this.aHN = var2;
      this.aHF = var3;
   }

   public void dx(@Nullable String var1) {
      boolean var2 = this.aHN.equals(var1);
      this.aHF.k("ofShowCapes", var2);
      db.getInstance().getActiveModProfile().getBetterframesConfig().getShowCloaks().setValue(var2);
   }
}
