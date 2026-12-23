package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class Qp implements Ui<String> {
   Qp(Qm var1, azX var2, Qm.a var3, Uh var4) {
      this.aHE = var1;
      this.aHF = var2;
      this.aHD = var3;
      this.aHG = var4;
   }

   public void dx(@Nullable String var1) {
      this.aHF.k(Qm.a.access$000(this.aHD), this.aHG.translate("options.on").equals(var1));
      if (this.aHD == Qm.a.ANIMATED_TEXTURES) {
         db.jS.bFA();
      }
   }
}
