package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class QF implements Ui<String> {
   QF(Qw var1, String var2) {
      this.aHM = var1;
      this.aHN = var2;
   }

   public void dx(@Nullable String var1) {
      db.minecraft.getGameSettings().dX(this.aHN.equals(var1));
   }
}
