package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class RB implements Ui<String> {
   RB(Rq var1, String[] var2) {
      this.aIn = var1;
      this.aIo = var2;
   }

   public void dx(@Nullable String var1) {
      for (int var2 = 0; var2 < this.aIo.length; var2++) {
         String var3 = this.aIo[var2];
         if (var3.equalsIgnoreCase(var1)) {
            db.minecraft.getGameSettings().dB(var2);
            return;
         }
      }
   }
}
