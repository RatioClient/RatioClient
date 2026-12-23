package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class QH implements Ui<String> {
   QH(Qw var1, azX var2, String var3) {
      this.aHM = var1;
      this.aHF = var2;
      this.aHN = var3;
   }

   public void dx(@Nullable String var1) {
      this.aHF.k("ofSwampColors", this.aHN.equals(var1));
      db.minecraft.Vg();
   }
}
