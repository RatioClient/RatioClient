package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class Qs implements Ui<String> {
   Qs(Qm var1, PP var2, Wr var3) {
      this.aHE = var1;
      this.aHI = var2;
      this.aHJ = var3;
   }

   public void dx(@Nullable String var1) {
      Qm.a(this.aHE, false);
      db.minecraft.getGameSettings().ago();
      db.getInstance().fK().save();
      this.aHI.d(this.aHJ);
      new Qm(this.aHJ);
   }
}
