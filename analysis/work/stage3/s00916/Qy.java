package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class Qy implements Ui<String> {
   Qy(Qw var1, azX var2, String var3) {
      this.aHM = var1;
      this.aHF = var2;
      this.aHN = var3;
   }

   public void dx(@Nullable String var1) {
      this.aHF.k("ofSunMoon", this.aHN.equals(var1));
   }
}
